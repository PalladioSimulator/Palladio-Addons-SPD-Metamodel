/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composite Procedure</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.CompositeProcedure#getChildren <em>Children</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.CompositeProcedure#getComposition <em>Composition</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getCompositeProcedure()
 * @model
 * @generated
 */
public interface CompositeProcedure extends DecisionProcedure {
	/**
	 * Returns the value of the '<em><b>Children</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.policies.DecisionProcedure}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Children</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getCompositeProcedure_Children()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<DecisionProcedure> getChildren();

	/**
	 * Returns the value of the '<em><b>Composition</b></em>' attribute.
	 * The default value is <code>"PRIORITY"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.policies.CompositionKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Composition</em>' attribute.
	 * @see org.palladiosimulator.elasticity.policies.CompositionKind
	 * @see #setComposition(CompositionKind)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getCompositeProcedure_Composition()
	 * @model default="PRIORITY"
	 * @generated
	 */
	CompositionKind getComposition();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.CompositeProcedure#getComposition <em>Composition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Composition</em>' attribute.
	 * @see org.palladiosimulator.elasticity.policies.CompositionKind
	 * @see #getComposition()
	 * @generated
	 */
	void setComposition(CompositionKind value);

} // CompositeProcedure
