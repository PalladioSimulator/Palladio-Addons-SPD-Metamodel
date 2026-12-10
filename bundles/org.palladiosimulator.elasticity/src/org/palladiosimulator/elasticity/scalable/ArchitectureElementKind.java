/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Architecture Element Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * Optional expected architecture kind for a RoleType / RoleFilling. CUSTOM for research-specific elements.
 * <!-- end-model-doc -->
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage#getArchitectureElementKind()
 * @model
 * @generated
 */
public enum ArchitectureElementKind implements Enumerator {
	/**
	 * The '<em><b>RESOURCE CONTAINER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #RESOURCE_CONTAINER_VALUE
	 * @generated
	 * @ordered
	 */
	RESOURCE_CONTAINER(0, "RESOURCE_CONTAINER", "RESOURCE_CONTAINER"),

	/**
	 * The '<em><b>RESOURCE ENVIRONMENT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #RESOURCE_ENVIRONMENT_VALUE
	 * @generated
	 * @ordered
	 */
	RESOURCE_ENVIRONMENT(0, "RESOURCE_ENVIRONMENT", "RESOURCE_ENVIRONMENT"),

	/**
	 * The '<em><b>LINKING RESOURCE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LINKING_RESOURCE_VALUE
	 * @generated
	 * @ordered
	 */
	LINKING_RESOURCE(0, "LINKING_RESOURCE", "LINKING_RESOURCE"),

	/**
	 * The '<em><b>ASSEMBLY CONTEXT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ASSEMBLY_CONTEXT_VALUE
	 * @generated
	 * @ordered
	 */
	ASSEMBLY_CONTEXT(0, "ASSEMBLY_CONTEXT", "ASSEMBLY_CONTEXT"),

	/**
	 * The '<em><b>PASSIVE RESOURCE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PASSIVE_RESOURCE_VALUE
	 * @generated
	 * @ordered
	 */
	PASSIVE_RESOURCE(0, "PASSIVE_RESOURCE", "PASSIVE_RESOURCE"),

	/**
	 * The '<em><b>USAGE SCENARIO</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #USAGE_SCENARIO_VALUE
	 * @generated
	 * @ordered
	 */
	USAGE_SCENARIO(0, "USAGE_SCENARIO", "USAGE_SCENARIO"),

	/**
	 * The '<em><b>CUSTOM</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CUSTOM_VALUE
	 * @generated
	 * @ordered
	 */
	CUSTOM(0, "CUSTOM", "CUSTOM");

	/**
	 * The '<em><b>RESOURCE CONTAINER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #RESOURCE_CONTAINER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int RESOURCE_CONTAINER_VALUE = 0;

	/**
	 * The '<em><b>RESOURCE ENVIRONMENT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #RESOURCE_ENVIRONMENT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int RESOURCE_ENVIRONMENT_VALUE = 0;

	/**
	 * The '<em><b>LINKING RESOURCE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LINKING_RESOURCE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int LINKING_RESOURCE_VALUE = 0;

	/**
	 * The '<em><b>ASSEMBLY CONTEXT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ASSEMBLY_CONTEXT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ASSEMBLY_CONTEXT_VALUE = 0;

	/**
	 * The '<em><b>PASSIVE RESOURCE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PASSIVE_RESOURCE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int PASSIVE_RESOURCE_VALUE = 0;

	/**
	 * The '<em><b>USAGE SCENARIO</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #USAGE_SCENARIO
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int USAGE_SCENARIO_VALUE = 0;

	/**
	 * The '<em><b>CUSTOM</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CUSTOM
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CUSTOM_VALUE = 0;

	/**
	 * An array of all the '<em><b>Architecture Element Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ArchitectureElementKind[] VALUES_ARRAY = new ArchitectureElementKind[] { RESOURCE_CONTAINER,
			RESOURCE_ENVIRONMENT, LINKING_RESOURCE, ASSEMBLY_CONTEXT, PASSIVE_RESOURCE, USAGE_SCENARIO, CUSTOM, };

	/**
	 * A public read-only list of all the '<em><b>Architecture Element Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ArchitectureElementKind> VALUES = Collections
			.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Architecture Element Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ArchitectureElementKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ArchitectureElementKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Architecture Element Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ArchitectureElementKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ArchitectureElementKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Architecture Element Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ArchitectureElementKind get(int value) {
		switch (value) {
		case RESOURCE_CONTAINER_VALUE:
			return RESOURCE_CONTAINER;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private ArchitectureElementKind(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
		return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
		return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}

} //ArchitectureElementKind
