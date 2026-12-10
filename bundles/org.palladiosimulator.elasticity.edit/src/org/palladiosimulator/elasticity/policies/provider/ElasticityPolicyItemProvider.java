/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import org.palladiosimulator.elasticity.constraints.ConstraintsFactory;

import org.palladiosimulator.elasticity.core.provider.NamedEntityItemProvider;

import org.palladiosimulator.elasticity.policies.ElasticityPolicy;
import org.palladiosimulator.elasticity.policies.PoliciesFactory;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.provider.ElasticityEditPlugin;

import org.palladiosimulator.elasticity.provider.ArchitectPresentation;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.policies.ElasticityPolicy} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ElasticityPolicyItemProvider extends NamedEntityItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ElasticityPolicyItemProvider(AdapterFactory adapterFactory) {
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

			addActivePropertyDescriptor(object);
			addTargetPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Active feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addActivePropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_ElasticityPolicy_active_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_ElasticityPolicy_active_feature",
								"_UI_ElasticityPolicy_type"),
						PoliciesPackage.Literals.ELASTICITY_POLICY__ACTIVE, true, false, false,
						ItemPropertyDescriptor.BOOLEAN_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Target feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addTargetPropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_ElasticityPolicy_target_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_ElasticityPolicy_target_feature",
								"_UI_ElasticityPolicy_type"),
						PoliciesPackage.Literals.ELASTICITY_POLICY__TARGET, true, false, true, null, null, null));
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
			childrenFeatures.add(PoliciesPackage.Literals.ELASTICITY_POLICY__DECISION);
			childrenFeatures.add(PoliciesPackage.Literals.ELASTICITY_POLICY__POLICY_CONSTRAINTS);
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
	 * This returns ElasticityPolicy.gif.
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
		return ArchitectPresentation.policyText((ElasticityPolicy) object);
	}

	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(ElasticityPolicy.class)) {
		case PoliciesPackage.ELASTICITY_POLICY__ACTIVE:
		case PoliciesPackage.ELASTICITY_POLICY__TARGET:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case PoliciesPackage.ELASTICITY_POLICY__DECISION:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, true));
			return;
		case PoliciesPackage.ELASTICITY_POLICY__POLICY_CONSTRAINTS:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
			return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * Procedure commands read as Reactive rule, Schedule, Learning, and Composite.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getCreateChildText(Object owner, Object feature, Object child, Collection<?> selection) {
		String text = ArchitectPresentation.creationText(child);
		return text.isEmpty() ? super.getCreateChildText(owner, feature, child, selection) : text;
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

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__DECISION,
				PoliciesFactory.eINSTANCE.createReactiveRuleProcedure()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__DECISION,
				PoliciesFactory.eINSTANCE.createScheduledProcedure()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__DECISION,
				PoliciesFactory.eINSTANCE.createLearningProcedure()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__DECISION,
				PoliciesFactory.eINSTANCE.createCompositeProcedure()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__POLICY_CONSTRAINTS,
				ConstraintsFactory.eINSTANCE.createCooldownConstraint()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.ELASTICITY_POLICY__POLICY_CONSTRAINTS,
				ConstraintsFactory.eINSTANCE.createIntervalConstraint()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return ElasticityEditPlugin.INSTANCE;
	}

}
