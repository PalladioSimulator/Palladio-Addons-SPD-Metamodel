/**
 * Copyright by palladiosimulator.org
 */
package org.palladiosimulator.elasticity.presentation;

import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.URIConverter;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.emf.edit.domain.AdapterFactoryEditingDomain;
import org.eclipse.emf.edit.domain.EditingDomain;

/**
 * Ensures the shipped PCM well-known pattern catalog is in the editor
 * {@link ResourceSet} (same idea as loading {@code pathmap://PCM_MODELS/...}).
 */
public final class ElasticityCatalogLoader {

	public static final String PATHMAP_PREFIX = "pathmap://ELASTICITY_CATALOG/";

	public static final URI PATHMAP_BASE = URI.createURI(PATHMAP_PREFIX);

	public static final URI PLATFORM_BASE = URI
			.createURI("platform:/plugin/org.palladiosimulator.elasticity/catalog/");

	public static final URI WELL_KNOWN_CATALOG_URI = URI
			.createURI(PATHMAP_PREFIX + "pcm-well-known.elasticitycatalog");

	public static final URI WELL_KNOWN_CATALOG_PLATFORM_URI = URI
			.createURI("platform:/plugin/org.palladiosimulator.elasticity/catalog/pcm-well-known.elasticitycatalog");

	private ElasticityCatalogLoader() {
	}

	/**
	 * Loads the well-known catalog if missing and marks it read-only so Save
	 * does not try to write into the plug-in.
	 */
	public static void ensureWellKnownCatalogLoaded(EditingDomain editingDomain) {
		if (editingDomain == null) {
			return;
		}
		ResourceSet resourceSet = editingDomain.getResourceSet();
		ensureCatalogUriSupport(resourceSet);

		Resource existing = findCatalogResource(resourceSet);
		if (existing != null) {
			if (!existing.isLoaded()) {
				try {
					existing.load(resourceSet.getLoadOptions());
				} catch (Exception exception) {
					ElasticityEditorPlugin.INSTANCE.log(exception);
				}
			}
			markReadOnly(editingDomain, existing);
			return;
		}

		Resource catalog = null;
		try {
			catalog = resourceSet.getResource(WELL_KNOWN_CATALOG_URI, true);
		} catch (RuntimeException primary) {
			try {
				catalog = resourceSet.getResource(WELL_KNOWN_CATALOG_PLATFORM_URI, true);
			} catch (RuntimeException secondary) {
				ElasticityEditorPlugin.INSTANCE.log(primary);
				ElasticityEditorPlugin.INSTANCE.log(secondary);
				return;
			}
		}
		markReadOnly(editingDomain, catalog);
	}

	/**
	 * Registers pathmap + {@code .elasticitycatalog} factory on this resource set
	 * (in case the plug-in extension has not been applied yet).
	 */
	public static void ensureCatalogUriSupport(ResourceSet resourceSet) {
		URIConverter converter = resourceSet.getURIConverter();
		Map<URI, URI> uriMap = converter.getURIMap();
		if (!uriMap.containsKey(PATHMAP_BASE)) {
			uriMap.put(PATHMAP_BASE, PLATFORM_BASE);
		}
		Map<String, Object> factoryMap = resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap();
		if (!factoryMap.containsKey("elasticitycatalog")) {
			factoryMap.put("elasticitycatalog", new XMIResourceFactoryImpl());
		}
	}

	private static Resource findCatalogResource(ResourceSet resourceSet) {
		for (Resource resource : resourceSet.getResources()) {
			URI uri = resource.getURI();
			if (WELL_KNOWN_CATALOG_URI.equals(uri) || WELL_KNOWN_CATALOG_PLATFORM_URI.equals(uri)
					|| (uri != null && uri.toString().endsWith("pcm-well-known.elasticitycatalog"))) {
				return resource;
			}
		}
		return null;
	}

	private static void markReadOnly(EditingDomain editingDomain, Resource catalog) {
		if (catalog == null || !(editingDomain instanceof AdapterFactoryEditingDomain)) {
			return;
		}
		Map<Resource, Boolean> readOnlyMap = ((AdapterFactoryEditingDomain) editingDomain).getResourceToReadOnlyMap();
		if (readOnlyMap != null) {
			readOnlyMap.put(catalog, Boolean.TRUE);
		}
	}
}
