/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.palladiosimulator.elasticity.learning.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.learning.LearningPackage
 * @generated
 */
public class LearningSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static LearningPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LearningSwitch() {
		if (modelPackage == null) {
			modelPackage = LearningPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
		case LearningPackage.REWARD_SPEC: {
			RewardSpec rewardSpec = (RewardSpec) theEObject;
			T result = caseRewardSpec(rewardSpec);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD: {
			ResponseTimeTargetReward responseTimeTargetReward = (ResponseTimeTargetReward) theEObject;
			T result = caseResponseTimeTargetReward(responseTimeTargetReward);
			if (result == null)
				result = caseRewardSpec(responseTimeTargetReward);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD: {
			WeightedMultiObjectiveReward weightedMultiObjectiveReward = (WeightedMultiObjectiveReward) theEObject;
			T result = caseWeightedMultiObjectiveReward(weightedMultiObjectiveReward);
			if (result == null)
				result = caseRewardSpec(weightedMultiObjectiveReward);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.LEARNING_HYPER_PARAMETERS: {
			LearningHyperParameters learningHyperParameters = (LearningHyperParameters) theEObject;
			T result = caseLearningHyperParameters(learningHyperParameters);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.LEARNING_ALGORITHM: {
			LearningAlgorithm learningAlgorithm = (LearningAlgorithm) theEObject;
			T result = caseLearningAlgorithm(learningAlgorithm);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.FUZZY_QLEARNING: {
			FuzzyQLearning fuzzyQLearning = (FuzzyQLearning) theEObject;
			T result = caseFuzzyQLearning(fuzzyQLearning);
			if (result == null)
				result = caseLearningAlgorithm(fuzzyQLearning);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.FUZZY_SARSA: {
			FuzzySARSA fuzzySARSA = (FuzzySARSA) theEObject;
			T result = caseFuzzySARSA(fuzzySARSA);
			if (result == null)
				result = caseLearningAlgorithm(fuzzySARSA);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case LearningPackage.TABULAR_QLEARNING: {
			TabularQLearning tabularQLearning = (TabularQLearning) theEObject;
			T result = caseTabularQLearning(tabularQLearning);
			if (result == null)
				result = caseLearningAlgorithm(tabularQLearning);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		default:
			return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Reward Spec</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Reward Spec</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRewardSpec(RewardSpec object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Response Time Target Reward</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Response Time Target Reward</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResponseTimeTargetReward(ResponseTimeTargetReward object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Weighted Multi Objective Reward</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Weighted Multi Objective Reward</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWeightedMultiObjectiveReward(WeightedMultiObjectiveReward object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Hyper Parameters</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Hyper Parameters</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLearningHyperParameters(LearningHyperParameters object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Algorithm</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Algorithm</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLearningAlgorithm(LearningAlgorithm object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Fuzzy QLearning</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Fuzzy QLearning</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFuzzyQLearning(FuzzyQLearning object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Fuzzy SARSA</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Fuzzy SARSA</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFuzzySARSA(FuzzySARSA object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Tabular QLearning</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Tabular QLearning</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTabularQLearning(TabularQLearning object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //LearningSwitch
