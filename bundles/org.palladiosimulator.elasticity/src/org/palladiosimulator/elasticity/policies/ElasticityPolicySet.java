/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Elasticity Policy Set</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ElasticityPolicySet#getPolicies <em>Policies</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicySet()
 * @model
 * @generated
 */
public interface ElasticityPolicySet extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Policies</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.policies.ElasticityPolicy}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Policies</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicySet_Policies()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<ElasticityPolicy> getPolicies();

} // ElasticityPolicySet
