/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.palladiosimulator.elasticity.scalable.ArchitectureElementKind;
import org.palladiosimulator.elasticity.scalable.RoleFilling;
import org.palladiosimulator.elasticity.scalable.RoleType;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Role Filling</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl#getRole <em>Role</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl#getElementRef <em>Element Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl#getElementKind <em>Element Kind</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoleFillingImpl extends EObjectImpl implements RoleFilling {
	/**
	 * The cached value of the '{@link #getRole() <em>Role</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRole()
	 * @generated
	 * @ordered
	 */
	protected RoleType role;

	/**
	 * The default value of the '{@link #getElementRef() <em>Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementRef()
	 * @generated
	 * @ordered
	 */
	protected static final String ELEMENT_REF_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getElementRef() <em>Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementRef()
	 * @generated
	 * @ordered
	 */
	protected String elementRef = ELEMENT_REF_EDEFAULT;

	/**
	 * The default value of the '{@link #getElementKind() <em>Element Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementKind()
	 * @generated
	 * @ordered
	 */
	protected static final ArchitectureElementKind ELEMENT_KIND_EDEFAULT = ArchitectureElementKind.RESOURCE_CONTAINER;

	/**
	 * The cached value of the '{@link #getElementKind() <em>Element Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElementKind()
	 * @generated
	 * @ordered
	 */
	protected ArchitectureElementKind elementKind = ELEMENT_KIND_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RoleFillingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ScalablePackage.Literals.ROLE_FILLING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RoleType getRole() {
		if (role != null && role.eIsProxy()) {
			InternalEObject oldRole = (InternalEObject) role;
			role = (RoleType) eResolveProxy(oldRole);
			if (role != oldRole) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ScalablePackage.ROLE_FILLING__ROLE,
							oldRole, role));
			}
		}
		return role;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RoleType basicGetRole() {
		return role;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRole(RoleType newRole) {
		RoleType oldRole = role;
		role = newRole;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_FILLING__ROLE, oldRole, role));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getElementRef() {
		return elementRef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setElementRef(String newElementRef) {
		String oldElementRef = elementRef;
		elementRef = newElementRef;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_FILLING__ELEMENT_REF,
					oldElementRef, elementRef));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ArchitectureElementKind getElementKind() {
		return elementKind;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setElementKind(ArchitectureElementKind newElementKind) {
		ArchitectureElementKind oldElementKind = elementKind;
		elementKind = newElementKind == null ? ELEMENT_KIND_EDEFAULT : newElementKind;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_FILLING__ELEMENT_KIND,
					oldElementKind, elementKind));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ScalablePackage.ROLE_FILLING__ROLE:
			if (resolve)
				return getRole();
			return basicGetRole();
		case ScalablePackage.ROLE_FILLING__ELEMENT_REF:
			return getElementRef();
		case ScalablePackage.ROLE_FILLING__ELEMENT_KIND:
			return getElementKind();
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
		case ScalablePackage.ROLE_FILLING__ROLE:
			setRole((RoleType) newValue);
			return;
		case ScalablePackage.ROLE_FILLING__ELEMENT_REF:
			setElementRef((String) newValue);
			return;
		case ScalablePackage.ROLE_FILLING__ELEMENT_KIND:
			setElementKind((ArchitectureElementKind) newValue);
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
		case ScalablePackage.ROLE_FILLING__ROLE:
			setRole((RoleType) null);
			return;
		case ScalablePackage.ROLE_FILLING__ELEMENT_REF:
			setElementRef(ELEMENT_REF_EDEFAULT);
			return;
		case ScalablePackage.ROLE_FILLING__ELEMENT_KIND:
			setElementKind(ELEMENT_KIND_EDEFAULT);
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
		case ScalablePackage.ROLE_FILLING__ROLE:
			return role != null;
		case ScalablePackage.ROLE_FILLING__ELEMENT_REF:
			return ELEMENT_REF_EDEFAULT == null ? elementRef != null : !ELEMENT_REF_EDEFAULT.equals(elementRef);
		case ScalablePackage.ROLE_FILLING__ELEMENT_KIND:
			return elementKind != ELEMENT_KIND_EDEFAULT;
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
		result.append(" (elementRef: ");
		result.append(elementRef);
		result.append(", elementKind: ");
		result.append(elementKind);
		result.append(')');
		return result.toString();
	}

} //RoleFillingImpl
