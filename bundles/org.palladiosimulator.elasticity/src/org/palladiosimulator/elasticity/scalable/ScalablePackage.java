/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.palladiosimulator.elasticity.core.CorePackage;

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
 * @see org.palladiosimulator.elasticity.scalable.ScalableFactory
 * @model kind="package"
 * @generated
 */
public interface ScalablePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "scalable";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Scalable/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "scalable";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ScalablePackage eINSTANCE = org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.ScalableArchitectureImpl <em>Architecture</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalableArchitectureImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getScalableArchitecture()
	 * @generated
	 */
	int SCALABLE_ARCHITECTURE = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_ARCHITECTURE__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_ARCHITECTURE__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Groups</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_ARCHITECTURE__GROUPS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Architecture</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_ARCHITECTURE_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl <em>Group</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getScalableGroup()
	 * @generated
	 */
	int SCALABLE_GROUP = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Cardinality Semantics</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP__CARDINALITY_SEMANTICS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Pattern Application</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP__PATTERN_APPLICATION = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Group Constraints</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP__GROUP_CONSTRAINTS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Group</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCALABLE_GROUP_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternCatalogImpl <em>Pattern Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.PatternCatalogImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternCatalog()
	 * @generated
	 */
	int PATTERN_CATALOG = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_CATALOG__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_CATALOG__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Definitions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_CATALOG__DEFINITIONS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Pattern Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_CATALOG_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl <em>Pattern Definition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternDefinition()
	 * @generated
	 */
	int PATTERN_DEFINITION = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Pattern Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__PATTERN_ID = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Default Cardinality Semantics</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Spec Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__SPEC_REF = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION__ROLES = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Pattern Definition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_DEFINITION_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 4;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl <em>Role Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getRoleType()
	 * @generated
	 */
	int ROLE_TYPE = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE__NAME = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Element Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE__ELEMENT_KIND = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Required</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE__REQUIRED = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Role Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_TYPE_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl <em>Pattern Application</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternApplication()
	 * @generated
	 */
	int PATTERN_APPLICATION = 5;

	/**
	 * The feature id for the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_APPLICATION__DEFINITION = 0;

	/**
	 * The feature id for the '<em><b>Role Fillings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_APPLICATION__ROLE_FILLINGS = 1;

	/**
	 * The number of structural features of the '<em>Pattern Application</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_APPLICATION_FEATURE_COUNT = 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl <em>Role Filling</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getRoleFilling()
	 * @generated
	 */
	int ROLE_FILLING = 6;

	/**
	 * The feature id for the '<em><b>Role</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_FILLING__ROLE = 0;

	/**
	 * The feature id for the '<em><b>Element Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_FILLING__ELEMENT_REF = 1;

	/**
	 * The feature id for the '<em><b>Element Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_FILLING__ELEMENT_KIND = 2;

	/**
	 * The number of structural features of the '<em>Role Filling</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROLE_FILLING_FEATURE_COUNT = 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.CardinalityKind <em>Cardinality Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getCardinalityKind()
	 * @generated
	 */
	int CARDINALITY_KIND = 7;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.scalable.ArchitectureElementKind <em>Architecture Element Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getArchitectureElementKind()
	 * @generated
	 */
	int ARCHITECTURE_ELEMENT_KIND = 8;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.ScalableArchitecture <em>Architecture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Architecture</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableArchitecture
	 * @generated
	 */
	EClass getScalableArchitecture();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.scalable.ScalableArchitecture#getGroups <em>Groups</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Groups</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableArchitecture#getGroups()
	 * @see #getScalableArchitecture()
	 * @generated
	 */
	EReference getScalableArchitecture_Groups();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup <em>Group</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Group</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableGroup
	 * @generated
	 */
	EClass getScalableGroup();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getCardinalitySemantics <em>Cardinality Semantics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cardinality Semantics</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableGroup#getCardinalitySemantics()
	 * @see #getScalableGroup()
	 * @generated
	 */
	EAttribute getScalableGroup_CardinalitySemantics();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getPatternApplication <em>Pattern Application</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Pattern Application</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableGroup#getPatternApplication()
	 * @see #getScalableGroup()
	 * @generated
	 */
	EReference getScalableGroup_PatternApplication();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getGroupConstraints <em>Group Constraints</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Group Constraints</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ScalableGroup#getGroupConstraints()
	 * @see #getScalableGroup()
	 * @generated
	 */
	EReference getScalableGroup_GroupConstraints();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.PatternCatalog <em>Pattern Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pattern Catalog</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternCatalog
	 * @generated
	 */
	EClass getPatternCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.scalable.PatternCatalog#getDefinitions <em>Definitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Definitions</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternCatalog#getDefinitions()
	 * @see #getPatternCatalog()
	 * @generated
	 */
	EReference getPatternCatalog_Definitions();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition <em>Pattern Definition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pattern Definition</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternDefinition
	 * @generated
	 */
	EClass getPatternDefinition();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getPatternId <em>Pattern Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pattern Id</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternDefinition#getPatternId()
	 * @see #getPatternDefinition()
	 * @generated
	 */
	EAttribute getPatternDefinition_PatternId();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getDefaultCardinalitySemantics <em>Default Cardinality Semantics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Default Cardinality Semantics</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternDefinition#getDefaultCardinalitySemantics()
	 * @see #getPatternDefinition()
	 * @generated
	 */
	EAttribute getPatternDefinition_DefaultCardinalitySemantics();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getSpecRef <em>Spec Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Spec Ref</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternDefinition#getSpecRef()
	 * @see #getPatternDefinition()
	 * @generated
	 */
	EAttribute getPatternDefinition_SpecRef();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getRoles <em>Roles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Roles</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternDefinition#getRoles()
	 * @see #getPatternDefinition()
	 * @generated
	 */
	EReference getPatternDefinition_Roles();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.RoleType <em>Role Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Role Type</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleType
	 * @generated
	 */
	EClass getRoleType();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.RoleType#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleType#getName()
	 * @see #getRoleType()
	 * @generated
	 */
	EAttribute getRoleType_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.RoleType#getElementKind <em>Element Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Element Kind</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleType#getElementKind()
	 * @see #getRoleType()
	 * @generated
	 */
	EAttribute getRoleType_ElementKind();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.RoleType#isRequired <em>Required</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Required</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleType#isRequired()
	 * @see #getRoleType()
	 * @generated
	 */
	EAttribute getRoleType_Required();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.PatternApplication <em>Pattern Application</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pattern Application</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternApplication
	 * @generated
	 */
	EClass getPatternApplication();

	/**
	 * Returns the meta object for the reference '{@link org.palladiosimulator.elasticity.scalable.PatternApplication#getDefinition <em>Definition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Definition</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternApplication#getDefinition()
	 * @see #getPatternApplication()
	 * @generated
	 */
	EReference getPatternApplication_Definition();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.scalable.PatternApplication#getRoleFillings <em>Role Fillings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Role Fillings</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.PatternApplication#getRoleFillings()
	 * @see #getPatternApplication()
	 * @generated
	 */
	EReference getPatternApplication_RoleFillings();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.scalable.RoleFilling <em>Role Filling</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Role Filling</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleFilling
	 * @generated
	 */
	EClass getRoleFilling();

	/**
	 * Returns the meta object for the reference '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getRole <em>Role</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Role</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleFilling#getRole()
	 * @see #getRoleFilling()
	 * @generated
	 */
	EReference getRoleFilling_Role();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementRef <em>Element Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Element Ref</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleFilling#getElementRef()
	 * @see #getRoleFilling()
	 * @generated
	 */
	EAttribute getRoleFilling_ElementRef();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.scalable.RoleFilling#getElementKind <em>Element Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Element Kind</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.RoleFilling#getElementKind()
	 * @see #getRoleFilling()
	 * @generated
	 */
	EAttribute getRoleFilling_ElementKind();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.scalable.CardinalityKind <em>Cardinality Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Cardinality Kind</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @generated
	 */
	EEnum getCardinalityKind();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.scalable.ArchitectureElementKind <em>Architecture Element Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Architecture Element Kind</em>'.
	 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
	 * @generated
	 */
	EEnum getArchitectureElementKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ScalableFactory getScalableFactory();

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
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.ScalableArchitectureImpl <em>Architecture</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalableArchitectureImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getScalableArchitecture()
		 * @generated
		 */
		EClass SCALABLE_ARCHITECTURE = eINSTANCE.getScalableArchitecture();

		/**
		 * The meta object literal for the '<em><b>Groups</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCALABLE_ARCHITECTURE__GROUPS = eINSTANCE.getScalableArchitecture_Groups();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl <em>Group</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalableGroupImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getScalableGroup()
		 * @generated
		 */
		EClass SCALABLE_GROUP = eINSTANCE.getScalableGroup();

		/**
		 * The meta object literal for the '<em><b>Cardinality Semantics</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCALABLE_GROUP__CARDINALITY_SEMANTICS = eINSTANCE.getScalableGroup_CardinalitySemantics();

		/**
		 * The meta object literal for the '<em><b>Pattern Application</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCALABLE_GROUP__PATTERN_APPLICATION = eINSTANCE.getScalableGroup_PatternApplication();

		/**
		 * The meta object literal for the '<em><b>Group Constraints</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCALABLE_GROUP__GROUP_CONSTRAINTS = eINSTANCE.getScalableGroup_GroupConstraints();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternCatalogImpl <em>Pattern Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.PatternCatalogImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternCatalog()
		 * @generated
		 */
		EClass PATTERN_CATALOG = eINSTANCE.getPatternCatalog();

		/**
		 * The meta object literal for the '<em><b>Definitions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PATTERN_CATALOG__DEFINITIONS = eINSTANCE.getPatternCatalog_Definitions();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl <em>Pattern Definition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.PatternDefinitionImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternDefinition()
		 * @generated
		 */
		EClass PATTERN_DEFINITION = eINSTANCE.getPatternDefinition();

		/**
		 * The meta object literal for the '<em><b>Pattern Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PATTERN_DEFINITION__PATTERN_ID = eINSTANCE.getPatternDefinition_PatternId();

		/**
		 * The meta object literal for the '<em><b>Default Cardinality Semantics</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS = eINSTANCE
				.getPatternDefinition_DefaultCardinalitySemantics();

		/**
		 * The meta object literal for the '<em><b>Spec Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PATTERN_DEFINITION__SPEC_REF = eINSTANCE.getPatternDefinition_SpecRef();

		/**
		 * The meta object literal for the '<em><b>Roles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PATTERN_DEFINITION__ROLES = eINSTANCE.getPatternDefinition_Roles();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl <em>Role Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.RoleTypeImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getRoleType()
		 * @generated
		 */
		EClass ROLE_TYPE = eINSTANCE.getRoleType();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ROLE_TYPE__NAME = eINSTANCE.getRoleType_Name();

		/**
		 * The meta object literal for the '<em><b>Element Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ROLE_TYPE__ELEMENT_KIND = eINSTANCE.getRoleType_ElementKind();

		/**
		 * The meta object literal for the '<em><b>Required</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ROLE_TYPE__REQUIRED = eINSTANCE.getRoleType_Required();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl <em>Pattern Application</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.PatternApplicationImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getPatternApplication()
		 * @generated
		 */
		EClass PATTERN_APPLICATION = eINSTANCE.getPatternApplication();

		/**
		 * The meta object literal for the '<em><b>Definition</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PATTERN_APPLICATION__DEFINITION = eINSTANCE.getPatternApplication_Definition();

		/**
		 * The meta object literal for the '<em><b>Role Fillings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PATTERN_APPLICATION__ROLE_FILLINGS = eINSTANCE.getPatternApplication_RoleFillings();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl <em>Role Filling</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.impl.RoleFillingImpl
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getRoleFilling()
		 * @generated
		 */
		EClass ROLE_FILLING = eINSTANCE.getRoleFilling();

		/**
		 * The meta object literal for the '<em><b>Role</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ROLE_FILLING__ROLE = eINSTANCE.getRoleFilling_Role();

		/**
		 * The meta object literal for the '<em><b>Element Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ROLE_FILLING__ELEMENT_REF = eINSTANCE.getRoleFilling_ElementRef();

		/**
		 * The meta object literal for the '<em><b>Element Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ROLE_FILLING__ELEMENT_KIND = eINSTANCE.getRoleFilling_ElementKind();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.CardinalityKind <em>Cardinality Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getCardinalityKind()
		 * @generated
		 */
		EEnum CARDINALITY_KIND = eINSTANCE.getCardinalityKind();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.scalable.ArchitectureElementKind <em>Architecture Element Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.scalable.ArchitectureElementKind
		 * @see org.palladiosimulator.elasticity.scalable.impl.ScalablePackageImpl#getArchitectureElementKind()
		 * @generated
		 */
		EEnum ARCHITECTURE_ELEMENT_KIND = eINSTANCE.getArchitectureElementKind();

	}

} //ScalablePackage
