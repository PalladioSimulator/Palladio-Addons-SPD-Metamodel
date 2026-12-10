/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.constraints.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.palladiosimulator.elasticity.constraints.*;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.constraints.ConstraintsPackage
 * @generated
 */
public class ConstraintsSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ConstraintsPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ConstraintsSwitch() {
		if (modelPackage == null) {
			modelPackage = ConstraintsPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
		case ConstraintsPackage.ABSTRACT_CONSTRAINT: {
			AbstractConstraint abstractConstraint = (AbstractConstraint) theEObject;
			T result = caseAbstractConstraint(abstractConstraint);
			if (result == null)
				result = caseNamedEntity(abstractConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.POLICY_CONSTRAINT: {
			PolicyConstraint policyConstraint = (PolicyConstraint) theEObject;
			T result = casePolicyConstraint(policyConstraint);
			if (result == null)
				result = caseAbstractConstraint(policyConstraint);
			if (result == null)
				result = caseNamedEntity(policyConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.GROUP_CONSTRAINT: {
			GroupConstraint groupConstraint = (GroupConstraint) theEObject;
			T result = caseGroupConstraint(groupConstraint);
			if (result == null)
				result = caseAbstractConstraint(groupConstraint);
			if (result == null)
				result = caseNamedEntity(groupConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.COOLDOWN_CONSTRAINT: {
			CooldownConstraint cooldownConstraint = (CooldownConstraint) theEObject;
			T result = caseCooldownConstraint(cooldownConstraint);
			if (result == null)
				result = casePolicyConstraint(cooldownConstraint);
			if (result == null)
				result = caseAbstractConstraint(cooldownConstraint);
			if (result == null)
				result = caseNamedEntity(cooldownConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.INTERVAL_CONSTRAINT: {
			IntervalConstraint intervalConstraint = (IntervalConstraint) theEObject;
			T result = caseIntervalConstraint(intervalConstraint);
			if (result == null)
				result = casePolicyConstraint(intervalConstraint);
			if (result == null)
				result = caseAbstractConstraint(intervalConstraint);
			if (result == null)
				result = caseNamedEntity(intervalConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.TARGET_GROUP_SIZE_CONSTRAINT: {
			TargetGroupSizeConstraint targetGroupSizeConstraint = (TargetGroupSizeConstraint) theEObject;
			T result = caseTargetGroupSizeConstraint(targetGroupSizeConstraint);
			if (result == null)
				result = caseGroupConstraint(targetGroupSizeConstraint);
			if (result == null)
				result = caseAbstractConstraint(targetGroupSizeConstraint);
			if (result == null)
				result = caseNamedEntity(targetGroupSizeConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ConstraintsPackage.THRASHING_CONSTRAINT: {
			ThrashingConstraint thrashingConstraint = (ThrashingConstraint) theEObject;
			T result = caseThrashingConstraint(thrashingConstraint);
			if (result == null)
				result = caseGroupConstraint(thrashingConstraint);
			if (result == null)
				result = caseAbstractConstraint(thrashingConstraint);
			if (result == null)
				result = caseNamedEntity(thrashingConstraint);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		default:
			return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractConstraint(AbstractConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Policy Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Policy Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePolicyConstraint(PolicyConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Group Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Group Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGroupConstraint(GroupConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cooldown Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cooldown Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCooldownConstraint(CooldownConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Interval Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Interval Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIntervalConstraint(IntervalConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Target Group Size Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Target Group Size Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTargetGroupSizeConstraint(TargetGroupSizeConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Thrashing Constraint</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Thrashing Constraint</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseThrashingConstraint(ThrashingConstraint object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Entity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Entity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedEntity(NamedEntity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //ConstraintsSwitch
