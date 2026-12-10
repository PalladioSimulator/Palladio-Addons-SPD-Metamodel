/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;
import org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward;

import org.palladiosimulator.elasticity.observations.AggregationMethod;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Response Time Target Reward</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl#getTargetResponseTime <em>Target Response Time</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl#getOperationSignatureRef <em>Operation Signature Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.ResponseTimeTargetRewardImpl#getAggregation <em>Aggregation</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResponseTimeTargetRewardImpl extends RewardSpecImpl implements ResponseTimeTargetReward {
	/**
	 * The default value of the '{@link #getTargetResponseTime() <em>Target Response Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetResponseTime()
	 * @generated
	 * @ordered
	 */
	protected static final double TARGET_RESPONSE_TIME_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getTargetResponseTime() <em>Target Response Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetResponseTime()
	 * @generated
	 * @ordered
	 */
	protected double targetResponseTime = TARGET_RESPONSE_TIME_EDEFAULT;

	/**
	 * The default value of the '{@link #getOperationSignatureRef() <em>Operation Signature Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperationSignatureRef()
	 * @generated
	 * @ordered
	 */
	protected static final String OPERATION_SIGNATURE_REF_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getOperationSignatureRef() <em>Operation Signature Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperationSignatureRef()
	 * @generated
	 * @ordered
	 */
	protected String operationSignatureRef = OPERATION_SIGNATURE_REF_EDEFAULT;

	/**
	 * The default value of the '{@link #getAggregation() <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAggregation()
	 * @generated
	 * @ordered
	 */
	protected static final AggregationMethod AGGREGATION_EDEFAULT = AggregationMethod.AVERAGE;

	/**
	 * The cached value of the '{@link #getAggregation() <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAggregation()
	 * @generated
	 * @ordered
	 */
	protected AggregationMethod aggregation = AGGREGATION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResponseTimeTargetRewardImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LearningPackage.Literals.RESPONSE_TIME_TARGET_REWARD;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getTargetResponseTime() {
		return targetResponseTime;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetResponseTime(double newTargetResponseTime) {
		double oldTargetResponseTime = targetResponseTime;
		targetResponseTime = newTargetResponseTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME, oldTargetResponseTime,
					targetResponseTime));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getOperationSignatureRef() {
		return operationSignatureRef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOperationSignatureRef(String newOperationSignatureRef) {
		String oldOperationSignatureRef = operationSignatureRef;
		operationSignatureRef = newOperationSignatureRef;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF, oldOperationSignatureRef,
					operationSignatureRef));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AggregationMethod getAggregation() {
		return aggregation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAggregation(AggregationMethod newAggregation) {
		AggregationMethod oldAggregation = aggregation;
		aggregation = newAggregation == null ? AGGREGATION_EDEFAULT : newAggregation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION, oldAggregation, aggregation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME:
			return getTargetResponseTime();
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF:
			return getOperationSignatureRef();
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION:
			return getAggregation();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME:
			setTargetResponseTime((Double) newValue);
			return;
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF:
			setOperationSignatureRef((String) newValue);
			return;
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION:
			setAggregation((AggregationMethod) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME:
			setTargetResponseTime(TARGET_RESPONSE_TIME_EDEFAULT);
			return;
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF:
			setOperationSignatureRef(OPERATION_SIGNATURE_REF_EDEFAULT);
			return;
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION:
			setAggregation(AGGREGATION_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME:
			return targetResponseTime != TARGET_RESPONSE_TIME_EDEFAULT;
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF:
			return OPERATION_SIGNATURE_REF_EDEFAULT == null ? operationSignatureRef != null
					: !OPERATION_SIGNATURE_REF_EDEFAULT.equals(operationSignatureRef);
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION:
			return aggregation != AGGREGATION_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (targetResponseTime: ");
		result.append(targetResponseTime);
		result.append(", operationSignatureRef: ");
		result.append(operationSignatureRef);
		result.append(", aggregation: ");
		result.append(aggregation);
		result.append(')');
		return result.toString();
	}

} //ResponseTimeTargetRewardImpl
