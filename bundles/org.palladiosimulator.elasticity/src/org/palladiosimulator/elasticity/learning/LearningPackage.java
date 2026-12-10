/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.learning.LearningFactory
 * @model kind="package"
 * @generated
 */
public interface LearningPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "learning";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Learning/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "learning";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LearningPackage eINSTANCE = org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.RewardSpecImpl <em>Reward Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.RewardSpecImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getRewardSpec()
	 * @generated
	 */
	int REWARD_SPEC = 0;

	/**
	 * The number of structural features of the '<em>Reward Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REWARD_SPEC_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl <em>Response Time Target Reward</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getResponseTimeTargetReward()
	 * @generated
	 */
	int RESPONSE_TIME_TARGET_REWARD = 1;

	/**
	 * The feature id for the '<em><b>Target Response Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME = REWARD_SPEC_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Operation Signature Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF = REWARD_SPEC_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Aggregation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESPONSE_TIME_TARGET_REWARD__AGGREGATION = REWARD_SPEC_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Response Time Target Reward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESPONSE_TIME_TARGET_REWARD_FEATURE_COUNT = REWARD_SPEC_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl <em>Weighted Multi Objective Reward</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getWeightedMultiObjectiveReward()
	 * @generated
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD = 2;

	/**
	 * The feature id for the '<em><b>Slo Weight</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT = REWARD_SPEC_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cost Weight</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT = REWARD_SPEC_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Oscillation Penalty Weight</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT = REWARD_SPEC_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Target Response Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME = REWARD_SPEC_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Weighted Multi Objective Reward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WEIGHTED_MULTI_OBJECTIVE_REWARD_FEATURE_COUNT = REWARD_SPEC_FEATURE_COUNT + 4;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl <em>Hyper Parameters</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getLearningHyperParameters()
	 * @generated
	 */
	int LEARNING_HYPER_PARAMETERS = 3;

	/**
	 * The feature id for the '<em><b>Learning Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_HYPER_PARAMETERS__LEARNING_RATE = 0;

	/**
	 * The feature id for the '<em><b>Discount Factor</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR = 1;

	/**
	 * The feature id for the '<em><b>Epsilon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_HYPER_PARAMETERS__EPSILON = 2;

	/**
	 * The feature id for the '<em><b>Initialization</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_HYPER_PARAMETERS__INITIALIZATION = 3;

	/**
	 * The number of structural features of the '<em>Hyper Parameters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_HYPER_PARAMETERS_FEATURE_COUNT = 4;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.LearningAlgorithmImpl <em>Algorithm</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningAlgorithmImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getLearningAlgorithm()
	 * @generated
	 */
	int LEARNING_ALGORITHM = 4;

	/**
	 * The number of structural features of the '<em>Algorithm</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_ALGORITHM_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.FuzzyQLearningImpl <em>Fuzzy QLearning</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.FuzzyQLearningImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getFuzzyQLearning()
	 * @generated
	 */
	int FUZZY_QLEARNING = 5;

	/**
	 * The number of structural features of the '<em>Fuzzy QLearning</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUZZY_QLEARNING_FEATURE_COUNT = LEARNING_ALGORITHM_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.FuzzySARSAImpl <em>Fuzzy SARSA</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.FuzzySARSAImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getFuzzySARSA()
	 * @generated
	 */
	int FUZZY_SARSA = 6;

	/**
	 * The number of structural features of the '<em>Fuzzy SARSA</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUZZY_SARSA_FEATURE_COUNT = LEARNING_ALGORITHM_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.impl.TabularQLearningImpl <em>Tabular QLearning</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.impl.TabularQLearningImpl
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getTabularQLearning()
	 * @generated
	 */
	int TABULAR_QLEARNING = 7;

	/**
	 * The number of structural features of the '<em>Tabular QLearning</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABULAR_QLEARNING_FEATURE_COUNT = LEARNING_ALGORITHM_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.learning.InitializationType <em>Initialization Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.learning.InitializationType
	 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getInitializationType()
	 * @generated
	 */
	int INITIALIZATION_TYPE = 8;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.RewardSpec <em>Reward Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reward Spec</em>'.
	 * @see org.palladiosimulator.elasticity.learning.RewardSpec
	 * @generated
	 */
	EClass getRewardSpec();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward <em>Response Time Target Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Response Time Target Reward</em>'.
	 * @see org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward
	 * @generated
	 */
	EClass getResponseTimeTargetReward();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getTargetResponseTime <em>Target Response Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Response Time</em>'.
	 * @see org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getTargetResponseTime()
	 * @see #getResponseTimeTargetReward()
	 * @generated
	 */
	EAttribute getResponseTimeTargetReward_TargetResponseTime();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getOperationSignatureRef <em>Operation Signature Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operation Signature Ref</em>'.
	 * @see org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getOperationSignatureRef()
	 * @see #getResponseTimeTargetReward()
	 * @generated
	 */
	EAttribute getResponseTimeTargetReward_OperationSignatureRef();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getAggregation <em>Aggregation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Aggregation</em>'.
	 * @see org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getAggregation()
	 * @see #getResponseTimeTargetReward()
	 * @generated
	 */
	EAttribute getResponseTimeTargetReward_Aggregation();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward <em>Weighted Multi Objective Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Weighted Multi Objective Reward</em>'.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward
	 * @generated
	 */
	EClass getWeightedMultiObjectiveReward();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getSloWeight <em>Slo Weight</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Slo Weight</em>'.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getSloWeight()
	 * @see #getWeightedMultiObjectiveReward()
	 * @generated
	 */
	EAttribute getWeightedMultiObjectiveReward_SloWeight();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getCostWeight <em>Cost Weight</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cost Weight</em>'.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getCostWeight()
	 * @see #getWeightedMultiObjectiveReward()
	 * @generated
	 */
	EAttribute getWeightedMultiObjectiveReward_CostWeight();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getOscillationPenaltyWeight <em>Oscillation Penalty Weight</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Oscillation Penalty Weight</em>'.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getOscillationPenaltyWeight()
	 * @see #getWeightedMultiObjectiveReward()
	 * @generated
	 */
	EAttribute getWeightedMultiObjectiveReward_OscillationPenaltyWeight();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getTargetResponseTime <em>Target Response Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Response Time</em>'.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getTargetResponseTime()
	 * @see #getWeightedMultiObjectiveReward()
	 * @generated
	 */
	EAttribute getWeightedMultiObjectiveReward_TargetResponseTime();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters <em>Hyper Parameters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Hyper Parameters</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters
	 * @generated
	 */
	EClass getLearningHyperParameters();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getLearningRate <em>Learning Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Learning Rate</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters#getLearningRate()
	 * @see #getLearningHyperParameters()
	 * @generated
	 */
	EAttribute getLearningHyperParameters_LearningRate();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getDiscountFactor <em>Discount Factor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Discount Factor</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters#getDiscountFactor()
	 * @see #getLearningHyperParameters()
	 * @generated
	 */
	EAttribute getLearningHyperParameters_DiscountFactor();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getEpsilon <em>Epsilon</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Epsilon</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters#getEpsilon()
	 * @see #getLearningHyperParameters()
	 * @generated
	 */
	EAttribute getLearningHyperParameters_Epsilon();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getInitialization <em>Initialization</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Initialization</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters#getInitialization()
	 * @see #getLearningHyperParameters()
	 * @generated
	 */
	EAttribute getLearningHyperParameters_Initialization();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.LearningAlgorithm <em>Algorithm</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Algorithm</em>'.
	 * @see org.palladiosimulator.elasticity.learning.LearningAlgorithm
	 * @generated
	 */
	EClass getLearningAlgorithm();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.FuzzyQLearning <em>Fuzzy QLearning</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Fuzzy QLearning</em>'.
	 * @see org.palladiosimulator.elasticity.learning.FuzzyQLearning
	 * @generated
	 */
	EClass getFuzzyQLearning();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.FuzzySARSA <em>Fuzzy SARSA</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Fuzzy SARSA</em>'.
	 * @see org.palladiosimulator.elasticity.learning.FuzzySARSA
	 * @generated
	 */
	EClass getFuzzySARSA();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.learning.TabularQLearning <em>Tabular QLearning</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tabular QLearning</em>'.
	 * @see org.palladiosimulator.elasticity.learning.TabularQLearning
	 * @generated
	 */
	EClass getTabularQLearning();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.learning.InitializationType <em>Initialization Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Initialization Type</em>'.
	 * @see org.palladiosimulator.elasticity.learning.InitializationType
	 * @generated
	 */
	EEnum getInitializationType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	LearningFactory getLearningFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.RewardSpecImpl <em>Reward Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.RewardSpecImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getRewardSpec()
		 * @generated
		 */
		EClass REWARD_SPEC = eINSTANCE.getRewardSpec();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl <em>Response Time Target Reward</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getResponseTimeTargetReward()
		 * @generated
		 */
		EClass RESPONSE_TIME_TARGET_REWARD = eINSTANCE.getResponseTimeTargetReward();

		/**
		 * The meta object literal for the '<em><b>Target Response Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME = eINSTANCE
				.getResponseTimeTargetReward_TargetResponseTime();

		/**
		 * The meta object literal for the '<em><b>Operation Signature Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF = eINSTANCE
				.getResponseTimeTargetReward_OperationSignatureRef();

		/**
		 * The meta object literal for the '<em><b>Aggregation</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESPONSE_TIME_TARGET_REWARD__AGGREGATION = eINSTANCE.getResponseTimeTargetReward_Aggregation();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl <em>Weighted Multi Objective Reward</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getWeightedMultiObjectiveReward()
		 * @generated
		 */
		EClass WEIGHTED_MULTI_OBJECTIVE_REWARD = eINSTANCE.getWeightedMultiObjectiveReward();

		/**
		 * The meta object literal for the '<em><b>Slo Weight</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT = eINSTANCE.getWeightedMultiObjectiveReward_SloWeight();

		/**
		 * The meta object literal for the '<em><b>Cost Weight</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT = eINSTANCE
				.getWeightedMultiObjectiveReward_CostWeight();

		/**
		 * The meta object literal for the '<em><b>Oscillation Penalty Weight</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT = eINSTANCE
				.getWeightedMultiObjectiveReward_OscillationPenaltyWeight();

		/**
		 * The meta object literal for the '<em><b>Target Response Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME = eINSTANCE
				.getWeightedMultiObjectiveReward_TargetResponseTime();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl <em>Hyper Parameters</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getLearningHyperParameters()
		 * @generated
		 */
		EClass LEARNING_HYPER_PARAMETERS = eINSTANCE.getLearningHyperParameters();

		/**
		 * The meta object literal for the '<em><b>Learning Rate</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_HYPER_PARAMETERS__LEARNING_RATE = eINSTANCE.getLearningHyperParameters_LearningRate();

		/**
		 * The meta object literal for the '<em><b>Discount Factor</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR = eINSTANCE.getLearningHyperParameters_DiscountFactor();

		/**
		 * The meta object literal for the '<em><b>Epsilon</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_HYPER_PARAMETERS__EPSILON = eINSTANCE.getLearningHyperParameters_Epsilon();

		/**
		 * The meta object literal for the '<em><b>Initialization</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_HYPER_PARAMETERS__INITIALIZATION = eINSTANCE.getLearningHyperParameters_Initialization();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.LearningAlgorithmImpl <em>Algorithm</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningAlgorithmImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getLearningAlgorithm()
		 * @generated
		 */
		EClass LEARNING_ALGORITHM = eINSTANCE.getLearningAlgorithm();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.FuzzyQLearningImpl <em>Fuzzy QLearning</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.FuzzyQLearningImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getFuzzyQLearning()
		 * @generated
		 */
		EClass FUZZY_QLEARNING = eINSTANCE.getFuzzyQLearning();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.FuzzySARSAImpl <em>Fuzzy SARSA</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.FuzzySARSAImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getFuzzySARSA()
		 * @generated
		 */
		EClass FUZZY_SARSA = eINSTANCE.getFuzzySARSA();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.impl.TabularQLearningImpl <em>Tabular QLearning</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.impl.TabularQLearningImpl
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getTabularQLearning()
		 * @generated
		 */
		EClass TABULAR_QLEARNING = eINSTANCE.getTabularQLearning();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.learning.InitializationType <em>Initialization Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.learning.InitializationType
		 * @see org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl#getInitializationType()
		 * @generated
		 */
		EEnum INITIALIZATION_TYPE = eINSTANCE.getInitializationType();

	}

} //LearningPackage
