/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity;

import org.palladiosimulator.elasticity.core.NamedEntity;

import org.palladiosimulator.elasticity.policies.ElasticityPolicySet;

import org.palladiosimulator.elasticity.scalable.PatternCatalog;
import org.palladiosimulator.elasticity.scalable.ScalableArchitecture;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Viewpoint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Root of the elasticity architectural view. Contains the scalable architecture and the policy set. Optional localCatalog holds research PatternDefinitions; well-known PCM patterns live in the shipped catalog resource.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getScalableArchitecture <em>Scalable Architecture</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getPolicySet <em>Policy Set</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getLocalCatalog <em>Local Catalog</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.ElasticityPackage#getElasticityViewpoint()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='hasGroups hasPolicies'"
 * @generated
 */
public interface ElasticityViewpoint extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Scalable Architecture</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scalable Architecture</em>' containment reference.
	 * @see #setScalableArchitecture(ScalableArchitecture)
	 * @see org.palladiosimulator.elasticity.ElasticityPackage#getElasticityViewpoint_ScalableArchitecture()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ScalableArchitecture getScalableArchitecture();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getScalableArchitecture <em>Scalable Architecture</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scalable Architecture</em>' containment reference.
	 * @see #getScalableArchitecture()
	 * @generated
	 */
	void setScalableArchitecture(ScalableArchitecture value);

	/**
	 * Returns the value of the '<em><b>Policy Set</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Policy Set</em>' containment reference.
	 * @see #setPolicySet(ElasticityPolicySet)
	 * @see org.palladiosimulator.elasticity.ElasticityPackage#getElasticityViewpoint_PolicySet()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ElasticityPolicySet getPolicySet();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getPolicySet <em>Policy Set</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Policy Set</em>' containment reference.
	 * @see #getPolicySet()
	 * @generated
	 */
	void setPolicySet(ElasticityPolicySet value);

	/**
	 * Returns the value of the '<em><b>Local Catalog</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Local Catalog</em>' containment reference.
	 * @see #setLocalCatalog(PatternCatalog)
	 * @see org.palladiosimulator.elasticity.ElasticityPackage#getElasticityViewpoint_LocalCatalog()
	 * @model containment="true"
	 * @generated
	 */
	PatternCatalog getLocalCatalog();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.ElasticityViewpoint#getLocalCatalog <em>Local Catalog</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Local Catalog</em>' containment reference.
	 * @see #getLocalCatalog()
	 * @generated
	 */
	void setLocalCatalog(PatternCatalog value);

} // ElasticityViewpoint
