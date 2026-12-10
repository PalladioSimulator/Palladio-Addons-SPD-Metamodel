/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.actions.ActionsPackage;
import org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Discrete Step Action Space</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl#getMinDelta <em>Min Delta</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl#getMaxDelta <em>Max Delta</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DiscreteStepActionSpaceImpl extends ActionSpaceImpl implements DiscreteStepActionSpace {
	/**
	 * The default value of the '{@link #getMinDelta() <em>Min Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinDelta()
	 * @generated
	 * @ordered
	 */
	protected static final int MIN_DELTA_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMinDelta() <em>Min Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinDelta()
	 * @generated
	 * @ordered
	 */
	protected int minDelta = MIN_DELTA_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxDelta() <em>Max Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxDelta()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_DELTA_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxDelta() <em>Max Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxDelta()
	 * @generated
	 * @ordered
	 */
	protected int maxDelta = MAX_DELTA_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DiscreteStepActionSpaceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ActionsPackage.Literals.DISCRETE_STEP_ACTION_SPACE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMinDelta() {
		return minDelta;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinDelta(int newMinDelta) {
		int oldMinDelta = minDelta;
		minDelta = newMinDelta;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MIN_DELTA,
					oldMinDelta, minDelta));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxDelta() {
		return maxDelta;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxDelta(int newMaxDelta) {
		int oldMaxDelta = maxDelta;
		maxDelta = newMaxDelta;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MAX_DELTA,
					oldMaxDelta, maxDelta));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MIN_DELTA:
			return getMinDelta();
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MAX_DELTA:
			return getMaxDelta();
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
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MIN_DELTA:
			setMinDelta((Integer) newValue);
			return;
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MAX_DELTA:
			setMaxDelta((Integer) newValue);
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
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MIN_DELTA:
			setMinDelta(MIN_DELTA_EDEFAULT);
			return;
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MAX_DELTA:
			setMaxDelta(MAX_DELTA_EDEFAULT);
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
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MIN_DELTA:
			return minDelta != MIN_DELTA_EDEFAULT;
		case ActionsPackage.DISCRETE_STEP_ACTION_SPACE__MAX_DELTA:
			return maxDelta != MAX_DELTA_EDEFAULT;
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
		result.append(" (minDelta: ");
		result.append(minDelta);
		result.append(", maxDelta: ");
		result.append(maxDelta);
		result.append(')');
		return result.toString();
	}

} //DiscreteStepActionSpaceImpl
