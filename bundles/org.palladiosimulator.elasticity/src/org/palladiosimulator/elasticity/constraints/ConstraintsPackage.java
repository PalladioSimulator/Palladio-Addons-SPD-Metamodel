/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.constraints;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;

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
 * @see org.palladiosimulator.elasticity.constraints.ConstraintsFactory
 * @model kind="package"
 * @generated
 */
public interface ConstraintsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "constraints";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Constraints/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "elconstraints";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ConstraintsPackage eINSTANCE = org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.AbstractConstraintImpl <em>Abstract Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.AbstractConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getAbstractConstraint()
	 * @generated
	 */
	int ABSTRACT_CONSTRAINT = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_CONSTRAINT__ID = CorePackage.NAMED_ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_CONSTRAINT__ENTITY_NAME = CorePackage.NAMED_ENTITY__ENTITY_NAME;

	/**
	 * The number of structural features of the '<em>Abstract Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_CONSTRAINT_FEATURE_COUNT = CorePackage.NAMED_ENTITY_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.PolicyConstraintImpl <em>Policy Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.PolicyConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getPolicyConstraint()
	 * @generated
	 */
	int POLICY_CONSTRAINT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_CONSTRAINT__ID = ABSTRACT_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_CONSTRAINT__ENTITY_NAME = ABSTRACT_CONSTRAINT__ENTITY_NAME;

	/**
	 * The number of structural features of the '<em>Policy Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_CONSTRAINT_FEATURE_COUNT = ABSTRACT_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.GroupConstraintImpl <em>Group Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.GroupConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getGroupConstraint()
	 * @generated
	 */
	int GROUP_CONSTRAINT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUP_CONSTRAINT__ID = ABSTRACT_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUP_CONSTRAINT__ENTITY_NAME = ABSTRACT_CONSTRAINT__ENTITY_NAME;

	/**
	 * The number of structural features of the '<em>Group Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUP_CONSTRAINT_FEATURE_COUNT = ABSTRACT_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.CooldownConstraintImpl <em>Cooldown Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.CooldownConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getCooldownConstraint()
	 * @generated
	 */
	int COOLDOWN_CONSTRAINT = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COOLDOWN_CONSTRAINT__ID = POLICY_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COOLDOWN_CONSTRAINT__ENTITY_NAME = POLICY_CONSTRAINT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Cooldown Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COOLDOWN_CONSTRAINT__COOLDOWN_TIME = POLICY_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Max Scaling Operations</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COOLDOWN_CONSTRAINT__MAX_SCALING_OPERATIONS = POLICY_CONSTRAINT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Cooldown Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COOLDOWN_CONSTRAINT_FEATURE_COUNT = POLICY_CONSTRAINT_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl <em>Interval Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getIntervalConstraint()
	 * @generated
	 */
	int INTERVAL_CONSTRAINT = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT__ID = POLICY_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT__ENTITY_NAME = POLICY_CONSTRAINT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT__OFFSET = POLICY_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Interval Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT__INTERVAL_DURATION = POLICY_CONSTRAINT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Repeat</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT__REPEAT = POLICY_CONSTRAINT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Interval Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVAL_CONSTRAINT_FEATURE_COUNT = POLICY_CONSTRAINT_FEATURE_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.TargetGroupSizeConstraintImpl <em>Target Group Size Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.TargetGroupSizeConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getTargetGroupSizeConstraint()
	 * @generated
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT__ID = GROUP_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT__ENTITY_NAME = GROUP_CONSTRAINT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Min Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT__MIN_SIZE = GROUP_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Max Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT__MAX_SIZE = GROUP_CONSTRAINT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Target Group Size Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TARGET_GROUP_SIZE_CONSTRAINT_FEATURE_COUNT = GROUP_CONSTRAINT_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.constraints.impl.ThrashingConstraintImpl <em>Thrashing Constraint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.constraints.impl.ThrashingConstraintImpl
	 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getThrashingConstraint()
	 * @generated
	 */
	int THRASHING_CONSTRAINT = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int THRASHING_CONSTRAINT__ID = GROUP_CONSTRAINT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int THRASHING_CONSTRAINT__ENTITY_NAME = GROUP_CONSTRAINT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Minimum Time No Thrashing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int THRASHING_CONSTRAINT__MINIMUM_TIME_NO_THRASHING = GROUP_CONSTRAINT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Thrashing Constraint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int THRASHING_CONSTRAINT_FEATURE_COUNT = GROUP_CONSTRAINT_FEATURE_COUNT + 1;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.AbstractConstraint <em>Abstract Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.AbstractConstraint
	 * @generated
	 */
	EClass getAbstractConstraint();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.PolicyConstraint <em>Policy Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Policy Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.PolicyConstraint
	 * @generated
	 */
	EClass getPolicyConstraint();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.GroupConstraint <em>Group Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Group Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.GroupConstraint
	 * @generated
	 */
	EClass getGroupConstraint();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.CooldownConstraint <em>Cooldown Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cooldown Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.CooldownConstraint
	 * @generated
	 */
	EClass getCooldownConstraint();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.CooldownConstraint#getCooldownTime <em>Cooldown Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cooldown Time</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.CooldownConstraint#getCooldownTime()
	 * @see #getCooldownConstraint()
	 * @generated
	 */
	EAttribute getCooldownConstraint_CooldownTime();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.CooldownConstraint#getMaxScalingOperations <em>Max Scaling Operations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Scaling Operations</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.CooldownConstraint#getMaxScalingOperations()
	 * @see #getCooldownConstraint()
	 * @generated
	 */
	EAttribute getCooldownConstraint_MaxScalingOperations();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint <em>Interval Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Interval Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.IntervalConstraint
	 * @generated
	 */
	EClass getIntervalConstraint();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getOffset <em>Offset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Offset</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.IntervalConstraint#getOffset()
	 * @see #getIntervalConstraint()
	 * @generated
	 */
	EAttribute getIntervalConstraint_Offset();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#getIntervalDuration <em>Interval Duration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interval Duration</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.IntervalConstraint#getIntervalDuration()
	 * @see #getIntervalConstraint()
	 * @generated
	 */
	EAttribute getIntervalConstraint_IntervalDuration();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.IntervalConstraint#isRepeat <em>Repeat</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Repeat</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.IntervalConstraint#isRepeat()
	 * @see #getIntervalConstraint()
	 * @generated
	 */
	EAttribute getIntervalConstraint_Repeat();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint <em>Target Group Size Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Target Group Size Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint
	 * @generated
	 */
	EClass getTargetGroupSizeConstraint();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint#getMinSize <em>Min Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Size</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint#getMinSize()
	 * @see #getTargetGroupSizeConstraint()
	 * @generated
	 */
	EAttribute getTargetGroupSizeConstraint_MinSize();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint#getMaxSize <em>Max Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Size</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.TargetGroupSizeConstraint#getMaxSize()
	 * @see #getTargetGroupSizeConstraint()
	 * @generated
	 */
	EAttribute getTargetGroupSizeConstraint_MaxSize();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.constraints.ThrashingConstraint <em>Thrashing Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Thrashing Constraint</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.ThrashingConstraint
	 * @generated
	 */
	EClass getThrashingConstraint();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.constraints.ThrashingConstraint#getMinimumTimeNoThrashing <em>Minimum Time No Thrashing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Minimum Time No Thrashing</em>'.
	 * @see org.palladiosimulator.elasticity.constraints.ThrashingConstraint#getMinimumTimeNoThrashing()
	 * @see #getThrashingConstraint()
	 * @generated
	 */
	EAttribute getThrashingConstraint_MinimumTimeNoThrashing();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ConstraintsFactory getConstraintsFactory();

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
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.AbstractConstraintImpl <em>Abstract Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.AbstractConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getAbstractConstraint()
		 * @generated
		 */
		EClass ABSTRACT_CONSTRAINT = eINSTANCE.getAbstractConstraint();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.PolicyConstraintImpl <em>Policy Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.PolicyConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getPolicyConstraint()
		 * @generated
		 */
		EClass POLICY_CONSTRAINT = eINSTANCE.getPolicyConstraint();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.GroupConstraintImpl <em>Group Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.GroupConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getGroupConstraint()
		 * @generated
		 */
		EClass GROUP_CONSTRAINT = eINSTANCE.getGroupConstraint();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.CooldownConstraintImpl <em>Cooldown Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.CooldownConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getCooldownConstraint()
		 * @generated
		 */
		EClass COOLDOWN_CONSTRAINT = eINSTANCE.getCooldownConstraint();

		/**
		 * The meta object literal for the '<em><b>Cooldown Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COOLDOWN_CONSTRAINT__COOLDOWN_TIME = eINSTANCE.getCooldownConstraint_CooldownTime();

		/**
		 * The meta object literal for the '<em><b>Max Scaling Operations</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COOLDOWN_CONSTRAINT__MAX_SCALING_OPERATIONS = eINSTANCE.getCooldownConstraint_MaxScalingOperations();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl <em>Interval Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.IntervalConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getIntervalConstraint()
		 * @generated
		 */
		EClass INTERVAL_CONSTRAINT = eINSTANCE.getIntervalConstraint();

		/**
		 * The meta object literal for the '<em><b>Offset</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INTERVAL_CONSTRAINT__OFFSET = eINSTANCE.getIntervalConstraint_Offset();

		/**
		 * The meta object literal for the '<em><b>Interval Duration</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INTERVAL_CONSTRAINT__INTERVAL_DURATION = eINSTANCE.getIntervalConstraint_IntervalDuration();

		/**
		 * The meta object literal for the '<em><b>Repeat</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INTERVAL_CONSTRAINT__REPEAT = eINSTANCE.getIntervalConstraint_Repeat();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.TargetGroupSizeConstraintImpl <em>Target Group Size Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.TargetGroupSizeConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getTargetGroupSizeConstraint()
		 * @generated
		 */
		EClass TARGET_GROUP_SIZE_CONSTRAINT = eINSTANCE.getTargetGroupSizeConstraint();

		/**
		 * The meta object literal for the '<em><b>Min Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TARGET_GROUP_SIZE_CONSTRAINT__MIN_SIZE = eINSTANCE.getTargetGroupSizeConstraint_MinSize();

		/**
		 * The meta object literal for the '<em><b>Max Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TARGET_GROUP_SIZE_CONSTRAINT__MAX_SIZE = eINSTANCE.getTargetGroupSizeConstraint_MaxSize();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.constraints.impl.ThrashingConstraintImpl <em>Thrashing Constraint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.constraints.impl.ThrashingConstraintImpl
		 * @see org.palladiosimulator.elasticity.constraints.impl.ConstraintsPackageImpl#getThrashingConstraint()
		 * @generated
		 */
		EClass THRASHING_CONSTRAINT = eINSTANCE.getThrashingConstraint();

		/**
		 * The meta object literal for the '<em><b>Minimum Time No Thrashing</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute THRASHING_CONSTRAINT__MINIMUM_TIME_NO_THRASHING = eINSTANCE
				.getThrashingConstraint_MinimumTimeNoThrashing();

	}

} //ConstraintsPackage
