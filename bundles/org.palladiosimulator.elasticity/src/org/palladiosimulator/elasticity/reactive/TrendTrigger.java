/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive;

import org.palladiosimulator.elasticity.observations.ObservationSpec;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Trend Trigger</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getObservation <em>Observation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getTrend <em>Trend</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getTrendTrigger()
 * @model
 * @generated
 */
public interface TrendTrigger extends TriggerExpression {
	/**
	 * Returns the value of the '<em><b>Observation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Observation</em>' containment reference.
	 * @see #setObservation(ObservationSpec)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getTrendTrigger_Observation()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ObservationSpec getObservation();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getObservation <em>Observation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Observation</em>' containment reference.
	 * @see #getObservation()
	 * @generated
	 */
	void setObservation(ObservationSpec value);

	/**
	 * Returns the value of the '<em><b>Trend</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.reactive.TrendPattern}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trend</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.TrendPattern
	 * @see #setTrend(TrendPattern)
	 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage#getTrendTrigger_Trend()
	 * @model required="true"
	 * @generated
	 */
	TrendPattern getTrend();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getTrend <em>Trend</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Trend</em>' attribute.
	 * @see org.palladiosimulator.elasticity.reactive.TrendPattern
	 * @see #getTrend()
	 * @generated
	 */
	void setTrend(TrendPattern value);

} // TrendTrigger
