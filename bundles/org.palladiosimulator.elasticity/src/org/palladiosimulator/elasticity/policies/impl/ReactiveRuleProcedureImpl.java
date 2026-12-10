/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.actions.ActionSpec;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;
import org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure;

import org.palladiosimulator.elasticity.reactive.TriggerExpression;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Reactive Rule Procedure</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl#getTrigger <em>Trigger</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl#getEffect <em>Effect</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ReactiveRuleProcedureImpl extends DecisionProcedureImpl implements ReactiveRuleProcedure {
	/**
	 * The cached value of the '{@link #getTrigger() <em>Trigger</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTrigger()
	 * @generated
	 * @ordered
	 */
	protected TriggerExpression trigger;

	/**
	 * The cached value of the '{@link #getEffect() <em>Effect</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEffect()
	 * @generated
	 * @ordered
	 */
	protected ActionSpec effect;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ReactiveRuleProcedureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TriggerExpression getTrigger() {
		return trigger;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTrigger(TriggerExpression newTrigger, NotificationChain msgs) {
		TriggerExpression oldTrigger = trigger;
		trigger = newTrigger;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER, oldTrigger, newTrigger);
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
	public void setTrigger(TriggerExpression newTrigger) {
		if (newTrigger != trigger) {
			NotificationChain msgs = null;
			if (trigger != null)
				msgs = ((InternalEObject) trigger).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER, null, msgs);
			if (newTrigger != null)
				msgs = ((InternalEObject) newTrigger).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER, null, msgs);
			msgs = basicSetTrigger(newTrigger, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER,
					newTrigger, newTrigger));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ActionSpec getEffect() {
		return effect;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEffect(ActionSpec newEffect, NotificationChain msgs) {
		ActionSpec oldEffect = effect;
		effect = newEffect;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT, oldEffect, newEffect);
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
	public void setEffect(ActionSpec newEffect) {
		if (newEffect != effect) {
			NotificationChain msgs = null;
			if (effect != null)
				msgs = ((InternalEObject) effect).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT, null, msgs);
			if (newEffect != null)
				msgs = ((InternalEObject) newEffect).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT, null, msgs);
			msgs = basicSetEffect(newEffect, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT,
					newEffect, newEffect));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
			return basicSetTrigger(null, msgs);
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
			return basicSetEffect(null, msgs);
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
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
			return getTrigger();
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
			return getEffect();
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
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
			setTrigger((TriggerExpression) newValue);
			return;
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
			setEffect((ActionSpec) newValue);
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
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
			setTrigger((TriggerExpression) null);
			return;
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
			setEffect((ActionSpec) null);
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
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
			return trigger != null;
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
			return effect != null;
		}
		return super.eIsSet(featureID);
	}

} //ReactiveRuleProcedureImpl
