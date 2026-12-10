package org.palladiosimulator.elasticity.enactment;

import java.util.List;

/**
 * Result of one enact call. {@code rule} is one of {@code replica-with-room},
 * {@code replica-without-room}, {@code replica-scale-in}, {@code replica-mixed},
 * or {@code refused}. The id lists are the Palladio entity ids a live interpreter
 * creates or deletes. Elements that appear in neither list keep their identity.
 */
public final class EnactmentReport {

    private final boolean applied;
    private final String rule;
    private final int steps;
    private final String reason;
    private final List<String> createdIds;
    private final List<String> removedIds;

    public EnactmentReport(boolean applied, String rule, int steps, String reason, List<String> createdIds,
            List<String> removedIds) {
        this.applied = applied;
        this.rule = rule;
        this.steps = steps;
        this.reason = reason == null ? "" : reason;
        this.createdIds = List.copyOf(createdIds);
        this.removedIds = List.copyOf(removedIds);
    }

    public boolean isApplied() {
        return applied;
    }

    public String getRule() {
        return rule;
    }

    public int getSteps() {
        return steps;
    }

    public String getReason() {
        return reason;
    }

    public List<String> getCreatedIds() {
        return createdIds;
    }

    public List<String> getRemovedIds() {
        return removedIds;
    }
}
