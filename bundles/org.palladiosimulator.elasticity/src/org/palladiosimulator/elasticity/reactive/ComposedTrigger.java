/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composed Trigger</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger#getOperands <em>Operands</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger#getLogicalOperator <em>Logical Operator</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComposedTrigger()
 * @model
 * @generated
 */
public interface ComposedTrigger extends TriggerExpression {
	/**
	 * Returns the value of the '<em><b>Operands</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.reactive.TriggerExpression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operands</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComposedTrigger_Operands()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<TriggerExpression> getOperands();

	/**
	 * Returns the value of the '<em><b>Logical Operator</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.reactive.LogicalOperator}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Logical Operator</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.LogicalOperator
	 * @see #setLogicalOperator(LogicalOperator)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComposedTrigger_LogicalOperator()
	 * @model required="true"
	 * @generated
	 */
	LogicalOperator getLogicalOperator();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger#getLogicalOperator <em>Logical Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Logical Operator</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.LogicalOperator
	 * @see #getLogicalOperator()
	 * @generated
	 */
	void setLogicalOperator(LogicalOperator value);

} // ComposedTrigger
