/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Absolute Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.actions.AbsoluteAction#getGoalValue <em>Goal Value</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getAbsoluteAction()
 * @model
 * @generated
 */
public interface AbsoluteAction extends ActionSpec {
	/**
	 * Returns the value of the '<em><b>Goal Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Goal Value</em>' attribute.
	 * @see #setGoalValue(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getAbsoluteAction_GoalValue()
	 * @model required="true"
	 * @generated
	 */
	int getGoalValue();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.AbsoluteAction#getGoalValue <em>Goal Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Goal Value</em>' attribute.
	 * @see #getGoalValue()
	 * @generated
	 */
	void setGoalValue(int value);

} // AbsoluteAction
