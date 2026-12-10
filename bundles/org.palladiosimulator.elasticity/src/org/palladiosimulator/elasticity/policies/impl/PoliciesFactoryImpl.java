/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.palladiosimulator.elasticity.policies.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PoliciesFactoryImpl extends EFactoryImpl implements PoliciesFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static PoliciesFactory init() {
		try {
			PoliciesFactory thePoliciesFactory = (PoliciesFactory) EPackage.Registry.INSTANCE
					.getEFactory(PoliciesPackage.eNS_URI);
			if (thePoliciesFactory != null) {
				return thePoliciesFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new PoliciesFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PoliciesFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case PoliciesPackage.ELASTICITY_POLICY_SET:
			return createElasticityPolicySet();
		case PoliciesPackage.ELASTICITY_POLICY:
			return createElasticityPolicy();
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE:
			return createReactiveRuleProcedure();
		case PoliciesPackage.SCHEDULED_PROCEDURE:
			return createScheduledProcedure();
		case PoliciesPackage.LEARNING_PROCEDURE:
			return createLearningProcedure();
		case PoliciesPackage.COMPOSITE_PROCEDURE:
			return createCompositeProcedure();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
		case PoliciesPackage.COMPOSITION_KIND:
			return createCompositionKindFromString(eDataType, initialValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
		case PoliciesPackage.COMPOSITION_KIND:
			return convertCompositionKindToString(eDataType, instanceValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ElasticityPolicySet createElasticityPolicySet() {
		ElasticityPolicySetImpl elasticityPolicySet = new ElasticityPolicySetImpl();
		return elasticityPolicySet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ElasticityPolicy createElasticityPolicy() {
		ElasticityPolicyImpl elasticityPolicy = new ElasticityPolicyImpl();
		return elasticityPolicy;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ReactiveRuleProcedure createReactiveRuleProcedure() {
		ReactiveRuleProcedureImpl reactiveRuleProcedure = new ReactiveRuleProcedureImpl();
		return reactiveRuleProcedure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScheduledProcedure createScheduledProcedure() {
		ScheduledProcedureImpl scheduledProcedure = new ScheduledProcedureImpl();
		return scheduledProcedure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningProcedure createLearningProcedure() {
		LearningProcedureImpl learningProcedure = new LearningProcedureImpl();
		return learningProcedure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CompositeProcedure createCompositeProcedure() {
		CompositeProcedureImpl compositeProcedure = new CompositeProcedureImpl();
		return compositeProcedure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CompositionKind createCompositionKindFromString(EDataType eDataType, String initialValue) {
		CompositionKind result = CompositionKind.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCompositionKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PoliciesPackage getPoliciesPackage() {
		return (PoliciesPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static PoliciesPackage getPackage() {
		return PoliciesPackage.eINSTANCE;
	}

} //PoliciesFactoryImpl
