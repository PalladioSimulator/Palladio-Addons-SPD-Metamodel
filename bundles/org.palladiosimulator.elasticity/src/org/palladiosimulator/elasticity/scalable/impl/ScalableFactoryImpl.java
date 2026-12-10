/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.palladiosimulator.elasticity.scalable.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ScalableFactoryImpl extends EFactoryImpl implements ScalableFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static ScalableFactory init() {
		try {
			ScalableFactory theScalableFactory = (ScalableFactory) EPackage.Registry.INSTANCE
					.getEFactory(ScalablePackage.eNS_URI);
			if (theScalableFactory != null) {
				return theScalableFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new ScalableFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ScalableFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case ScalablePackage.SCALABLE_ARCHITECTURE:
			return createScalableArchitecture();
		case ScalablePackage.SCALABLE_GROUP:
			return createScalableGroup();
		case ScalablePackage.PATTERN_CATALOG:
			return createPatternCatalog();
		case ScalablePackage.PATTERN_DEFINITION:
			return createPatternDefinition();
		case ScalablePackage.ROLE_TYPE:
			return createRoleType();
		case ScalablePackage.PATTERN_APPLICATION:
			return createPatternApplication();
		case ScalablePackage.ROLE_FILLING:
			return createRoleFilling();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
		case ScalablePackage.CARDINALITY_KIND:
			return createCardinalityKindFromString(eDataType, initialValue);
		case ScalablePackage.ARCHITECTURE_ELEMENT_KIND:
			return createArchitectureElementKindFromString(eDataType, initialValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
		case ScalablePackage.CARDINALITY_KIND:
			return convertCardinalityKindToString(eDataType, instanceValue);
		case ScalablePackage.ARCHITECTURE_ELEMENT_KIND:
			return convertArchitectureElementKindToString(eDataType, instanceValue);
		default:
			throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalableArchitecture createScalableArchitecture() {
		ScalableArchitectureImpl scalableArchitecture = new ScalableArchitectureImpl();
		return scalableArchitecture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalableGroup createScalableGroup() {
		ScalableGroupImpl scalableGroup = new ScalableGroupImpl();
		return scalableGroup;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternCatalog createPatternCatalog() {
		PatternCatalogImpl patternCatalog = new PatternCatalogImpl();
		return patternCatalog;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternDefinition createPatternDefinition() {
		PatternDefinitionImpl patternDefinition = new PatternDefinitionImpl();
		return patternDefinition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RoleType createRoleType() {
		RoleTypeImpl roleType = new RoleTypeImpl();
		return roleType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternApplication createPatternApplication() {
		PatternApplicationImpl patternApplication = new PatternApplicationImpl();
		return patternApplication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RoleFilling createRoleFilling() {
		RoleFillingImpl roleFilling = new RoleFillingImpl();
		return roleFilling;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CardinalityKind createCardinalityKindFromString(EDataType eDataType, String initialValue) {
		CardinalityKind result = CardinalityKind.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCardinalityKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ArchitectureElementKind createArchitectureElementKindFromString(EDataType eDataType, String initialValue) {
		ArchitectureElementKind result = ArchitectureElementKind.get(initialValue);
		if (result == null)
			throw new IllegalArgumentException(
					"The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertArchitectureElementKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalablePackage getScalablePackage() {
		return (ScalablePackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static ScalablePackage getPackage() {
		return ScalablePackage.eINSTANCE;
	}

} //ScalableFactoryImpl
