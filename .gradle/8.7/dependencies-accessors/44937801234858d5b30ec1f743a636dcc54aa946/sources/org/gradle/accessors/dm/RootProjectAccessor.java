package org.gradle.accessors.dm;

import org.gradle.api.NonNullApi;
import org.gradle.api.artifacts.ProjectDependency;
import org.gradle.api.internal.artifacts.dependencies.ProjectDependencyInternal;
import org.gradle.api.internal.artifacts.DefaultProjectDependencyFactory;
import org.gradle.api.internal.artifacts.dsl.dependencies.ProjectFinder;
import org.gradle.api.internal.catalog.DelegatingProjectDependency;
import org.gradle.api.internal.catalog.TypeSafeProjectDependencyFactory;
import javax.inject.Inject;

@NonNullApi
public class RootProjectAccessor extends TypeSafeProjectDependencyFactory {


    @Inject
    public RootProjectAccessor(DefaultProjectDependencyFactory factory, ProjectFinder finder) {
        super(factory, finder);
    }

    /**
     * Creates a project dependency on the project at path ":"
     */
    public InnerTuneProjectDependency getInnerTune() { return new InnerTuneProjectDependency(getFactory(), create(":")); }

    /**
     * Creates a project dependency on the project at path ":app"
     */
    public AppProjectDependency getApp() { return new AppProjectDependency(getFactory(), create(":app")); }

    /**
     * Creates a project dependency on the project at path ":innertube"
     */
    public InnertubeProjectDependency getInnertube() { return new InnertubeProjectDependency(getFactory(), create(":innertube")); }

    /**
     * Creates a project dependency on the project at path ":kizzy"
     */
    public KizzyProjectDependency getKizzy() { return new KizzyProjectDependency(getFactory(), create(":kizzy")); }

    /**
     * Creates a project dependency on the project at path ":kugou"
     */
    public KugouProjectDependency getKugou() { return new KugouProjectDependency(getFactory(), create(":kugou")); }

    /**
     * Creates a project dependency on the project at path ":lrclib"
     */
    public LrclibProjectDependency getLrclib() { return new LrclibProjectDependency(getFactory(), create(":lrclib")); }

    /**
     * Creates a project dependency on the project at path ":material-color-utilities"
     */
    public MaterialColorUtilitiesProjectDependency getMaterialColorUtilities() { return new MaterialColorUtilitiesProjectDependency(getFactory(), create(":material-color-utilities")); }

}
