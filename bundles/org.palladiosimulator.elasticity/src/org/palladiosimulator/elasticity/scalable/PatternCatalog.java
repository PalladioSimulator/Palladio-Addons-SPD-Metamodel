/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pattern Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Library of PatternDefinitions. May be a standalone .elasticitycatalog resource (shipped PCM well-known) or ElasticityViewpoint.localCatalog for research patterns.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternCatalog#getDefinitions <em>Definitions</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternCatalog()
 * @model
 * @generated
 */
public interface PatternCatalog extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Definitions</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.scalable.PatternDefinition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Definitions</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternCatalog_Definitions()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternDefinition> getDefinitions();

} // PatternCatalog
