/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.core.impl.NamedEntityImpl;

import org.palladiosimulator.elasticity.scalable.ArchitectureElementKind;
import org.palladiosimulator.elasticity.scalable.RoleType;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Role Type</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl#getElementKind <em>Element Kind</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl#isRequired <em>Required</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoleTypeImpl extends NamedEntityImpl implements RoleType {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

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
	 * The default value of the '{@link #isRequired() <em>Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRequired()
	 * @generated
	 * @ordered
	 */
	protected static final boolean REQUIRED_EDEFAULT = true;

	/**
	 * The cached value of the '{@link #isRequired() <em>Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRequired()
	 * @generated
	 * @ordered
	 */
	protected boolean required = REQUIRED_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RoleTypeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ScalablePackage.Literals.ROLE_TYPE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_TYPE__NAME, oldName, name));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_TYPE__ELEMENT_KIND,
					oldElementKind, elementKind));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isRequired() {
		return required;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequired(boolean newRequired) {
		boolean oldRequired = required;
		required = newRequired;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.ROLE_TYPE__REQUIRED, oldRequired,
					required));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ScalablePackage.ROLE_TYPE__NAME:
			return getName();
		case ScalablePackage.ROLE_TYPE__ELEMENT_KIND:
			return getElementKind();
		case ScalablePackage.ROLE_TYPE__REQUIRED:
			return isRequired();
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
		case ScalablePackage.ROLE_TYPE__NAME:
			setName((String) newValue);
			return;
		case ScalablePackage.ROLE_TYPE__ELEMENT_KIND:
			setElementKind((ArchitectureElementKind) newValue);
			return;
		case ScalablePackage.ROLE_TYPE__REQUIRED:
			setRequired((Boolean) newValue);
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
		case ScalablePackage.ROLE_TYPE__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ScalablePackage.ROLE_TYPE__ELEMENT_KIND:
			setElementKind(ELEMENT_KIND_EDEFAULT);
			return;
		case ScalablePackage.ROLE_TYPE__REQUIRED:
			setRequired(REQUIRED_EDEFAULT);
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
		case ScalablePackage.ROLE_TYPE__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ScalablePackage.ROLE_TYPE__ELEMENT_KIND:
			return elementKind != ELEMENT_KIND_EDEFAULT;
		case ScalablePackage.ROLE_TYPE__REQUIRED:
			return required != REQUIRED_EDEFAULT;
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
		result.append(" (name: ");
		result.append(name);
		result.append(", elementKind: ");
		result.append(elementKind);
		result.append(", required: ");
		result.append(required);
		result.append(')');
		return result.toString();
	}

} //RoleTypeImpl
