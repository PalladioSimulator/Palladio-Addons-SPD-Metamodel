/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.provider;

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

import org.palladiosimulator.elasticity.core.provider.NamedEntityItemProvider;

import org.palladiosimulator.elasticity.provider.ElasticityEditPlugin;

import org.palladiosimulator.elasticity.provider.ArchitectPresentation;

import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.ScalableFactory;
import org.palladiosimulator.elasticity.scalable.ScalablePackage;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.scalable.PatternDefinition} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class PatternDefinitionItemProvider extends NamedEntityItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PatternDefinitionItemProvider(AdapterFactory adapterFactory) {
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

			addPatternIdPropertyDescriptor(object);
			addDefaultCardinalitySemanticsPropertyDescriptor(object);
			addSpecRefPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Pattern Id feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addPatternIdPropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_PatternDefinition_patternId_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_PatternDefinition_patternId_feature",
								"_UI_PatternDefinition_type"),
						ScalablePackage.Literals.PATTERN_DEFINITION__PATTERN_ID, true, false, false,
						ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Default Cardinality Semantics feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addDefaultCardinalitySemanticsPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_PatternDefinition_defaultCardinalitySemantics_feature"),
				getString("_UI_PropertyDescriptor_description",
						"_UI_PatternDefinition_defaultCardinalitySemantics_feature", "_UI_PatternDefinition_type"),
				ScalablePackage.Literals.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS, true, false, false,
				ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Spec Ref feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addSpecRefPropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_PatternDefinition_specRef_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_PatternDefinition_specRef_feature",
								"_UI_PatternDefinition_type"),
						ScalablePackage.Literals.PATTERN_DEFINITION__SPEC_REF, true, false, false,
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
			childrenFeatures.add(ScalablePackage.Literals.PATTERN_DEFINITION__ROLES);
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
	 * This returns PatternDefinition.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage(ArchitectPresentation.ICON_CATALOG));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * Prefer entityName / patternId over opaque id in combo boxes.
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getText(Object object) {
		PatternDefinition definition = (PatternDefinition) object;
		if (definition.eIsProxy()) {
			org.eclipse.emf.common.util.URI uri = ((org.eclipse.emf.ecore.InternalEObject) definition).eProxyURI();
			String fragment = uri != null ? uri.fragment() : null;
			return fragment != null && fragment.length() != 0
					? getString("_UI_PatternDefinition_type") + " " + fragment
					: getString("_UI_PatternDefinition_type") + " (unresolved)";
		}
		String name = definition.getEntityName();
		String patternId = definition.getPatternId();
		if (name != null && name.length() != 0) {
			return patternId != null && patternId.length() != 0 ? name + " — " + patternId : name;
		}
		if (patternId != null && patternId.length() != 0) {
			return patternId;
		}
		String id = definition.getId();
		return id == null || id.length() == 0 ? getString("_UI_PatternDefinition_type") : id;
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

		switch (notification.getFeatureID(PatternDefinition.class)) {
		case ScalablePackage.PATTERN_DEFINITION__PATTERN_ID:
		case ScalablePackage.PATTERN_DEFINITION__DEFAULT_CARDINALITY_SEMANTICS:
		case ScalablePackage.PATTERN_DEFINITION__SPEC_REF:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case ScalablePackage.PATTERN_DEFINITION__ROLES:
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

		newChildDescriptors.add(createChildParameter(ScalablePackage.Literals.PATTERN_DEFINITION__ROLES,
				ScalableFactory.eINSTANCE.createRoleType()));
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
