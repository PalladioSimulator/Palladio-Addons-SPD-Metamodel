/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.policies.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

import org.palladiosimulator.elasticity.core.NamedEntity;

import org.palladiosimulator.elasticity.policies.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see org.palladiosimulator.elasticity.policies.PoliciesPackage
 * @generated
 */
public class PoliciesAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PoliciesPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PoliciesAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = PoliciesPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PoliciesSwitch<Adapter> modelSwitch = new PoliciesSwitch<Adapter>() {
		@Override
		public Adapter caseElasticityPolicySet(ElasticityPolicySet object) {
			return createElasticityPolicySetAdapter();
		}

		@Override
		public Adapter caseElasticityPolicy(ElasticityPolicy object) {
			return createElasticityPolicyAdapter();
		}

		@Override
		public Adapter caseDecisionProcedure(DecisionProcedure object) {
			return createDecisionProcedureAdapter();
		}

		@Override
		public Adapter caseReactiveRuleProcedure(ReactiveRuleProcedure object) {
			return createReactiveRuleProcedureAdapter();
		}

		@Override
		public Adapter caseScheduledProcedure(ScheduledProcedure object) {
			return createScheduledProcedureAdapter();
		}

		@Override
		public Adapter caseLearningProcedure(LearningProcedure object) {
			return createLearningProcedureAdapter();
		}

		@Override
		public Adapter caseCompositeProcedure(CompositeProcedure object) {
			return createCompositeProcedureAdapter();
		}

		@Override
		public Adapter caseNamedEntity(NamedEntity object) {
			return createNamedEntityAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicySet <em>Elasticity Policy Set</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicySet
	 * @generated
	 */
	public Adapter createElasticityPolicySetAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.ElasticityPolicy <em>Elasticity Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.ElasticityPolicy
	 * @generated
	 */
	public Adapter createElasticityPolicyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.DecisionProcedure <em>Decision Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.DecisionProcedure
	 * @generated
	 */
	public Adapter createDecisionProcedureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure <em>Reactive Rule Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.ReactiveRuleProcedure
	 * @generated
	 */
	public Adapter createReactiveRuleProcedureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.ScheduledProcedure <em>Scheduled Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.ScheduledProcedure
	 * @generated
	 */
	public Adapter createScheduledProcedureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.LearningProcedure <em>Learning Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.LearningProcedure
	 * @generated
	 */
	public Adapter createLearningProcedureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.policies.CompositeProcedure <em>Composite Procedure</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.policies.CompositeProcedure
	 * @generated
	 */
	public Adapter createCompositeProcedureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.palladiosimulator.elasticity.core.NamedEntity <em>Named Entity</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.palladiosimulator.elasticity.core.NamedEntity
	 * @generated
	 */
	public Adapter createNamedEntityAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //PoliciesAdapterFactory
