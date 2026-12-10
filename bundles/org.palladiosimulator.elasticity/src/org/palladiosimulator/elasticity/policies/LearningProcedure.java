/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.actions.ActionSpace;

import org.palladiosimulator.elasticity.learning.LearningAlgorithm;
import org.palladiosimulator.elasticity.learning.LearningHyperParameters;
import org.palladiosimulator.elasticity.learning.RewardSpec;

import org.palladiosimulator.elasticity.observations.ObservationSpec;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Learning Procedure</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * MDP-style controller: observe → choose action in actionSpace → reward → update. Covers Fuzzy Q-Learning / SARSA and future algorithms.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getInterval <em>Interval</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getIntervalOffset <em>Interval Offset</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getObservations <em>Observations</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getActionSpace <em>Action Space</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getReward <em>Reward</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getHyperParameters <em>Hyper Parameters</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getAlgorithm <em>Algorithm</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure()
 * @model
 * @generated
 */
public interface LearningProcedure extends DecisionProcedure {
	/**
	 * Returns the value of the '<em><b>Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interval</em>' attribute.
	 * @see #setInterval(double)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_Interval()
	 * @model required="true"
	 * @generated
	 */
	double getInterval();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getInterval <em>Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interval</em>' attribute.
	 * @see #getInterval()
	 * @generated
	 */
	void setInterval(double value);

	/**
	 * Returns the value of the '<em><b>Interval Offset</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interval Offset</em>' attribute.
	 * @see #setIntervalOffset(double)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_IntervalOffset()
	 * @model default="0.0"
	 * @generated
	 */
	double getIntervalOffset();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getIntervalOffset <em>Interval Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interval Offset</em>' attribute.
	 * @see #getIntervalOffset()
	 * @generated
	 */
	void setIntervalOffset(double value);

	/**
	 * Returns the value of the '<em><b>Observations</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.observations.ObservationSpec}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Observations</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_Observations()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<ObservationSpec> getObservations();

	/**
	 * Returns the value of the '<em><b>Action Space</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Action Space</em>' containment reference.
	 * @see #setActionSpace(ActionSpace)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_ActionSpace()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ActionSpace getActionSpace();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getActionSpace <em>Action Space</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Action Space</em>' containment reference.
	 * @see #getActionSpace()
	 * @generated
	 */
	void setActionSpace(ActionSpace value);

	/**
	 * Returns the value of the '<em><b>Reward</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reward</em>' containment reference.
	 * @see #setReward(RewardSpec)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_Reward()
	 * @model containment="true" required="true"
	 * @generated
	 */
	RewardSpec getReward();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getReward <em>Reward</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reward</em>' containment reference.
	 * @see #getReward()
	 * @generated
	 */
	void setReward(RewardSpec value);

	/**
	 * Returns the value of the '<em><b>Hyper Parameters</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hyper Parameters</em>' containment reference.
	 * @see #setHyperParameters(LearningHyperParameters)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_HyperParameters()
	 * @model containment="true" required="true"
	 * @generated
	 */
	LearningHyperParameters getHyperParameters();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getHyperParameters <em>Hyper Parameters</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hyper Parameters</em>' containment reference.
	 * @see #getHyperParameters()
	 * @generated
	 */
	void setHyperParameters(LearningHyperParameters value);

	/**
	 * Returns the value of the '<em><b>Algorithm</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Algorithm</em>' containment reference.
	 * @see #setAlgorithm(LearningAlgorithm)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getLearningProcedure_Algorithm()
	 * @model containment="true" required="true"
	 * @generated
	 */
	LearningAlgorithm getAlgorithm();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getAlgorithm <em>Algorithm</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Algorithm</em>' containment reference.
	 * @see #getAlgorithm()
	 * @generated
	 */
	void setAlgorithm(LearningAlgorithm value);

} // LearningProcedure
