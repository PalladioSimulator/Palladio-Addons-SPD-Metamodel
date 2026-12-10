/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.provider;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.InternalEObject;

import org.palladiosimulator.elasticity.actions.AbsoluteAction;
import org.palladiosimulator.elasticity.actions.RelativeAction;
import org.palladiosimulator.elasticity.actions.StepAction;
import org.palladiosimulator.elasticity.observations.MetricKind;
import org.palladiosimulator.elasticity.observations.ObservationSpec;
import org.palladiosimulator.elasticity.policies.CompositeProcedure;
import org.palladiosimulator.elasticity.policies.DecisionProcedure;
import org.palladiosimulator.elasticity.policies.ElasticityPolicy;
import org.palladiosimulator.elasticity.policies.LearningProcedure;
import org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure;
import org.palladiosimulator.elasticity.policies.ScheduledProcedure;
import org.palladiosimulator.elasticity.reactive.ComparisonTrigger;
import org.palladiosimulator.elasticity.reactive.ComposedTrigger;
import org.palladiosimulator.elasticity.reactive.ExpectedCount;
import org.palladiosimulator.elasticity.reactive.ExpectedPercentage;
import org.palladiosimulator.elasticity.reactive.ExpectedTime;
import org.palladiosimulator.elasticity.reactive.ExpectedValue;
import org.palladiosimulator.elasticity.reactive.RelationalOperator;
import org.palladiosimulator.elasticity.reactive.TrendTrigger;
import org.palladiosimulator.elasticity.scalable.CardinalityKind;
import org.palladiosimulator.elasticity.scalable.PatternApplication;
import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.RoleFilling;
import org.palladiosimulator.elasticity.scalable.RoleType;
import org.palladiosimulator.elasticity.scalable.ScalableFactory;
import org.palladiosimulator.elasticity.scalable.ScalableGroup;

/**
 * Architect-facing labels, icons, and the three catalog-pattern creation prototypes.
 * The stored type remains {@code ElasticityViewpoint}; the word an architect reads is Elasticity.
 */
public final class ArchitectPresentation {

	public static final String CATALOG = "pathmap://ELASTICITY_CATALOG/pcm-well-known.elasticitycatalog";

	public static final String ICON_ELASTICITY = "full/elicons16/spd-icon-alt.png";
	public static final String ICON_ARCHITECTURE = "full/elicons16/target-group.png";
	public static final String ICON_POLICY = "full/elicons16/policy-icon.png";
	public static final String ICON_TRIGGER = "full/elicons16/trigger-icon.png";
	public static final String ICON_CONSTRAINT = "full/elicons16/constraint-icon.png";
	public static final String ICON_UP = "full/elicons16/adjustment-up.png";
	public static final String ICON_DOWN = "full/elicons16/adjustment-down.png";
	public static final String ICON_CPU = "full/elicons16/stimulus-cpu.png";
	public static final String ICON_QUEUE = "full/elicons16/stimulus-queuelength.png";
	public static final String ICON_TIME = "full/elicons16/stimulus-simulationtime.png";
	public static final String ICON_METRIC = "full/elicons16/metric.png";
	public static final String ICON_REPLICA = "full/elicons16/pattern-replica.png";
	public static final String ICON_INFRA = "full/elicons16/pattern-infra.png";
	public static final String ICON_CONSUMER = "full/elicons16/pattern-consumer.png";
	public static final String ICON_SCHEDULE = "full/elicons16/scheduled.png";
	public static final String ICON_LEARNING = "full/elicons16/learning.png";
	public static final String ICON_COMPOSITE = "full/elicons16/composite.png";
	public static final String ICON_ROLE = "full/elicons16/role-link.png";
	public static final String ICON_CATALOG = "full/elicons16/catalog.png";

	private ArchitectPresentation() {
	}

	public static ScalableGroup assemblyReplicaGroup() {
		return patternedGroup("Assembly replica", CardinalityKind.HOMOGENEOUS_REPLICA, "_pd_assemblyReplica");
	}

	public static ScalableGroup infrastructurePoolGroup() {
		return patternedGroup("Infrastructure pool", CardinalityKind.INFRASTRUCTURE_POOL, "_pd_infraPool");
	}

	public static ScalableGroup competingConsumersGroup() {
		return patternedGroup("Competing consumers", CardinalityKind.CONSUMER_POOL, "_pd_competingConsumer");
	}

