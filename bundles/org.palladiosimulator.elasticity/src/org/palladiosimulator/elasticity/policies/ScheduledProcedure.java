/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.palladiosimulator.elasticity.actions.ActionSpec;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Scheduled Procedure</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Decide on a fixed interval (absorbs IntervalConstraint-as-trigger patterns).
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getInterval <em>Interval</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getOffset <em>Offset</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getEffect <em>Effect</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getScheduledProcedure()
 * @model
 * @generated
 */
public interface ScheduledProcedure extends DecisionProcedure {
	/**
	 * Returns the value of the '<em><b>Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interval</em>' attribute.
	 * @see #setInterval(double)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getScheduledProcedure_Interval()
	 * @model required="true"
	 * @generated
	 */
	double getInterval();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getInterval <em>Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interval</em>' attribute.
	 * @see #getInterval()
	 * @generated
	 */
	void setInterval(double value);

	/**
	 * Returns the value of the '<em><b>Offset</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Offset</em>' attribute.
	 * @see #setOffset(double)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getScheduledProcedure_Offset()
	 * @model default="0.0"
	 * @generated
	 */
	double getOffset();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getOffset <em>Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Offset</em>' attribute.
	 * @see #getOffset()
	 * @generated
	 */
	void setOffset(double value);

	/**
	 * Returns the value of the '<em><b>Effect</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Effect</em>' containment reference.
	 * @see #setEffect(ActionSpec)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getScheduledProcedure_Effect()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ActionSpec getEffect();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getEffect <em>Effect</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Effect</em>' containment reference.
	 * @see #getEffect()
	 * @generated
	 */
	void setEffect(ActionSpec value);

} // ScheduledProcedure
