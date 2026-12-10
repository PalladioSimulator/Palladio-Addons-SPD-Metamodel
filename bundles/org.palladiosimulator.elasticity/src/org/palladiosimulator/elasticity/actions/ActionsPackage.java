/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.actions;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;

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
 * @see org.palladiosimulator.elasticity.actions.ActionsFactory
 * @model kind="package"
 * @generated
 */
public interface ActionsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "actions";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://palladiosimulator.org/Elasticity/Actions/2.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "actions";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ActionsPackage eINSTANCE = org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.ActionSpecImpl <em>Action Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionSpecImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getActionSpec()
	 * @generated
	 */
	int ACTION_SPEC = 0;

	/**
	 * The number of structural features of the '<em>Action Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_SPEC_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.StepActionImpl <em>Step Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.StepActionImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getStepAction()
	 * @generated
	 */
	int STEP_ACTION = 1;

	/**
	 * The feature id for the '<em><b>Step Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STEP_ACTION__STEP_VALUE = ACTION_SPEC_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Step Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STEP_ACTION_FEATURE_COUNT = ACTION_SPEC_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.RelativeActionImpl <em>Relative Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.RelativeActionImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getRelativeAction()
	 * @generated
	 */
	int RELATIVE_ACTION = 2;

	/**
	 * The feature id for the '<em><b>Percentage Growth Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELATIVE_ACTION__PERCENTAGE_GROWTH_VALUE = ACTION_SPEC_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Min Adjustment Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELATIVE_ACTION__MIN_ADJUSTMENT_VALUE = ACTION_SPEC_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Relative Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELATIVE_ACTION_FEATURE_COUNT = ACTION_SPEC_FEATURE_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.AbsoluteActionImpl <em>Absolute Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.AbsoluteActionImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getAbsoluteAction()
	 * @generated
	 */
	int ABSOLUTE_ACTION = 3;

	/**
	 * The feature id for the '<em><b>Goal Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSOLUTE_ACTION__GOAL_VALUE = ACTION_SPEC_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Absolute Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSOLUTE_ACTION_FEATURE_COUNT = ACTION_SPEC_FEATURE_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.ActionSpaceImpl <em>Action Space</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionSpaceImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getActionSpace()
	 * @generated
	 */
	int ACTION_SPACE = 4;

	/**
	 * The number of structural features of the '<em>Action Space</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_SPACE_FEATURE_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl <em>Discrete Step Action Space</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl
	 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getDiscreteStepActionSpace()
	 * @generated
	 */
	int DISCRETE_STEP_ACTION_SPACE = 5;

	/**
	 * The feature id for the '<em><b>Min Delta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCRETE_STEP_ACTION_SPACE__MIN_DELTA = ACTION_SPACE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Max Delta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCRETE_STEP_ACTION_SPACE__MAX_DELTA = ACTION_SPACE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Discrete Step Action Space</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISCRETE_STEP_ACTION_SPACE_FEATURE_COUNT = ACTION_SPACE_FEATURE_COUNT + 2;

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.ActionSpec <em>Action Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action Spec</em>'.
	 * @see org.palladiosimulator.elasticity.actions.ActionSpec
	 * @generated
	 */
	EClass getActionSpec();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.StepAction <em>Step Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Step Action</em>'.
	 * @see org.palladiosimulator.elasticity.actions.StepAction
	 * @generated
	 */
	EClass getStepAction();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.StepAction#getStepValue <em>Step Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Step Value</em>'.
	 * @see org.palladiosimulator.elasticity.actions.StepAction#getStepValue()
	 * @see #getStepAction()
	 * @generated
	 */
	EAttribute getStepAction_StepValue();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.RelativeAction <em>Relative Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Relative Action</em>'.
	 * @see org.palladiosimulator.elasticity.actions.RelativeAction
	 * @generated
	 */
	EClass getRelativeAction();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.RelativeAction#getPercentageGrowthValue <em>Percentage Growth Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Percentage Growth Value</em>'.
	 * @see org.palladiosimulator.elasticity.actions.RelativeAction#getPercentageGrowthValue()
	 * @see #getRelativeAction()
	 * @generated
	 */
	EAttribute getRelativeAction_PercentageGrowthValue();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.RelativeAction#getMinAdjustmentValue <em>Min Adjustment Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Adjustment Value</em>'.
	 * @see org.palladiosimulator.elasticity.actions.RelativeAction#getMinAdjustmentValue()
	 * @see #getRelativeAction()
	 * @generated
	 */
	EAttribute getRelativeAction_MinAdjustmentValue();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.AbsoluteAction <em>Absolute Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Absolute Action</em>'.
	 * @see org.palladiosimulator.elasticity.actions.AbsoluteAction
	 * @generated
	 */
	EClass getAbsoluteAction();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.AbsoluteAction#getGoalValue <em>Goal Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Goal Value</em>'.
	 * @see org.palladiosimulator.elasticity.actions.AbsoluteAction#getGoalValue()
	 * @see #getAbsoluteAction()
	 * @generated
	 */
	EAttribute getAbsoluteAction_GoalValue();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.ActionSpace <em>Action Space</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action Space</em>'.
	 * @see org.palladiosimulator.elasticity.actions.ActionSpace
	 * @generated
	 */
	EClass getActionSpace();

	/**
	 * Returns the meta object for class '{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace <em>Discrete Step Action Space</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Discrete Step Action Space</em>'.
	 * @see org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace
	 * @generated
	 */
	EClass getDiscreteStepActionSpace();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMinDelta <em>Min Delta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Delta</em>'.
	 * @see org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMinDelta()
	 * @see #getDiscreteStepActionSpace()
	 * @generated
	 */
	EAttribute getDiscreteStepActionSpace_MinDelta();

	/**
	 * Returns the meta object for the attribute '{@link org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMaxDelta <em>Max Delta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Delta</em>'.
	 * @see org.palladiosimulator.elasticity.actions.DiscreteStepActionSpace#getMaxDelta()
	 * @see #getDiscreteStepActionSpace()
	 * @generated
	 */
	EAttribute getDiscreteStepActionSpace_MaxDelta();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ActionsFactory getActionsFactory();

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
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.ActionSpecImpl <em>Action Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionSpecImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getActionSpec()
		 * @generated
		 */
		EClass ACTION_SPEC = eINSTANCE.getActionSpec();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.StepActionImpl <em>Step Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.StepActionImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getStepAction()
		 * @generated
		 */
		EClass STEP_ACTION = eINSTANCE.getStepAction();

		/**
		 * The meta object literal for the '<em><b>Step Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STEP_ACTION__STEP_VALUE = eINSTANCE.getStepAction_StepValue();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.RelativeActionImpl <em>Relative Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.RelativeActionImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getRelativeAction()
		 * @generated
		 */
		EClass RELATIVE_ACTION = eINSTANCE.getRelativeAction();

		/**
		 * The meta object literal for the '<em><b>Percentage Growth Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RELATIVE_ACTION__PERCENTAGE_GROWTH_VALUE = eINSTANCE.getRelativeAction_PercentageGrowthValue();

		/**
		 * The meta object literal for the '<em><b>Min Adjustment Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RELATIVE_ACTION__MIN_ADJUSTMENT_VALUE = eINSTANCE.getRelativeAction_MinAdjustmentValue();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.AbsoluteActionImpl <em>Absolute Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.AbsoluteActionImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getAbsoluteAction()
		 * @generated
		 */
		EClass ABSOLUTE_ACTION = eINSTANCE.getAbsoluteAction();

		/**
		 * The meta object literal for the '<em><b>Goal Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ABSOLUTE_ACTION__GOAL_VALUE = eINSTANCE.getAbsoluteAction_GoalValue();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.ActionSpaceImpl <em>Action Space</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionSpaceImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getActionSpace()
		 * @generated
		 */
		EClass ACTION_SPACE = eINSTANCE.getActionSpace();

		/**
		 * The meta object literal for the '{@link org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl <em>Discrete Step Action Space</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.palladiosimulator.elasticity.actions.impl.DiscreteStepActionSpaceImpl
		 * @see org.palladiosimulator.elasticity.actions.impl.ActionsPackageImpl#getDiscreteStepActionSpace()
		 * @generated
		 */
		EClass DISCRETE_STEP_ACTION_SPACE = eINSTANCE.getDiscreteStepActionSpace();

		/**
		 * The meta object literal for the '<em><b>Min Delta</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DISCRETE_STEP_ACTION_SPACE__MIN_DELTA = eINSTANCE.getDiscreteStepActionSpace_MinDelta();

		/**
		 * The meta object literal for the '<em><b>Max Delta</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DISCRETE_STEP_ACTION_SPACE__MAX_DELTA = eINSTANCE.getDiscreteStepActionSpace_MaxDelta();

	}

} //ActionsPackage
