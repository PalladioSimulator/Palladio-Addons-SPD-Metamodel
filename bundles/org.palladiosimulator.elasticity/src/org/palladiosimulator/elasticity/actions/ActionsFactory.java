/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.actions.ActionsPackage
 * @generated
 */
public interface ActionsFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ActionsFactory eINSTANCE = org.palladiosimulator.elasticity.actions.impl.ActionsFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Step Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Step Action</em>'.
	 * @generated
	 */
	StepAction createStepAction();

	/**
	 * Returns a new object of class '<em>Relative Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Relative Action</em>'.
	 * @generated
	 */
	RelativeAction createRelativeAction();

	/**
	 * Returns a new object of class '<em>Absolute Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Absolute Action</em>'.
	 * @generated
	 */
	AbsoluteAction createAbsoluteAction();

	/**
	 * Returns a new object of class '<em>Discrete Step Action Space</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Discrete Step Action Space</em>'.
	 * @generated
	 */
	DiscreteStepActionSpace createDiscreteStepActionSpace();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ActionsPackage getActionsPackage();

} //ActionsFactory
