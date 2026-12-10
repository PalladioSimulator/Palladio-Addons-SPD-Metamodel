/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.palladiosimulator.elasticity.learning.InitializationType;
import org.palladiosimulator.elasticity.learning.LearningHyperParameters;
import org.palladiosimulator.elasticity.learning.LearningPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Hyper Parameters</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl#getLearningRate <em>Learning Rate</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl#getDiscountFactor <em>Discount Factor</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl#getEpsilon <em>Epsilon</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.LearningHyperParametersImpl#getInitialization <em>Initialization</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LearningHyperParametersImpl extends EObjectImpl implements LearningHyperParameters {
	/**
	 * The default value of the '{@link #getLearningRate() <em>Learning Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLearningRate()
	 * @generated
	 * @ordered
	 */
	protected static final double LEARNING_RATE_EDEFAULT = 0.7;

	/**
	 * The cached value of the '{@link #getLearningRate() <em>Learning Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLearningRate()
	 * @generated
	 * @ordered
	 */
	protected double learningRate = LEARNING_RATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDiscountFactor() <em>Discount Factor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDiscountFactor()
	 * @generated
	 * @ordered
	 */
	protected static final double DISCOUNT_FACTOR_EDEFAULT = 0.5;

	/**
	 * The cached value of the '{@link #getDiscountFactor() <em>Discount Factor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDiscountFactor()
	 * @generated
	 * @ordered
	 */
	protected double discountFactor = DISCOUNT_FACTOR_EDEFAULT;

	/**
	 * The default value of the '{@link #getEpsilon() <em>Epsilon</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEpsilon()
	 * @generated
	 * @ordered
	 */
	protected static final double EPSILON_EDEFAULT = 0.01;

	/**
	 * The cached value of the '{@link #getEpsilon() <em>Epsilon</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEpsilon()
	 * @generated
	 * @ordered
	 */
	protected double epsilon = EPSILON_EDEFAULT;

	/**
	 * The default value of the '{@link #getInitialization() <em>Initialization</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInitialization()
	 * @generated
	 * @ordered
	 */
	protected static final InitializationType INITIALIZATION_EDEFAULT = InitializationType.OPTIMISTIC;

	/**
	 * The cached value of the '{@link #getInitialization() <em>Initialization</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInitialization()
	 * @generated
	 * @ordered
	 */
	protected InitializationType initialization = INITIALIZATION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LearningHyperParametersImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LearningPackage.Literals.LEARNING_HYPER_PARAMETERS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getLearningRate() {
		return learningRate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLearningRate(double newLearningRate) {
		double oldLearningRate = learningRate;
		learningRate = newLearningRate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.LEARNING_HYPER_PARAMETERS__LEARNING_RATE, oldLearningRate, learningRate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getDiscountFactor() {
		return discountFactor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDiscountFactor(double newDiscountFactor) {
		double oldDiscountFactor = discountFactor;
		discountFactor = newDiscountFactor;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR, oldDiscountFactor, discountFactor));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getEpsilon() {
		return epsilon;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEpsilon(double newEpsilon) {
		double oldEpsilon = epsilon;
		epsilon = newEpsilon;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LearningPackage.LEARNING_HYPER_PARAMETERS__EPSILON,
					oldEpsilon, epsilon));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public InitializationType getInitialization() {
		return initialization;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInitialization(InitializationType newInitialization) {
		InitializationType oldInitialization = initialization;
		initialization = newInitialization == null ? INITIALIZATION_EDEFAULT : newInitialization;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.LEARNING_HYPER_PARAMETERS__INITIALIZATION, oldInitialization, initialization));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case LearningPackage.LEARNING_HYPER_PARAMETERS__LEARNING_RATE:
			return getLearningRate();
		case LearningPackage.LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR:
			return getDiscountFactor();
		case LearningPackage.LEARNING_HYPER_PARAMETERS__EPSILON:
			return getEpsilon();
		case LearningPackage.LEARNING_HYPER_PARAMETERS__INITIALIZATION:
			return getInitialization();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case LearningPackage.LEARNING_HYPER_PARAMETERS__LEARNING_RATE:
			setLearningRate((Double) newValue);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR:
			setDiscountFactor((Double) newValue);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__EPSILON:
			setEpsilon((Double) newValue);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__INITIALIZATION:
			setInitialization((InitializationType) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case LearningPackage.LEARNING_HYPER_PARAMETERS__LEARNING_RATE:
			setLearningRate(LEARNING_RATE_EDEFAULT);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR:
			setDiscountFactor(DISCOUNT_FACTOR_EDEFAULT);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__EPSILON:
			setEpsilon(EPSILON_EDEFAULT);
			return;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__INITIALIZATION:
			setInitialization(INITIALIZATION_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case LearningPackage.LEARNING_HYPER_PARAMETERS__LEARNING_RATE:
			return learningRate != LEARNING_RATE_EDEFAULT;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__DISCOUNT_FACTOR:
			return discountFactor != DISCOUNT_FACTOR_EDEFAULT;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__EPSILON:
			return epsilon != EPSILON_EDEFAULT;
		case LearningPackage.LEARNING_HYPER_PARAMETERS__INITIALIZATION:
			return initialization != INITIALIZATION_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (learningRate: ");
		result.append(learningRate);
		result.append(", discountFactor: ");
		result.append(discountFactor);
		result.append(", epsilon: ");
		result.append(epsilon);
		result.append(", initialization: ");
		result.append(initialization);
		result.append(')');
		return result.toString();
	}

} //LearningHyperParametersImpl
