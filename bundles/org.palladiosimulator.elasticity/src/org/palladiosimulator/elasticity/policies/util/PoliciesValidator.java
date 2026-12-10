/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.util;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import org.palladiosimulator.elasticity.policies.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage
 * @generated
 */
public class PoliciesValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final PoliciesValidator INSTANCE = new PoliciesValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "org.palladiosimulator.elasticity.policies";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PoliciesValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return PoliciesPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case PoliciesPackage.ELASTICITY_POLICY_SET:
			return validateElasticityPolicySet((ElasticityPolicySet) value, diagnostics, context);
		case PoliciesPackage.ELASTICITY_POLICY:
			return validateElasticityPolicy((ElasticityPolicy) value, diagnostics, context);
		case PoliciesPackage.DECISION_PROCEDURE:
			return validateDecisionProcedure((DecisionProcedure) value, diagnostics, context);
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE:
			return validateReactiveRuleProcedure((ReactiveRuleProcedure) value, diagnostics, context);
		case PoliciesPackage.SCHEDULED_PROCEDURE:
			return validateScheduledProcedure((ScheduledProcedure) value, diagnostics, context);
		case PoliciesPackage.LEARNING_PROCEDURE:
			return validateLearningProcedure((LearningProcedure) value, diagnostics, context);
		case PoliciesPackage.COMPOSITE_PROCEDURE:
			return validateCompositeProcedure((CompositeProcedure) value, diagnostics, context);
		case PoliciesPackage.COMPOSITION_KIND:
			return validateCompositionKind((CompositionKind) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityPolicySet(ElasticityPolicySet elasticityPolicySet, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(elasticityPolicySet, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityPolicy(ElasticityPolicy elasticityPolicy, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(elasticityPolicy, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateElasticityPolicy_targetSet(elasticityPolicy, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateElasticityPolicy_decisionSet(elasticityPolicy, diagnostics, context);
		return result;
	}

	/**
	 * Validates the targetSet constraint of '<em>Elasticity Policy</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityPolicy_targetSet(ElasticityPolicy elasticityPolicy, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "targetSet", getObjectLabel(elasticityPolicy, context) },
								new Object[] { elasticityPolicy }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the decisionSet constraint of '<em>Elasticity Policy</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityPolicy_decisionSet(ElasticityPolicy elasticityPolicy, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "decisionSet", getObjectLabel(elasticityPolicy, context) },
								new Object[] { elasticityPolicy }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDecisionProcedure(DecisionProcedure decisionProcedure, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(decisionProcedure, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateReactiveRuleProcedure(ReactiveRuleProcedure reactiveRuleProcedure,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(reactiveRuleProcedure, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScheduledProcedure(ScheduledProcedure scheduledProcedure, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(scheduledProcedure, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLearningProcedure(LearningProcedure learningProcedure, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(learningProcedure, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCompositeProcedure(CompositeProcedure compositeProcedure, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(compositeProcedure, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCompositionKind(CompositionKind compositionKind, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //PoliciesValidator
