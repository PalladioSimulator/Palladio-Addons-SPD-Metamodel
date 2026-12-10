/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.constraints;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Interval Constraint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getOffset <em>Offset</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getIntervalDuration <em>Interval Duration</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#isRepeat <em>Repeat</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getIntervalConstraint()
 * @model
 * @generated
 */
public interface IntervalConstraint extends PolicyConstraint {
	/**
	 * Returns the value of the '<em><b>Offset</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Offset</em>' attribute.
	 * @see #setOffset(double)
	 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getIntervalConstraint_Offset()
	 * @model default="0.0"
	 * @generated
	 */
	double getOffset();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getOffset <em>Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Offset</em>' attribute.
	 * @see #getOffset()
	 * @generated
	 */
	void setOffset(double value);

	/**
	 * Returns the value of the '<em><b>Interval Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interval Duration</em>' attribute.
	 * @see #setIntervalDuration(double)
	 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getIntervalConstraint_IntervalDuration()
	 * @model required="true"
	 * @generated
	 */
	double getIntervalDuration();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getIntervalDuration <em>Interval Duration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interval Duration</em>' attribute.
	 * @see #getIntervalDuration()
	 * @generated
	 */
	void setIntervalDuration(double value);

	/**
	 * Returns the value of the '<em><b>Repeat</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Repeat</em>' attribute.
	 * @see #setRepeat(boolean)
	 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage#getIntervalConstraint_Repeat()
	 * @model default="true"
	 * @generated
	 */
	boolean isRepeat();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#isRepeat <em>Repeat</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Repeat</em>' attribute.
	 * @see #isRepeat()
	 * @generated
	 */
	void setRepeat(boolean value);

} // IntervalConstraint
