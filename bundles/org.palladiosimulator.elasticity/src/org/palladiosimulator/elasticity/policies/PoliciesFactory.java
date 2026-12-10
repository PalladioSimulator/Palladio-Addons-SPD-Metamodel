/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage
 * @generated
 */
public interface PoliciesFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PoliciesFactory eINSTANCE = org.palladiosimulator.elasticity.policies.impl.PoliciesFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Elasticity Policy Set</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Elasticity Policy Set</em>'.
	 * @generated
	 */
	ElasticityPolicySet createElasticityPolicySet();

	/**
	 * Returns a new object of class '<em>Elasticity Policy</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Elasticity Policy</em>'.
	 * @generated
	 */
	ElasticityPolicy createElasticityPolicy();

	/**
	 * Returns a new object of class '<em>Reactive Rule Procedure</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Reactive Rule Procedure</em>'.
	 * @generated
	 */
	ReactiveRuleProcedure createReactiveRuleProcedure();

	/**
	 * Returns a new object of class '<em>Scheduled Procedure</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Scheduled Procedure</em>'.
	 * @generated
	 */
	ScheduledProcedure createScheduledProcedure();

	/**
	 * Returns a new object of class '<em>Learning Procedure</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Learning Procedure</em>'.
	 * @generated
	 */
	LearningProcedure createLearningProcedure();

	/**
	 * Returns a new object of class '<em>Composite Procedure</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Composite Procedure</em>'.
	 * @generated
	 */
	CompositeProcedure createCompositeProcedure();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	PoliciesPackage getPoliciesPackage();

} //PoliciesFactory
