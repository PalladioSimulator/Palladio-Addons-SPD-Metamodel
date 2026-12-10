/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.palladiosimulator.elasticity.learning.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class LearningFactoryImpl extends EFactoryImpl implements LearningFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static LearningFactory init() {
		try {
			LearningFactory theLearningFactory = (LearningFactory) EPackage.Registry.INSTANCE
					.getEFactory(LearningPackage.eNS_URI);
			if (theLearningFactory != null) {
				return theLearningFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new LearningFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LearningFactoryImpl() {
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
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD:
			return createResponseTimeTargetReward();
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD:
			return createWeightedMultiObjectiveReward();
		case LearningPackage.LEARNING_HYPER_PARAMETERS:
			return createLearningHyperParameters();
		case LearningPackage.FUZZY_QLEARNING:
			return createFuzzyQLearning();
		case LearningPackage.FUZZY_SARSA:
			return createFuzzySARSA();
		case LearningPackage.TABULAR_QLEARNING:
			return createTabularQLearning();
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
		case LearningPackage.INITIALIZATION_TYPE:
			return createInitializationTypeFromString(eDataType, initialValue);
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
		case LearningPackage.INITIALIZATION_TYPE:
			return convertInitializationTypeToString(eDataType, instanceValue);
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
	public ResponseTimeTargetReward createResponseTimeTargetReward() {
		ResponseTimeTargetRewardImpl responseTimeTargetReward = new ResponseTimeTargetRewardImpl();
		return responseTimeTargetReward;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public WeightedMultiObjectiveReward createWeightedMultiObjectiveReward() {
		WeightedMultiObjectiveRewardImpl weightedMultiObjectiveReward = new WeightedMultiObjectiveRewardImpl();
		return weightedMultiObjectiveReward;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningHyperParameters createLearningHyperParameters() {
		LearningHyperParametersImpl learningHyperParameters = new LearningHyperParametersImpl();
		return learningHyperParameters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FuzzyQLearning createFuzzyQLearning() {
		FuzzyQLearningImpl fuzzyQLearning = new FuzzyQLearningImpl();
		return fuzzyQLearning;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FuzzySARSA createFuzzySARSA() {
		FuzzySARSAImpl fuzzySARSA = new FuzzySARSAImpl();
		return fuzzySARSA;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TabularQLearning createTabularQLearning() {
		TabularQLearningImpl tabularQLearning = new TabularQLearningImpl();
		return tabularQLearning;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public InitializationType createInitializationTypeFromString(EDataType eDataType, String initialValue) {
		InitializationType result = InitializationType.get(initialValue);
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
	public String convertInitializationTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningPackage getLearningPackage() {
		return (LearningPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static LearningPackage getPackage() {
		return LearningPackage.eINSTANCE;
	}

} //LearningFactoryImpl
