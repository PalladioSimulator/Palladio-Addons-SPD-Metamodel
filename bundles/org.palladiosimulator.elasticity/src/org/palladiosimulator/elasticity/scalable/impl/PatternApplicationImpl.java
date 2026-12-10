/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.palladiosimulator.elasticity.scalable.PatternApplication;
import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.RoleFilling;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Pattern Application</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl#getDefinition <em>Definition</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl#getRoleFillings <em>Role Fillings</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PatternApplicationImpl extends EObjectImpl implements PatternApplication {
	/**
	 * The cached value of the '{@link #getDefinition() <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefinition()
	 * @generated
	 * @ordered
	 */
	protected PatternDefinition definition;

	/**
	 * The cached value of the '{@link #getRoleFillings() <em>Role Fillings</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRoleFillings()
	 * @generated
	 * @ordered
	 */
	protected EList<RoleFilling> roleFillings;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PatternApplicationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ScalablePackage.Literals.PATTERN_APPLICATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternDefinition getDefinition() {
		if (definition != null && definition.eIsProxy()) {
			InternalEObject oldDefinition = (InternalEObject) definition;
			definition = (PatternDefinition) eResolveProxy(oldDefinition);
			if (definition != oldDefinition) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE,
							ScalablePackage.PATTERN_APPLICATION__DEFINITION, oldDefinition, definition));
			}
		}
		return definition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PatternDefinition basicGetDefinition() {
		return definition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDefinition(PatternDefinition newDefinition) {
		PatternDefinition oldDefinition = definition;
		definition = newDefinition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.PATTERN_APPLICATION__DEFINITION,
					oldDefinition, definition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<RoleFilling> getRoleFillings() {
		if (roleFillings == null) {
			roleFillings = new EObjectContainmentEList<RoleFilling>(RoleFilling.class, this,
					ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS);
		}
		return roleFillings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS:
			return ((InternalEList<?>) getRoleFillings()).basicRemove(otherEnd, msgs);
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
		case ScalablePackage.PATTERN_APPLICATION__DEFINITION:
			if (resolve)
				return getDefinition();
			return basicGetDefinition();
		case ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS:
			return getRoleFillings();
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
		case ScalablePackage.PATTERN_APPLICATION__DEFINITION:
			setDefinition((PatternDefinition) newValue);
			return;
		case ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS:
			getRoleFillings().clear();
			getRoleFillings().addAll((Collection<? extends RoleFilling>) newValue);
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
		case ScalablePackage.PATTERN_APPLICATION__DEFINITION:
			setDefinition((PatternDefinition) null);
			return;
		case ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS:
			getRoleFillings().clear();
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
		case ScalablePackage.PATTERN_APPLICATION__DEFINITION:
			return definition != null;
		case ScalablePackage.PATTERN_APPLICATION__ROLE_FILLINGS:
			return roleFillings != null && !roleFillings.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PatternApplicationImpl
