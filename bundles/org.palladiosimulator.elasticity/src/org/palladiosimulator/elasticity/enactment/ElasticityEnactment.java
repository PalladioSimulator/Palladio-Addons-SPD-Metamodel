package org.palladiosimulator.elasticity.enactment;

import org.eclipse.emf.ecore.resource.Resource;

/**
 * Enactment operation Slingshot calls instead of the SPD {@code MainTransformation}
 * when the model is an elasticity viewpoint.
 *
 * <p>The reference behaviour is {@code enactment/enact.py} in this bundle, checked
 * by {@code enactment/test_enact.py}. An implementation applies the same delta to
 * the live resources. Objects whose ids are in neither {@link EnactmentReport#getCreatedIds()}
 * nor {@link EnactmentReport#getRemovedIds()} stay the same objects. On a refusal
 * the three Palladio resources are left unchanged. Learning and constraint state
 * are committed only when {@link EnactmentReport#isApplied()} is true, which is
 * the caller's responsibility.
 */
public interface ElasticityEnactment {

    EnactmentReport enact(Resource system, Resource allocation, Resource resourceEnvironment, Resource viewpoint,
            EnactmentRequest request);
}
