/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.reactive.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import org.palladiosimulator.elasticity.observations.ObservationsFactory;

import org.palladiosimulator.elasticity.reactive.ComparisonTrigger;
import org.palladiosimulator.elasticity.reactive.ReactiveFactory;
import org.palladiosimulator.elasticity.reactive.ReactivePackage;
import org.palladiosimulator.elasticity.reactive.RelationalOperator;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.reactive.ComparisonTrigger} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ComparisonTriggerItemProvider extends TriggerExpressionItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ComparisonTriggerItemProvider(AdapterFactory adapterFactory) {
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

			addRelationalOperatorPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Relational Operator feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addRelationalOperatorPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_ComparisonTrigger_relationalOperator_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_ComparisonTrigger_relationalOperator_feature",
						"_UI_ComparisonTrigger_type"),
				ReactivePackage.Literals.COMPARISON_TRIGGER__RELATIONAL_OPERATOR, true, false, false,
				ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(ReactivePackage.Literals.COMPARISON_TRIGGER__OBSERVATION);
			childrenFeatures.add(ReactivePackage.Literals.COMPARISON_TRIGGER__EXPECTED);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns ComparisonTrigger.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/ComparisonTrigger"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		RelationalOperator labelValue = ((ComparisonTrigger) object).getRelationalOperator();
		String label = labelValue == null ? null : labelValue.toString();
		return label == null || label.length() == 0 ? getString("_UI_ComparisonTrigger_type")
				: getString("_UI_ComparisonTrigger_type") + " " + label;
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

		switch (notification.getFeatureID(ComparisonTrigger.class)) {
		case ReactivePackage.COMPARISON_TRIGGER__RELATIONAL_OPERATOR:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case ReactivePackage.COMPARISON_TRIGGER__OBSERVATION:
		case ReactivePackage.COMPARISON_TRIGGER__EXPECTED:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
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

		newChildDescriptors.add(createChildParameter(ReactivePackage.Literals.COMPARISON_TRIGGER__OBSERVATION,
				ObservationsFactory.eINSTANCE.createObservationSpec()));

		newChildDescriptors.add(createChildParameter(ReactivePackage.Literals.COMPARISON_TRIGGER__EXPECTED,
				ReactiveFactory.eINSTANCE.createExpectedPercentage()));

		newChildDescriptors.add(createChildParameter(ReactivePackage.Literals.COMPARISON_TRIGGER__EXPECTED,
				ReactiveFactory.eINSTANCE.createExpectedCount()));

		newChildDescriptors.add(createChildParameter(ReactivePackage.Literals.COMPARISON_TRIGGER__EXPECTED,
				ReactiveFactory.eINSTANCE.createExpectedTime()));
	}

}
