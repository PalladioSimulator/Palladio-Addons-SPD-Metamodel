/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import org.palladiosimulator.elasticity.actions.ActionsFactory;

import org.palladiosimulator.elasticity.policies.PoliciesPackage;
import org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure;

import org.palladiosimulator.elasticity.reactive.ReactiveFactory;

import org.palladiosimulator.elasticity.provider.ArchitectPresentation;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ReactiveRuleProcedureItemProvider extends DecisionProcedureItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ReactiveRuleProcedureItemProvider(AdapterFactory adapterFactory) {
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

		}
		return itemPropertyDescriptors;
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
			childrenFeatures.add(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__TRIGGER);
			childrenFeatures.add(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__EFFECT);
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
	 * This returns ReactiveRuleProcedure.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage(ArchitectPresentation.ICON_POLICY));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getText(Object object) {
		return ArchitectPresentation.procedureKind((ReactiveRuleProcedure) object);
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

		switch (notification.getFeatureID(ReactiveRuleProcedure.class)) {
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__TRIGGER:
		case PoliciesPackage.REACTIVE_RULE_PROCEDURE__EFFECT:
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

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__TRIGGER,
				ReactiveFactory.eINSTANCE.createComparisonTrigger()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__TRIGGER,
				ReactiveFactory.eINSTANCE.createTrendTrigger()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__TRIGGER,
				ReactiveFactory.eINSTANCE.createComposedTrigger()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__EFFECT,
				ActionsFactory.eINSTANCE.createStepAction()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__EFFECT,
				ActionsFactory.eINSTANCE.createRelativeAction()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.REACTIVE_RULE_PROCEDURE__EFFECT,
				ActionsFactory.eINSTANCE.createAbsoluteAction()));
	}

}