	public static String elasticityText(String entityName) {
		return joinType("Elasticity", entityName);
	}

	public static String namedOr(String entityName, String fallback) {
		return blank(entityName) ? fallback : entityName;
	}

	public static String groupText(ScalableGroup group) {
		String pattern = patternName(group.getPatternApplication());
		if (blank(group.getEntityName())) {
			return pattern.isEmpty() ? "Group" : pattern;
		}
		return pattern.isEmpty() ? group.getEntityName() : group.getEntityName() + " · " + pattern;
	}

	public static String groupIcon(ScalableGroup group) {
		String icon = patternIcon(group == null ? null : group.getPatternApplication());
		return icon == null ? ICON_ARCHITECTURE : icon;
	}

	public static String applicationIcon(PatternApplication application) {
		String icon = patternIcon(application);
		return icon == null ? ICON_CATALOG : icon;
	}

	private static String patternIcon(PatternApplication application) {
		return switch (patternName(application)) {
		case "assemblyReplica" -> ICON_REPLICA;
		case "infraPool" -> ICON_INFRA;
		case "competingConsumer" -> ICON_CONSUMER;
		default -> null;
		};
	}

	public static String roleText(RoleFilling filling) {
		String role = roleName(filling.getRole());
		String element = tail(filling.getElementRef());
		if (role.isEmpty()) {
			return element.isEmpty() ? "Role" : element;
		}
		return element.isEmpty() ? role : role + " · " + element;
	}

	public static String policyText(ElasticityPolicy policy) {
		String name = namedOr(policy.getEntityName(), "Policy");
		String kind = procedureKind(policy.getDecision());
		String target = policy.getTarget() == null ? "" : namedOr(policy.getTarget().getEntityName(), "");
		String text = name;
		if (!kind.isEmpty()) {
			text = text + " · " + kind;
		}
		if (!target.isEmpty()) {
			text = text + " · " + target;
		}
		return policy.isActive() ? text : "inactive " + text;
	}

	public static String procedureKind(DecisionProcedure decision) {
		if (decision instanceof ReactiveRuleProcedure) {
			return "Reactive rule";
		}
		if (decision instanceof ScheduledProcedure) {
			return "Schedule";
		}
		if (decision instanceof LearningProcedure) {
			return "Learning";
		}
		if (decision instanceof CompositeProcedure) {
			return "Composite";
		}
		return "";
	}

	public static String creationText(Object child) {
		if (child instanceof ScalableGroup group && !blank(group.getEntityName())) {
			return group.getEntityName();
		}
		String kind = child instanceof DecisionProcedure decision ? procedureKind(decision) : "";
		return kind;
	}

	public static String comparisonText(ComparisonTrigger trigger) {
		String metric = metricName(trigger.getObservation());
		String operator = operatorSymbol(trigger.getRelationalOperator());
		String expected = expectedText(trigger.getExpected());
		StringBuilder text = new StringBuilder();
		if (!metric.isEmpty()) {
			text.append(metric);
		}
		if (!operator.isEmpty()) {
			if (text.length() > 0) {
				text.append(' ');
			}
			text.append(operator);
		}
		if (!expected.isEmpty()) {
			if (text.length() > 0) {
				text.append(' ');
			}
			text.append(expected);
		}
		return text.length() == 0 ? "Comparison" : text.toString();
	}

	public static String trendText(TrendTrigger trigger) {
		String metric = metricName(trigger.getObservation());
		String trend = trigger.getTrend() == null ? "" : trigger.getTrend().getLiteral();
		if (metric.isEmpty()) {
			return trend.isEmpty() ? "Trend" : trend;
		}
		return trend.isEmpty() ? metric : metric + " " + trend;
	}

	public static String composedText(ComposedTrigger trigger) {
		return trigger.getLogicalOperator() == null ? "Composed" : trigger.getLogicalOperator().getLiteral();
	}

	public static String observationIcon(ObservationSpec spec) {
		MetricKind metric = spec == null ? null : spec.getMetric();
		if (metric == MetricKind.CPU_UTILIZATION) {
			return ICON_CPU;
		}
		if (metric == MetricKind.QUEUE_LENGTH) {
			return ICON_QUEUE;
		}
		if (metric == MetricKind.SIMULATION_TIME) {
			return ICON_TIME;
		}
		return ICON_METRIC;
	}

