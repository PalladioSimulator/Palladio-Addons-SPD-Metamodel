package org.palladiosimulator.elasticity.enactment;

/**
 * The integer the interpreter has already decided for one policy.
 * {@code assembliesPerHost} is the density recorded from the allocation at the
 * start of the run. A null value asks the enactment to derive it from the model
 * it was given, which is correct for a batch input and wrong after earlier steps
 * have changed the unit container.
 */
public final class EnactmentRequest {

    private final String policyId;
    private final int delta;
    private final Integer assembliesPerHost;

    public EnactmentRequest(String policyId, int delta, Integer assembliesPerHost) {
        this.policyId = policyId;
        this.delta = delta;
        this.assembliesPerHost = assembliesPerHost;
    }

    public String getPolicyId() {
        return policyId;
    }

    public int getDelta() {
        return delta;
    }

    public Integer getAssembliesPerHost() {
        return assembliesPerHost;
    }
}
