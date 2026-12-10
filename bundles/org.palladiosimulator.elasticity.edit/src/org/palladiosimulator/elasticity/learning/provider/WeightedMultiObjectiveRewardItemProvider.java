/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import org.palladiosimulator.elasticity.learning.LearningPackage;
import org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.learning.WeightedMultiObjectiveReward} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class WeightedMultiObjectiveRewardItemProvider extends RewardSpecItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WeightedMultiObjectiveRewardItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addSloWeightPropertyDescriptor(object);
			addCostWeightPropertyDescriptor(object);
			addOscillationPenaltyWeightPropertyDescriptor(object);
			addTargetResponseTimePropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Slo Weight feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addSloWeightPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_WeightedMultiObjectiveReward_sloWeight_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_WeightedMultiObjectiveReward_sloWeight_feature",
						"_UI_WeightedMultiObjectiveReward_type"),
				LearningPackage.Literals.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT, true, false, false,
				ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Cost Weight feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addCostWeightPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_WeightedMultiObjectiveReward_costWeight_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_WeightedMultiObjectiveReward_costWeight_feature",
						"_UI_WeightedMultiObjectiveReward_type"),
				LearningPackage.Literals.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT, true, false, false,
				ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Oscillation Penalty Weight feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addOscillationPenaltyWeightPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_WeightedMultiObjectiveReward_oscillationPenaltyWeight_feature"),
				getString("_UI_PropertyDescriptor_description",
						"_UI_WeightedMultiObjectiveReward_oscillationPenaltyWeight_feature",
						"_UI_WeightedMultiObjectiveReward_type"),
				LearningPackage.Literals.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT, true, false,
				false, ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Target Response Time feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addTargetResponseTimePropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_WeightedMultiObjectiveReward_targetResponseTime_feature"),
						getString("_UI_PropertyDescriptor_description",
								"_UI_WeightedMultiObjectiveReward_targetResponseTime_feature",
								"_UI_WeightedMultiObjectiveReward_type"),
						LearningPackage.Literals.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME, true, false,
						false, ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This returns WeightedMultiObjectiveReward.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/WeightedMultiObjectiveReward"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		WeightedMultiObjectiveReward weightedMultiObjectiveReward = (WeightedMultiObjectiveReward) object;
		return getString("_UI_WeightedMultiObjectiveReward_type") + " " + weightedMultiObjectiveReward.getSloWeight();
	}

	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(WeightedMultiObjectiveReward.class)) {
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__SLO_WEIGHT:
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__COST_WEIGHT:
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__OSCILLATION_PENALTY_WEIGHT:
		case LearningPackage.WEIGHTED_MULTI_OBJECTIVE_REWARD__TARGET_RESPONSE_TIME:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);
	}

}
