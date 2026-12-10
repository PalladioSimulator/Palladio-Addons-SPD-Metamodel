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
import org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.learning.ResponseTimeTargetReward} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ResponseTimeTargetRewardItemProvider extends RewardSpecItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResponseTimeTargetRewardItemProvider(AdapterFactory adapterFactory) {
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

			addTargetResponseTimePropertyDescriptor(object);
			addOperationSignatureRefPropertyDescriptor(object);
			addAggregationPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Target Response Time feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addTargetResponseTimePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_ResponseTimeTargetReward_targetResponseTime_feature"),
				getString("_UI_PropertyDescriptor_description",
						"_UI_ResponseTimeTargetReward_targetResponseTime_feature", "_UI_ResponseTimeTargetReward_type"),
				LearningPackage.Literals.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME, true, false, false,
				ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Operation Signature Ref feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addOperationSignatureRefPropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_ResponseTimeTargetReward_operationSignatureRef_feature"),
						getString("_UI_PropertyDescriptor_description",
								"_UI_ResponseTimeTargetReward_operationSignatureRef_feature",
								"_UI_ResponseTimeTargetReward_type"),
						LearningPackage.Literals.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF, true, false,
						false, ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Aggregation feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addAggregationPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_ResponseTimeTargetReward_aggregation_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_ResponseTimeTargetReward_aggregation_feature",
						"_UI_ResponseTimeTargetReward_type"),
				LearningPackage.Literals.RESPONSE_TIME_TARGET_REWARD__AGGREGATION, true, false, false,
				ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This returns ResponseTimeTargetReward.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/ResponseTimeTargetReward"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		ResponseTimeTargetReward responseTimeTargetReward = (ResponseTimeTargetReward) object;
		return getString("_UI_ResponseTimeTargetReward_type") + " " + responseTimeTargetReward.getTargetResponseTime();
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

		switch (notification.getFeatureID(ResponseTimeTargetReward.class)) {
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__TARGET_RESPONSE_TIME:
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__OPERATION_SIGNATURE_REF:
		case LearningPackage.RESPONSE_TIME_TARGET_REWARD__AGGREGATION:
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
