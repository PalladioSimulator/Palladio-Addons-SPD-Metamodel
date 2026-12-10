/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role Filling</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Fills one RoleType with a concrete architecture element (cf. SPMS Binding).
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getRole <em>Role</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementRef <em>Element Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementKind <em>Element Kind</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleFilling()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='roleSet elementRefSet'"
 * @generated
 */
public interface RoleFilling extends EObject {
	/**
	 * Returns the value of the '<em><b>Role</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Role</em>' reference.
	 * @see #setRole(RoleType)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleFilling_Role()
	 * @model required="true"
	 * @generated
	 */
	RoleType getRole();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getRole <em>Role</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Role</em>' reference.
	 * @see #getRole()
	 * @generated
	 */
	void setRole(RoleType value);

	/**
	 * Returns the value of the '<em><b>Element Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Element Ref</em>' attribute.
	 * @see #setElementRef(String)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleFilling_ElementRef()
	 * @model required="true"
	 * @generated
	 */
	String getElementRef();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementRef <em>Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Element Ref</em>' attribute.
	 * @see #getElementRef()
	 * @generated
	 */
	void setElementRef(String value);

	/**
	 * Returns the value of the '<em><b>Element Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.scalable.ArchitectureElementKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Element Kind</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @see #setElementKind(ArchitectureElementKind)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleFilling_ElementKind()
	 * @model
	 * @generated
	 */
	ArchitectureElementKind getElementKind();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementKind <em>Element Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Element Kind</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @see #getElementKind()
	 * @generated
	 */
	void setElementKind(ArchitectureElementKind value);

} // RoleFilling
