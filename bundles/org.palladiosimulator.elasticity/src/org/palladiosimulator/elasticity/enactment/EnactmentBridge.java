package org.palladiosimulator.elasticity.enactment;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Runs {@code enactment/enact.py} and reads its JSON report. The script is the
 * oracle; this class does not reimplement the rules.
 */
public final class EnactmentBridge {

    private EnactmentBridge() {
    }

    public static EnactmentReport run(Path python, Path script, Path system, Path allocation, Path environment,
            Path viewpoint, Path repository, String policyId, int delta, Integer assembliesPerHost, Path out)
            throws IOException, InterruptedException {
        List<String> command = new ArrayList<>();
        command.add(python.toString());
        command.add(script.toString());
        command.add("--system");
        command.add(system.toString());
        command.add("--allocation");
        command.add(allocation.toString());
        command.add("--resource-environment");
        command.add(environment.toString());
        command.add("--viewpoint");
        command.add(viewpoint.toString());
        command.add("--policy");
        command.add(policyId);
        command.add("--delta");
        command.add(Integer.toString(delta));
        command.add("--out");
        command.add(out.toString());
        if (repository != null) {
            command.add("--repository");
            command.add(repository.toString());
        }
        if (assembliesPerHost != null) {
            command.add("--per-host");
            command.add(assembliesPerHost.toString());
        }
        Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        int status = process.waitFor();
        if (status != 0 && status != 2) {
            throw new IOException("enact.py exited " + status + ": " + output);
        }
        int brace = output.indexOf('{');
        if (brace > 0) {
            output = output.substring(brace);
        }
        return parse(output);
    }

    /**
     * Headless check used by enactment/test_enact.py. Arguments: python, script,
     * system, allocation, environment, viewpoint, policy, delta, out.
     */
    public static void main(String[] args) throws Exception {
        EnactmentReport report = run(Path.of(args[0]), Path.of(args[1]), Path.of(args[2]), Path.of(args[3]),
                Path.of(args[4]), Path.of(args[5]), null, args[6], Integer.parseInt(args[7]), null, Path.of(args[8]));
        System.out.println(report.isApplied());
        System.out.println(report.getRule());
        System.out.println(String.join(",", report.getCreatedIds()));
        System.out.println(String.join(",", report.getRemovedIds()));
    }

    static EnactmentReport parse(String json) {
        boolean applied = Boolean.parseBoolean(raw(json, "applied"));
        String rule = string(json, "rule");
        int steps = Integer.parseInt(raw(json, "steps"));
        String reason = string(json, "reason");
        return new EnactmentReport(applied, rule, steps, reason, array(json, "createdIds"), array(json, "removedIds"));
    }

    private static String raw(String json, String name) {
        Matcher matcher = Pattern.compile("\"" + name + "\"\\s*:\\s*([^,\\n\\r}]+)").matcher(json);
        if (!matcher.find()) {
            throw new IllegalArgumentException("missing " + name);
        }
        return matcher.group(1).trim();
    }

    private static String string(String json, String name) {
        String value = raw(json, name);
        if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }

    private static List<String> array(String json, String name) {
        Matcher matcher = Pattern.compile("\"" + name + "\"\\s*:\\s*\\[(.*?)]", Pattern.DOTALL).matcher(json);
        if (!matcher.find()) {
            return List.of();
        }
        List<String> values = new ArrayList<>();
        Matcher item = Pattern.compile("\"((?:\\\\.|[^\"])*)\"").matcher(matcher.group(1));
        while (item.find()) {
            values.add(item.group(1));
        }
        return values;
    }
}
