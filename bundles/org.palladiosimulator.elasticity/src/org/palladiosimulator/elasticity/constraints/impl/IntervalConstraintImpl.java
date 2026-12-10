/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.constraints.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.constraints.ConstraintsPackage;
import org.palladiosimulator.elasticity.constraints.IntervalConstraint;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Interval Constraint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl#getOffset <em>Offset</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl#getIntervalDuration <em>Interval Duration</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl#isRepeat <em>Repeat</em>}</li>
 * </ul>
 *
 * @generated
 */
public class IntervalConstraintImpl extends PolicyConstraintImpl implements IntervalConstraint {
	/**
	 * The default value of the '{@link #getOffset() <em>Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOffset()
	 * @generated
	 * @ordered
	 */
	protected static final double OFFSET_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getOffset() <em>Offset</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOffset()
	 * @generated
	 * @ordered
	 */
	protected double offset = OFFSET_EDEFAULT;

	/**
	 * The default value of the '{@link #getIntervalDuration() <em>Interval Duration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervalDuration()
	 * @generated
	 * @ordered
	 */
	protected static final double INTERVAL_DURATION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getIntervalDuration() <em>Interval Duration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervalDuration()
	 * @generated
	 * @ordered
	 */
	protected double intervalDuration = INTERVAL_DURATION_EDEFAULT;

	/**
	 * The default value of the '{@link #isRepeat() <em>Repeat</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRepeat()
	 * @generated
	 * @ordered
	 */
	protected static final boolean REPEAT_EDEFAULT = true;

	/**
	 * The cached value of the '{@link #isRepeat() <em>Repeat</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRepeat()
	 * @generated
	 * @ordered
	 */
	protected boolean repeat = REPEAT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected IntervalConstraintImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ConstraintsPackage.Literals.INTERVAL_CONSTRAINT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getOffset() {
		return offset;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOffset(double newOffset) {
		double oldOffset = offset;
		offset = newOffset;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ConstraintsPackage.INTERVAL_CONSTRAINT__OFFSET,
					oldOffset, offset));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getIntervalDuration() {
		return intervalDuration;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIntervalDuration(double newIntervalDuration) {
		double oldIntervalDuration = intervalDuration;
		intervalDuration = newIntervalDuration;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ConstraintsPackage.INTERVAL_CONSTRAINT__INTERVAL_DURATION, oldIntervalDuration, intervalDuration));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isRepeat() {
		return repeat;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRepeat(boolean newRepeat) {
		boolean oldRepeat = repeat;
		repeat = newRepeat;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ConstraintsPackage.INTERVAL_CONSTRAINT__REPEAT,
					oldRepeat, repeat));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ConstraintsPackage.INTERVAL_CONSTRAINT__OFFSET:
			return getOffset();
		case ConstraintsPackage.INTERVAL_CONSTRAINT__INTERVAL_DURATION:
			return getIntervalDuration();
		case ConstraintsPackage.INTERVAL_CONSTRAINT__REPEAT:
			return isRepeat();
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
		case ConstraintsPackage.INTERVAL_CONSTRAINT__OFFSET:
			setOffset((Double) newValue);
			return;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__INTERVAL_DURATION:
			setIntervalDuration((Double) newValue);
			return;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__REPEAT:
			setRepeat((Boolean) newValue);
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
		case ConstraintsPackage.INTERVAL_CONSTRAINT__OFFSET:
			setOffset(OFFSET_EDEFAULT);
			return;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__INTERVAL_DURATION:
			setIntervalDuration(INTERVAL_DURATION_EDEFAULT);
			return;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__REPEAT:
			setRepeat(REPEAT_EDEFAULT);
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
		case ConstraintsPackage.INTERVAL_CONSTRAINT__OFFSET:
			return offset != OFFSET_EDEFAULT;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__INTERVAL_DURATION:
			return intervalDuration != INTERVAL_DURATION_EDEFAULT;
		case ConstraintsPackage.INTERVAL_CONSTRAINT__REPEAT:
			return repeat != REPEAT_EDEFAULT;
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
		result.append(" (offset: ");
		result.append(offset);
		result.append(", intervalDuration: ");
		result.append(intervalDuration);
		result.append(", repeat: ");
		result.append(repeat);
		result.append(')');
		return result.toString();
	}

} //IntervalConstraintImpl
