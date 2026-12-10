/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

import org.palladiosimulator.elasticity.reactive.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.reactive.ReactivePackage
 * @generated
 */
public class ReactiveAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ReactivePackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ReactiveAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = ReactivePackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ReactiveSwitch<Adapter> modelSwitch = new ReactiveSwitch<Adapter>() {
		@Override
		public Adapter caseTriggerExpression(TriggerExpression object) {
			return createTriggerExpressionAdapter();
		}

		@Override
		public Adapter caseComparisonTrigger(ComparisonTrigger object) {
			return createComparisonTriggerAdapter();
		}

		@Override
		public Adapter caseTrendTrigger(TrendTrigger object) {
			return createTrendTriggerAdapter();
		}

		@Override
		public Adapter caseComposedTrigger(ComposedTrigger object) {
			return createComposedTriggerAdapter();
		}

		@Override
		public Adapter caseExpectedValue(ExpectedValue object) {
			return createExpectedValueAdapter();
		}

		@Override
		public Adapter caseExpectedPercentage(ExpectedPercentage object) {
			return createExpectedPercentageAdapter();
		}

		@Override
		public Adapter caseExpectedCount(ExpectedCount object) {
			return createExpectedCountAdapter();
		}

		@Override
		public Adapter caseExpectedTime(ExpectedTime object) {
			return createExpectedTimeAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.TriggerExpression <em>Trigger Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.TriggerExpression
	 * @generated
	 */
	public Adapter createTriggerExpressionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger <em>Comparison Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ComparisonTrigger
	 * @generated
	 */
	public Adapter createComparisonTriggerAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger <em>Trend Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.TrendTrigger
	 * @generated
	 */
	public Adapter createTrendTriggerAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger <em>Composed Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ComposedTrigger
	 * @generated
	 */
	public Adapter createComposedTriggerAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ExpectedValue <em>Expected Value</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedValue
	 * @generated
	 */
	public Adapter createExpectedValueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ExpectedPercentage <em>Expected Percentage</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedPercentage
	 * @generated
	 */
	public Adapter createExpectedPercentageAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ExpectedCount <em>Expected Count</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedCount
	 * @generated
	 */
	public Adapter createExpectedCountAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.reactive.ExpectedTime <em>Expected Time</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedTime
	 * @generated
	 */
	public Adapter createExpectedTimeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //ReactiveAdapterFactory
