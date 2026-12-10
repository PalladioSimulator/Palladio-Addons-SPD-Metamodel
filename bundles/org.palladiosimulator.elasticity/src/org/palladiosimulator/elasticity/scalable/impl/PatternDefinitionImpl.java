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

import org.palladiosimulator.elasticity.core.impl.NamedEntityImpl;

import org.palladiosimulator.elasticity.scalable.CardinalityKind;
import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.RoleType;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Pattern Definition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl#getPatternId <em>Pattern Id</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl#getDefaultCardinalitySemantics <em>Default Cardinality Semantics</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl#getSpecRef <em>Spec Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl#getRoles <em>Roles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PatternDefinitionImpl extends NamedEntityImpl implements PatternDefinition {
	/**
	 * The default value of the '{@link #getPatternId() <em>Pattern Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPatternId()
	 * @generated
	 * @ordered
	 */
	protected static final String PATTERN_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPatternId() <em>Pattern Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPatternId()
	 * @generated
	 * @ordered
	 */
	protected String patternId = PATTERN_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getDefaultCardinalitySemantics() <em>Default Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefaultCardinalitySemantics()
	 * @generated
	 * @ordered
	 */
	protected static final CardinalityKind DEFAULT_CARDINALITY_SEMANTICS_EDEFAULT = CardinalityKind.HOMOGENEOUS_REPLICA;

	/**
	 * The cached value of the '{@link #getDefaultCardinalitySemantics() <em>Default Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefaultCardinalitySemantics()
	 * @generated
	 * @ordered
	 */
	protected CardinalityKind defaultCardinalitySemantics = DEFAULT_CARDINALITY_SEMANTICS_EDEFAULT;

	/**
	 * The default value of the '{@link #getSpecRef() <em>Spec Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSpecRef()
	 * @generated
	 * @ordered
	 */
	protected static final String SPEC_REF_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getSpecRef() <em>Spec Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSpecRef()
	 * @generated
	 * @ordered
	 */
	protected String specRef = SPEC_REF_EDEFAULT;

	/**
	 * The cached value of the '{@link #getRoles() <em>Roles</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRoles()
	 * @generated
	 * @ordered
	 */
	protected EList<RoleType> roles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PatternDefinitionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ScalablePackage.Literals.PATTERN_DEFINITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPatternId() {
		return patternId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPatternId(String newPatternId) {
		String oldPatternId = patternId;
		patternId = newPatternId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.PATTERN_DEFINITION__PATTERN_ID,
					oldPatternId, patternId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CardinalityKind getDefaultCardinalitySemantics() {
		return defaultCardinalitySemantics;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDefaultCardinalitySemantics(CardinalityKind newDefaultCardinalitySemantics) {
		CardinalityKind oldDefaultCardinalitySemantics = defaultCardinalitySemantics;
		defaultCardinalitySemantics = newDefaultCardinalitySemantics == null ? DEFAULT_CARDINALITY_SEMANTICS_EDEFAULT
				: newDefaultCardinalitySemantics;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS, oldDefaultCardinalitySemantics,
					defaultCardinalitySemantics));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSpecRef() {
		return specRef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSpecRef(String newSpecRef) {
		String oldSpecRef = specRef;
		specRef = newSpecRef;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ScalablePackage.PATTERN_DEFINITION__SPEC_REF,
					oldSpecRef, specRef));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<RoleType> getRoles() {
		if (roles == null) {
			roles = new EObjectContainmentEList<RoleType>(RoleType.class, this,
					ScalablePackage.PATTERN_DEFINITION__ROLES);
		}
		return roles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
			return ((InternalEList<?>) getRoles()).basicRemove(otherEnd, msgs);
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
		case ScalablePackage.PATTERN_DEFINITION__PATTERN_ID:
			return getPatternId();
		case ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS:
			return getDefaultCardinalitySemantics();
		case ScalablePackage.PATTERN_DEFINITION__SPEC_REF:
			return getSpecRef();
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
			return getRoles();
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
		case ScalablePackage.PATTERN_DEFINITION__PATTERN_ID:
			setPatternId((String) newValue);
			return;
		case ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS:
			setDefaultCardinalitySemantics((CardinalityKind) newValue);
			return;
		case ScalablePackage.PATTERN_DEFINITION__SPEC_REF:
			setSpecRef((String) newValue);
			return;
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
			getRoles().clear();
			getRoles().addAll((Collection<? extends RoleType>) newValue);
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
		case ScalablePackage.PATTERN_DEFINITION__PATTERN_ID:
			setPatternId(PATTERN_ID_EDEFAULT);
			return;
		case ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS:
			setDefaultCardinalitySemantics(DEFAULT_CARDINALITY_SEMANTICS_EDEFAULT);
			return;
		case ScalablePackage.PATTERN_DEFINITION__SPEC_REF:
			setSpecRef(SPEC_REF_EDEFAULT);
			return;
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
			getRoles().clear();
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
		case ScalablePackage.PATTERN_DEFINITION__PATTERN_ID:
			return PATTERN_ID_EDEFAULT == null ? patternId != null : !PATTERN_ID_EDEFAULT.equals(patternId);
		case ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS:
			return defaultCardinalitySemantics != DEFAULT_CARDINALITY_SEMANTICS_EDEFAULT;
		case ScalablePackage.PATTERN_DEFINITION__SPEC_REF:
			return SPEC_REF_EDEFAULT == null ? specRef != null : !SPEC_REF_EDEFAULT.equals(specRef);
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
			return roles != null && !roles.isEmpty();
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
		result.append(" (patternId: ");
		result.append(patternId);
		result.append(", defaultCardinalitySemantics: ");
		result.append(defaultCardinalitySemantics);
		result.append(", specRef: ");
		result.append(specRef);
		result.append(')');
		return result.toString();
	}

} //PatternDefinitionImpl
