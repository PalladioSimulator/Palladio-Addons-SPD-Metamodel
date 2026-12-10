/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;
import org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Weighted Multi Objective Reward</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl#getSloWeight <em>Slo Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl#getCostWeight <em>Cost Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl#getOscillationPenaltyWeight <em>Oscillation Penalty Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.impl.WeightedMultiObjectiveRewardImpl#getTargetResponseTime <em>Target Response Time</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WeightedMultiObjectiveRewardImpl extends RewardSpecImpl implements WeightedMultiObjectiveReward {
	/**
	 * The default value of the '{@link #getSloWeight() <em>Slo Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSloWeight()
	 * @generated
	 * @ordered
	 */
	protected static final double SLO_WEIGHT_EDEFAULT = 1.0;

	/**
	 * The cached value of the '{@link #getSloWeight() <em>Slo Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSloWeight()
	 * @generated
	 * @ordered
	 */
	protected double sloWeight = SLO_WEIGHT_EDEFAULT;

	/**
	 * The default value of the '{@link #getCostWeight() <em>Cost Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCostWeight()
	 * @generated
	 * @ordered
	 */
	protected static final double COST_WEIGHT_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getCostWeight() <em>Cost Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCostWeight()
	 * @generated
	 * @ordered
	 */
	protected double costWeight = COST_WEIGHT_EDEFAULT;

	/**
	 * The default value of the '{@link #getOscillationPenaltyWeight() <em>Oscillation Penalty Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOscillationPenaltyWeight()
	 * @generated
	 * @ordered
	 */
	protected static final double OSCILLATION_PENALTY_WEIGHT_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getOscillationPenaltyWeight() <em>Oscillation Penalty Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOscillationPenaltyWeight()
	 * @generated
	 * @ordered
	 */
	protected double oscillationPenaltyWeight = OSCILLATION_PENALTY_WEIGHT_EDEFAULT;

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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeightedMultiObjectiveRewardImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LearningPackage.Literals.WEIGHTED_MULTI_OBJECTIVE_REWARD;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getSloWeight() {
		return sloWeight;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSloWeight(double newSloWeight) {
		double oldSloWeight = sloWeight;
		sloWeight = newSloWeight;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT, oldSloWeight, sloWeight));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCostWeight() {
		return costWeight;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCostWeight(double newCostWeight) {
		double oldCostWeight = costWeight;
		costWeight = newCostWeight;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT, oldCostWeight, costWeight));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getOscillationPenaltyWeight() {
		return oscillationPenaltyWeight;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOscillationPenaltyWeight(double newOscillationPenaltyWeight) {
		double oldOscillationPenaltyWeight = oscillationPenaltyWeight;
		oscillationPenaltyWeight = newOscillationPenaltyWeight;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT,
					oldOscillationPenaltyWeight, oscillationPenaltyWeight));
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
					LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME, oldTargetResponseTime,
					targetResponseTime));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT:
			return getSloWeight();
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT:
			return getCostWeight();
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT:
			return getOscillationPenaltyWeight();
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME:
			return getTargetResponseTime();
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
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT:
			setSloWeight((Double) newValue);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT:
			setCostWeight((Double) newValue);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT:
			setOscillationPenaltyWeight((Double) newValue);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME:
			setTargetResponseTime((Double) newValue);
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
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT:
			setSloWeight(SLO_WEIGHT_EDEFAULT);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT:
			setCostWeight(COST_WEIGHT_EDEFAULT);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT:
			setOscillationPenaltyWeight(OSCILLATION_PENALTY_WEIGHT_EDEFAULT);
			return;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME:
			setTargetResponseTime(TARGET_RESPONSE_TIME_EDEFAULT);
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
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT:
			return sloWeight != SLO_WEIGHT_EDEFAULT;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT:
			return costWeight != COST_WEIGHT_EDEFAULT;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT:
			return oscillationPenaltyWeight != OSCILLATION_PENALTY_WEIGHT_EDEFAULT;
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME:
			return targetResponseTime != TARGET_RESPONSE_TIME_EDEFAULT;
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
		result.append(" (sloWeight: ");
		result.append(sloWeight);
		result.append(", costWeight: ");
		result.append(costWeight);
		result.append(", oscillationPenaltyWeight: ");
		result.append(oscillationPenaltyWeight);
		result.append(", targetResponseTime: ");
		result.append(targetResponseTime);
		result.append(')');
		return result.toString();
	}

} //WeightedMultiObjectiveRewardImpl
