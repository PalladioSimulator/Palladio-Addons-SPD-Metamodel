/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.palladiosimulator.elasticity.ElasticityFactory;
import org.palladiosimulator.elasticity.ElasticityPackage;
import org.palladiosimulator.elasticity.ElasticityViewpoint;

import org.palladiosimulator.elasticity.actions.ActionsPackage;

import org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl;

import org.palladiosimulator.elasticity.constraints.ConstraintsPackage;

import org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl;

import org.palladiosimulator.elasticity.core.CorePackage;

import org.palladiosimulator.elasticity.core.impl.CorePackageImpl;

import org.palladiosimulator.elasticity.learning.LearningPackage;

import org.palladiosimulator.elasticity.learning.impl.LearningPackageImpl;

import org.palladiosimulator.elasticity.observations.ObservationsPackage;

import org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl;

import org.palladiosimulator.elasticity.reactive.ReactivePackage;

import org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl;

import org.palladiosimulator.elasticity.scalable.ScalablePackage;

import org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl;

import org.palladiosimulator.elasticity.util.ElasticityValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ElasticityPackageImpl extends EPackageImpl implements ElasticityPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass elasticityViewpointEClass = null;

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
	 * @see org.palladiosimulator.elasticity.ElasticityPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ElasticityPackageImpl() {
		super(eNS_URI, ElasticityFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link ElasticityPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ElasticityPackage init() {
		if (isInited)
			return (ElasticityPackage) EPackage.Registry.INSTANCE.getEPackage(ElasticityPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredElasticityPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ElasticityPackageImpl theElasticityPackage = registeredElasticityPackage instanceof ElasticityPackageImpl
				? (ElasticityPackageImpl) registeredElasticityPackage
				: new ElasticityPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		EcorePackage.eINSTANCE.eClass();

		// Obtain or create and register interdependencies
		Object registeredPackage = EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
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
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(ObservationsPackage.eNS_URI);
		ObservationsPackageImpl theObservationsPackage = (ObservationsPackageImpl) (registeredPackage instanceof ObservationsPackageImpl
				? registeredPackage
				: ObservationsPackage.eINSTANCE);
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
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		theScalablePackage.createPackageContents();
		thePoliciesPackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theObservationsPackage.createPackageContents();
		theActionsPackage.createPackageContents();
		theLearningPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		theScalablePackage.initializePackageContents();
		thePoliciesPackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theObservationsPackage.initializePackageContents();
		theActionsPackage.initializePackageContents();
		theLearningPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theElasticityPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return ElasticityValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theElasticityPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ElasticityPackage.eNS_URI, theElasticityPackage);
		return theElasticityPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getElasticityViewpoint() {
		return elasticityViewpointEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityViewpoint_ScalableArchitecture() {
		return (EReference) elasticityViewpointEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityViewpoint_PolicySet() {
		return (EReference) elasticityViewpointEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElasticityViewpoint_LocalCatalog() {
		return (EReference) elasticityViewpointEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ElasticityFactory getElasticityFactory() {
		return (ElasticityFactory) getEFactoryInstance();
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
		elasticityViewpointEClass = createEClass(ELASTICITY_VIEWPOINT);
		createEReference(elasticityViewpointEClass, ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE);
		createEReference(elasticityViewpointEClass, ELASTICITY_VIEWPOINT__POLICY_SET);
		createEReference(elasticityViewpointEClass, ELASTICITY_VIEWPOINT__LOCAL_CATALOG);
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

		// Obtain other dependent packages
		CorePackage theCorePackage = (CorePackage) EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
		ScalablePackage theScalablePackage = (ScalablePackage) EPackage.Registry.INSTANCE
				.getEPackage(ScalablePackage.eNS_URI);
		PoliciesPackage thePoliciesPackage = (PoliciesPackage) EPackage.Registry.INSTANCE
				.getEPackage(PoliciesPackage.eNS_URI);
		ReactivePackage theReactivePackage = (ReactivePackage) EPackage.Registry.INSTANCE
				.getEPackage(ReactivePackage.eNS_URI);
		ObservationsPackage theObservationsPackage = (ObservationsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ObservationsPackage.eNS_URI);
		ActionsPackage theActionsPackage = (ActionsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ActionsPackage.eNS_URI);
		LearningPackage theLearningPackage = (LearningPackage) EPackage.Registry.INSTANCE
				.getEPackage(LearningPackage.eNS_URI);
		ConstraintsPackage theConstraintsPackage = (ConstraintsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ConstraintsPackage.eNS_URI);

		// Add subpackages
		getESubpackages().add(theCorePackage);
		getESubpackages().add(theScalablePackage);
		getESubpackages().add(thePoliciesPackage);
		getESubpackages().add(theReactivePackage);
		getESubpackages().add(theObservationsPackage);
		getESubpackages().add(theActionsPackage);
		getESubpackages().add(theLearningPackage);
		getESubpackages().add(theConstraintsPackage);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		elasticityViewpointEClass.getESuperTypes().add(theCorePackage.getNamedEntity());

		// Initialize classes and features; add operations and parameters
		initEClass(elasticityViewpointEClass, ElasticityViewpoint.class, "ElasticityViewpoint", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getElasticityViewpoint_ScalableArchitecture(), theScalablePackage.getScalableArchitecture(),
				null, "scalableArchitecture", null, 1, 1, ElasticityViewpoint.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getElasticityViewpoint_PolicySet(), thePoliciesPackage.getElasticityPolicySet(), null,
				"policySet", null, 1, 1, ElasticityViewpoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getElasticityViewpoint_LocalCatalog(), theScalablePackage.getPatternCatalog(), null,
				"localCatalog", null, 0, 1, ElasticityViewpoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(elasticityViewpointEClass, source, new String[] { "constraints", "hasGroups hasPolicies" });
	}

} //ElasticityPackageImpl
