/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.palladiosimulator.elasticity.ElasticityPackage;

import org.palladiosimulator.elasticity.actions.ActionsPackage;

import org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl;

import org.palladiosimulator.elasticity.constraints.ConstraintsPackage;

import org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl;

import org.palladiosimulator.elasticity.core.CorePackage;

import org.palladiosimulator.elasticity.core.impl.CorePackageImpl;

import org.palladiosimulator.elasticity.impl.ElasticityPackageImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;

import org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl;

import org.palladiosimulator.elasticity.observations.ObservationsPackage;

import org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl;

import org.palladiosimulator.elasticity.policies.CompositeProcedure;
import org.palladiosimulator.elasticity.policies.CompositionKind;
import org.palladiosimulator.elasticity.policies.DecisionProcedure;
import org.palladiosimulator.elasticity.policies.ElasticityPolicy;
import org.palladiosimulator.elasticity.policies.ElasticityPolicySet;
import org.palladiosimulator.elasticity.policies.LearningProcedure;
import org.palladiosimulator.elasticity.policies.PoliciesFactory;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;
import org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure;
import org.palladiosimulator.elasticity.policies.ScheduledProcedure;

import org.palladiosimulator.elasticity.policies.util.PoliciesValidator;

import org.palladiosimulator.elasticity.reactive.ReactivePackage;

import org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl;

import org.palladiosimulator.elasticity.scalable.ScalablePackage;

