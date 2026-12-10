/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.palladiosimulator.elasticity.reactive.*;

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
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage
 * @generated
 */
public class ReactiveSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ReactivePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ReactiveSwitch() {
		if (modelPackage == null) {
			modelPackage = ReactivePackage.eINSTANCE;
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
		case ReactivePackage.TRIGGER_EXPRESSION: {
			TriggerExpression triggerExpression = (TriggerExpression) theEObject;
			T result = caseTriggerExpression(triggerExpression);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.COMPARISON_TRIGGER: {
			ComparisonTrigger comparisonTrigger = (ComparisonTrigger) theEObject;
			T result = caseComparisonTrigger(comparisonTrigger);
			if (result == null)
				result = caseTriggerExpression(comparisonTrigger);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.TREND_TRIGGER: {
			TrendTrigger trendTrigger = (TrendTrigger) theEObject;
			T result = caseTrendTrigger(trendTrigger);
			if (result == null)
				result = caseTriggerExpression(trendTrigger);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.COMPOSED_TRIGGER: {
			ComposedTrigger composedTrigger = (ComposedTrigger) theEObject;
			T result = caseComposedTrigger(composedTrigger);
			if (result == null)
				result = caseTriggerExpression(composedTrigger);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.EXPECTED_VALUE: {
			ExpectedValue expectedValue = (ExpectedValue) theEObject;
			T result = caseExpectedValue(expectedValue);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.EXPECTED_PERCENTAGE: {
			ExpectedPercentage expectedPercentage = (ExpectedPercentage) theEObject;
			T result = caseExpectedPercentage(expectedPercentage);
			if (result == null)
				result = caseExpectedValue(expectedPercentage);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.EXPECTED_COUNT: {
			ExpectedCount expectedCount = (ExpectedCount) theEObject;
			T result = caseExpectedCount(expectedCount);
			if (result == null)
				result = caseExpectedValue(expectedCount);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case ReactivePackage.EXPECTED_TIME: {
			ExpectedTime expectedTime = (ExpectedTime) theEObject;
			T result = caseExpectedTime(expectedTime);
			if (result == null)
				result = caseExpectedValue(expectedTime);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		default:
			return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Trigger Expression</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Trigger Expression</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTriggerExpression(TriggerExpression object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Comparison Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Comparison Trigger</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComparisonTrigger(ComparisonTrigger object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Trend Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Trend Trigger</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTrendTrigger(TrendTrigger object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Composed Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Composed Trigger</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComposedTrigger(ComposedTrigger object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expected Value</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expected Value</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpectedValue(ExpectedValue object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expected Percentage</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expected Percentage</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpectedPercentage(ExpectedPercentage object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expected Count</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expected Count</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpectedCount(ExpectedCount object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expected Time</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expected Time</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpectedTime(ExpectedTime object) {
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

} //ReactiveSwitch
