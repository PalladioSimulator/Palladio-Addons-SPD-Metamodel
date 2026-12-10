/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.palladiosimulator.elasticity.ElasticityPackage;

import org.palladiosimulator.elasticity.actions.ActionsPackage;

import org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl;

import org.palladiosimulator.elasticity.constraints.ConstraintsPackage;

import org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl;

import org.palladiosimulator.elasticity.core.CorePackage;

import org.palladiosimulator.elasticity.core.impl.CorePackageImpl;

import org.palladiosimulator.elasticity.impl.ElasticityPackageImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;

import org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl;

import org.palladiosimulator.elasticity.observations.AggregationMethod;
import org.palladiosimulator.elasticity.observations.MetricKind;
import org.palladiosimulator.elasticity.observations.ObservationScopeKind;
import org.palladiosimulator.elasticity.observations.ObservationSpec;
import org.palladiosimulator.elasticity.observations.ObservationsFactory;
import org.palladiosimulator.elasticity.observations.ObservationsPackage;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl;

import org.palladiosimulator.elasticity.reactive.ReactivePackage;

import org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl;

import org.palladiosimulator.elasticity.scalable.ScalablePackage;

import org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ObservationsPackageImpl extends EPackageImpl implements ObservationsPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass observationSpecEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum metricKindEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum aggregationMethodEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum observationScopeKindEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ObservationsPackageImpl() {
		super(eNS_URI, ObservationsFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ObservationsPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ObservationsPackage init() {
		if (isInited)
			return (ObservationsPackage) EPackage.Registry.INSTANCE.getEPackage(ObservationsPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredObservationsPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ObservationsPackageImpl theObservationsPackage = registeredObservationsPackage instanceof ObservationsPackageImpl
				? (ObservationsPackageImpl) registeredObservationsPackage
				: new ObservationsPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		EcorePackage.eINSTANCE.eClass();

		// Obtain or create and register interdependencies
		Object registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ElasticityPackage.eNS_URI);
		ElasticityPackageImpl theElasticityPackage = (ElasticityPackageImpl) (registeredPackage instanceof ElasticityPackageImpl
				? registeredPackage
				: ElasticityPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
		CorePackageImpl theCorePackage = (CorePackageImpl) (registeredPackage instanceof CorePackageImpl
				? registeredPackage
				: CorePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ScalablePackage.eNS_URI);
		ScalablePackageImpl theScalablePackage = (ScalablePackageImpl) (registeredPackage instanceof ScalablePackageImpl
				? registeredPackage
				: ScalablePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(PoliciesPackage.eNS_URI);
		PoliciesPackageImpl thePoliciesPackage = (PoliciesPackageImpl) (registeredPackage instanceof PoliciesPackageImpl
				? registeredPackage
				: PoliciesPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ReactivePackage.eNS_URI);
		ReactivePackageImpl theReactivePackage = (ReactivePackageImpl) (registeredPackage instanceof ReactivePackageImpl
				? registeredPackage
				: ReactivePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ActionsPackage.eNS_URI);
		ActionsPackageImpl theActionsPackage = (ActionsPackageImpl) (registeredPackage instanceof ActionsPackageImpl
				? registeredPackage
				: ActionsPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(LearningPackage.eNS_URI);
		LearningPackageImpl theLearningPackage = (LearningPackageImpl) (registeredPackage instanceof LearningPackageImpl
				? registeredPackage
				: LearningPackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ConstraintsPackage.eNS_URI);
		ConstraintsPackageImpl theConstraintsPackage = (ConstraintsPackageImpl) (registeredPackage instanceof ConstraintsPackageImpl
				? registeredPackage
				: ConstraintsPackage.eINSTANCE);

		// Create package meta-data objects
		theObservationsPackage.createPackageContents();
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		theScalablePackage.createPackageContents();
		thePoliciesPackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theActionsPackage.createPackageContents();
		theLearningPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		theObservationsPackage.initializePackageContents();
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		theScalablePackage.initializePackageContents();
		thePoliciesPackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theActionsPackage.initializePackageContents();
		theLearningPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theObservationsPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ObservationsPackage.eNS_URI, theObservationsPackage);
		return theObservationsPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getObservationSpec() {
		return observationSpecEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_Metric() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_CustomMetricId() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_Scope() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_Aggregation() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_PcmElementRef() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservationSpec_WindowLength() {
		return (EAttribute) observationSpecEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getMetricKind() {
		return metricKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAggregationMethod() {
		return aggregationMethodEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getObservationScopeKind() {
		return observationScopeKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ObservationsFactory getObservationsFactory() {
		return (ObservationsFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		observationSpecEClass = createEClass(OBSERVATION_SPEC);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__METRIC);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__CUSTOM_METRIC_ID);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__SCOPE);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__AGGREGATION);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__PCM_ELEMENT_REF);
		createEAttribute(observationSpecEClass, OBSERVATION_SPEC__WINDOW_LENGTH);

		// Create enums
		metricKindEEnum = createEEnum(METRIC_KIND);
		aggregationMethodEEnum = createEEnum(AGGREGATION_METHOD);
		observationScopeKindEEnum = createEEnum(OBSERVATION_SCOPE_KIND);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes and features; add operations and parameters
		initEClass(observationSpecEClass, ObservationSpec.class, "ObservationSpec", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getObservationSpec_Metric(), this.getMetricKind(), "metric", null, 1, 1, ObservationSpec.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservationSpec_CustomMetricId(), ecorePackage.getEString(), "customMetricId", null, 0, 1,
				ObservationSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservationSpec_Scope(), this.getObservationScopeKind(), "scope", "TARGET_GROUP_AGGREGATE", 0,
				1, ObservationSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservationSpec_Aggregation(), this.getAggregationMethod(), "aggregation", null, 0, 1,
				ObservationSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservationSpec_PcmElementRef(), ecorePackage.getEString(), "pcmElementRef", null, 0, 1,
				ObservationSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservationSpec_WindowLength(), ecorePackage.getEDouble(), "windowLength", null, 0, 1,
				ObservationSpec.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(metricKindEEnum, MetricKind.class, "MetricKind");
		addEEnumLiteral(metricKindEEnum, MetricKind.CPU_UTILIZATION);
		addEEnumLiteral(metricKindEEnum, MetricKind.MEMORY_UTILIZATION);
		addEEnumLiteral(metricKindEEnum, MetricKind.HDD_UTILIZATION);
		addEEnumLiteral(metricKindEEnum, MetricKind.NETWORK_UTILIZATION);
		addEEnumLiteral(metricKindEEnum, MetricKind.TASK_COUNT);
		addEEnumLiteral(metricKindEEnum, MetricKind.NUMBER_OF_ELEMENTS);
		addEEnumLiteral(metricKindEEnum, MetricKind.OPERATION_RESPONSE_TIME);
		addEEnumLiteral(metricKindEEnum, MetricKind.QUEUE_LENGTH);
		addEEnumLiteral(metricKindEEnum, MetricKind.SIMULATION_TIME);
		addEEnumLiteral(metricKindEEnum, MetricKind.CUSTOM);

		initEEnum(aggregationMethodEEnum, AggregationMethod.class, "AggregationMethod");
		addEEnumLiteral(aggregationMethodEEnum, AggregationMethod.AVERAGE);
		addEEnumLiteral(aggregationMethodEEnum, AggregationMethod.MAX);
		addEEnumLiteral(aggregationMethodEEnum, AggregationMethod.MIN);
		addEEnumLiteral(aggregationMethodEEnum, AggregationMethod.MEDIAN);
		addEEnumLiteral(aggregationMethodEEnum, AggregationMethod.SUM);

		initEEnum(observationScopeKindEEnum, ObservationScopeKind.class, "ObservationScopeKind");
		addEEnumLiteral(observationScopeKindEEnum, ObservationScopeKind.TARGET_GROUP_AGGREGATE);
		addEEnumLiteral(observationScopeKindEEnum, ObservationScopeKind.PCM_ELEMENT);
		addEEnumLiteral(observationScopeKindEEnum, ObservationScopeKind.SIMULATION);
	}

} //ObservationsPackageImpl