import org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PoliciesPackageImpl extends EPackageImpl implements PoliciesPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass elasticityPolicySetEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass elasticityPolicyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass decisionProcedureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass reactiveRuleProcedureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scheduledProcedureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass learningProcedureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass compositeProcedureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum compositionKindEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private PoliciesPackageImpl() {
		super(eNS_URI, PoliciesFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link PoliciesPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static PoliciesPackage init() {
		if (isInited)
			return (PoliciesPackage) EPackage.Registry.INSTANCE.getEPackage(PoliciesPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredPoliciesPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		PoliciesPackageImpl thePoliciesPackage = registeredPoliciesPackage instanceof PoliciesPackageImpl
				? (PoliciesPackageImpl) registeredPoliciesPackage
				: new PoliciesPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		EcorePackage.eINSTANCE.eClass();

		// Obtain or create and register interdependencies
		Object registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ElasticityPackage.eNS_URI);
		ElasticityPackageImpl theElasticityPackage = (ElasticityPackageImpl) (registeredPackage instanceof ElasticityPackageImpl
				? registeredPackage
				: ElasticityPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
		CorePackageImpl theCorePackage = (CorePackageImpl) (registeredPackage instanceof CorePackageImpl
				? registeredPackage
				: CorePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ScalablePackage.eNS_URI);
		ScalablePackageImpl theScalablePackage = (ScalablePackageImpl) (registeredPackage instanceof ScalablePackageImpl
				? registeredPackage
				: ScalablePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ReactivePackage.eNS_URI);
		ReactivePackageImpl theReactivePackage = (ReactivePackageImpl) (registeredPackage instanceof ReactivePackageImpl
				? registeredPackage
				: ReactivePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ObservationsPackage.eNS_URI);
		ObservationsPackageImpl theObservationsPackage = (ObservationsPackageImpl) (registeredPackage instanceof ObservationsPackageImpl
				? registeredPackage
				: ObservationsPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ActionsPackage.eNS_URI);
		ActionsPackageImpl theActionsPackage = (ActionsPackageImpl) (registeredPackage instanceof ActionsPackageImpl
				? registeredPackage
				: ActionsPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(LearningPackage.eNS_URI);
		LearningPackageImpl theLearningPackage = (LearningPackageImpl) (registeredPackage instanceof LearningPackageImpl
				? registeredPackage
				: LearningPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ConstraintsPackage.eNS_URI);
		ConstraintsPackageImpl theConstraintsPackage = (ConstraintsPackageImpl) (registeredPackage instanceof ConstraintsPackageImpl
				? registeredPackage
				: ConstraintsPackage.eINSTANCE);

		// Create package meta-data objects
		thePoliciesPackage.createPackageContents();
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		theScalablePackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theObservationsPackage.createPackageContents();
		theActionsPackage.createPackageContents();
		theLearningPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		thePoliciesPackage.initializePackageContents();
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		theScalablePackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theObservationsPackage.initializePackageContents();
		theActionsPackage.initializePackageContents();
		theLearningPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(thePoliciesPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return PoliciesValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		thePoliciesPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(PoliciesPackage.eNS_URI, thePoliciesPackage);
		return thePoliciesPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getElasticityPolicySet() {
		return elasticityPolicySetEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityPolicySet_Policies() {
		return (EReference) elasticityPolicySetEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getElasticityPolicy() {
		return elasticityPolicyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getElasticityPolicy_Active() {
		return (EAttribute) elasticityPolicyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityPolicy_Target() {
		return (EReference) elasticityPolicyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityPolicy_Decision() {
		return (EReference) elasticityPolicyEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityPolicy_PolicyConstraints() {
		return (EReference) elasticityPolicyEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDecisionProcedure() {
		return decisionProcedureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getReactiveRuleProcedure() {
		return reactiveRuleProcedureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReactiveRuleProcedure_Trigger() {
		return (EReference) reactiveRuleProcedureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReactiveRuleProcedure_Effect() {
		return (EReference) reactiveRuleProcedureEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getScheduledProcedure() {
		return scheduledProcedureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScheduledProcedure_Interval() {
		return (EAttribute) scheduledProcedureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScheduledProcedure_Offset() {
		return (EAttribute) scheduledProcedureEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getScheduledProcedure_Effect() {
		return (EReference) scheduledProcedureEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLearningProcedure() {
		return learningProcedureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningProcedure_Interval() {
		return (EAttribute) learningProcedureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningProcedure_IntervalOffset() {
		return (EAttribute) learningProcedureEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLearningProcedure_Observations() {
		return (EReference) learningProcedureEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLearningProcedure_ActionSpace() {
		return (EReference) learningProcedureEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLearningProcedure_Reward() {
		return (EReference) learningProcedureEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLearningProcedure_HyperParameters() {
		return (EReference) learningProcedureEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLearningProcedure_Algorithm() {
		return (EReference) learningProcedureEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCompositeProcedure() {
		return compositeProcedureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCompositeProcedure_Children() {
		return (EReference) compositeProcedureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCompositeProcedure_Composition() {
		return (EAttribute) compositeProcedureEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getCompositionKind() {
		return compositionKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PoliciesFactory getPoliciesFactory() {
		return (PoliciesFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		elasticityPolicySetEClass = createEClass(ELASTICITY_POLICY_SET);
		createEReference(elasticityPolicySetEClass, ELASTICITY_POLICY_SET__POLICIES);

		elasticityPolicyEClass = createEClass(ELASTICITY_POLICY);
		createEAttribute(elasticityPolicyEClass, ELASTICITY_POLICY__ACTIVE);
		createEReference(elasticityPolicyEClass, ELASTICITY_POLICY__TARGET);
		createEReference(elasticityPolicyEClass, ELASTICITY_POLICY__DECISION);
		createEReference(elasticityPolicyEClass, ELASTICITY_POLICY__POLICY_CONSTRAINTS);

		decisionProcedureEClass = createEClass(DECISION_PROCEDURE);

		reactiveRuleProcedureEClass = createEClass(REACTIVE_RULE_PROCEDURE);
		createEReference(reactiveRuleProcedureEClass, REACTIVE_RULE_PROCEDURE__TRIGGER);
		createEReference(reactiveRuleProcedureEClass, REACTIVE_RULE_PROCEDURE__EFFECT);

		scheduledProcedureEClass = createEClass(SCHEDULED_PROCEDURE);
		createEAttribute(scheduledProcedureEClass, SCHEDULED_PROCEDURE__INTERVAL);
		createEAttribute(scheduledProcedureEClass, SCHEDULED_PROCEDURE__OFFSET);
		createEReference(scheduledProcedureEClass, SCHEDULED_PROCEDURE__EFFECT);

		learningProcedureEClass = createEClass(LEARNING_PROCEDURE);
		createEAttribute(learningProcedureEClass, LEARNING_PROCEDURE__INTERVAL);
		createEAttribute(learningProcedureEClass, LEARNING_PROCEDURE__INTERVAL_OFFSET);
		createEReference(learningProcedureEClass, LEARNING_PROCEDURE__OBSERVATIONS);
		createEReference(learningProcedureEClass, LEARNING_PROCEDURE__ACTION_SPACE);
		createEReference(learningProcedureEClass, LEARNING_PROCEDURE__REWARD);
		createEReference(learningProcedureEClass, LEARNING_PROCEDURE__HYPER_PARAMETERS);
		createEReference(learningProcedureEClass, LEARNING_PROCEDURE__ALGORITHM);

		compositeProcedureEClass = createEClass(COMPOSITE_PROCEDURE);
		createEReference(compositeProcedureEClass, COMPOSITE_PROCEDURE__CHILDREN);
		createEAttribute(compositeProcedureEClass, COMPOSITE_PROCEDURE__COMPOSITION);

		// Create enums
		compositionKindEEnum = createEEnum(COMPOSITION_KIND);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		CorePackage theCorePackage = (CorePackage) EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
		ScalablePackage theScalablePackage = (ScalablePackage) EPackage.Registry.INSTANCE
				.getEPackage(ScalablePackage.eNS_URI);
		ConstraintsPackage theConstraintsPackage = (ConstraintsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ConstraintsPackage.eNS_URI);
		ReactivePackage theReactivePackage = (ReactivePackage) EPackage.Registry.INSTANCE
				.getEPackage(ReactivePackage.eNS_URI);
		ActionsPackage theActionsPackage = (ActionsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ActionsPackage.eNS_URI);
		ObservationsPackage theObservationsPackage = (ObservationsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ObservationsPackage.eNS_URI);
		LearningPackage theLearningPackage = (LearningPackage) EPackage.Registry.INSTANCE
				.getEPackage(LearningPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		elasticityPolicySetEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		elasticityPolicyEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		reactiveRuleProcedureEClass.getESuperTypes().add(this.getDecisionProcedure());
		scheduledProcedureEClass.getESuperTypes().add(this.getDecisionProcedure());
		learningProcedureEClass.getESuperTypes().add(this.getDecisionProcedure());
		compositeProcedureEClass.getESuperTypes().add(this.getDecisionProcedure());

		// Initialize classes and features; add operations and parameters
		initEClass(elasticityPolicySetEClass, ElasticityPolicySet.class, "ElasticityPolicySet", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getElasticityPolicySet_Policies(), this.getElasticityPolicy(), null, "policies", null, 1, -1,
				ElasticityPolicySet.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(elasticityPolicyEClass, ElasticityPolicy.class, "ElasticityPolicy", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getElasticityPolicy_Active(), ecorePackage.getEBoolean(), "active", "true", 0, 1,
				ElasticityPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getElasticityPolicy_Target(), theScalablePackage.getScalableGroup(), null, "target", null, 1, 1,
				ElasticityPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getElasticityPolicy_Decision(), this.getDecisionProcedure(), null, "decision", null, 1, 1,
				ElasticityPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getElasticityPolicy_PolicyConstraints(), theConstraintsPackage.getPolicyConstraint(), null,
				"policyConstraints", null, 0, -1, ElasticityPolicy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(decisionProcedureEClass, DecisionProcedure.class, "DecisionProcedure", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(reactiveRuleProcedureEClass, ReactiveRuleProcedure.class, "ReactiveRuleProcedure", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getReactiveRuleProcedure_Trigger(), theReactivePackage.getTriggerExpression(), null, "trigger",
				null, 1, 1, ReactiveRuleProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getReactiveRuleProcedure_Effect(), theActionsPackage.getActionSpec(), null, "effect", null, 1, 1,
				ReactiveRuleProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(scheduledProcedureEClass, ScheduledProcedure.class, "ScheduledProcedure", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getScheduledProcedure_Interval(), ecorePackage.getEDouble(), "interval", null, 1, 1,
				ScheduledProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getScheduledProcedure_Offset(), ecorePackage.getEDouble(), "offset", "0.0", 0, 1,
				ScheduledProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getScheduledProcedure_Effect(), theActionsPackage.getActionSpec(), null, "effect", null, 1, 1,
				ScheduledProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(learningProcedureEClass, LearningProcedure.class, "LearningProcedure", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLearningProcedure_Interval(), ecorePackage.getEDouble(), "interval", null, 1, 1,
				LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getLearningProcedure_IntervalOffset(), ecorePackage.getEDouble(), "intervalOffset", "0.0", 0, 1,
				LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getLearningProcedure_Observations(), theObservationsPackage.getObservationSpec(), null,
				"observations", null, 1, -1, LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLearningProcedure_ActionSpace(), theActionsPackage.getActionSpace(), null, "actionSpace",
				null, 1, 1, LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLearningProcedure_Reward(), theLearningPackage.getRewardSpec(), null, "reward", null, 1, 1,
				LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLearningProcedure_HyperParameters(), theLearningPackage.getLearningHyperParameters(), null,
				"hyperParameters", null, 1, 1, LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLearningProcedure_Algorithm(), theLearningPackage.getLearningAlgorithm(), null, "algorithm",
				null, 1, 1, LearningProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(compositeProcedureEClass, CompositeProcedure.class, "CompositeProcedure", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCompositeProcedure_Children(), this.getDecisionProcedure(), null, "children", null, 2, -1,
				CompositeProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCompositeProcedure_Composition(), this.getCompositionKind(), "composition", "PRIORITY", 0, 1,
				CompositeProcedure.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(compositionKindEEnum, CompositionKind.class, "CompositionKind");
		addEEnumLiteral(compositionKindEEnum, CompositionKind.PRIORITY);
		addEEnumLiteral(compositionKindEEnum, CompositionKind.AND);
		addEEnumLiteral(compositionKindEEnum, CompositionKind.OR);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(elasticityPolicyEClass, source, new String[] { "constraints", "targetSet decisionSet" });
	}

} //PoliciesPackageImpl
