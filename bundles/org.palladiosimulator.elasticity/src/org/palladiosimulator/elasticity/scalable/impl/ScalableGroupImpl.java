/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.palladiosimulator.elasticity.constraints.GroupConstraint;

import org.palladiosimulator.elasticity.core.impl.NamedEntityImpl;

import org.palladiosimulator.elasticity.scalable.CardinalityKind;
import org.palladiosimulator.elasticity.scalable.PatternApplication;
import org.palladiosimulator.elasticity.scalable.ScalableGroup;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Group</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl#getCardinalitySemantics <em>Cardinality Semantics</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl#getPatternApplication <em>Pattern Application</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl#getGroupConstraints <em>Group Constraints</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScalableGroupImpl extends NamedEntityImpl implements ScalableGroup {
	/**
	 * The default value of the '{@link #getCardinalitySemantics() <em>Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCardinalitySemantics()
	 * @generated
	 * @ordered
	 */
	protected static final CardinalityKind CARDINALITY_SEMANTICS_EDEFAULT = CardinalityKind.HOMOGENEOUS_REPLICA;

	/**
	 * The cached value of the '{@link #getCardinalitySemantics() <em>Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCardinalitySemantics()
	 * @generated
	 * @ordered
	 */
	protected CardinalityKind cardinalitySemantics = CARDINALITY_SEMANTICS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getPatternApplication() <em>Pattern Application</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPatternApplication()
	 * @generated
	 * @ordered
	 */
	protected PatternApplication patternApplication;

	/**
	 * The cached value of the '{@link #getGroupConstraints() <em>Group Constraints</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGroupConstraints()
	 * @generated
	 * @ordered
	 */
	protected EList<GroupConstraint> groupConstraints;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ScalableGroupImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ScalablePackage.Literals.SCALABLE_GROUP;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CardinalityKind getCardinalitySemantics() {
		return cardinalitySemantics;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCardinalitySemantics(CardinalityKind newCardinalitySemantics) {
		CardinalityKind oldCardinalitySemantics = cardinalitySemantics;
		cardinalitySemantics = newCardinalitySemantics == null ? CARDINALITY_SEMANTICS_EDEFAULT
				: newCardinalitySemantics;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.SCALABLE_GROUP__CARDINALITY_SEMANTICS,
					oldCardinalitySemantics, cardinalitySemantics));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternApplication getPatternApplication() {
		return patternApplication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPatternApplication(PatternApplication newPatternApplication,
			NotificationChain msgs) {
		PatternApplication oldPatternApplication = patternApplication;
		patternApplication = newPatternApplication;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION, oldPatternApplication, newPatternApplication);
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
	public void setPatternApplication(PatternApplication newPatternApplication) {
		if (newPatternApplication != patternApplication) {
			NotificationChain msgs = null;
			if (patternApplication != null)
				msgs = ((InternalEObject) patternApplication).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION, null, msgs);
			if (newPatternApplication != null)
				msgs = ((InternalEObject) newPatternApplication).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION, null, msgs);
			msgs = basicSetPatternApplication(newPatternApplication, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION,
					newPatternApplication, newPatternApplication));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<GroupConstraint> getGroupConstraints() {
		if (groupConstraints == null) {
			groupConstraints = new EObjectContainmentEList<GroupConstraint>(GroupConstraint.class, this,
					ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS);
		}
		return groupConstraints;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION:
			return basicSetPatternApplication(null, msgs);
		case ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS:
			return ((InternalEList<?>) getGroupConstraints()).basicRemove(otherEnd, msgs);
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
		case ScalablePackage.SCALABLE_GROUP__CARDINALITY_SEMANTICS:
			return getCardinalitySemantics();
		case ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION:
			return getPatternApplication();
		case ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS:
			return getGroupConstraints();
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
		case ScalablePackage.SCALABLE_GROUP__CARDINALITY_SEMANTICS:
			setCardinalitySemantics((CardinalityKind) newValue);
			return;
		case ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION:
			setPatternApplication((PatternApplication) newValue);
			return;
		case ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS:
			getGroupConstraints().clear();
			getGroupConstraints().addAll((Collection<? extends GroupConstraint>) newValue);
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
		case ScalablePackage.SCALABLE_GROUP__CARDINALITY_SEMANTICS:
			setCardinalitySemantics(CARDINALITY_SEMANTICS_EDEFAULT);
			return;
		case ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION:
			setPatternApplication((PatternApplication) null);
			return;
		case ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS:
			getGroupConstraints().clear();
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
		case ScalablePackage.SCALABLE_GROUP__CARDINALITY_SEMANTICS:
			return cardinalitySemantics != CARDINALITY_SEMANTICS_EDEFAULT;
		case ScalablePackage.SCALABLE_GROUP__PATTERN_APPLICATION:
			return patternApplication != null;
		case ScalablePackage.SCALABLE_GROUP__GROUP_CONSTRAINTS:
			return groupConstraints != null && !groupConstraints.isEmpty();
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
		result.append(" (cardinalitySemantics: ");
		result.append(cardinalitySemantics);
		result.append(')');
		return result.toString();
	}

} //ScalableGroupImpl
