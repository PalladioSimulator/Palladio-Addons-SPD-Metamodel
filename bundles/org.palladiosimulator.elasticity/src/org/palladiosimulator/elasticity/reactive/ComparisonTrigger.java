/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive;

import org.palladiosimulator.elasticity.observations.ObservationSpec;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Comparison Trigger</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Former SimpleFireOnValue: observation ⋈ expected.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getObservation <em>Observation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getRelationalOperator <em>Relational Operator</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getExpected <em>Expected</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComparisonTrigger()
 * @model
 * @generated
 */
public interface ComparisonTrigger extends TriggerExpression {
	/**
	 * Returns the value of the '<em><b>Observation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Observation</em>' containment reference.
	 * @see #setObservation(ObservationSpec)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComparisonTrigger_Observation()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ObservationSpec getObservation();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getObservation <em>Observation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Observation</em>' containment reference.
	 * @see #getObservation()
	 * @generated
	 */
	void setObservation(ObservationSpec value);

	/**
	 * Returns the value of the '<em><b>Relational Operator</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.reactive.RelationalOperator}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Relational Operator</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.RelationalOperator
	 * @see #setRelationalOperator(RelationalOperator)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComparisonTrigger_RelationalOperator()
	 * @model required="true"
	 * @generated
	 */
	RelationalOperator getRelationalOperator();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getRelationalOperator <em>Relational Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Relational Operator</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.RelationalOperator
	 * @see #getRelationalOperator()
	 * @generated
	 */
	void setRelationalOperator(RelationalOperator value);

	/**
	 * Returns the value of the '<em><b>Expected</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Expected</em>' containment reference.
	 * @see #setExpected(ExpectedValue)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getComparisonTrigger_Expected()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpectedValue getExpected();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getExpected <em>Expected</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Expected</em>' containment reference.
	 * @see #getExpected()
	 * @generated
	 */
	void setExpected(ExpectedValue value);

} // ComparisonTrigger
