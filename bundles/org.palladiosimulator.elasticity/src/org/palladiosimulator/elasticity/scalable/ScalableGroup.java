/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import org.eclipse.emf.common.util.EList;

import org.palladiosimulator.elasticity.constraints.GroupConstraint;

import org.palladiosimulator.elasticity.core.NamedEntity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Group</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A scalable group is a management set whose cardinality can change. Composes cardinalitySemantics + PatternApplication (all participants as RoleFillings, including former enactment wiring such as loadBalancer). Full enactment/analysis/composition semantics are in the pattern spec sidecar for definition.patternId.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getCardinalitySemantics <em>Cardinality Semantics</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getPatternApplication <em>Pattern Application</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getGroupConstraints <em>Group Constraints</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableGroup()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='applicationRequired'"
 * @generated
 */
public interface ScalableGroup extends NamedEntity {
	/**
	 * Returns the value of the '<em><b>Cardinality Semantics</b></em>' attribute.
	 * The default value is <code>"HOMOGENEOUS_REPLICA"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.scalable.CardinalityKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cardinality Semantics</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @see #setCardinalitySemantics(CardinalityKind)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableGroup_CardinalitySemantics()
	 * @model default="HOMOGENEOUS_REPLICA" required="true"
	 * @generated
	 */
	CardinalityKind getCardinalitySemantics();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getCardinalitySemantics <em>Cardinality Semantics</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cardinality Semantics</em>' attribute.
	 * @see org.palladiosimulator.elasticity.scalable.CardinalityKind
	 * @see #getCardinalitySemantics()
	 * @generated
	 */
	void setCardinalitySemantics(CardinalityKind value);

	/**
	 * Returns the value of the '<em><b>Pattern Application</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pattern Application</em>' containment reference.
	 * @see #setPatternApplication(PatternApplication)
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableGroup_PatternApplication()
	 * @model containment="true" required="true"
	 * @generated
	 */
	PatternApplication getPatternApplication();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.scalable.ScalableGroup#getPatternApplication <em>Pattern Application</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pattern Application</em>' containment reference.
	 * @see #getPatternApplication()
	 * @generated
	 */
	void setPatternApplication(PatternApplication value);

	/**
	 * Returns the value of the '<em><b>Group Constraints</b></em>' containment reference list.
	 * The list contents are of type {@link org.palladiosimulator.elasticity.constraints.GroupConstraint}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Group Constraints</em>' containment reference list.
	 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getScalableGroup_GroupConstraints()
	 * @model containment="true"
	 * @generated
	 */
	EList<GroupConstraint> getGroupConstraints();

} // ScalableGroup
