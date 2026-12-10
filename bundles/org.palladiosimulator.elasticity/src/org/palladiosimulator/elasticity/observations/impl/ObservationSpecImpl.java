/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.observations.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.palladiosimulator.elasticity.observations.AggregationMethod;
import org.palladiosimulator.elasticity.observations.MetricKind;
import org.palladiosimulator.elasticity.observations.ObservationScopeKind;
import org.palladiosimulator.elasticity.observations.ObservationSpec;
import org.palladiosimulator.elasticity.observations.ObservationsPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Observation Spec</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getMetric <em>Metric</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getCustomMetricId <em>Custom Metric Id</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getScope <em>Scope</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getAggregation <em>Aggregation</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getPcmElementRef <em>Pcm Element Ref</em>}</li>
 *   <li>{@link org.palladiosimulator.elasticity.observations.impl.ObservationSpecImpl#getWindowLength <em>Window Length</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ObservationSpecImpl extends EObjectImpl implements ObservationSpec {
	/**
	 * The default value of the '{@link #getMetric() <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetric()
	 * @generated
	 * @ordered
	 */
	protected static final MetricKind METRIC_EDEFAULT = MetricKind.CPU_UTILIZATION;

	/**
	 * The cached value of the '{@link #getMetric() <em>Metric</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetric()
	 * @generated
	 * @ordered
	 */
	protected MetricKind metric = METRIC_EDEFAULT;

	/**
	 * The default value of the '{@link #getCustomMetricId() <em>Custom Metric Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCustomMetricId()
	 * @generated
	 * @ordered
	 */
	protected static final String CUSTOM_METRIC_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCustomMetricId() <em>Custom Metric Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCustomMetricId()
	 * @generated
	 * @ordered
	 */
	protected String customMetricId = CUSTOM_METRIC_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getScope() <em>Scope</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScope()
	 * @generated
	 * @ordered
	 */
	protected static final ObservationScopeKind SCOPE_EDEFAULT = ObservationScopeKind.TARGET_GROUP_AGGREGATE;

	/**
	 * The cached value of the '{@link #getScope() <em>Scope</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScope()
	 * @generated
	 * @ordered
	 */
	protected ObservationScopeKind scope = SCOPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getAggregation() <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAggregation()
	 * @generated
	 * @ordered
	 */
	protected static final AggregationMethod AGGREGATION_EDEFAULT = AggregationMethod.AVERAGE;

	/**
	 * The cached value of the '{@link #getAggregation() <em>Aggregation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAggregation()
	 * @generated
	 * @ordered
	 */
	protected AggregationMethod aggregation = AGGREGATION_EDEFAULT;

	/**
	 * The default value of the '{@link #getPcmElementRef() <em>Pcm Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPcmElementRef()
	 * @generated
	 * @ordered
	 */
	protected static final String PCM_ELEMENT_REF_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPcmElementRef() <em>Pcm Element Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPcmElementRef()
	 * @generated
	 * @ordered
	 */
	protected String pcmElementRef = PCM_ELEMENT_REF_EDEFAULT;

	/**
	 * The default value of the '{@link #getWindowLength() <em>Window Length</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWindowLength()
	 * @generated
	 * @ordered
	 */
	protected static final double WINDOW_LENGTH_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getWindowLength() <em>Window Length</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWindowLength()
	 * @generated
	 * @ordered
	 */
	protected double windowLength = WINDOW_LENGTH_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ObservationSpecImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ObservationsPackage.Literals.OBSERVATION_SPEC;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MetricKind getMetric() {
		return metric;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMetric(MetricKind newMetric) {
		MetricKind oldMetric = metric;
		metric = newMetric == null ? METRIC_EDEFAULT : newMetric;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ObservationsPackage.OBSERVATION_SPEC__METRIC,
					oldMetric, metric));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCustomMetricId() {
		return customMetricId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCustomMetricId(String newCustomMetricId) {
		String oldCustomMetricId = customMetricId;
		customMetricId = newCustomMetricId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ObservationsPackage.OBSERVATION_SPEC__CUSTOM_METRIC_ID, oldCustomMetricId, customMetricId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ObservationScopeKind getScope() {
		return scope;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScope(ObservationScopeKind newScope) {
		ObservationScopeKind oldScope = scope;
		scope = newScope == null ? SCOPE_EDEFAULT : newScope;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ObservationsPackage.OBSERVATION_SPEC__SCOPE, oldScope,
					scope));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AggregationMethod getAggregation() {
		return aggregation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAggregation(AggregationMethod newAggregation) {
		AggregationMethod oldAggregation = aggregation;
		aggregation = newAggregation == null ? AGGREGATION_EDEFAULT : newAggregation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ObservationsPackage.OBSERVATION_SPEC__AGGREGATION,
					oldAggregation, aggregation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPcmElementRef() {
		return pcmElementRef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPcmElementRef(String newPcmElementRef) {
		String oldPcmElementRef = pcmElementRef;
		pcmElementRef = newPcmElementRef;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ObservationsPackage.OBSERVATION_SPEC__PCM_ELEMENT_REF,
					oldPcmElementRef, pcmElementRef));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getWindowLength() {
		return windowLength;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWindowLength(double newWindowLength) {
		double oldWindowLength = windowLength;
		windowLength = newWindowLength;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ObservationsPackage.OBSERVATION_SPEC__WINDOW_LENGTH,
					oldWindowLength, windowLength));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ObservationsPackage.OBSERVATION_SPEC__METRIC:
			return getMetric();
		case ObservationsPackage.OBSERVATION_SPEC__CUSTOM_METRIC_ID:
			return getCustomMetricId();
		case ObservationsPackage.OBSERVATION_SPEC__SCOPE:
			return getScope();
		case ObservationsPackage.OBSERVATION_SPEC__AGGREGATION:
			return getAggregation();
		case ObservationsPackage.OBSERVATION_SPEC__PCM_ELEMENT_REF:
			return getPcmElementRef();
		case ObservationsPackage.OBSERVATION_SPEC__WINDOW_LENGTH:
			return getWindowLength();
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
		case ObservationsPackage.OBSERVATION_SPEC__METRIC:
			setMetric((MetricKind) newValue);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__CUSTOM_METRIC_ID:
			setCustomMetricId((String) newValue);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__SCOPE:
			setScope((ObservationScopeKind) newValue);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__AGGREGATION:
			setAggregation((AggregationMethod) newValue);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__PCM_ELEMENT_REF:
			setPcmElementRef((String) newValue);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__WINDOW_LENGTH:
			setWindowLength((Double) newValue);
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
		case ObservationsPackage.OBSERVATION_SPEC__METRIC:
			setMetric(METRIC_EDEFAULT);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__CUSTOM_METRIC_ID:
			setCustomMetricId(CUSTOM_METRIC_ID_EDEFAULT);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__SCOPE:
			setScope(SCOPE_EDEFAULT);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__AGGREGATION:
			setAggregation(AGGREGATION_EDEFAULT);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__PCM_ELEMENT_REF:
			setPcmElementRef(PCM_ELEMENT_REF_EDEFAULT);
			return;
		case ObservationsPackage.OBSERVATION_SPEC__WINDOW_LENGTH:
			setWindowLength(WINDOW_LENGTH_EDEFAULT);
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
		case ObservationsPackage.OBSERVATION_SPEC__METRIC:
			return metric != METRIC_EDEFAULT;
		case ObservationsPackage.OBSERVATION_SPEC__CUSTOM_METRIC_ID:
			return CUSTOM_METRIC_ID_EDEFAULT == null ? customMetricId != null
					: !CUSTOM_METRIC_ID_EDEFAULT.equals(customMetricId);
		case ObservationsPackage.OBSERVATION_SPEC__SCOPE:
			return scope != SCOPE_EDEFAULT;
		case ObservationsPackage.OBSERVATION_SPEC__AGGREGATION:
			return aggregation != AGGREGATION_EDEFAULT;
		case ObservationsPackage.OBSERVATION_SPEC__PCM_ELEMENT_REF:
			return PCM_ELEMENT_REF_EDEFAULT == null ? pcmElementRef != null
					: !PCM_ELEMENT_REF_EDEFAULT.equals(pcmElementRef);
		case ObservationsPackage.OBSERVATION_SPEC__WINDOW_LENGTH:
			return windowLength != WINDOW_LENGTH_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (metric: ");
		result.append(metric);
		result.append(", customMetricId: ");
		result.append(customMetricId);
		result.append(", scope: ");
		result.append(scope);
		result.append(", aggregation: ");
		result.append(aggregation);
		result.append(", pcmElementRef: ");
		result.append(pcmElementRef);
		result.append(", windowLength: ");
		result.append(windowLength);
		result.append(')');
		return result.toString();
	}

} //ObservationSpecImpl
