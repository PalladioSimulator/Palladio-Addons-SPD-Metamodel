/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pattern Application</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Ontological instance of a PatternDefinition on a ScalableGroup (cf. SPMS PatternInstance). Binds RoleTypes to architecture elementRefs.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternApplication#getDefinition <em>Definition</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternApplication#getRoleFillings <em>Role Fillings</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternApplication()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='definitionSet'"
 * @generated
 */
public interface PatternApplication extends EObject {
	/**
	 * Returns the value of the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Definition</em>' reference.
	 * @see #setDefinition(PatternDefinition)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternApplication_Definition()
	 * @model required="true"
	 * @generated
	 */
	PatternDefinition getDefinition();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.PatternApplication#getDefinition <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Definition</em>' reference.
	 * @see #getDefinition()
	 * @generated
	 */
	void setDefinition(PatternDefinition value);

	/**
	 * Returns the value of the '<em><b>Role Fillings</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.scalable.RoleFilling}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Role Fillings</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternApplication_RoleFillings()
	 * @model containment="true"
	 * @generated
	 */
	EList<RoleFilling> getRoleFillings();

} // PatternApplication
