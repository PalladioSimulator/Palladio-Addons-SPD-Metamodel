/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Discrete Step Action Space</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMinDelta <em>Min Delta</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMaxDelta <em>Max Delta</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getDiscreteStepActionSpace()
 * @model
 * @generated
 */
public interface DiscreteStepActionSpace extends ActionSpace {
	/**
	 * Returns the value of the '<em><b>Min Delta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min Delta</em>' attribute.
	 * @see #setMinDelta(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getDiscreteStepActionSpace_MinDelta()
	 * @model required="true"
	 * @generated
	 */
	int getMinDelta();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMinDelta <em>Min Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Delta</em>' attribute.
	 * @see #getMinDelta()
	 * @generated
	 */
	void setMinDelta(int value);

	/**
	 * Returns the value of the '<em><b>Max Delta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Delta</em>' attribute.
	 * @see #setMaxDelta(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getDiscreteStepActionSpace_MaxDelta()
	 * @model required="true"
	 * @generated
	 */
	int getMaxDelta();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMaxDelta <em>Max Delta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Delta</em>' attribute.
	 * @see #getMaxDelta()
	 * @generated
	 */
	void setMaxDelta(int value);

} // DiscreteStepActionSpace
