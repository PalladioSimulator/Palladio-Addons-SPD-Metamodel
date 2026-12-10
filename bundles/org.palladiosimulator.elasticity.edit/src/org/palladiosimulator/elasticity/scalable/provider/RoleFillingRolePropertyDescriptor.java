/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.provider;

import java.util.ArrayList;
import java.util.Collection;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.util.ResourceLocator;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.palladiosimulator.elasticity.scalable.PatternApplication;
import org.palladiosimulator.elasticity.scalable.PatternDefinition;
import org.palladiosimulator.elasticity.scalable.RoleFilling;
import org.palladiosimulator.elasticity.scalable.RoleType;

/**
 * Limits {@link RoleFilling#getRole()} choices to the parent
 * {@link PatternApplication}'s {@link PatternDefinition#getRoles()}.
 */
public class RoleFillingRolePropertyDescriptor extends ItemPropertyDescriptor {

	public RoleFillingRolePropertyDescriptor(AdapterFactory adapterFactory, ResourceLocator resourceLocator,
			String displayName, String description, EStructuralFeature feature, boolean isSettable, boolean multiLine,
			boolean sortChoices, Object staticImage, String category, String[] filterFlags) {
		super(adapterFactory, resourceLocator, displayName, description, feature, isSettable, multiLine, sortChoices,
				staticImage, category, filterFlags);
	}

	@Override
	public Collection<?> getChoiceOfValues(Object object) {
		PatternDefinition definition = findDefinition(object);
		if (definition == null) {
			return new ArrayList<RoleType>();
		}
		return new ArrayList<RoleType>(definition.getRoles());
	}

	private static PatternDefinition findDefinition(Object object) {
		if (!(object instanceof RoleFilling filling)) {
			return null;
		}
		if (filling.eContainer() instanceof PatternApplication application) {
			return application.getDefinition();
		}
		return null;
	}
}
