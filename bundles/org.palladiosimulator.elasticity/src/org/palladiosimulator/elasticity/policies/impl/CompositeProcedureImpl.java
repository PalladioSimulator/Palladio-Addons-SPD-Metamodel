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

import org.palladiosimulator.elasticity.policies.CompositeProcedure;
import org.palladiosimulator.elasticity.policies.CompositionKind;
import org.palladiosimulator.elasticity.policies.DecisionProcedure;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Composite Procedure</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl#getChildren <em>Children</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl#getComposition <em>Composition</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CompositeProcedureImpl extends DecisionProcedureImpl implements CompositeProcedure {
	/**
	 * The cached value of the '{@link #getChildren() <em>Children</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getChildren()
	 * @generated
	 * @ordered
	 */
	protected EList<DecisionProcedure> children;

	/**
	 * The default value of the '{@link #getComposition() <em>Composition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComposition()
	 * @generated
	 * @ordered
	 */
	protected static final CompositionKind COMPOSITION_EDEFAULT = CompositionKind.PRIORITY;

	/**
	 * The cached value of the '{@link #getComposition() <em>Composition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComposition()
	 * @generated
	 * @ordered
	 */
	protected CompositionKind composition = COMPOSITION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CompositeProcedureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PoliciesPackage.Literals.COMPOSITE_PROCEDURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<DecisionProcedure> getChildren() {
		if (children == null) {
			children = new EObjectContainmentEList<DecisionProcedure>(DecisionProcedure.class, this,
					PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN);
		}
		return children;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CompositionKind getComposition() {
		return composition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setComposition(CompositionKind newComposition) {
		CompositionKind oldComposition = composition;
		composition = newComposition == null ? COMPOSITION_EDEFAULT : newComposition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.COMPOSITE_PROCEDURE__COMPOSITION,
					oldComposition, composition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN:
			return ((InternalEList<?>) getChildren()).basicRemove(otherEnd, msgs);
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
		case PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN:
			return getChildren();
		case PoliciesPackage.COMPOSITE_PROCEDURE__COMPOSITION:
			return getComposition();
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
		case PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN:
			getChildren().clear();
			getChildren().addAll((Collection<? extends DecisionProcedure>) newValue);
			return;
		case PoliciesPackage.COMPOSITE_PROCEDURE__COMPOSITION:
			setComposition((CompositionKind) newValue);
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
		case PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN:
			getChildren().clear();
			return;
		case PoliciesPackage.COMPOSITE_PROCEDURE__COMPOSITION:
			setComposition(COMPOSITION_EDEFAULT);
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
		case PoliciesPackage.COMPOSITE_PROCEDURE__CHILDREN:
			return children != null && !children.isEmpty();
		case PoliciesPackage.COMPOSITE_PROCEDURE__COMPOSITION:
			return composition != COMPOSITION_EDEFAULT;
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
		result.append(" (composition: ");
		result.append(composition);
		result.append(')');
		return result.toString();
	}

} //CompositeProcedureImpl
