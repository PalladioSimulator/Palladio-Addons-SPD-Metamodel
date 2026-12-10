/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;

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
 * @see org.palladiosimulator.elasticity.observations.ObservationsFactory
 * @model kind="package"
 * @generated
 */
public interface ObservationsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "observations";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Observations/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "observations";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ObservationsPackage eINSTANCE = org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl <em>Observation Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl
	 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getObservationSpec()
	 * @generated
	 */
	int OBSERVATION_SPEC = 0;

	/**
	 * The feature id for the '<em><b>Metric</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__METRIC = 0;

	/**
	 * The feature id for the '<em><b>Custom Metric Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__CUSTOM_METRIC_ID = 1;

	/**
	 * The feature id for the '<em><b>Scope</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__SCOPE = 2;

	/**
	 * The feature id for the '<em><b>Aggregation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__AGGREGATION = 3;

	/**
	 * The feature id for the '<em><b>Pcm Element Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__PCM_ELEMENT_REF = 4;

	/**
	 * The feature id for the '<em><b>Window Length</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC__WINDOW_LENGTH = 5;

	/**
	 * The number of structural features of the '<em>Observation Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_SPEC_FEATURE_COUNT = 6;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.observations.MetricKind <em>Metric Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.observations.MetricKind
	 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getMetricKind()
	 * @generated
	 */
	int METRIC_KIND = 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.observations.AggregationMethod <em>Aggregation Method</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getAggregationMethod()
	 * @generated
	 */
	int AGGREGATION_METHOD = 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.observations.ObservationScopeKind <em>Observation Scope Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.observations.ObservationScopeKind
	 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getObservationScopeKind()
	 * @generated
	 */
	int OBSERVATION_SCOPE_KIND = 3;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.observations.ObservationSpec <em>Observation Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Observation Spec</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec
	 * @generated
	 */
	EClass getObservationSpec();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getMetric <em>Metric</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getMetric()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_Metric();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getCustomMetricId <em>Custom Metric Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Custom Metric Id</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getCustomMetricId()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_CustomMetricId();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getScope <em>Scope</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Scope</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getScope()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_Scope();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getAggregation <em>Aggregation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Aggregation</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getAggregation()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_Aggregation();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getPcmElementRef <em>Pcm Element Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pcm Element Ref</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getPcmElementRef()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_PcmElementRef();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.observations.ObservationSpec#getWindowLength <em>Window Length</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Window Length</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationSpec#getWindowLength()
	 * @see #getObservationSpec()
	 * @generated
	 */
	EAttribute getObservationSpec_WindowLength();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.observations.MetricKind <em>Metric Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Metric Kind</em>'.
	 * @see org.palladiosimulator.elasticity.observations.MetricKind
	 * @generated
	 */
	EEnum getMetricKind();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.observations.AggregationMethod <em>Aggregation Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Aggregation Method</em>'.
	 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
	 * @generated
	 */
	EEnum getAggregationMethod();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.observations.ObservationScopeKind <em>Observation Scope Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Observation Scope Kind</em>'.
	 * @see org.palladiosimulator.elasticity.observations.ObservationScopeKind
	 * @generated
	 */
	EEnum getObservationScopeKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ObservationsFactory getObservationsFactory();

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
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl <em>Observation Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl
		 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getObservationSpec()
		 * @generated
		 */
		EClass OBSERVATION_SPEC = eINSTANCE.getObservationSpec();

		/**
		 * The meta object literal for the '<em><b>Metric</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__METRIC = eINSTANCE.getObservationSpec_Metric();

		/**
		 * The meta object literal for the '<em><b>Custom Metric Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__CUSTOM_METRIC_ID = eINSTANCE.getObservationSpec_CustomMetricId();

		/**
		 * The meta object literal for the '<em><b>Scope</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__SCOPE = eINSTANCE.getObservationSpec_Scope();

		/**
		 * The meta object literal for the '<em><b>Aggregation</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__AGGREGATION = eINSTANCE.getObservationSpec_Aggregation();

		/**
		 * The meta object literal for the '<em><b>Pcm Element Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__PCM_ELEMENT_REF = eINSTANCE.getObservationSpec_PcmElementRef();

		/**
		 * The meta object literal for the '<em><b>Window Length</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION_SPEC__WINDOW_LENGTH = eINSTANCE.getObservationSpec_WindowLength();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.observations.MetricKind <em>Metric Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.observations.MetricKind
		 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getMetricKind()
		 * @generated
		 */
		EEnum METRIC_KIND = eINSTANCE.getMetricKind();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.observations.AggregationMethod <em>Aggregation Method</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.observations.AggregationMethod
		 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getAggregationMethod()
		 * @generated
		 */
		EEnum AGGREGATION_METHOD = eINSTANCE.getAggregationMethod();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.observations.ObservationScopeKind <em>Observation Scope Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.observations.ObservationScopeKind
		 * @see org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl#getObservationScopeKind()
		 * @generated
		 */
		EEnum OBSERVATION_SCOPE_KIND = eINSTANCE.getObservationScopeKind();

	}

} //ObservationsPackage