	public static String observationText(ObservationSpec spec) {
		String metric = metricName(spec);
		return metric.isEmpty() ? "Observation" : metric;
	}

	public static String stepText(StepAction action) {
		int step = action.getStepValue();
		return "step " + (step > 0 ? "+" + step : Integer.toString(step));
	}

	public static String relativeText(RelativeAction action) {
		return "relative " + action.getPercentageGrowthValue() + "%";
	}

	public static String absoluteText(AbsoluteAction action) {
		return "absolute " + action.getGoalValue();
	}

	public static String patternText(PatternApplication application) {
		String pattern = patternName(application);
		return pattern.isEmpty() ? "Pattern" : pattern;
	}

	private static ScalableGroup patternedGroup(String name, CardinalityKind kind, String fragment) {
		ScalableGroup group = ScalableFactory.eINSTANCE.createScalableGroup();
		group.setEntityName(name);
		group.setCardinalitySemantics(kind);
		PatternApplication application = ScalableFactory.eINSTANCE.createPatternApplication();
		PatternDefinition proxy = ScalableFactory.eINSTANCE.createPatternDefinition();
		((InternalEObject) proxy).eSetProxyURI(URI.createURI(CATALOG + "#" + fragment));
		application.setDefinition(proxy);
		group.setPatternApplication(application);
		return group;
	}

	private static String patternName(PatternApplication application) {
		if (application == null || application.getDefinition() == null) {
			return "";
		}
		PatternDefinition definition = application.getDefinition();
		String patternId = definition.getPatternId();
		if (!blank(patternId)) {
			return shortPattern(patternId);
		}
		if (definition.eIsProxy()) {
			URI uri = ((InternalEObject) definition).eProxyURI();
			return uri == null ? "" : shortPattern(uri.fragment());
		}
		return shortPattern(definition.getEntityName());
	}

	private static String shortPattern(String token) {
		if (blank(token)) {
			return "";
		}
		int hash = token.lastIndexOf('#');
		if (hash >= 0) {
			token = token.substring(hash + 1);
		}
		int slash = token.lastIndexOf('/');
		if (slash >= 0) {
			token = token.substring(slash + 1);
		}
		int dot = token.lastIndexOf('.');
		if (dot >= 0) {
			token = token.substring(dot + 1);
		}
		if (token.startsWith("_pd_")) {
			token = token.substring(4);
		}
		return token;
	}

	private static String roleName(RoleType role) {
		if (role == null) {
			return "";
		}
		if (!blank(role.getName())) {
			return role.getName();
		}
		if (role.eIsProxy()) {
			URI uri = ((InternalEObject) role).eProxyURI();
			return uri == null ? "" : shortPattern(uri.fragment());
		}
		return namedOr(role.getEntityName(), "");
	}

	private static String metricName(ObservationSpec spec) {
		if (spec == null || spec.getMetric() == null) {
			return "";
		}
		if (spec.getMetric() == MetricKind.CUSTOM && !blank(spec.getCustomMetricId())) {
			return spec.getCustomMetricId();
		}
		return spec.getMetric().getLiteral();
	}

	private static String operatorSymbol(RelationalOperator operator) {
		if (operator == null) {
			return "";
		}
		return switch (operator) {
		case GREATER_THAN -> ">";
		case GREATER_EQUAL -> "≥";
		case LESS_THAN -> "<";
		case LESS_EQUAL -> "≤";
		case EQUAL -> "=";
		};
	}

	private static String expectedText(ExpectedValue expected) {
		if (expected instanceof ExpectedPercentage percentage) {
			return number(percentage.getValue()) + "%";
		}
		if (expected instanceof ExpectedCount count) {
			return Integer.toString(count.getCount());
		}
		if (expected instanceof ExpectedTime time) {
			return number(time.getValue());
		}
		return "";
	}

	private static String number(double value) {
		if (value == Math.rint(value) && !Double.isInfinite(value)) {
			return Long.toString((long) value);
		}
		return Double.toString(value);
	}

	private static String tail(String reference) {
		if (blank(reference)) {
			return "";
		}
		int hash = reference.lastIndexOf('#');
		return hash >= 0 ? reference.substring(hash + 1) : reference;
	}

	private static String joinType(String type, String entityName) {
		return blank(entityName) ? type : type + " " + entityName;
	}

	private static boolean blank(String value) {
		return value == null || value.isEmpty();
	}
}
