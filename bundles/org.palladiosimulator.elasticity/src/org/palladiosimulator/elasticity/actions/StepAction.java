/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Step Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.actions.StepAction#getStepValue <em>Step Value</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getStepAction()
 * @model
 * @generated
 */
public interface StepAction extends ActionSpec {
	/**
	 * Returns the value of the '<em><b>Step Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Step Value</em>' attribute.
	 * @see #setStepValue(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getStepAction_StepValue()
	 * @model required="true"
	 * @generated
	 */
	int getStepValue();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.StepAction#getStepValue <em>Step Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Step Value</em>' attribute.
	 * @see #getStepValue()
	 * @generated
	 */
	void setStepValue(int value);

} // StepAction
