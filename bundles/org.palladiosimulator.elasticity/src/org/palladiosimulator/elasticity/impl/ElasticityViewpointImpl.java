/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.palladiosimulator.elasticity.ElasticityPackage;
import org.palladiosimulator.elasticity.ElasticityViewpoint;

import org.palladiosimulator.elasticity.core.impl.NamedEntityImpl;

import org.palladiosimulator.elasticity.policies.ElasticityPolicySet;

import org.palladiosimulator.elasticity.scalable.PatternCatalog;
import org.palladiosimulator.elasticity.scalable.ScalableArchitecture;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Viewpoint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl#getScalableArchitecture <em>Scalable Architecture</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl#getPolicySet <em>Policy Set</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.impl.ElasticityViewpointImpl#getLocalCatalog <em>Local Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ElasticityViewpointImpl extends NamedEntityImpl implements ElasticityViewpoint {
	/**
	 * The cached value of the '{@link #getScalableArchitecture() <em>Scalable Architecture</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScalableArchitecture()
	 * @generated
	 * @ordered
	 */
	protected ScalableArchitecture scalableArchitecture;

	/**
	 * The cached value of the '{@link #getPolicySet() <em>Policy Set</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPolicySet()
	 * @generated
	 * @ordered
	 */
	protected ElasticityPolicySet policySet;

	/**
	 * The cached value of the '{@link #getLocalCatalog() <em>Local Catalog</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLocalCatalog()
	 * @generated
	 * @ordered
	 */
	protected PatternCatalog localCatalog;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElasticityViewpointImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ElasticityPackage.Literals.ELASTICITY_VIEWPOINT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScalableArchitecture getScalableArchitecture() {
		return scalableArchitecture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetScalableArchitecture(ScalableArchitecture newScalableArchitecture,
			NotificationChain msgs) {
		ScalableArchitecture oldScalableArchitecture = scalableArchitecture;
		scalableArchitecture = newScalableArchitecture;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE, oldScalableArchitecture,
					newScalableArchitecture);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScalableArchitecture(ScalableArchitecture newScalableArchitecture) {
		if (newScalableArchitecture != scalableArchitecture) {
			NotificationChain msgs = null;
			if (scalableArchitecture != null)
				msgs = ((InternalEObject) scalableArchitecture).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE, null,
						msgs);
			if (newScalableArchitecture != null)
				msgs = ((InternalEObject) newScalableArchitecture).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE, null,
						msgs);
			msgs = basicSetScalableArchitecture(newScalableArchitecture, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE, newScalableArchitecture,
					newScalableArchitecture));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ElasticityPolicySet getPolicySet() {
		return policySet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPolicySet(ElasticityPolicySet newPolicySet, NotificationChain msgs) {
		ElasticityPolicySet oldPolicySet = policySet;
		policySet = newPolicySet;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET, oldPolicySet, newPolicySet);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPolicySet(ElasticityPolicySet newPolicySet) {
		if (newPolicySet != policySet) {
			NotificationChain msgs = null;
			if (policySet != null)
				msgs = ((InternalEObject) policySet).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET, null, msgs);
			if (newPolicySet != null)
				msgs = ((InternalEObject) newPolicySet).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET, null, msgs);
			msgs = basicSetPolicySet(newPolicySet, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET,
					newPolicySet, newPolicySet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PatternCatalog getLocalCatalog() {
		return localCatalog;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetLocalCatalog(PatternCatalog newLocalCatalog, NotificationChain msgs) {
		PatternCatalog oldLocalCatalog = localCatalog;
		localCatalog = newLocalCatalog;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG, oldLocalCatalog, newLocalCatalog);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLocalCatalog(PatternCatalog newLocalCatalog) {
		if (newLocalCatalog != localCatalog) {
			NotificationChain msgs = null;
			if (localCatalog != null)
				msgs = ((InternalEObject) localCatalog).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG, null, msgs);
			if (newLocalCatalog != null)
				msgs = ((InternalEObject) newLocalCatalog).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG, null, msgs);
			msgs = basicSetLocalCatalog(newLocalCatalog, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG,
					newLocalCatalog, newLocalCatalog));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE:
			return basicSetScalableArchitecture(null, msgs);
		case ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET:
			return basicSetPolicySet(null, msgs);
		case ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG:
			return basicSetLocalCatalog(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE:
			return getScalableArchitecture();
		case ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET:
			return getPolicySet();
		case ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG:
			return getLocalCatalog();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE:
			setScalableArchitecture((ScalableArchitecture) newValue);
			return;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET:
			setPolicySet((ElasticityPolicySet) newValue);
			return;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG:
			setLocalCatalog((PatternCatalog) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE:
			setScalableArchitecture((ScalableArchitecture) null);
			return;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET:
			setPolicySet((ElasticityPolicySet) null);
			return;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG:
			setLocalCatalog((PatternCatalog) null);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case ElasticityPackage.ELASTICITY_VIEWPOINT__SCALABLE_ARCHITECTURE:
			return scalableArchitecture != null;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__POLICY_SET:
			return policySet != null;
		case ElasticityPackage.ELASTICITY_VIEWPOINT__LOCAL_CATALOG:
			return localCatalog != null;
		}
		return super.eIsSet(featureID);
	}

} //ElasticityViewpointImpl
