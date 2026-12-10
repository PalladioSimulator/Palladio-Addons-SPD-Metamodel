/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.learning;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Hyper Parameters</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getLearningRate <em>Learning Rate</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getDiscountFactor <em>Discount Factor</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getEpsilon <em>Epsilon</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getInitialization <em>Initialization</em>}</li>
 * </ul>
 *
 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getLearningHyperParameters()
 * @model
 * @generated
 */
public interface LearningHyperParameters extends EObject {
	/**
	 * Returns the value of the '<em><b>Learning Rate</b></em>' attribute.
	 * The default value is <code>"0.7"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Learning Rate</em>' attribute.
	 * @see #setLearningRate(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getLearningHyperParameters_LearningRate()
	 * @model default="0.7"
	 * @generated
	 */
	double getLearningRate();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getLearningRate <em>Learning Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Learning Rate</em>' attribute.
	 * @see #getLearningRate()
	 * @generated
	 */
	void setLearningRate(double value);

	/**
	 * Returns the value of the '<em><b>Discount Factor</b></em>' attribute.
	 * The default value is <code>"0.5"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Discount Factor</em>' attribute.
	 * @see #setDiscountFactor(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getLearningHyperParameters_DiscountFactor()
	 * @model default="0.5"
	 * @generated
	 */
	double getDiscountFactor();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getDiscountFactor <em>Discount Factor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Discount Factor</em>' attribute.
	 * @see #getDiscountFactor()
	 * @generated
	 */
	void setDiscountFactor(double value);

	/**
	 * Returns the value of the '<em><b>Epsilon</b></em>' attribute.
	 * The default value is <code>"0.01"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Epsilon</em>' attribute.
	 * @see #setEpsilon(double)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getLearningHyperParameters_Epsilon()
	 * @model default="0.01"
	 * @generated
	 */
	double getEpsilon();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getEpsilon <em>Epsilon</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Epsilon</em>' attribute.
	 * @see #getEpsilon()
	 * @generated
	 */
	void setEpsilon(double value);

	/**
	 * Returns the value of the '<em><b>Initialization</b></em>' attribute.
	 * The default value is <code>"OPTIMISTIC"</code>.
	 * The literals are from the enumeration {@link org.palladiosimulator.elasticity.learning.InitializationType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Initialization</em>' attribute.
	 * @see org.palladiosimulator.elasticity.learning.InitializationType
	 * @see #setInitialization(InitializationType)
	 * @see org.palladiosimulator.elasticity.learning.LearningPackage#getLearningHyperParameters_Initialization()
	 * @model default="OPTIMISTIC"
	 * @generated
	 */
	InitializationType getInitialization();

	/**
	 * Sets the value of the '{@link org.palladiosimulator.elasticity.learning.LearningHyperParameters#getInitialization <em>Initialization</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Initialization</em>' attribute.
	 * @see org.palladiosimulator.elasticity.learning.InitializationType
	 * @see #getInitialization()
	 * @generated
	 */
	void setInitialization(InitializationType value);

} // LearningHyperParameters
