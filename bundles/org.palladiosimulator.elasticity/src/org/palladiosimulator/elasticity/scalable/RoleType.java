/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Named participant slot in a PatternDefinition (cf. SPMS Role). Includes scalable unit and enactment participants (e.g. loadBalancer). No elementRef — filled at application time.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleType#getName <em>Name</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleType#getElementKind <em>Element Kind</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.RoleType#isRequired <em>Required</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleType()
 * @model
 * @generated
 */
public interface RoleType extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleType_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleType#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Element Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.scalable.ArchitectureElementKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Element Kind</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @see #setElementKind(ArchitectureElementKind)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleType_ElementKind()
	 * @model
	 * @generated
	 */
	ArchitectureElementKind getElementKind();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleType#getElementKind <em>Element Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Element Kind</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @see #getElementKind()
	 * @generated
	 */
	void setElementKind(ArchitectureElementKind value);

	/**
	 * Returns the value of the '<em><b>Required</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Required</em>' attribute.
	 * @see #setRequired(boolean)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getRoleType_Required()
	 * @model default="true"
	 * @generated
	 */
	boolean isRequired();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.RoleType#isRequired <em>Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Required</em>' attribute.
	 * @see #isRequired()
	 * @generated
	 */
	void setRequired(boolean value);

} // RoleType
