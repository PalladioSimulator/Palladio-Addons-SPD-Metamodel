/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.palladiosimulator.elasticity.ElasticityPackage;

import org.palladiosimulator.elasticity.actions.AbsoluteAction;
import org.palladiosimulator.elasticity.actions.ActionSpace;
import org.palladiosimulator.elasticity.actions.ActionSpec;
import org.palladiosimulator.elasticity.actions.ActionsFactory;
import org.palladiosimulator.elasticity.actions.ActionsPackage;
import org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace;
import org.palladiosimulator.elasticity.actions.RelativeAction;
import org.palladiosimulator.elasticity.actions.StepAction;

import org.palladiosimulator.elasticity.constraints.ConstraintsPackage;

import org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl;

import org.palladiosimulator.elasticity.core.CorePackage;

import org.palladiosimulator.elasticity.core.impl.CorePackageImpl;

import org.palladiosimulator.elasticity.impl.ElasticityPackageImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;

import org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl;

import org.palladiosimulator.elasticity.observations.ObservationsPackage;

import org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl;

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
public class ActionsPackageImpl extends EPackageImpl implements ActionsPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actionSpecEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass stepActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass relativeActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass absoluteActionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actionSpaceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass discreteStepActionSpaceEClass = null;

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
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ActionsPackageImpl() {
		super(eNS_URI, ActionsFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link ActionsPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ActionsPackage init() {
		if (isInited)
			return (ActionsPackage) EPackage.Registry.INSTANCE.getEPackage(ActionsPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredActionsPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ActionsPackageImpl theActionsPackage = registeredActionsPackage instanceof ActionsPackageImpl
				? (ActionsPackageImpl) registeredActionsPackage
				: new ActionsPackageImpl();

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
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(PoliciesPackage.eNS_URI);
		PoliciesPackageImpl thePoliciesPackage = (PoliciesPackageImpl) (registeredPackage instanceof PoliciesPackageImpl
				? registeredPackage
				: PoliciesPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ReactivePackage.eNS_URI);
		ReactivePackageImpl theReactivePackage = (ReactivePackageImpl) (registeredPackage instanceof ReactivePackageImpl
				? registeredPackage
				: ReactivePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ObservationsPackage.eNS_URI);
		ObservationsPackageImpl theObservationsPackage = (ObservationsPackageImpl) (registeredPackage instanceof ObservationsPackageImpl
				? registeredPackage
				: ObservationsPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(LearningPackage.eNS_URI);
		LearningPackageImpl theLearningPackage = (LearningPackageImpl) (registeredPackage instanceof LearningPackageImpl
				? registeredPackage
				: LearningPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ConstraintsPackage.eNS_URI);
		ConstraintsPackageImpl theConstraintsPackage = (ConstraintsPackageImpl) (registeredPackage instanceof ConstraintsPackageImpl
				? registeredPackage
				: ConstraintsPackage.eINSTANCE);

		// Create package meta-data objects
		theActionsPackage.createPackageContents();
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		theScalablePackage.createPackageContents();
		thePoliciesPackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theObservationsPackage.createPackageContents();
		theLearningPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		theActionsPackage.initializePackageContents();
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		theScalablePackage.initializePackageContents();
		thePoliciesPackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theObservationsPackage.initializePackageContents();
		theLearningPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theActionsPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ActionsPackage.eNS_URI, theActionsPackage);
		return theActionsPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getActionSpec() {
		return actionSpecEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getStepAction() {
		return stepActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStepAction_StepValue() {
		return (EAttribute) stepActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRelativeAction() {
		return relativeActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRelativeAction_PercentageGrowthValue() {
		return (EAttribute) relativeActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRelativeAction_MinAdjustmentValue() {
		return (EAttribute) relativeActionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAbsoluteAction() {
		return absoluteActionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAbsoluteAction_GoalValue() {
		return (EAttribute) absoluteActionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getActionSpace() {
		return actionSpaceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDiscreteStepActionSpace() {
		return discreteStepActionSpaceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDiscreteStepActionSpace_MinDelta() {
		return (EAttribute) discreteStepActionSpaceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getDiscreteStepActionSpace_MaxDelta() {
		return (EAttribute) discreteStepActionSpaceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ActionsFactory getActionsFactory() {
		return (ActionsFactory) getEFactoryInstance();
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
		actionSpecEClass = createEClass(ACTION_SPEC);

		stepActionEClass = createEClass(STEP_ACTION);
		createEAttribute(stepActionEClass, STEP_ACTION__STEP_VALUE);

		relativeActionEClass = createEClass(RELATIVE_ACTION);
		createEAttribute(relativeActionEClass, RELATIVE_ACTION__PERCENTAGE_GROWTH_VALUE);
		createEAttribute(relativeActionEClass, RELATIVE_ACTION__MIN_ADJUSTMENT_VALUE);

		absoluteActionEClass = createEClass(ABSOLUTE_ACTION);
		createEAttribute(absoluteActionEClass, ABSOLUTE_ACTION__GOAL_VALUE);

		actionSpaceEClass = createEClass(ACTION_SPACE);

		discreteStepActionSpaceEClass = createEClass(DISCRETE_STEP_ACTION_SPACE);
		createEAttribute(discreteStepActionSpaceEClass, DISCRETE_STEP_ACTION_SPACE__MIN_DELTA);
		createEAttribute(discreteStepActionSpaceEClass, DISCRETE_STEP_ACTION_SPACE__MAX_DELTA);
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

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		stepActionEClass.getESuperTypes().add(this.getActionSpec());
		relativeActionEClass.getESuperTypes().add(this.getActionSpec());
		absoluteActionEClass.getESuperTypes().add(this.getActionSpec());
		discreteStepActionSpaceEClass.getESuperTypes().add(this.getActionSpace());

		// Initialize classes and features; add operations and parameters
		initEClass(actionSpecEClass, ActionSpec.class, "ActionSpec", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(stepActionEClass, StepAction.class, "StepAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStepAction_StepValue(), ecorePackage.getEInt(), "stepValue", null, 1, 1, StepAction.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(relativeActionEClass, RelativeAction.class, "RelativeAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRelativeAction_PercentageGrowthValue(), ecorePackage.getEInt(), "percentageGrowthValue",
				"100", 1, 1, RelativeAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRelativeAction_MinAdjustmentValue(), ecorePackage.getEInt(), "minAdjustmentValue", "0", 0, 1,
				RelativeAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(absoluteActionEClass, AbsoluteAction.class, "AbsoluteAction", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAbsoluteAction_GoalValue(), ecorePackage.getEInt(), "goalValue", null, 1, 1,
				AbsoluteAction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		initEClass(actionSpaceEClass, ActionSpace.class, "ActionSpace", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(discreteStepActionSpaceEClass, DiscreteStepActionSpace.class, "DiscreteStepActionSpace",
				!IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDiscreteStepActionSpace_MinDelta(), ecorePackage.getEInt(), "minDelta", null, 1, 1,
				DiscreteStepActionSpace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDiscreteStepActionSpace_MaxDelta(), ecorePackage.getEInt(), "maxDelta", null, 1, 1,
				DiscreteStepActionSpace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
	}

} //ActionsPackageImpl
