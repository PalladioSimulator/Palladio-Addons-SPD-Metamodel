/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage
 * @generated
 */
public interface ReactiveFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ReactiveFactory eINSTANCE = org.palladiosimulator.elasticity.reactive.impl.ReactiveFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Comparison Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Comparison Trigger</em>'.
	 * @generated
	 */
	ComparisonTrigger createComparisonTrigger();

	/**
	 * Returns a new object of class '<em>Trend Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Trend Trigger</em>'.
	 * @generated
	 */
	TrendTrigger createTrendTrigger();

	/**
	 * Returns a new object of class '<em>Composed Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Composed Trigger</em>'.
	 * @generated
	 */
	ComposedTrigger createComposedTrigger();

	/**
	 * Returns a new object of class '<em>Expected Percentage</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Expected Percentage</em>'.
	 * @generated
	 */
	ExpectedPercentage createExpectedPercentage();

	/**
	 * Returns a new object of class '<em>Expected Count</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Expected Count</em>'.
	 * @generated
	 */
	ExpectedCount createExpectedCount();

	/**
	 * Returns a new object of class '<em>Expected Time</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Expected Time</em>'.
	 * @generated
	 */
	ExpectedTime createExpectedTime();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ReactivePackage getReactivePackage();

} //ReactiveFactory
