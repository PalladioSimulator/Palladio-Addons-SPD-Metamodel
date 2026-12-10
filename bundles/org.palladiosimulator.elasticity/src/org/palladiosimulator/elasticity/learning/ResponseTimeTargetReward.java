/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning;

import org.palladiosimulator.elasticity.observations.AggregationMethod;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Response Time Target Reward</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Former ResponseTimeSpecification: keep observed RT under a target.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getTargetResponseTime <em>Target Response Time</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getOperationSignatureRef <em>Operation Signature Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getAggregation <em>Aggregation</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getResponseTimeTargetReward()
 * @model
 * @generated
 */
public interface ResponseTimeTargetReward extends RewardSpec {
	/**
	 * Returns the value of the '<em><b>Target Response Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Response Time</em>' attribute.
	 * @see #setTargetResponseTime(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getResponseTimeTargetReward_TargetResponseTime()
	 * @model required="true"
	 * @generated
	 */
	double getTargetResponseTime();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getTargetResponseTime <em>Target Response Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Response Time</em>' attribute.
	 * @see #getTargetResponseTime()
	 * @generated
	 */
	void setTargetResponseTime(double value);

	/**
	 * Returns the value of the '<em><b>Operation Signature Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operation Signature Ref</em>' attribute.
	 * @see #setOperationSignatureRef(String)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getResponseTimeTargetReward_OperationSignatureRef()
	 * @model
	 * @generated
	 */
	String getOperationSignatureRef();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getOperationSignatureRef <em>Operation Signature Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operation Signature Ref</em>' attribute.
	 * @see #getOperationSignatureRef()
	 * @generated
	 */
	void setOperationSignatureRef(String value);

	/**
	 * Returns the value of the '<em><b>Aggregation</b></em>' attribute.
	 * The default value is <code>"AVERAGE"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.observations.AggregationMethod}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Aggregation</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @see #setAggregation(AggregationMethod)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getResponseTimeTargetReward_Aggregation()
	 * @model default="AVERAGE"
	 * @generated
	 */
	AggregationMethod getAggregation();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward#getAggregation <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Aggregation</em>' attribute.
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @see #getAggregation()
	 * @generated
	 */
	void setAggregation(AggregationMethod value);

} // ResponseTimeTargetReward
