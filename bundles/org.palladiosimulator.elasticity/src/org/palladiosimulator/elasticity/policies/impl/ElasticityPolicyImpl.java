/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.palladiosimulator.elasticity.constraints.PolicyConstraint;

import org.palladiosimulator.elasticity.core.impl.NamedEntityImpl;

import org.palladiosimulator.elasticity.policies.DecisionProcedure;
import org.palladiosimulator.elasticity.policies.ElasticityPolicy;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.scalable.ScalableGroup;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Elasticity Policy</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl#isActive <em>Active</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl#getTarget <em>Target</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl#getDecision <em>Decision</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl#getPolicyConstraints <em>Policy Constraints</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ElasticityPolicyImpl extends NamedEntityImpl implements ElasticityPolicy {
	/**
	 * The default value of the '{@link #isActive() <em>Active</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isActive()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ACTIVE_EDEFAULT = true;

	/**
	 * The cached value of the '{@link #isActive() <em>Active</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isActive()
	 * @generated
	 * @ordered
	 */
	protected boolean active = ACTIVE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getTarget() <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTarget()
	 * @generated
	 * @ordered
	 */
	protected ScalableGroup target;

	/**
	 * The cached value of the '{@link #getDecision() <em>Decision</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDecision()
	 * @generated
	 * @ordered
	 */
	protected DecisionProcedure decision;

	/**
	 * The cached value of the '{@link #getPolicyConstraints() <em>Policy Constraints</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPolicyConstraints()
	 * @generated
	 * @ordered
	 */
	protected EList<PolicyConstraint> policyConstraints;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElasticityPolicyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PoliciesPackage.Literals.ELASTICITY_POLICY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isActive() {
		return active;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setActive(boolean newActive) {
		boolean oldActive = active;
		active = newActive;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.ELASTICITY_POLICY__ACTIVE, oldActive,
					active));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalableGroup getTarget() {
		if (target != null && target.eIsProxy()) {
			InternalEObject oldTarget = (InternalEObject) target;
			target = (ScalableGroup) eResolveProxy(oldTarget);
			if (target != oldTarget) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, PoliciesPackage.ELASTICITY_POLICY__TARGET,
							oldTarget, target));
			}
		}
		return target;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ScalableGroup basicGetTarget() {
		return target;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTarget(ScalableGroup newTarget) {
		ScalableGroup oldTarget = target;
		target = newTarget;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.ELASTICITY_POLICY__TARGET, oldTarget,
					target));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DecisionProcedure getDecision() {
		return decision;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDecision(DecisionProcedure newDecision, NotificationChain msgs) {
		DecisionProcedure oldDecision = decision;
		decision = newDecision;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.ELASTICITY_POLICY__DECISION, oldDecision, newDecision);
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
	public void setDecision(DecisionProcedure newDecision) {
		if (newDecision != decision) {
			NotificationChain msgs = null;
			if (decision != null)
				msgs = ((InternalEObject) decision).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.ELASTICITY_POLICY__DECISION, null, msgs);
			if (newDecision != null)
				msgs = ((InternalEObject) newDecision).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.ELASTICITY_POLICY__DECISION, null, msgs);
			msgs = basicSetDecision(newDecision, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.ELASTICITY_POLICY__DECISION,
					newDecision, newDecision));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PolicyConstraint> getPolicyConstraints() {
		if (policyConstraints == null) {
			policyConstraints = new EObjectContainmentEList<PolicyConstraint>(PolicyConstraint.class, this,
					PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS);
		}
		return policyConstraints;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			return basicSetDecision(null, msgs);
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			return ((InternalEList<?>) getPolicyConstraints()).basicRemove(otherEnd, msgs);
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
		case PoliciesPackage.ELASTICITY_POLICY__ACTIVE:
			return isActive();
		case PoliciesPackage.ELASTICITY_POLICY__TARGET:
			if (resolve)
				return getTarget();
			return basicGetTarget();
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			return getDecision();
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			return getPolicyConstraints();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case PoliciesPackage.ELASTICITY_POLICY__ACTIVE:
			setActive((Boolean) newValue);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__TARGET:
			setTarget((ScalableGroup) newValue);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			setDecision((DecisionProcedure) newValue);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			getPolicyConstraints().clear();
			getPolicyConstraints().addAll((Collection<? extends PolicyConstraint>) newValue);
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
		case PoliciesPackage.ELASTICITY_POLICY__ACTIVE:
			setActive(ACTIVE_EDEFAULT);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__TARGET:
			setTarget((ScalableGroup) null);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			setDecision((DecisionProcedure) null);
			return;
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			getPolicyConstraints().clear();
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
		case PoliciesPackage.ELASTICITY_POLICY__ACTIVE:
			return active != ACTIVE_EDEFAULT;
		case PoliciesPackage.ELASTICITY_POLICY__TARGET:
			return target != null;
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			return decision != null;
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			return policyConstraints != null && !policyConstraints.isEmpty();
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
		result.append(" (active: ");
		result.append(active);
		result.append(')');
		return result.toString();
	}

} //ElasticityPolicyImpl
