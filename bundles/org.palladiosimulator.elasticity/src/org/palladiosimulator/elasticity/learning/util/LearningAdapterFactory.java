/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

import org.palladiosimulator.elasticity.learning.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.learning.LearningPackage
 * @generated
 */
public class LearningAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static LearningPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LearningAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = LearningPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LearningSwitch<Adapter> modelSwitch = new LearningSwitch<Adapter>() {
		@Override
		public Adapter caseRewardSpec(RewardSpec object) {
			return createRewardSpecAdapter();
		}

		@Override
		public Adapter caseResponseTimeTargetReward(ResponseTimeTargetReward object) {
			return createResponseTimeTargetRewardAdapter();
		}

		@Override
		public Adapter caseWeightedMultiObjectiveReward(WeightedMultiObjectiveReward object) {
			return createWeightedMultiObjectiveRewardAdapter();
		}

		@Override
		public Adapter caseLearningHyperParameters(LearningHyperParameters object) {
			return createLearningHyperParametersAdapter();
		}

		@Override
		public Adapter caseLearningAlgorithm(LearningAlgorithm object) {
			return createLearningAlgorithmAdapter();
		}

		@Override
		public Adapter caseFuzzyQLearning(FuzzyQLearning object) {
			return createFuzzyQLearningAdapter();
		}

		@Override
		public Adapter caseFuzzySARSA(FuzzySARSA object) {
			return createFuzzySARSAAdapter();
		}

		@Override
		public Adapter caseTabularQLearning(TabularQLearning object) {
			return createTabularQLearningAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.RewardSpec <em>Reward Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.RewardSpec
	 * @generated
	 */
	public Adapter createRewardSpecAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward <em>Response Time Target Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward
	 * @generated
	 */
	public Adapter createResponseTimeTargetRewardAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward <em>Weighted Multi Objective Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward
	 * @generated
	 */
	public Adapter createWeightedMultiObjectiveRewardAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters <em>Hyper Parameters</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.LearningHyperParameters
	 * @generated
	 */
	public Adapter createLearningHyperParametersAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.LearningAlgorithm <em>Algorithm</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.LearningAlgorithm
	 * @generated
	 */
	public Adapter createLearningAlgorithmAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.FuzzyQLearning <em>Fuzzy QLearning</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.FuzzyQLearning
	 * @generated
	 */
	public Adapter createFuzzyQLearningAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.FuzzySARSA <em>Fuzzy SARSA</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.FuzzySARSA
	 * @generated
	 */
	public Adapter createFuzzySARSAAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.learning.TabularQLearning <em>Tabular QLearning</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.learning.TabularQLearning
	 * @generated
	 */
	public Adapter createTabularQLearningAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //LearningAdapterFactory
