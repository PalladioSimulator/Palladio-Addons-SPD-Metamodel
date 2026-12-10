/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Weighted Multi Objective Reward</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getSloWeight <em>Slo Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getCostWeight <em>Cost Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getOscillationPenaltyWeight <em>Oscillation Penalty Weight</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getTargetResponseTime <em>Target Response Time</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getWeightedMultiObjectiveReward()
 * @model
 * @generated
 */
public interface WeightedMultiObjectiveReward extends RewardSpec {
	/**
	 * Returns the value of the '<em><b>Slo Weight</b></em>' attribute.
	 * The default value is <code>"1.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Slo Weight</em>' attribute.
	 * @see #setSloWeight(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getWeightedMultiObjectiveReward_SloWeight()
	 * @model default="1.0"
	 * @generated
	 */
	double getSloWeight();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getSloWeight <em>Slo Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Slo Weight</em>' attribute.
	 * @see #getSloWeight()
	 * @generated
	 */
	void setSloWeight(double value);

	/**
	 * Returns the value of the '<em><b>Cost Weight</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cost Weight</em>' attribute.
	 * @see #setCostWeight(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getWeightedMultiObjectiveReward_CostWeight()
	 * @model default="0.0"
	 * @generated
	 */
	double getCostWeight();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getCostWeight <em>Cost Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cost Weight</em>' attribute.
	 * @see #getCostWeight()
	 * @generated
	 */
	void setCostWeight(double value);

	/**
	 * Returns the value of the '<em><b>Oscillation Penalty Weight</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Oscillation Penalty Weight</em>' attribute.
	 * @see #setOscillationPenaltyWeight(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getWeightedMultiObjectiveReward_OscillationPenaltyWeight()
	 * @model default="0.0"
	 * @generated
	 */
	double getOscillationPenaltyWeight();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getOscillationPenaltyWeight <em>Oscillation Penalty Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Oscillation Penalty Weight</em>' attribute.
	 * @see #getOscillationPenaltyWeight()
	 * @generated
	 */
	void setOscillationPenaltyWeight(double value);

	/**
	 * Returns the value of the '<em><b>Target Response Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Response Time</em>' attribute.
	 * @see #setTargetResponseTime(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getWeightedMultiObjectiveReward_TargetResponseTime()
	 * @model
	 * @generated
	 */
	double getTargetResponseTime();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward#getTargetResponseTime <em>Target Response Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Response Time</em>' attribute.
	 * @see #getTargetResponseTime()
	 * @generated
	 */
	void setTargetResponseTime(double value);

} // WeightedMultiObjectiveReward
