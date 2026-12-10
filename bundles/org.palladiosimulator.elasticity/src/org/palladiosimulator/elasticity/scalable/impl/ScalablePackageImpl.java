/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;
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

import org.palladiosimulator.elasticity.observations.ObservationsPackage;

import org.palladiosimulator.elasticity.observations.impl.ObservationsPackageImpl;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl;

import org.palladiosimulator.elasticity.reactive.ReactivePackage;

import org.palladiosimulator.elasticity.reactive.impl.ReactivePackageImpl;

import org.palladiosimulator.elasticity.scalable.ArchitectureElementKind;
import org.palladiosimulator.elasticity.scalable.CardinalityKind;
import org.palladiosimulator.elasticity.scalable.PatternApplication;
import org.palladiosimulator.elasticity.scalable.PatternCatalog;
import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.RoleFilling;
import org.palladiosimulator.elasticity.scalable.RoleType;
import org.palladiosimulator.elasticity.scalable.ScalableArchitecture;
import org.palladiosimulator.elasticity.scalable.ScalableFactory;
import org.palladiosimulator.elasticity.scalable.ScalableGroup;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

import org.palladiosimulator.elasticity.scalable.util.ScalableValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ScalablePackageImpl extends EPackageImpl implements ScalablePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scalableArchitectureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scalableGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass patternCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass patternDefinitionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass roleTypeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass patternApplicationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass roleFillingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum cardinalityKindEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum architectureElementKindEEnum = null;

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
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ScalablePackageImpl() {
		super(eNS_URI, ScalableFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link ScalablePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ScalablePackage init() {
		if (isInited)
			return (ScalablePackage) EPackage.Registry.INSTANCE.getEPackage(ScalablePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredScalablePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ScalablePackageImpl theScalablePackage = registeredScalablePackage instanceof ScalablePackageImpl
				? (ScalablePackageImpl) registeredScalablePackage
				: new ScalablePackageImpl();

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
		theScalablePackage.createPackageContents();
		theElasticityPackage.createPackageContents();
		theCorePackage.createPackageContents();
		thePoliciesPackage.createPackageContents();
		theReactivePackage.createPackageContents();
		theObservationsPackage.createPackageContents();
		theActionsPackage.createPackageContents();
		theLearningPackage.createPackageContents();
		theConstraintsPackage.createPackageContents();

		// Initialize created meta-data
		theScalablePackage.initializePackageContents();
		theElasticityPackage.initializePackageContents();
		theCorePackage.initializePackageContents();
		thePoliciesPackage.initializePackageContents();
		theReactivePackage.initializePackageContents();
		theObservationsPackage.initializePackageContents();
		theActionsPackage.initializePackageContents();
		theLearningPackage.initializePackageContents();
		theConstraintsPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theScalablePackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return ScalableValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theScalablePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ScalablePackage.eNS_URI, theScalablePackage);
		return theScalablePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getScalableArchitecture() {
		return scalableArchitectureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getScalableArchitecture_Groups() {
		return (EReference) scalableArchitectureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getScalableGroup() {
		return scalableGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getScalableGroup_CardinalitySemantics() {
		return (EAttribute) scalableGroupEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getScalableGroup_PatternApplication() {
		return (EReference) scalableGroupEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getScalableGroup_GroupConstraints() {
		return (EReference) scalableGroupEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPatternCatalog() {
		return patternCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPatternCatalog_Definitions() {
		return (EReference) patternCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPatternDefinition() {
		return patternDefinitionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPatternDefinition_PatternId() {
		return (EAttribute) patternDefinitionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPatternDefinition_DefaultCardinalitySemantics() {
		return (EAttribute) patternDefinitionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPatternDefinition_SpecRef() {
		return (EAttribute) patternDefinitionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPatternDefinition_Roles() {
		return (EReference) patternDefinitionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRoleType() {
		return roleTypeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRoleType_Name() {
		return (EAttribute) roleTypeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRoleType_ElementKind() {
		return (EAttribute) roleTypeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRoleType_Required() {
		return (EAttribute) roleTypeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPatternApplication() {
		return patternApplicationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPatternApplication_Definition() {
		return (EReference) patternApplicationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPatternApplication_RoleFillings() {
		return (EReference) patternApplicationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRoleFilling() {
		return roleFillingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRoleFilling_Role() {
		return (EReference) roleFillingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRoleFilling_ElementRef() {
		return (EAttribute) roleFillingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRoleFilling_ElementKind() {
		return (EAttribute) roleFillingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getCardinalityKind() {
		return cardinalityKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getArchitectureElementKind() {
		return architectureElementKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalableFactory getScalableFactory() {
		return (ScalableFactory) getEFactoryInstance();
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
		scalableArchitectureEClass = createEClass(SCALABLE_ARCHITECTURE);
		createEReference(scalableArchitectureEClass, SCALABLE_ARCHITECTURE__GROUPS);

		scalableGroupEClass = createEClass(SCALABLE_GROUP);
		createEAttribute(scalableGroupEClass, SCALABLE_GROUP__CARDINALITY_SEMANTICS);
		createEReference(scalableGroupEClass, SCALABLE_GROUP__PATTERN_APPLICATION);
		createEReference(scalableGroupEClass, SCALABLE_GROUP__GROUP_CONSTRAINTS);

		patternCatalogEClass = createEClass(PATTERN_CATALOG);
		createEReference(patternCatalogEClass, PATTERN_CATALOG__DEFINITIONS);

		patternDefinitionEClass = createEClass(PATTERN_DEFINITION);
		createEAttribute(patternDefinitionEClass, PATTERN_DEFINITION__PATTERN_ID);
		createEAttribute(patternDefinitionEClass, PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS);
		createEAttribute(patternDefinitionEClass, PATTERN_DEFINITION__SPEC_REF);
		createEReference(patternDefinitionEClass, PATTERN_DEFINITION__ROLES);

		roleTypeEClass = createEClass(ROLE_TYPE);
		createEAttribute(roleTypeEClass, ROLE_TYPE__NAME);
		createEAttribute(roleTypeEClass, ROLE_TYPE__ELEMENT_KIND);
		createEAttribute(roleTypeEClass, ROLE_TYPE__REQUIRED);

		patternApplicationEClass = createEClass(PATTERN_APPLICATION);
		createEReference(patternApplicationEClass, PATTERN_APPLICATION__DEFINITION);
		createEReference(patternApplicationEClass, PATTERN_APPLICATION__ROLE_FILLINGS);

		roleFillingEClass = createEClass(ROLE_FILLING);
		createEReference(roleFillingEClass, ROLE_FILLING__ROLE);
		createEAttribute(roleFillingEClass, ROLE_FILLING__ELEMENT_REF);
		createEAttribute(roleFillingEClass, ROLE_FILLING__ELEMENT_KIND);

		// Create enums
		cardinalityKindEEnum = createEEnum(CARDINALITY_KIND);
		architectureElementKindEEnum = createEEnum(ARCHITECTURE_ELEMENT_KIND);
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
		ConstraintsPackage theConstraintsPackage = (ConstraintsPackage) EPackage.Registry.INSTANCE
				.getEPackage(ConstraintsPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		scalableArchitectureEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		scalableGroupEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		patternCatalogEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		patternDefinitionEClass.getESuperTypes().add(theCorePackage.getNamedEntity());
		roleTypeEClass.getESuperTypes().add(theCorePackage.getNamedEntity());

		// Initialize classes and features; add operations and parameters
		initEClass(scalableArchitectureEClass, ScalableArchitecture.class, "ScalableArchitecture", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getScalableArchitecture_Groups(), this.getScalableGroup(), null, "groups", null, 1, -1,
				ScalableArchitecture.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(scalableGroupEClass, ScalableGroup.class, "ScalableGroup", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getScalableGroup_CardinalitySemantics(), this.getCardinalityKind(), "cardinalitySemantics",
				"HOMOGENEOUS_REPLICA", 1, 1, ScalableGroup.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScalableGroup_PatternApplication(), this.getPatternApplication(), null, "patternApplication",
				null, 1, 1, ScalableGroup.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScalableGroup_GroupConstraints(), theConstraintsPackage.getGroupConstraint(), null,
				"groupConstraints", null, 0, -1, ScalableGroup.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(patternCatalogEClass, PatternCatalog.class, "PatternCatalog", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPatternCatalog_Definitions(), this.getPatternDefinition(), null, "definitions", null, 0, -1,
				PatternCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(patternDefinitionEClass, PatternDefinition.class, "PatternDefinition", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPatternDefinition_PatternId(), ecorePackage.getEString(), "patternId", null, 1, 1,
				PatternDefinition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getPatternDefinition_DefaultCardinalitySemantics(), this.getCardinalityKind(),
				"defaultCardinalitySemantics", "HOMOGENEOUS_REPLICA", 0, 1, PatternDefinition.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPatternDefinition_SpecRef(), ecorePackage.getEString(), "specRef", null, 0, 1,
				PatternDefinition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getPatternDefinition_Roles(), this.getRoleType(), null, "roles", null, 0, -1,
				PatternDefinition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(roleTypeEClass, RoleType.class, "RoleType", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRoleType_Name(), ecorePackage.getEString(), "name", null, 1, 1, RoleType.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRoleType_ElementKind(), this.getArchitectureElementKind(), "elementKind", null, 0, 1,
				RoleType.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRoleType_Required(), ecorePackage.getEBoolean(), "required", "true", 0, 1, RoleType.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(patternApplicationEClass, PatternApplication.class, "PatternApplication", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPatternApplication_Definition(), this.getPatternDefinition(), null, "definition", null, 1, 1,
				PatternApplication.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPatternApplication_RoleFillings(), this.getRoleFilling(), null, "roleFillings", null, 0, -1,
				PatternApplication.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(roleFillingEClass, RoleFilling.class, "RoleFilling", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRoleFilling_Role(), this.getRoleType(), null, "role", null, 1, 1, RoleFilling.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRoleFilling_ElementRef(), ecorePackage.getEString(), "elementRef", null, 1, 1,
				RoleFilling.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRoleFilling_ElementKind(), this.getArchitectureElementKind(), "elementKind", null, 0, 1,
				RoleFilling.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(cardinalityKindEEnum, CardinalityKind.class, "CardinalityKind");
		addEEnumLiteral(cardinalityKindEEnum, CardinalityKind.HOMOGENEOUS_REPLICA);
		addEEnumLiteral(cardinalityKindEEnum, CardinalityKind.INFRASTRUCTURE_POOL);
		addEEnumLiteral(cardinalityKindEEnum, CardinalityKind.CONSUMER_POOL);
		addEEnumLiteral(cardinalityKindEEnum, CardinalityKind.CUSTOM);

		initEEnum(architectureElementKindEEnum, ArchitectureElementKind.class, "ArchitectureElementKind");
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.RESOURCE_CONTAINER);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.RESOURCE_ENVIRONMENT);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.LINKING_RESOURCE);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.ASSEMBLY_CONTEXT);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.PASSIVE_RESOURCE);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.USAGE_SCENARIO);
		addEEnumLiteral(architectureElementKindEEnum, ArchitectureElementKind.CUSTOM);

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
		addAnnotation(scalableGroupEClass, source, new String[] { "constraints", "applicationRequired" });
		addAnnotation(patternDefinitionEClass, source, new String[] { "constraints", "patternIdSet" });
		addAnnotation(patternApplicationEClass, source, new String[] { "constraints", "definitionSet" });
		addAnnotation(roleFillingEClass, source, new String[] { "constraints", "roleSet elementRefSet" });
	}

} //ScalablePackageImpl
