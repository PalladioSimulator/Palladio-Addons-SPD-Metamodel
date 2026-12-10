/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.util;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import org.palladiosimulator.elasticity.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.ElasticityPackage
 * @generated
 */
public class ElasticityValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ElasticityValidator INSTANCE = new ElasticityValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "org.palladiosimulator.elasticity";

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
	public ElasticityValidator() {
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
		return ElasticityPackage.eINSTANCE;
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
		case ElasticityPackage.ELASTICITY_VIEWPOINT:
			return validateElasticityViewpoint((ElasticityViewpoint) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityViewpoint(ElasticityViewpoint elasticityViewpoint, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(elasticityViewpoint, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateElasticityViewpoint_hasGroups(elasticityViewpoint, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateElasticityViewpoint_hasPolicies(elasticityViewpoint, diagnostics, context);
		return result;
	}

	/**
	 * Validates the hasGroups constraint of '<em>Viewpoint</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityViewpoint_hasGroups(ElasticityViewpoint elasticityViewpoint,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "hasGroups", getObjectLabel(elasticityViewpoint, context) },
								new Object[] { elasticityViewpoint }, context));
			}
			return false;
		}
		return true;
	}

	/**
	 * Validates the hasPolicies constraint of '<em>Viewpoint</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateElasticityViewpoint_hasPolicies(ElasticityViewpoint elasticityViewpoint,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (false) {
			if (diagnostics != null) {
				diagnostics.add(
						createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0, "_UI_GenericConstraint_diagnostic",
								new Object[] { "hasPolicies", getObjectLabel(elasticityViewpoint, context) },
								new Object[] { elasticityViewpoint }, context));
			}
			return false;
		}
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

} //ElasticityValidator
