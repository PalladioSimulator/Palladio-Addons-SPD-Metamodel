/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.learning.LearningPackage
 * @generated
 */
public interface LearningFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LearningFactory eINSTANCE = org.palladiosimulator.elasticity.learning.impl.LearningFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Response Time Target Reward</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Response Time Target Reward</em>'.
	 * @generated
	 */
	ResponseTimeTargetReward createResponseTimeTargetReward();

	/**
	 * Returns a new object of class '<em>Weighted Multi Objective Reward</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Weighted Multi Objective Reward</em>'.
	 * @generated
	 */
	WeightedMultiObjectiveReward createWeightedMultiObjectiveReward();

	/**
	 * Returns a new object of class '<em>Hyper Parameters</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Hyper Parameters</em>'.
	 * @generated
	 */
	LearningHyperParameters createLearningHyperParameters();

	/**
	 * Returns a new object of class '<em>Fuzzy QLearning</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Fuzzy QLearning</em>'.
	 * @generated
	 */
	FuzzyQLearning createFuzzyQLearning();

	/**
	 * Returns a new object of class '<em>Fuzzy SARSA</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Fuzzy SARSA</em>'.
	 * @generated
	 */
	FuzzySARSA createFuzzySARSA();

	/**
	 * Returns a new object of class '<em>Tabular QLearning</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Tabular QLearning</em>'.
	 * @generated
	 */
	TabularQLearning createTabularQLearning();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	LearningPackage getLearningPackage();

} //LearningFactory
