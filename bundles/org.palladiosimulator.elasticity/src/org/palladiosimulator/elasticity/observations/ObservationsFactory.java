/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage
 * @generated
 */
public interface ObservationsFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ObservationsFactory eINSTANCE = org.palladiosimulator.elasticity.observations.impl.ObservationsFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Observation Spec</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Observation Spec</em>'.
	 * @generated
	 */
	ObservationSpec createObservationSpec();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ObservationsPackage getObservationsPackage();

} //ObservationsFactory
