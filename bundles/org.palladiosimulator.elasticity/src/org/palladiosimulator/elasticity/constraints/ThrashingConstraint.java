/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.constraints;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Thrashing Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.ThrashingConstraint#getMinimumTimeNoThrashing <em>Minimum Time No Thrashing</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getThrashingConstraint()
 * @model
 * @generated
 */
public interface ThrashingConstraint extends GroupConstraint {
	/**
	 * Returns the value of the '<em><b>Minimum Time No Thrashing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Minimum Time No Thrashing</em>' attribute.
	 * @see #setMinimumTimeNoThrashing(double)
	 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getThrashingConstraint_MinimumTimeNoThrashing()
	 * @model required="true"
	 * @generated
	 */
	double getMinimumTimeNoThrashing();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.constraints.ThrashingConstraint#getMinimumTimeNoThrashing <em>Minimum Time No Thrashing</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Minimum Time No Thrashing</em>' attribute.
	 * @see #getMinimumTimeNoThrashing()
	 * @generated
	 */
	void setMinimumTimeNoThrashing(double value);

} // ThrashingConstraint
