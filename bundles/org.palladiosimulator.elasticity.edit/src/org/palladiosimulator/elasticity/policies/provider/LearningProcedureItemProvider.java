/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import org.palladiosimulator.elasticity.actions.ActionsFactory;

import org.palladiosimulator.elasticity.learning.LearningFactory;

import org.palladiosimulator.elasticity.observations.ObservationsFactory;

import org.palladiosimulator.elasticity.policies.LearningProcedure;
import org.palladiosimulator.elasticity.policies.PoliciesPackage;

import org.palladiosimulator.elasticity.provider.ArchitectPresentation;

/**
 * This is the item provider adapter for a {@link org.palladiosimulator.elasticity.policies.LearningProcedure} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class LearningProcedureItemProvider extends DecisionProcedureItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LearningProcedureItemProvider(AdapterFactory adapterFactory) {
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

			addIntervalPropertyDescriptor(object);
			addIntervalOffsetPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Interval feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addIntervalPropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_LearningProcedure_interval_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_LearningProcedure_interval_feature",
								"_UI_LearningProcedure_type"),
						PoliciesPackage.Literals.LEARNING_PROCEDURE__INTERVAL, true, false, false,
						ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
	}

	/**
	 * This adds a property descriptor for the Interval Offset feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addIntervalOffsetPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add(createItemPropertyDescriptor(
				((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(), getResourceLocator(),
				getString("_UI_LearningProcedure_intervalOffset_feature"),
				getString("_UI_PropertyDescriptor_description", "_UI_LearningProcedure_intervalOffset_feature",
						"_UI_LearningProcedure_type"),
				PoliciesPackage.Literals.LEARNING_PROCEDURE__INTERVAL_OFFSET, true, false, false,
				ItemPropertyDescriptor.REAL_VALUE_IMAGE, null, null));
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
			childrenFeatures.add(PoliciesPackage.Literals.LEARNING_PROCEDURE__OBSERVATIONS);
			childrenFeatures.add(PoliciesPackage.Literals.LEARNING_PROCEDURE__ACTION_SPACE);
			childrenFeatures.add(PoliciesPackage.Literals.LEARNING_PROCEDURE__REWARD);
			childrenFeatures.add(PoliciesPackage.Literals.LEARNING_PROCEDURE__HYPER_PARAMETERS);
			childrenFeatures.add(PoliciesPackage.Literals.LEARNING_PROCEDURE__ALGORITHM);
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
	 * This returns LearningProcedure.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage(ArchitectPresentation.ICON_LEARNING));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getText(Object object) {
		return ArchitectPresentation.procedureKind((LearningProcedure) object);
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

		switch (notification.getFeatureID(LearningProcedure.class)) {
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL:
		case PoliciesPackage.LEARNING_PROCEDURE__INTERVAL_OFFSET:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case PoliciesPackage.LEARNING_PROCEDURE__OBSERVATIONS:
		case PoliciesPackage.LEARNING_PROCEDURE__ACTION_SPACE:
		case PoliciesPackage.LEARNING_PROCEDURE__REWARD:
		case PoliciesPackage.LEARNING_PROCEDURE__HYPER_PARAMETERS:
		case PoliciesPackage.LEARNING_PROCEDURE__ALGORITHM:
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

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__OBSERVATIONS,
				ObservationsFactory.eINSTANCE.createObservationSpec()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__ACTION_SPACE,
				ActionsFactory.eINSTANCE.createDiscreteStepActionSpace()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__REWARD,
				LearningFactory.eINSTANCE.createResponseTimeTargetReward()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__REWARD,
				LearningFactory.eINSTANCE.createWeightedMultiObjectiveReward()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__HYPER_PARAMETERS,
				LearningFactory.eINSTANCE.createLearningHyperParameters()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__ALGORITHM,
				LearningFactory.eINSTANCE.createFuzzyQLearning()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__ALGORITHM,
				LearningFactory.eINSTANCE.createFuzzySARSA()));

		newChildDescriptors.add(createChildParameter(PoliciesPackage.Literals.LEARNING_PROCEDURE__ALGORITHM,
				LearningFactory.eINSTANCE.createTabularQLearning()));
	}

}
