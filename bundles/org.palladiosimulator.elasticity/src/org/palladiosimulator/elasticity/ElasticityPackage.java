/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity;

import org.eclipse.emf.ecore.EClass;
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
 * <!-- begin-model-doc -->
 * Elasticity 2.0 — policy language for elastic architectures (SPD successor). Thin architectural attachment: PatternDefinition (RoleTypes in a catalog) vs PatternApplication (RoleFillings). Enactment, analysis completions, and composition contracts live in sidecar pattern specs keyed by patternId — not in Ecore (practical AT-style split).
 * <!-- end-model-doc -->
 * @see org.palladiosimulator.elasticity.ElasticityFactory
 * @model kind="package"
 * @generated
 */
public interface ElasticityPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "elasticity";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "elasticity";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ElasticityPackage eINSTANCE = org.palladiosimulator.elasticity.impl.ElasticityPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl <em>Viewpoint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl
	 * @see org.palladiosimulator.elasticity.impl.ElasticityPackageImpl#getElasticityViewpoint()
	 * @generated
	 */
	int ELASTICITY_VIEWPOINT = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Scalable Architecture</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Policy Set</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT__POLICY_SET = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Local Catalog</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT__LOCAL_CATALOG = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Viewpoint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_VIEWPOINT_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 3;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.ElasticityViewpoint <em>Viewpoint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Viewpoint</em>'.
	 * @see org.palladiosimulator.elasticity.ElasticityViewpoint
	 * @generated
	 */
	EClass getElasticityViewpoint();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getScalableArchitecture <em>Scalable Architecture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Scalable Architecture</em>'.
	 * @see org.palladiosimulator.elasticity.ElasticityViewpoint#getScalableArchitecture()
	 * @see #getElasticityViewpoint()
	 * @generated
	 */
	EReference getElasticityViewpoint_ScalableArchitecture();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getPolicySet <em>Policy Set</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Policy Set</em>'.
	 * @see org.palladiosimulator.elasticity.ElasticityViewpoint#getPolicySet()
	 * @see #getElasticityViewpoint()
	 * @generated
	 */
	EReference getElasticityViewpoint_PolicySet();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getLocalCatalog <em>Local Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Local Catalog</em>'.
	 * @see org.palladiosimulator.elasticity.ElasticityViewpoint#getLocalCatalog()
	 * @see #getElasticityViewpoint()
	 * @generated
	 */
	EReference getElasticityViewpoint_LocalCatalog();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ElasticityFactory getElasticityFactory();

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
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl <em>Viewpoint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl
		 * @see org.palladiosimulator.elasticity.impl.ElasticityPackageImpl#getElasticityViewpoint()
		 * @generated
		 */
		EClass ELASTICITY_VIEWPOINT = eINSTANCE.getElasticityViewpoint();

		/**
		 * The meta object literal for the '<em><b>Scalable Architecture</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE = eINSTANCE
				.getElasticityViewpoint_ScalableArchitecture();

		/**
		 * The meta object literal for the '<em><b>Policy Set</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_VIEWPOINT__POLICY_SET = eINSTANCE.getElasticityViewpoint_PolicySet();

		/**
		 * The meta object literal for the '<em><b>Local Catalog</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_VIEWPOINT__LOCAL_CATALOG = eINSTANCE.getElasticityViewpoint_LocalCatalog();

	}

} //ElasticityPackage
