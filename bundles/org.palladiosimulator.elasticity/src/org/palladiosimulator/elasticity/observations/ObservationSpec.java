/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Observation Spec</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Replaces the closed Stimulus class hierarchy with metric kind + scope + aggregation. CUSTOM + customMetricId covers extension without new EClasses.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getCustomMetricId <em>Custom Metric Id</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getScope <em>Scope</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getAggregation <em>Aggregation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getPcmElementRef <em>Pcm Element Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getWindowLength <em>Window Length</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec()
 * @model
 * @generated
 */
public interface ObservationSpec extends EObject {
	/**
	 * Returns the value of the '<em><b>Metric</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.observations.MetricKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metric</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.MetricKind
	 * @see #setMetric(MetricKind)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_Metric()
	 * @model required="true"
	 * @generated
	 */
	MetricKind getMetric();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getMetric <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.MetricKind
	 * @see #getMetric()
	 * @generated
	 */
	void setMetric(MetricKind value);

	/**
	 * Returns the value of the '<em><b>Custom Metric Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Custom Metric Id</em>' attribute.
	 * @see #setCustomMetricId(String)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_CustomMetricId()
	 * @model
	 * @generated
	 */
	String getCustomMetricId();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getCustomMetricId <em>Custom Metric Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Custom Metric Id</em>' attribute.
	 * @see #getCustomMetricId()
	 * @generated
	 */
	void setCustomMetricId(String value);

	/**
	 * Returns the value of the '<em><b>Scope</b></em>' attribute.
	 * The default value is <code>"TARGET_GROUP_AGGREGATE"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.observations.ObservationScopeKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scope</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.ObservationScopeKind
	 * @see #setScope(ObservationScopeKind)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_Scope()
	 * @model default="TARGET_GROUP_AGGREGATE"
	 * @generated
	 */
	ObservationScopeKind getScope();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getScope <em>Scope</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scope</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.ObservationScopeKind
	 * @see #getScope()
	 * @generated
	 */
	void setScope(ObservationScopeKind value);

	/**
	 * Returns the value of the '<em><b>Aggregation</b></em>' attribute.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.observations.AggregationMethod}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Aggregation</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @see #setAggregation(AggregationMethod)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_Aggregation()
	 * @model
	 * @generated
	 */
	AggregationMethod getAggregation();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getAggregation <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Aggregation</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @see #getAggregation()
	 * @generated
	 */
	void setAggregation(AggregationMethod value);

	/**
	 * Returns the value of the '<em><b>Pcm Element Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pcm Element Ref</em>' attribute.
	 * @see #setPcmElementRef(String)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_PcmElementRef()
	 * @model
	 * @generated
	 */
	String getPcmElementRef();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getPcmElementRef <em>Pcm Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pcm Element Ref</em>' attribute.
	 * @see #getPcmElementRef()
	 * @generated
	 */
	void setPcmElementRef(String value);

	/**
	 * Returns the value of the '<em><b>Window Length</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Window Length</em>' attribute.
	 * @see #setWindowLength(double)
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getObservationSpec_WindowLength()
	 * @model
	 * @generated
	 */
	double getWindowLength();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getWindowLength <em>Window Length</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Window Length</em>' attribute.
	 * @see #getWindowLength()
	 * @generated
	 */
	void setWindowLength(double value);

} // ObservationSpec
