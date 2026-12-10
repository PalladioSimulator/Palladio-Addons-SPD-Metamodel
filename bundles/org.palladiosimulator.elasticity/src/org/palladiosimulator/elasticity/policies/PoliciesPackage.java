/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.palladiosimulator.elasticity.core.CorePackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.policies.PoliciesFactory
 * @model kind="package"
 * @generated
 */
public interface PoliciesPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "policies";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Policies/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "policies";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PoliciesPackage eINSTANCE = org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicySetImpl <em>Elasticity Policy Set</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.ElasticityPolicySetImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getElasticityPolicySet()
	 * @generated
	 */
	int ELASTICITY_POLICY_SET = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY_SET__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY_SET__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Policies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY_SET__POLICIES = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Elasticity Policy Set</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY_SET_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl <em>Elasticity Policy</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getElasticityPolicy()
	 * @generated
	 */
	int ELASTICITY_POLICY = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Active</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__ACTIVE = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__TARGET = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Decision</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__DECISION = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Policy Constraints</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY__POLICY_CONSTRAINTS = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Elasticity Policy</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELASTICITY_POLICY_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 4;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.DecisionProcedureImpl <em>Decision Procedure</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.DecisionProcedureImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getDecisionProcedure()
	 * @generated
	 */
	int DECISION_PROCEDURE = 2;

	/**
	 * The number of structural features of the '<em>Decision Procedure</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DECISION_PROCEDURE_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl <em>Reactive Rule Procedure</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getReactiveRuleProcedure()
	 * @generated
	 */
	int REACTIVE_RULE_PROCEDURE = 3;

	/**
	 * The feature id for the '<em><b>Trigger</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REACTIVE_RULE_PROCEDURE__TRIGGER = DECISION_PROCEDURE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Effect</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REACTIVE_RULE_PROCEDURE__EFFECT = DECISION_PROCEDURE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Reactive Rule Procedure</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REACTIVE_RULE_PROCEDURE_FEATURE_COUNT = DECISION_PROCEDURE_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.ScheduledProcedureImpl <em>Scheduled Procedure</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.ScheduledProcedureImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getScheduledProcedure()
	 * @generated
	 */
	int SCHEDULED_PROCEDURE = 4;

	/**
	 * The feature id for the '<em><b>Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULED_PROCEDURE__INTERVAL = DECISION_PROCEDURE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULED_PROCEDURE__OFFSET = DECISION_PROCEDURE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Effect</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULED_PROCEDURE__EFFECT = DECISION_PROCEDURE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Scheduled Procedure</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULED_PROCEDURE_FEATURE_COUNT = DECISION_PROCEDURE_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl <em>Learning Procedure</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getLearningProcedure()
	 * @generated
	 */
	int LEARNING_PROCEDURE = 5;

	/**
	 * The feature id for the '<em><b>Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__INTERVAL = DECISION_PROCEDURE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Interval Offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__INTERVAL_OFFSET = DECISION_PROCEDURE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Observations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__OBSERVATIONS = DECISION_PROCEDURE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Action Space</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__ACTION_SPACE = DECISION_PROCEDURE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__REWARD = DECISION_PROCEDURE_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Hyper Parameters</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__HYPER_PARAMETERS = DECISION_PROCEDURE_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Algorithm</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE__ALGORITHM = DECISION_PROCEDURE_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>Learning Procedure</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEARNING_PROCEDURE_FEATURE_COUNT = DECISION_PROCEDURE_FEATURE_COUNT + 7;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl <em>Composite Procedure</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getCompositeProcedure()
	 * @generated
	 */
	int COMPOSITE_PROCEDURE = 6;

	/**
	 * The feature id for the '<em><b>Children</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_PROCEDURE__CHILDREN = DECISION_PROCEDURE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Composition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_PROCEDURE__COMPOSITION = DECISION_PROCEDURE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Composite Procedure</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_PROCEDURE_FEATURE_COUNT = DECISION_PROCEDURE_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.policies.CompositionKind <em>Composition Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.policies.CompositionKind
	 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getCompositionKind()
	 * @generated
	 */
	int COMPOSITION_KIND = 7;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicySet <em>Elasticity Policy Set</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Elasticity Policy Set</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicySet
	 * @generated
	 */
	EClass getElasticityPolicySet();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicySet#getPolicies <em>Policies</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Policies</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicySet#getPolicies()
	 * @see #getElasticityPolicySet()
	 * @generated
	 */
	EReference getElasticityPolicySet_Policies();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy <em>Elasticity Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Elasticity Policy</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy
	 * @generated
	 */
	EClass getElasticityPolicy();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#isActive <em>Active</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Active</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy#isActive()
	 * @see #getElasticityPolicy()
	 * @generated
	 */
	EAttribute getElasticityPolicy_Active();

	/**
	 * Returns the meta object for the reference '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy#getTarget()
	 * @see #getElasticityPolicy()
	 * @generated
	 */
	EReference getElasticityPolicy_Target();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getDecision <em>Decision</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Decision</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy#getDecision()
	 * @see #getElasticityPolicy()
	 * @generated
	 */
	EReference getElasticityPolicy_Decision();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy#getPolicyConstraints <em>Policy Constraints</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Policy Constraints</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy#getPolicyConstraints()
	 * @see #getElasticityPolicy()
	 * @generated
	 */
	EReference getElasticityPolicy_PolicyConstraints();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.DecisionProcedure <em>Decision Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Decision Procedure</em>'.
	 * @see org.palladiosimulator.elasticity.policies.DecisionProcedure
	 * @generated
	 */
	EClass getDecisionProcedure();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure <em>Reactive Rule Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reactive Rule Procedure</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure
	 * @generated
	 */
	EClass getReactiveRuleProcedure();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getTrigger <em>Trigger</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Trigger</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getTrigger()
	 * @see #getReactiveRuleProcedure()
	 * @generated
	 */
	EReference getReactiveRuleProcedure_Trigger();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getEffect <em>Effect</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Effect</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure#getEffect()
	 * @see #getReactiveRuleProcedure()
	 * @generated
	 */
	EReference getReactiveRuleProcedure_Effect();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure <em>Scheduled Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Scheduled Procedure</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ScheduledProcedure
	 * @generated
	 */
	EClass getScheduledProcedure();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getInterval <em>Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interval</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ScheduledProcedure#getInterval()
	 * @see #getScheduledProcedure()
	 * @generated
	 */
	EAttribute getScheduledProcedure_Interval();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getOffset <em>Offset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Offset</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ScheduledProcedure#getOffset()
	 * @see #getScheduledProcedure()
	 * @generated
	 */
	EAttribute getScheduledProcedure_Offset();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure#getEffect <em>Effect</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Effect</em>'.
	 * @see org.palladiosimulator.elasticity.policies.ScheduledProcedure#getEffect()
	 * @see #getScheduledProcedure()
	 * @generated
	 */
	EReference getScheduledProcedure_Effect();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.LearningProcedure <em>Learning Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Learning Procedure</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure
	 * @generated
	 */
	EClass getLearningProcedure();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getInterval <em>Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interval</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getInterval()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EAttribute getLearningProcedure_Interval();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getIntervalOffset <em>Interval Offset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interval Offset</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getIntervalOffset()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EAttribute getLearningProcedure_IntervalOffset();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getObservations <em>Observations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Observations</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getObservations()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EReference getLearningProcedure_Observations();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getActionSpace <em>Action Space</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Action Space</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getActionSpace()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EReference getLearningProcedure_ActionSpace();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getReward <em>Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Reward</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getReward()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EReference getLearningProcedure_Reward();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getHyperParameters <em>Hyper Parameters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Hyper Parameters</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getHyperParameters()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EReference getLearningProcedure_HyperParameters();

	/**
	 * Returns the meta object for the containment reference '{@link org.palladiosimulator.elasticity.policies.LearningProcedure#getAlgorithm <em>Algorithm</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Algorithm</em>'.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure#getAlgorithm()
	 * @see #getLearningProcedure()
	 * @generated
	 */
	EReference getLearningProcedure_Algorithm();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.policies.CompositeProcedure <em>Composite Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composite Procedure</em>'.
	 * @see org.palladiosimulator.elasticity.policies.CompositeProcedure
	 * @generated
	 */
	EClass getCompositeProcedure();

	/**
	 * Returns the meta object for the containment reference list '{@link org.palladiosimulator.elasticity.policies.CompositeProcedure#getChildren <em>Children</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Children</em>'.
	 * @see org.palladiosimulator.elasticity.policies.CompositeProcedure#getChildren()
	 * @see #getCompositeProcedure()
	 * @generated
	 */
	EReference getCompositeProcedure_Children();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.policies.CompositeProcedure#getComposition <em>Composition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Composition</em>'.
	 * @see org.palladiosimulator.elasticity.policies.CompositeProcedure#getComposition()
	 * @see #getCompositeProcedure()
	 * @generated
	 */
	EAttribute getCompositeProcedure_Composition();

	/**
	 * Returns the meta object for enum '{@link org.palladiosimulator.elasticity.policies.CompositionKind <em>Composition Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Composition Kind</em>'.
	 * @see org.palladiosimulator.elasticity.policies.CompositionKind
	 * @generated
	 */
	EEnum getCompositionKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	PoliciesFactory getPoliciesFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicySetImpl <em>Elasticity Policy Set</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.ElasticityPolicySetImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getElasticityPolicySet()
		 * @generated
		 */
		EClass ELASTICITY_POLICY_SET = eINSTANCE.getElasticityPolicySet();

		/**
		 * The meta object literal for the '<em><b>Policies</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_POLICY_SET__POLICIES = eINSTANCE.getElasticityPolicySet_Policies();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl <em>Elasticity Policy</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.ElasticityPolicyImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getElasticityPolicy()
		 * @generated
		 */
		EClass ELASTICITY_POLICY = eINSTANCE.getElasticityPolicy();

		/**
		 * The meta object literal for the '<em><b>Active</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ELASTICITY_POLICY__ACTIVE = eINSTANCE.getElasticityPolicy_Active();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_POLICY__TARGET = eINSTANCE.getElasticityPolicy_Target();

		/**
		 * The meta object literal for the '<em><b>Decision</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_POLICY__DECISION = eINSTANCE.getElasticityPolicy_Decision();

		/**
		 * The meta object literal for the '<em><b>Policy Constraints</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELASTICITY_POLICY__POLICY_CONSTRAINTS = eINSTANCE.getElasticityPolicy_PolicyConstraints();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.DecisionProcedureImpl <em>Decision Procedure</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.DecisionProcedureImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getDecisionProcedure()
		 * @generated
		 */
		EClass DECISION_PROCEDURE = eINSTANCE.getDecisionProcedure();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl <em>Reactive Rule Procedure</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.ReactiveRuleProcedureImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getReactiveRuleProcedure()
		 * @generated
		 */
		EClass REACTIVE_RULE_PROCEDURE = eINSTANCE.getReactiveRuleProcedure();

		/**
		 * The meta object literal for the '<em><b>Trigger</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REACTIVE_RULE_PROCEDURE__TRIGGER = eINSTANCE.getReactiveRuleProcedure_Trigger();

		/**
		 * The meta object literal for the '<em><b>Effect</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REACTIVE_RULE_PROCEDURE__EFFECT = eINSTANCE.getReactiveRuleProcedure_Effect();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.ScheduledProcedureImpl <em>Scheduled Procedure</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.ScheduledProcedureImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getScheduledProcedure()
		 * @generated
		 */
		EClass SCHEDULED_PROCEDURE = eINSTANCE.getScheduledProcedure();

		/**
		 * The meta object literal for the '<em><b>Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULED_PROCEDURE__INTERVAL = eINSTANCE.getScheduledProcedure_Interval();

		/**
		 * The meta object literal for the '<em><b>Offset</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULED_PROCEDURE__OFFSET = eINSTANCE.getScheduledProcedure_Offset();

		/**
		 * The meta object literal for the '<em><b>Effect</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCHEDULED_PROCEDURE__EFFECT = eINSTANCE.getScheduledProcedure_Effect();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl <em>Learning Procedure</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.LearningProcedureImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getLearningProcedure()
		 * @generated
		 */
		EClass LEARNING_PROCEDURE = eINSTANCE.getLearningProcedure();

		/**
		 * The meta object literal for the '<em><b>Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_PROCEDURE__INTERVAL = eINSTANCE.getLearningProcedure_Interval();

		/**
		 * The meta object literal for the '<em><b>Interval Offset</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEARNING_PROCEDURE__INTERVAL_OFFSET = eINSTANCE.getLearningProcedure_IntervalOffset();

		/**
		 * The meta object literal for the '<em><b>Observations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEARNING_PROCEDURE__OBSERVATIONS = eINSTANCE.getLearningProcedure_Observations();

		/**
		 * The meta object literal for the '<em><b>Action Space</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEARNING_PROCEDURE__ACTION_SPACE = eINSTANCE.getLearningProcedure_ActionSpace();

		/**
		 * The meta object literal for the '<em><b>Reward</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEARNING_PROCEDURE__REWARD = eINSTANCE.getLearningProcedure_Reward();

		/**
		 * The meta object literal for the '<em><b>Hyper Parameters</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEARNING_PROCEDURE__HYPER_PARAMETERS = eINSTANCE.getLearningProcedure_HyperParameters();

		/**
		 * The meta object literal for the '<em><b>Algorithm</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEARNING_PROCEDURE__ALGORITHM = eINSTANCE.getLearningProcedure_Algorithm();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl <em>Composite Procedure</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.impl.CompositeProcedureImpl
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getCompositeProcedure()
		 * @generated
		 */
		EClass COMPOSITE_PROCEDURE = eINSTANCE.getCompositeProcedure();

		/**
		 * The meta object literal for the '<em><b>Children</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSITE_PROCEDURE__CHILDREN = eINSTANCE.getCompositeProcedure_Children();

		/**
		 * The meta object literal for the '<em><b>Composition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSITE_PROCEDURE__COMPOSITION = eINSTANCE.getCompositeProcedure_Composition();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.policies.CompositionKind <em>Composition Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.policies.CompositionKind
		 * @see org.palladiosimulator.elasticity.policies.impl.PoliciesPackageImpl#getCompositionKind()
		 * @generated
		 */
		EEnum COMPOSITION_KIND = eINSTANCE.getCompositionKind();

	}

} //PoliciesPackage
