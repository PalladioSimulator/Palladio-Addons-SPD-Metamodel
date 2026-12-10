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

import org.palladiosimulator.elasticity.reactive.ComparisonTrigger;
import org.palladiosimulator.elasticity.reactive.ExpectedValue;
import org.palladiosimulator.elasticity.reactive.ReactivePackage;
import org.palladiosimulator.elasticity.reactive.RelationalOperator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Comparison Trigger</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl#getObservation <em>Observation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl#getRelationalOperator <em>Relational Operator</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl#getExpected <em>Expected</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComparisonTriggerImpl extends TriggerExpressionImpl implements ComparisonTrigger {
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
	 * The default value of the '{@link #getRelationalOperator() <em>Relational Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRelationalOperator()
	 * @generated
	 * @ordered
	 */
	protected static final RelationalOperator RELATIONAL_OPERATOR_EDEFAULT = RelationalOperator.GREATER_THAN;

	/**
	 * The cached value of the '{@link #getRelationalOperator() <em>Relational Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRelationalOperator()
	 * @generated
	 * @ordered
	 */
	protected RelationalOperator relationalOperator = RELATIONAL_OPERATOR_EDEFAULT;

	/**
	 * The cached value of the '{@link #getExpected() <em>Expected</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpected()
	 * @generated
	 * @ordered
	 */
	protected ExpectedValue expected;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComparisonTriggerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ReactivePackage.Literals.COMPARISON_TRIGGER;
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
					ReactivePackage.COMPARISON_TRIGGER__OBSERVATION, oldObservation, newObservation);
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
						EOPPOSITE_FEATURE_BASE - ReactivePackage.COMPARISON_TRIGGER__OBSERVATION, null, msgs);
			if (newObservation != null)
				msgs = ((InternalEObject) newObservation).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ReactivePackage.COMPARISON_TRIGGER__OBSERVATION, null, msgs);
			msgs = basicSetObservation(newObservation, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ReactivePackage.COMPARISON_TRIGGER__OBSERVATION,
					newObservation, newObservation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RelationalOperator getRelationalOperator() {
		return relationalOperator;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRelationalOperator(RelationalOperator newRelationalOperator) {
		RelationalOperator oldRelationalOperator = relationalOperator;
		relationalOperator = newRelationalOperator == null ? RELATIONAL_OPERATOR_EDEFAULT : newRelationalOperator;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR, oldRelationalOperator,
					relationalOperator));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpectedValue getExpected() {
		return expected;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetExpected(ExpectedValue newExpected, NotificationChain msgs) {
		ExpectedValue oldExpected = expected;
		expected = newExpected;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ReactivePackage.COMPARISON_TRIGGER__EXPECTED, oldExpected, newExpected);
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
	public void setExpected(ExpectedValue newExpected) {
		if (newExpected != expected) {
			NotificationChain msgs = null;
			if (expected != null)
				msgs = ((InternalEObject) expected).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ReactivePackage.COMPARISON_TRIGGER__EXPECTED, null, msgs);
			if (newExpected != null)
				msgs = ((InternalEObject) newExpected).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ReactivePackage.COMPARISON_TRIGGER__EXPECTED, null, msgs);
			msgs = basicSetExpected(newExpected, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ReactivePackage.COMPARISON_TRIGGER__EXPECTED,
					newExpected, newExpected));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
			return basicSetObservation(null, msgs);
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			return basicSetExpected(null, msgs);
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
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
			return getObservation();
		case ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR:
			return getRelationalOperator();
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			return getExpected();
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
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
			setObservation((ObservationSpec) newValue);
			return;
		case ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR:
			setRelationalOperator((RelationalOperator) newValue);
			return;
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			setExpected((ExpectedValue) newValue);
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
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
			setObservation((ObservationSpec) null);
			return;
		case ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR:
			setRelationalOperator(RELATIONAL_OPERATOR_EDEFAULT);
			return;
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			setExpected((ExpectedValue) null);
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
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
			return observation != null;
		case ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR:
			return relationalOperator != RELATIONAL_OPERATOR_EDEFAULT;
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			return expected != null;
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
		result.append(" (relationalOperator: ");
		result.append(relationalOperator);
		result.append(')');
		return result.toString();
	}

} //ComparisonTriggerImpl
