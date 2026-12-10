/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.reactive.ReactiveFactory
 * @model kind="package"
 * @generated
 */
public interface ReactivePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "reactive";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Reactive/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "reactive";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ReactivePackage eINSTANCE = org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.TriggerExpressionImpl <em>Trigger Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.TriggerExpressionImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTriggerExpression()
	 * @generated
	 */
	int TRIGGER_EXPRESSION = 0;

	/**
	 * The number of structural features of the '<em>Trigger Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRIGGER_EXPRESSION_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl <em>Comparison Trigger</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getComparisonTrigger()
	 * @generated
	 */
	int COMPARISON_TRIGGER = 1;

	/**
	 * The feature id for the '<em><b>Observation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_TRIGGER__OBSERVATION = TRIGGER_EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Relational Operator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_TRIGGER__RELATIONAL_OPERATOR = TRIGGER_EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Expected</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_TRIGGER__EXPECTED = TRIGGER_EXPRESSION_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Comparison Trigger</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_TRIGGER_FEATURE_COUNT = TRIGGER_EXPRESSION_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl <em>Trend Trigger</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTrendTrigger()
	 * @generated
	 */
	int TREND_TRIGGER = 2;

	/**
	 * The feature id for the '<em><b>Observation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TREND_TRIGGER__OBSERVATION = TRIGGER_EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Trend</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TREND_TRIGGER__TREND = TRIGGER_EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Trend Trigger</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TREND_TRIGGER_FEATURE_COUNT = TRIGGER_EXPRESSION_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ComposedTriggerImpl <em>Composed Trigger</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ComposedTriggerImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getComposedTrigger()
	 * @generated
	 */
	int COMPOSED_TRIGGER = 3;

	/**
	 * The feature id for the '<em><b>Operands</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_TRIGGER__OPERANDS = TRIGGER_EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Logical Operator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_TRIGGER__LOGICAL_OPERATOR = TRIGGER_EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Composed Trigger</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_TRIGGER_FEATURE_COUNT = TRIGGER_EXPRESSION_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedValueImpl <em>Expected Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedValueImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedValue()
	 * @generated
	 */
	int EXPECTED_VALUE = 4;

	/**
	 * The number of structural features of the '<em>Expected Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_VALUE_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedPercentageImpl <em>Expected Percentage</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedPercentageImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedPercentage()
	 * @generated
	 */
	int EXPECTED_PERCENTAGE = 5;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_PERCENTAGE__VALUE = EXPECTED_VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Expected Percentage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_PERCENTAGE_FEATURE_COUNT = EXPECTED_VALUE_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedCountImpl <em>Expected Count</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedCountImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedCount()
	 * @generated
	 */
	int EXPECTED_COUNT = 6;

	/**
	 * The feature id for the '<em><b>Count</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_COUNT__COUNT = EXPECTED_VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Expected Count</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_COUNT_FEATURE_COUNT = EXPECTED_VALUE_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedTimeImpl <em>Expected Time</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedTimeImpl
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedTime()
	 * @generated
	 */
	int EXPECTED_TIME = 7;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_TIME__VALUE = EXPECTED_VALUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Expected Time</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPECTED_TIME_FEATURE_COUNT = EXPECTED_VALUE_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.RelationalOperator <em>Relational Operator</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.RelationalOperator
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getRelationalOperator()
	 * @generated
	 */
	int RELATIONAL_OPERATOR = 8;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.LogicalOperator <em>Logical Operator</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.LogicalOperator
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getLogicalOperator()
	 * @generated
	 */
	int LOGICAL_OPERATOR = 9;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.reactive.TrendPattern <em>Trend Pattern</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.reactive.TrendPattern
	 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTrendPattern()
	 * @generated
	 */
	int TREND_PATTERN = 10;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.TriggerExpression <em>Trigger Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Trigger Expression</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.TriggerExpression
	 * @generated
	 */
	EClass getTriggerExpression();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger <em>Comparison Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Comparison Trigger</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComparisonTrigger
	 * @generated
	 */
	EClass getComparisonTrigger();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getObservation <em>Observation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Observation</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getObservation()
	 * @see #getComparisonTrigger()
	 * @generated
	 */
	EReference getComparisonTrigger_Observation();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getRelationalOperator <em>Relational Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Relational Operator</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getRelationalOperator()
	 * @see #getComparisonTrigger()
	 * @generated
	 */
	EAttribute getComparisonTrigger_RelationalOperator();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getExpected <em>Expected</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expected</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComparisonTrigger#getExpected()
	 * @see #getComparisonTrigger()
	 * @generated
	 */
	EReference getComparisonTrigger_Expected();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger <em>Trend Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Trend Trigger</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.TrendTrigger
	 * @generated
	 */
	EClass getTrendTrigger();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getObservation <em>Observation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Observation</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.TrendTrigger#getObservation()
	 * @see #getTrendTrigger()
	 * @generated
	 */
	EReference getTrendTrigger_Observation();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.TrendTrigger#getTrend <em>Trend</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Trend</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.TrendTrigger#getTrend()
	 * @see #getTrendTrigger()
	 * @generated
	 */
	EAttribute getTrendTrigger_Trend();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger <em>Composed Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composed Trigger</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComposedTrigger
	 * @generated
	 */
	EClass getComposedTrigger();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger#getOperands <em>Operands</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Operands</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComposedTrigger#getOperands()
	 * @see #getComposedTrigger()
	 * @generated
	 */
	EReference getComposedTrigger_Operands();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.ComposedTrigger#getLogicalOperator <em>Logical Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Logical Operator</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ComposedTrigger#getLogicalOperator()
	 * @see #getComposedTrigger()
	 * @generated
	 */
	EAttribute getComposedTrigger_LogicalOperator();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ExpectedValue <em>Expected Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expected Value</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedValue
	 * @generated
	 */
	EClass getExpectedValue();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ExpectedPercentage <em>Expected Percentage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expected Percentage</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedPercentage
	 * @generated
	 */
	EClass getExpectedPercentage();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.ExpectedPercentage#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedPercentage#getValue()
	 * @see #getExpectedPercentage()
	 * @generated
	 */
	EAttribute getExpectedPercentage_Value();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ExpectedCount <em>Expected Count</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expected Count</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedCount
	 * @generated
	 */
	EClass getExpectedCount();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.ExpectedCount#getCount <em>Count</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Count</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedCount#getCount()
	 * @see #getExpectedCount()
	 * @generated
	 */
	EAttribute getExpectedCount_Count();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.reactive.ExpectedTime <em>Expected Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expected Time</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedTime
	 * @generated
	 */
	EClass getExpectedTime();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.reactive.ExpectedTime#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.ExpectedTime#getValue()
	 * @see #getExpectedTime()
	 * @generated
	 */
	EAttribute getExpectedTime_Value();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.reactive.RelationalOperator <em>Relational Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Relational Operator</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.RelationalOperator
	 * @generated
	 */
	EEnum getRelationalOperator();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.reactive.LogicalOperator <em>Logical Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Logical Operator</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.LogicalOperator
	 * @generated
	 */
	EEnum getLogicalOperator();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.reactive.TrendPattern <em>Trend Pattern</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Trend Pattern</em>'.
	 * @see org.palladiosimulator.elasticity.reactive.TrendPattern
	 * @generated
	 */
	EEnum getTrendPattern();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ReactiveFactory getReactiveFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.TriggerExpressionImpl <em>Trigger Expression</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.TriggerExpressionImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTriggerExpression()
		 * @generated
		 */
		EClass TRIGGER_EXPRESSION = eINSTANCE.getTriggerExpression();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl <em>Comparison Trigger</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ComparisonTriggerImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getComparisonTrigger()
		 * @generated
		 */
		EClass COMPARISON_TRIGGER = eINSTANCE.getComparisonTrigger();

		/**
		 * The meta object literal for the '<em><b>Observation</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPARISON_TRIGGER__OBSERVATION = eINSTANCE.getComparisonTrigger_Observation();

		/**
		 * The meta object literal for the '<em><b>Relational Operator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON_TRIGGER__RELATIONAL_OPERATOR = eINSTANCE.getComparisonTrigger_RelationalOperator();

		/**
		 * The meta object literal for the '<em><b>Expected</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPARISON_TRIGGER__EXPECTED = eINSTANCE.getComparisonTrigger_Expected();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl <em>Trend Trigger</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.TrendTriggerImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTrendTrigger()
		 * @generated
		 */
		EClass TREND_TRIGGER = eINSTANCE.getTrendTrigger();

		/**
		 * The meta object literal for the '<em><b>Observation</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TREND_TRIGGER__OBSERVATION = eINSTANCE.getTrendTrigger_Observation();

		/**
		 * The meta object literal for the '<em><b>Trend</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TREND_TRIGGER__TREND = eINSTANCE.getTrendTrigger_Trend();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ComposedTriggerImpl <em>Composed Trigger</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ComposedTriggerImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getComposedTrigger()
		 * @generated
		 */
		EClass COMPOSED_TRIGGER = eINSTANCE.getComposedTrigger();

		/**
		 * The meta object literal for the '<em><b>Operands</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSED_TRIGGER__OPERANDS = eINSTANCE.getComposedTrigger_Operands();

		/**
		 * The meta object literal for the '<em><b>Logical Operator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSED_TRIGGER__LOGICAL_OPERATOR = eINSTANCE.getComposedTrigger_LogicalOperator();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedValueImpl <em>Expected Value</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedValueImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedValue()
		 * @generated
		 */
		EClass EXPECTED_VALUE = eINSTANCE.getExpectedValue();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedPercentageImpl <em>Expected Percentage</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedPercentageImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedPercentage()
		 * @generated
		 */
		EClass EXPECTED_PERCENTAGE = eINSTANCE.getExpectedPercentage();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPECTED_PERCENTAGE__VALUE = eINSTANCE.getExpectedPercentage_Value();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedCountImpl <em>Expected Count</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedCountImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedCount()
		 * @generated
		 */
		EClass EXPECTED_COUNT = eINSTANCE.getExpectedCount();

		/**
		 * The meta object literal for the '<em><b>Count</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPECTED_COUNT__COUNT = eINSTANCE.getExpectedCount_Count();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.impl.ExpectedTimeImpl <em>Expected Time</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.impl.ExpectedTimeImpl
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getExpectedTime()
		 * @generated
		 */
		EClass EXPECTED_TIME = eINSTANCE.getExpectedTime();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPECTED_TIME__VALUE = eINSTANCE.getExpectedTime_Value();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.RelationalOperator <em>Relational Operator</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.RelationalOperator
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getRelationalOperator()
		 * @generated
		 */
		EEnum RELATIONAL_OPERATOR = eINSTANCE.getRelationalOperator();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.LogicalOperator <em>Logical Operator</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.LogicalOperator
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getLogicalOperator()
		 * @generated
		 */
		EEnum LOGICAL_OPERATOR = eINSTANCE.getLogicalOperator();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.reactive.TrendPattern <em>Trend Pattern</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.reactive.TrendPattern
		 * @see org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl#getTrendPattern()
		 * @generated
		 */
		EEnum TREND_PATTERN = eINSTANCE.getTrendPattern();

	}

} //ReactivePackage
