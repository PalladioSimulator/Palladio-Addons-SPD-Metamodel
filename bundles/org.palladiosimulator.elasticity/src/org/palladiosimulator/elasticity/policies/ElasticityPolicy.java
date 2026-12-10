/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.constraints.PolicyConstraint;

import org.palladiosimulator.elasticity.core.NamedEntity;

import org.palladiosimulator.elasticity.scalable.ScalableGroup;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Elasticity Policy</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Controller for one ScalableGroup. DecisionProcedure is the variable control law (reactive, learning, scheduled). Replaces monolithic SPD ScalingPolicy.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#isActive <em>Active</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getTarget <em>Target</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getDecision <em>Decision</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getPolicyConstraints <em>Policy Constraints</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicy()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='targetSet decisionSet'"
 * @generated
 */
public interface ElasticityPolicy extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Active</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Active</em>' attribute.
	 * @see #setActive(boolean)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicy_Active()
	 * @model default="true"
	 * @generated
	 */
	boolean isActive();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#isActive <em>Active</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Active</em>' attribute.
	 * @see #isActive()
	 * @generated
	 */
	void setActive(boolean value);

	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(ScalableGroup)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicy_Target()
	 * @model required="true"
	 * @generated
	 */
	ScalableGroup getTarget();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(ScalableGroup value);

	/**
	 * Returns the value of the '<em><b>Decision</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Decision</em>' containment reference.
	 * @see #setDecision(DecisionProcedure)
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicy_Decision()
	 * @model containment="true" required="true"
	 * @generated
	 */
	DecisionProcedure getDecision();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getDecision <em>Decision</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Decision</em>' containment reference.
	 * @see #getDecision()
	 * @generated
	 */
	void setDecision(DecisionProcedure value);

	/**
	 * Returns the value of the '<em><b>Policy Constraints</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.constraints.PolicyConstraint}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Policy Constraints</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage#getElasticityPolicy_PolicyConstraints()
	 * @model containment="true"
	 * @generated
	 */
	EList<PolicyConstraint> getPolicyConstraints();

} // ElasticityPolicy
