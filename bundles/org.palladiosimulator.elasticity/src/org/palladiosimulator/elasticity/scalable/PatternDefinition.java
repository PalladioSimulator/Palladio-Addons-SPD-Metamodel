/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pattern Definition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Thin ontological type for an elasticity pattern (SPMS-style). Declares RoleTypes only (unit, loadBalancer, linkingResource, broker, …). patternId keys PatternHandler and the sidecar pattern spec (enactment / analysis / composition). Well-known: elasticity.pcm.infraPool, assemblyReplica, competingConsumer.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getPatternId <em>Pattern Id</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getDefaultCardinalitySemantics <em>Default Cardinality Semantics</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getSpecRef <em>Spec Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getRoles <em>Roles</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternDefinition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='patternIdSet'"
 * @generated
 */
public interface PatternDefinition extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Pattern Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pattern Id</em>' attribute.
	 * @see #setPatternId(String)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternDefinition_PatternId()
	 * @model required="true"
	 * @generated
	 */
	String getPatternId();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getPatternId <em>Pattern Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pattern Id</em>' attribute.
	 * @see #getPatternId()
	 * @generated
	 */
	void setPatternId(String value);

	/**
	 * Returns the value of the '<em><b>Default Cardinality Semantics</b></em>' attribute.
	 * The default value is <code>"HOMOGENEOUS_REPLICA"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.scalable.CardinalityKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Default Cardinality Semantics</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @see #setDefaultCardinalitySemantics(CardinalityKind)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternDefinition_DefaultCardinalitySemantics()
	 * @model default="HOMOGENEOUS_REPLICA"
	 * @generated
	 */
	CardinalityKind getDefaultCardinalitySemantics();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getDefaultCardinalitySemantics <em>Default Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Default Cardinality Semantics</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @see #getDefaultCardinalitySemantics()
	 * @generated
	 */
	void setDefaultCardinalitySemantics(CardinalityKind value);

	/**
	 * Returns the value of the '<em><b>Spec Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Spec Ref</em>' attribute.
	 * @see #setSpecRef(String)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternDefinition_SpecRef()
	 * @model
	 * @generated
	 */
	String getSpecRef();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.PatternDefinition#getSpecRef <em>Spec Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Spec Ref</em>' attribute.
	 * @see #getSpecRef()
	 * @generated
	 */
	void setSpecRef(String value);

	/**
	 * Returns the value of the '<em><b>Roles</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.scalable.RoleType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Roles</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getPatternDefinition_Roles()
	 * @model containment="true"
	 * @generated
	 */
	EList<RoleType> getRoles();

} // PatternDefinition
