/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.scalable.util;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import org.palladiosimulator.elasticity.scalable.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.scalable.ScalablePackage
 * @generated
 */
public class ScalableValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ScalableValidator INSTANCE = new ScalableValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "org.palladiosimulator.elasticity.scalable";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ScalableValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return ScalablePackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case ScalablePackage.SCALABLE_ARCHITECTURE:
			return validateScalableArchitecture((ScalableArchitecture) value, diagnostics, context);
		case ScalablePackage.SCALABLE_GROUP:
			return validateScalableGroup((ScalableGroup) value, diagnostics, context);
		case ScalablePackage.PATTERN_CATALOG:
			return validatePatternCatalog((PatternCatalog) value, diagnostics, context);
		case ScalablePackage.PATTERN_DEFINITION:
			return validatePatternDefinition((PatternDefinition) value, diagnostics, context);
		case ScalablePackage.ROLE_TYPE:
			return validateRoleType((RoleType) value, diagnostics, context);
		case ScalablePackage.PATTERN_APPLICATION:
			return validatePatternApplication((PatternApplication) value, diagnostics, context);
		case ScalablePackage.ROLE_FILLING:
			return validateRoleFilling((RoleFilling) value, diagnostics, context);
		case ScalablePackage.CARDINALITY_KIND:
			return validateCardinalityKind((CardinalityKind) value, diagnostics, context);
		case ScalablePackage.ARCHITECTURE_ELEMENT_KIND:
			return validateArchitectureElementKind((ArchitectureElementKind) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScalableArchitecture(ScalableArchitecture scalableArchitecture, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(scalableArchitecture, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScalableGroup(ScalableGroup scalableGroup, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(scalableGroup, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(scalableGroup, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateScalableGroup_applicationRequired(scalableGroup, diagnostics, context);
		return result;
	}

	/**
	 * Validates the applicationRequired constraint of '<em>Group</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateScalableGroup_applicationRequired(ScalableGroup scalableGroup, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "applicationRequired", getObjectLabel(scalableGroup, context) },
								new Object[] { scalableGroup }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePatternCatalog(PatternCatalog patternCatalog, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(patternCatalog, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePatternDefinition(PatternDefinition patternDefinition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(patternDefinition, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(patternDefinition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validatePatternDefinition_patternIdSet(patternDefinition, diagnostics, context);
		return result;
	}

	/**
	 * Validates the patternIdSet constraint of '<em>Pattern Definition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePatternDefinition_patternIdSet(PatternDefinition patternDefinition,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "patternIdSet", getObjectLabel(patternDefinition, context) },
								new Object[] { patternDefinition }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRoleType(RoleType roleType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(roleType, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePatternApplication(PatternApplication patternApplication, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(patternApplication, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(patternApplication, diagnostics, context);
		if (result || diagnostics != null)
			result &= validatePatternApplication_definitionSet(patternApplication, diagnostics, context);
		return result;
	}

	/**
	 * Validates the definitionSet constraint of '<em>Pattern Application</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePatternApplication_definitionSet(PatternApplication patternApplication,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "definitionSet", getObjectLabel(patternApplication, context) },
								new Object[] { patternApplication }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRoleFilling(RoleFilling roleFilling, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(roleFilling, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRoleFilling_roleSet(roleFilling, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRoleFilling_elementRefSet(roleFilling, diagnostics, context);
		return result;
	}

	/**
	 * Validates the roleSet constraint of '<em>Role Filling</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRoleFilling_roleSet(RoleFilling roleFilling, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "roleSet", getObjectLabel(roleFilling, context) },
								new Object[] { roleFilling }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the elementRefSet constraint of '<em>Role Filling</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRoleFilling_elementRefSet(RoleFilling roleFilling, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "elementRefSet", getObjectLabel(roleFilling, context) },
								new Object[] { roleFilling }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCardinalityKind(CardinalityKind cardinalityKind, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArchitectureElementKind(ArchitectureElementKind architectureElementKind,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //ScalableValidator
