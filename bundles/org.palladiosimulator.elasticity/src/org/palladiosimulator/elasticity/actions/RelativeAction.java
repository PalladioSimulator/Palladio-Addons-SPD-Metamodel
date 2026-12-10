/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Relative Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.actions.RelativeAction#getPercentageGrowthValue <em>Percentage Growth Value</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.actions.RelativeAction#getMinAdjustmentValue <em>Min Adjustment Value</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getRelativeAction()
 * @model
 * @generated
 */
public interface RelativeAction extends ActionSpec {
	/**
	 * Returns the value of the '<em><b>Percentage Growth Value</b></em>' attribute.
	 * The default value is <code>"100"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Percentage Growth Value</em>' attribute.
	 * @see #setPercentageGrowthValue(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getRelativeAction_PercentageGrowthValue()
	 * @model default="100" required="true"
	 * @generated
	 */
	int getPercentageGrowthValue();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.RelativeAction#getPercentageGrowthValue <em>Percentage Growth Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Percentage Growth Value</em>' attribute.
	 * @see #getPercentageGrowthValue()
	 * @generated
	 */
	void setPercentageGrowthValue(int value);

	/**
	 * Returns the value of the '<em><b>Min Adjustment Value</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min Adjustment Value</em>' attribute.
	 * @see #setMinAdjustmentValue(int)
	 * @see org.palladiosimulator.elasticity.actions.ActionsPackage#getRelativeAction_MinAdjustmentValue()
	 * @model default="0"
	 * @generated
	 */
	int getMinAdjustmentValue();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.actions.RelativeAction#getMinAdjustmentValue <em>Min Adjustment Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Adjustment Value</em>' attribute.
	 * @see #getMinAdjustmentValue()
	 * @generated
	 */
	void setMinAdjustmentValue(int value);

} // RelativeAction
