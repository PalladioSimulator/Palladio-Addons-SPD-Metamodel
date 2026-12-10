/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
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

import org.palladiosimulator.elasticity.learning.FuzzyQLearning;
import org.palladiosimulator.elasticity.learning.FuzzySARSA;
import org.palladiosimulator.elasticity.learning.InitializationType;
import org.palladiosimulator.elasticity.learning.LearningAlgorithm;
import org.palladiosimulator.elasticity.learning.LearningFactory;
import org.palladiosimulator.elasticity.learning.LearningHyperParameters;
import org.palladiosimulator.elasticity.learning.LearningPackage;
import org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward;
import org.palladiosimulator.elasticity.learning.RewardSpec;
import org.palladiosimulator.elasticity.learning.TabularQLearning;
import org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward;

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
public class LearningPackageImpl extends EPackageImpl implements LearningPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass rewardSpecEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass responseTimeTargetRewardEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass weightedMultiObjectiveRewardEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass learningHyperParametersEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass learningAlgorithmEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass fuzzyQLearningEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass fuzzySARSAEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tabularQLearningEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum initializationTypeEEnum = null;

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
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private LearningPackageImpl() {
		super(eNS_URI, LearningFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link LearningPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static LearningPackage init() {
		if (isInited)
			return (LearningPackage) EPackage.Registry.INSTANCE.getEPackage(LearningPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredLearningPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		LearningPackageImpl theLearningPackage = registeredLearningPackage instanceof LearningPackageImpl
				? (LearningPackageImpl) registeredLearningPackage
				: new LearningPackageImpl();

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
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ActionsPackage.eNS_URI);
		ActionsPackageImpl theActionsPackage = (ActionsPackageImpl) (registeredPackage instanceof ActionsPackageImpl
				? registeredPackage
				: ActionsPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ConstraintsPackage.eNS_URI);
		ConstraintsPackageImpl theConstraintsPackage = (ConstraintsPackageImpl) (registeredPackage instanceof ConstraintsPackageImpl
				? registeredPackage
				: ConstraintsPackage.eINSTANCE);

		// Create package meta-data objects
		theLearningPackage.createPackageContents();
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		theScalablePackage.createPackageContents();
		thePoliciesPackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theObservationsPackage.createPackageContents();
		theActionsPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		theLearningPackage.initializePackageContents();
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		theScalablePackage.initializePackageContents();
		thePoliciesPackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theObservationsPackage.initializePackageContents();
		theActionsPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theLearningPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(LearningPackage.eNS_URI, theLearningPackage);
		return theLearningPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRewardSpec() {
		return rewardSpecEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResponseTimeTargetReward() {
		return responseTimeTargetRewardEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResponseTimeTargetReward_TargetResponseTime() {
		return (EAttribute) responseTimeTargetRewardEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResponseTimeTargetReward_OperationSignatureRef() {
		return (EAttribute) responseTimeTargetRewardEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResponseTimeTargetReward_Aggregation() {
		return (EAttribute) responseTimeTargetRewardEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getWeightedMultiObjectiveReward() {
		return weightedMultiObjectiveRewardEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getWeightedMultiObjectiveReward_SloWeight() {
		return (EAttribute) weightedMultiObjectiveRewardEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getWeightedMultiObjectiveReward_CostWeight() {
		return (EAttribute) weightedMultiObjectiveRewardEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getWeightedMultiObjectiveReward_OscillationPenaltyWeight() {
		return (EAttribute) weightedMultiObjectiveRewardEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getWeightedMultiObjectiveReward_TargetResponseTime() {
		return (EAttribute) weightedMultiObjectiveRewardEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLearningHyperParameters() {
		return learningHyperParametersEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningHyperParameters_LearningRate() {
		return (EAttribute) learningHyperParametersEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningHyperParameters_DiscountFactor() {
		return (EAttribute) learningHyperParametersEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningHyperParameters_Epsilon() {
		return (EAttribute) learningHyperParametersEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLearningHyperParameters_Initialization() {
		return (EAttribute) learningHyperParametersEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLearningAlgorithm() {
		return learningAlgorithmEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getFuzzyQLearning() {
		return fuzzyQLearningEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getFuzzySARSA() {
		return fuzzySARSAEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTabularQLearning() {
		return tabularQLearningEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getInitializationType() {
		return initializationTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningFactory getLearningFactory() {
		return (LearningFactory) getEFactoryInstance();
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
		rewardSpecEClass = createEClass(REWARD_SPEC);

		responseTimeTargetRewardEClass = createEClass(RESPONSE_TIME_TARGET_REWARD);
		createEAttribute(responseTimeTargetRewardEClass, RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME);
		createEAttribute(responseTimeTargetRewardEClass, RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF);
		createEAttribute(responseTimeTargetRewardEClass, RESPONSE_TIME_TARGET_REWARD__AGGREGATION);

		weightedMultiObjectiveRewardEClass = createEClass(WEIGHTED_MULTI_OBJECTIVE_REWARD);
		createEAttribute(weightedMultiObjectiveRewardEClass, WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT);
		createEAttribute(weightedMultiObjectiveRewardEClass, WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT);
		createEAttribute(weightedMultiObjectiveRewardEClass,
				WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT);
		createEAttribute(weightedMultiObjectiveRewardEClass, WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME);

		learningHyperParametersEClass = createEClass(LEARNING_HYPER_PARAMETERS);
		createEAttribute(learningHyperParametersEClass, LEARNING_HYPER_PARAMETERS__LEARNING_RATE);
		createEAttribute(learningHyperParametersEClass, LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR);
		createEAttribute(learningHyperParametersEClass, LEARNING_HYPER_PARAMETERS__EPSILON);
		createEAttribute(learningHyperParametersEClass, LEARNING_HYPER_PARAMETERS__INITIALIZATION);

		learningAlgorithmEClass = createEClass(LEARNING_ALGORITHM);

		fuzzyQLearningEClass = createEClass(FUZZY_QLEARNING);

		fuzzySARSAEClass = createEClass(FUZZY_SARSA);

		tabularQLearningEClass = createEClass(TABULAR_QLEARNING);

		// Create enums
		initializationTypeEEnum = createEEnum(INITIALIZATION_TYPE);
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
		ObservationsPackage theObservationsPackage = (ObservationsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ObservationsPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		responseTimeTargetRewardEClass.getESuperTypes().add(this.getRewardSpec());
		weightedMultiObjectiveRewardEClass.getESuperTypes().add(this.getRewardSpec());
		fuzzyQLearningEClass.getESuperTypes().add(this.getLearningAlgorithm());
		fuzzySARSAEClass.getESuperTypes().add(this.getLearningAlgorithm());
		tabularQLearningEClass.getESuperTypes().add(this.getLearningAlgorithm());

		// Initialize classes and features; add operations and parameters
		initEClass(rewardSpecEClass, RewardSpec.class, "RewardSpec", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(responseTimeTargetRewardEClass, ResponseTimeTargetReward.class, "ResponseTimeTargetReward",
				!IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResponseTimeTargetReward_TargetResponseTime(), ecorePackage.getEDouble(),
				"targetResponseTime", null, 1, 1, ResponseTimeTargetReward.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResponseTimeTargetReward_OperationSignatureRef(), ecorePackage.getEString(),
				"operationSignatureRef", null, 0, 1, ResponseTimeTargetReward.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResponseTimeTargetReward_Aggregation(), theObservationsPackage.getAggregationMethod(),
				"aggregation", "AVERAGE", 0, 1, ResponseTimeTargetReward.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(weightedMultiObjectiveRewardEClass, WeightedMultiObjectiveReward.class,
				"WeightedMultiObjectiveReward", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getWeightedMultiObjectiveReward_SloWeight(), ecorePackage.getEDouble(), "sloWeight", "1.0", 0, 1,
				WeightedMultiObjectiveReward.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getWeightedMultiObjectiveReward_CostWeight(), ecorePackage.getEDouble(), "costWeight", "0.0", 0,
				1, WeightedMultiObjectiveReward.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE,
				!IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getWeightedMultiObjectiveReward_OscillationPenaltyWeight(), ecorePackage.getEDouble(),
				"oscillationPenaltyWeight", "0.0", 0, 1, WeightedMultiObjectiveReward.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getWeightedMultiObjectiveReward_TargetResponseTime(), ecorePackage.getEDouble(),
				"targetResponseTime", null, 0, 1, WeightedMultiObjectiveReward.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(learningHyperParametersEClass, LearningHyperParameters.class, "LearningHyperParameters",
				!IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLearningHyperParameters_LearningRate(), ecorePackage.getEDouble(), "learningRate", "0.7", 0,
				1, LearningHyperParameters.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLearningHyperParameters_DiscountFactor(), ecorePackage.getEDouble(), "discountFactor", "0.5",
				0, 1, LearningHyperParameters.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLearningHyperParameters_Epsilon(), ecorePackage.getEDouble(), "epsilon", "0.01", 0, 1,
				LearningHyperParameters.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLearningHyperParameters_Initialization(), this.getInitializationType(), "initialization",
				"OPTIMISTIC", 0, 1, LearningHyperParameters.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(learningAlgorithmEClass, LearningAlgorithm.class, "LearningAlgorithm", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(fuzzyQLearningEClass, FuzzyQLearning.class, "FuzzyQLearning", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(fuzzySARSAEClass, FuzzySARSA.class, "FuzzySARSA", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(tabularQLearningEClass, TabularQLearning.class, "TabularQLearning", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		// Initialize enums and add enum literals
		initEEnum(initializationTypeEEnum, InitializationType.class, "InitializationType");
		addEEnumLiteral(initializationTypeEEnum, InitializationType.OPTIMISTIC);
		addEEnumLiteral(initializationTypeEEnum, InitializationType.PESSIMISTIC);
		addEEnumLiteral(initializationTypeEEnum, InitializationType.KNOWLEDGE);
	}

} //LearningPackageImpl
