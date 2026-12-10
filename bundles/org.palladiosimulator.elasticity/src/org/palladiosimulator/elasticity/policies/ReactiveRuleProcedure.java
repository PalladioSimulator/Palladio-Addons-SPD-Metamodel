/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.palladiosimulator.elasticity.actions.ActionSpec;

import org.palladiosimulator.elasticity.reactive.TriggerExpression;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reactive Rule Procedure</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Classic SPD policy: when trigger fires, apply a fixed adjustment.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getTrigger <em>Trigger</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getEffect <em>Effect</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getReactiveRuleProcedure()
 * @model
 * @generated
 */
public interface ReactiveRuleProcedure extends DecisionProcedure {
	/**
	 * Returns the value of the '<em><b>Trigger</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trigger</em>' containment reference.
	 * @see #setTrigger(TriggerExpression)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getReactiveRuleProcedure_Trigger()
	 * @model containment="true" required="true"
	 * @generated
	 */
	TriggerExpression getTrigger();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getTrigger <em>Trigger</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Trigger</em>' containment reference.
	 * @see #getTrigger()
	 * @generated
	 */
	void setTrigger(TriggerExpression value);

	/**
	 * Returns the value of the '<em><b>Effect</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Effect</em>' containment reference.
	 * @see #setEffect(ActionSpec)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getReactiveRuleProcedure_Effect()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ActionSpec getEffect();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getEffect <em>Effect</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Effect</em>' containment reference.
	 * @see #getEffect()
	 * @generated
	 */
	void setEffect(ActionSpec value);

} // ReactiveRuleProcedure
