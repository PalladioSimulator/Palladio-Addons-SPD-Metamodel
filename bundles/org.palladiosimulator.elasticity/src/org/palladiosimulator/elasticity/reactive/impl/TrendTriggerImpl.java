/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.observations.ObservationSpec;

import org.palladiosimulator.elasticity.reactive.ReactivePackage;
import org.palladiosimulator.elasticity.reactive.TrendPattern;
import org.palladiosimulator.elasticity.reactive.TrendTrigger;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Trend Trigger</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl#getObservation <em>Observation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl#getTrend <em>Trend</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TrendTriggerImpl extends TriggerExpressionImpl implements TrendTrigger {
	/**
	 * The cached value of the '{@link #getObservation() <em>Observation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getObservation()
	 * @generated
	 * @ordered
	 */
	protected ObservationSpec observation;

	/**
	 * The default value of the '{@link #getTrend() <em>Trend</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrend()
	 * @generated
	 * @ordered
	 */
	protected static final TrendPattern TREND_EDEFAULT = TrendPattern.INCREASING;

	/**
	 * The cached value of the '{@link #getTrend() <em>Trend</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrend()
	 * @generated
	 * @ordered
	 */
	protected TrendPattern trend = TREND_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TrendTriggerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ReactivePackage.Literals.TREND_TRIGGER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ObservationSpec getObservation() {
		return observation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetObservation(ObservationSpec newObservation, NotificationChain msgs) {
		ObservationSpec oldObservation = observation;
		observation = newObservation;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ReactivePackage.TREND_TRIGGER__OBSERVATION, oldObservation, newObservation);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setObservation(ObservationSpec newObservation) {
		if (newObservation != observation) {
			NotificationChain msgs = null;
			if (observation != null)
				msgs = ((InternalEObject) observation).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ReactivePackage.TREND_TRIGGER__OBSERVATION, null, msgs);
			if (newObservation != null)
				msgs = ((InternalEObject) newObservation).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ReactivePackage.TREND_TRIGGER__OBSERVATION, null, msgs);
			msgs = basicSetObservation(newObservation, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ReactivePackage.TREND_TRIGGER__OBSERVATION,
					newObservation, newObservation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TrendPattern getTrend() {
		return trend;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTrend(TrendPattern newTrend) {
		TrendPattern oldTrend = trend;
		trend = newTrend == null ? TREND_EDEFAULT : newTrend;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ReactivePackage.TREND_TRIGGER__TREND, oldTrend,
					trend));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ReactivePackage.TREND_TRIGGER__OBSERVATION:
			return basicSetObservation(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ReactivePackage.TREND_TRIGGER__OBSERVATION:
			return getObservation();
		case ReactivePackage.TREND_TRIGGER__TREND:
			return getTrend();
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
		case ReactivePackage.TREND_TRIGGER__OBSERVATION:
			setObservation((ObservationSpec) newValue);
			return;
		case ReactivePackage.TREND_TRIGGER__TREND:
			setTrend((TrendPattern) newValue);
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
		case ReactivePackage.TREND_TRIGGER__OBSERVATION:
			setObservation((ObservationSpec) null);
			return;
		case ReactivePackage.TREND_TRIGGER__TREND:
			setTrend(TREND_EDEFAULT);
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
		case ReactivePackage.TREND_TRIGGER__OBSERVATION:
			return observation != null;
		case ReactivePackage.TREND_TRIGGER__TREND:
			return trend != TREND_EDEFAULT;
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
		result.append(" (trend: ");
		result.append(trend);
		result.append(')');
		return result.toString();
	}

} //TrendTriggerImpl
