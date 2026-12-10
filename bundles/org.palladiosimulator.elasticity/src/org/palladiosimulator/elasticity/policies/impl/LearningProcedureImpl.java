/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.palladiosimulator.elasticity.actions.ActionSpace;

import org.palladiosimulator.elasticity.learning.LearningAlgorithm;
import org.palladiosimulator.elasticity.learning.LearningHyperParameters;
import org.palladiosimulator.elasticity.learning.RewardSpec;

import org.palladiosimulator.elasticity.observations.ObservationSpec;

import org.palladiosimulator.elasticity.policies.LearningProcedure;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Learning Procedure</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getInterval <em>Interval</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getIntervalOffset <em>Interval Offset</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getObservations <em>Observations</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getActionSpace <em>Action Space</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getReward <em>Reward</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getHyperParameters <em>Hyper Parameters</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl#getAlgorithm <em>Algorithm</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LearningProcedureImpl extends DecisionProcedureImpl implements LearningProcedure {
	/**
	 * The default value of the '{@link #getInterval() <em>Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInterval()
	 * @generated
	 * @ordered
	 */
	protected static final double INTERVAL_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getInterval() <em>Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInterval()
	 * @generated
	 * @ordered
	 */
	protected double interval = INTERVAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getIntervalOffset() <em>Interval Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervalOffset()
	 * @generated
	 * @ordered
	 */
	protected static final double INTERVAL_OFFSET_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getIntervalOffset() <em>Interval Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervalOffset()
	 * @generated
	 * @ordered
	 */
	protected double intervalOffset = INTERVAL_OFFSET_EDEFAULT;

	/**
	 * The cached value of the '{@link #getObservations() <em>Observations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getObservations()
	 * @generated
	 * @ordered
	 */
	protected EList<ObservationSpec> observations;

	/**
	 * The cached value of the '{@link #getActionSpace() <em>Action Space</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActionSpace()
	 * @generated
	 * @ordered
	 */
	protected ActionSpace actionSpace;

	/**
	 * The cached value of the '{@link #getReward() <em>Reward</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReward()
	 * @generated
	 * @ordered
	 */
	protected RewardSpec reward;

	/**
	 * The cached value of the '{@link #getHyperParameters() <em>Hyper Parameters</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHyperParameters()
	 * @generated
	 * @ordered
	 */
	protected LearningHyperParameters hyperParameters;

	/**
	 * The cached value of the '{@link #getAlgorithm() <em>Algorithm</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAlgorithm()
	 * @generated
	 * @ordered
	 */
	protected LearningAlgorithm algorithm;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LearningProcedureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PoliciesPackage.Literals.LEARNING_PROCEDURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getInterval() {
		return interval;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInterval(double newInterval) {
		double oldInterval = interval;
		interval = newInterval;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__INTERVAL,
					oldInterval, interval));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getIntervalOffset() {
		return intervalOffset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIntervalOffset(double newIntervalOffset) {
		double oldIntervalOffset = intervalOffset;
		intervalOffset = newIntervalOffset;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET,
					oldIntervalOffset, intervalOffset));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ObservationSpec> getObservations() {
		if (observations == null) {
			observations = new EObjectContainmentEList<ObservationSpec>(ObservationSpec.class, this,
					PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS);
		}
		return observations;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ActionSpace getActionSpace() {
		return actionSpace;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetActionSpace(ActionSpace newActionSpace, NotificationChain msgs) {
		ActionSpace oldActionSpace = actionSpace;
		actionSpace = newActionSpace;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE, oldActionSpace, newActionSpace);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setActionSpace(ActionSpace newActionSpace) {
		if (newActionSpace != actionSpace) {
			NotificationChain msgs = null;
			if (actionSpace != null)
				msgs = ((InternalEObject) actionSpace).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE, null, msgs);
			if (newActionSpace != null)
				msgs = ((InternalEObject) newActionSpace).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE, null, msgs);
			msgs = basicSetActionSpace(newActionSpace, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE,
					newActionSpace, newActionSpace));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RewardSpec getReward() {
		return reward;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetReward(RewardSpec newReward, NotificationChain msgs) {
		RewardSpec oldReward = reward;
		reward = newReward;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.LEARNING_PROCEDURE__REWARD, oldReward, newReward);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReward(RewardSpec newReward) {
		if (newReward != reward) {
			NotificationChain msgs = null;
			if (reward != null)
				msgs = ((InternalEObject) reward).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__REWARD, null, msgs);
			if (newReward != null)
				msgs = ((InternalEObject) newReward).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__REWARD, null, msgs);
			msgs = basicSetReward(newReward, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__REWARD, newReward,
					newReward));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningHyperParameters getHyperParameters() {
		return hyperParameters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetHyperParameters(LearningHyperParameters newHyperParameters,
			NotificationChain msgs) {
		LearningHyperParameters oldHyperParameters = hyperParameters;
		hyperParameters = newHyperParameters;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS, oldHyperParameters, newHyperParameters);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHyperParameters(LearningHyperParameters newHyperParameters) {
		if (newHyperParameters != hyperParameters) {
			NotificationChain msgs = null;
			if (hyperParameters != null)
				msgs = ((InternalEObject) hyperParameters).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS, null, msgs);
			if (newHyperParameters != null)
				msgs = ((InternalEObject) newHyperParameters).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS, null, msgs);
			msgs = basicSetHyperParameters(newHyperParameters, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS,
					newHyperParameters, newHyperParameters));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LearningAlgorithm getAlgorithm() {
		return algorithm;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetAlgorithm(LearningAlgorithm newAlgorithm, NotificationChain msgs) {
		LearningAlgorithm oldAlgorithm = algorithm;
		algorithm = newAlgorithm;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM, oldAlgorithm, newAlgorithm);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAlgorithm(LearningAlgorithm newAlgorithm) {
		if (newAlgorithm != algorithm) {
			NotificationChain msgs = null;
			if (algorithm != null)
				msgs = ((InternalEObject) algorithm).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM, null, msgs);
			if (newAlgorithm != null)
				msgs = ((InternalEObject) newAlgorithm).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM, null, msgs);
			msgs = basicSetAlgorithm(newAlgorithm, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM,
					newAlgorithm, newAlgorithm));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
			return ((InternalEList<?>) getObservations()).basicRemove(otherEnd, msgs);
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
			return basicSetActionSpace(null, msgs);
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
			return basicSetReward(null, msgs);
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
			return basicSetHyperParameters(null, msgs);
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
			return basicSetAlgorithm(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL:
			return getInterval();
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET:
			return getIntervalOffset();
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
			return getObservations();
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
			return getActionSpace();
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
			return getReward();
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
			return getHyperParameters();
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
			return getAlgorithm();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL:
			setInterval((Double) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET:
			setIntervalOffset((Double) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
			getObservations().clear();
			getObservations().addAll((Collection<? extends ObservationSpec>) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
			setActionSpace((ActionSpace) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
			setReward((RewardSpec) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
			setHyperParameters((LearningHyperParameters) newValue);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
			setAlgorithm((LearningAlgorithm) newValue);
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
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL:
			setInterval(INTERVAL_EDEFAULT);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET:
			setIntervalOffset(INTERVAL_OFFSET_EDEFAULT);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
			getObservations().clear();
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
			setActionSpace((ActionSpace) null);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
			setReward((RewardSpec) null);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
			setHyperParameters((LearningHyperParameters) null);
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
			setAlgorithm((LearningAlgorithm) null);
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
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL:
			return interval != INTERVAL_EDEFAULT;
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET:
			return intervalOffset != INTERVAL_OFFSET_EDEFAULT;
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
			return observations != null && !observations.isEmpty();
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
			return actionSpace != null;
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
			return reward != null;
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
			return hyperParameters != null;
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
			return algorithm != null;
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
		result.append(" (interval: ");
		result.append(interval);
		result.append(", intervalOffset: ");
		result.append(intervalOffset);
		result.append(')');
		return result.toString();
	}

} //LearningProcedureImpl
