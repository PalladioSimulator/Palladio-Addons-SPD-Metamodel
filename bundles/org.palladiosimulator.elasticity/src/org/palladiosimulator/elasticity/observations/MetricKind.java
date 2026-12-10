/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Metric Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.observations.ObservationsPackage#getMetricKind()
 * @model
 * @generated
 */
public enum MetricKind implements Enumerator {
	/**
	 * The '<em><b>CPU UTILIZATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CPU_UTILIZATION_VALUE
	 * @generated
	 * @ordered
	 */
	CPU_UTILIZATION(0, "CPU_UTILIZATION", "CPU_UTILIZATION"),

	/**
	 * The '<em><b>MEMORY UTILIZATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MEMORY_UTILIZATION_VALUE
	 * @generated
	 * @ordered
	 */
	MEMORY_UTILIZATION(0, "MEMORY_UTILIZATION", "MEMORY_UTILIZATION"),

	/**
	 * The '<em><b>HDD UTILIZATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HDD_UTILIZATION_VALUE
	 * @generated
	 * @ordered
	 */
	HDD_UTILIZATION(0, "HDD_UTILIZATION", "HDD_UTILIZATION"),

	/**
	 * The '<em><b>NETWORK UTILIZATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NETWORK_UTILIZATION_VALUE
	 * @generated
	 * @ordered
	 */
	NETWORK_UTILIZATION(0, "NETWORK_UTILIZATION", "NETWORK_UTILIZATION"),

	/**
	 * The '<em><b>TASK COUNT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TASK_COUNT_VALUE
	 * @generated
	 * @ordered
	 */
	TASK_COUNT(0, "TASK_COUNT", "TASK_COUNT"),

	/**
	 * The '<em><b>NUMBER OF ELEMENTS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NUMBER_OF_ELEMENTS_VALUE
	 * @generated
	 * @ordered
	 */
	NUMBER_OF_ELEMENTS(0, "NUMBER_OF_ELEMENTS", "NUMBER_OF_ELEMENTS"),

	/**
	 * The '<em><b>OPERATION RESPONSE TIME</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OPERATION_RESPONSE_TIME_VALUE
	 * @generated
	 * @ordered
	 */
	OPERATION_RESPONSE_TIME(0, "OPERATION_RESPONSE_TIME", "OPERATION_RESPONSE_TIME"),

	/**
	 * The '<em><b>QUEUE LENGTH</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUEUE_LENGTH_VALUE
	 * @generated
	 * @ordered
	 */
	QUEUE_LENGTH(0, "QUEUE_LENGTH", "QUEUE_LENGTH"),

	/**
	 * The '<em><b>SIMULATION TIME</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SIMULATION_TIME_VALUE
	 * @generated
	 * @ordered
	 */
	SIMULATION_TIME(0, "SIMULATION_TIME", "SIMULATION_TIME"),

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
	 * The '<em><b>CPU UTILIZATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CPU_UTILIZATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CPU_UTILIZATION_VALUE = 0;

	/**
	 * The '<em><b>MEMORY UTILIZATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MEMORY_UTILIZATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int MEMORY_UTILIZATION_VALUE = 0;

	/**
	 * The '<em><b>HDD UTILIZATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HDD_UTILIZATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HDD_UTILIZATION_VALUE = 0;

	/**
	 * The '<em><b>NETWORK UTILIZATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NETWORK_UTILIZATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NETWORK_UTILIZATION_VALUE = 0;

	/**
	 * The '<em><b>TASK COUNT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TASK_COUNT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TASK_COUNT_VALUE = 0;

	/**
	 * The '<em><b>NUMBER OF ELEMENTS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NUMBER_OF_ELEMENTS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NUMBER_OF_ELEMENTS_VALUE = 0;

	/**
	 * The '<em><b>OPERATION RESPONSE TIME</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OPERATION_RESPONSE_TIME
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OPERATION_RESPONSE_TIME_VALUE = 0;

	/**
	 * The '<em><b>QUEUE LENGTH</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUEUE_LENGTH
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int QUEUE_LENGTH_VALUE = 0;

	/**
	 * The '<em><b>SIMULATION TIME</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SIMULATION_TIME
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SIMULATION_TIME_VALUE = 0;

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
	 * An array of all the '<em><b>Metric Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final MetricKind[] VALUES_ARRAY = new MetricKind[] { CPU_UTILIZATION, MEMORY_UTILIZATION,
			HDD_UTILIZATION, NETWORK_UTILIZATION, TASK_COUNT, NUMBER_OF_ELEMENTS, OPERATION_RESPONSE_TIME, QUEUE_LENGTH,
			SIMULATION_TIME, CUSTOM, };

	/**
	 * A public read-only list of all the '<em><b>Metric Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<MetricKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Metric Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static MetricKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			MetricKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Metric Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static MetricKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			MetricKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Metric Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static MetricKind get(int value) {
		switch (value) {
		case CPU_UTILIZATION_VALUE:
			return CPU_UTILIZATION;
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
	private MetricKind(int value, String name, String literal) {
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

} //MetricKind
