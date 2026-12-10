/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Architecture</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Declares which parts of the architecture are elastic. Owned by ElasticityViewpoint; policies only reference groups.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.ScalableArchitecture#getGroups <em>Groups</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableArchitecture()
 * @model
 * @generated
 */
public interface ScalableArchitecture extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Groups</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.scalable.ScalableGroup}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Groups</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableArchitecture_Groups()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<ScalableGroup> getGroups();

} // ScalableArchitecture
