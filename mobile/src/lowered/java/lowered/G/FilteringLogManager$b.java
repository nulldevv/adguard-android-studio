package lowered.G;

/** FilteringLogManager.kt (G.n$b) */
public final class FilteringLogManager$b {
    /** Ljava/util/Set; */
    public Object defaultFilterRequestTypes;
    /** Ljava/util/Set; */
    public Object defaultFilterRequestOrigins;
    /** Ljava/util/Set; */
    public Object defaultFilterEventTypes;
    /** Ljava/util/Set; */
    public Object defaultFilterResourceTypes;
    /** Ljava/util/Set; */
    public Object defaultFilterApps;
    /** Ljava/util/Set; */
    public Object defaultFilterCompanies;
    public boolean defaultShowUniqueUrlsOnly;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.G.FilterRequestType.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.FilteringLogManager$b) self).defaultFilterRequestTypes = o0;
        o0 = api.G.FilterRequestOrigin.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.FilteringLogManager$b) self).defaultFilterRequestOrigins = o0;
        o0 = api.G.FilterEventType.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.FilteringLogManager$b) self).defaultFilterEventTypes = o0;
        o0 = api.d3.ResourceType.class;
        o0 = api.java.util.EnumSet.allOf(o0);
        o1 = api.d3.ResourceType.ANY;
        ((api.java.util.AbstractCollection) o0).remove(o1);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.G.FilteringLogManager$b) self).defaultFilterResourceTypes = o0;
        o0 = api.f7.V.d();
        ((api.G.FilteringLogManager$b) self).defaultFilterApps = o0;
        o0 = api.f7.V.d();
        ((api.G.FilteringLogManager$b) self).defaultFilterCompanies = o0;
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object getDefaultFilterApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterApps;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object getDefaultFilterCompanies(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterCompanies;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object getDefaultFilterEventTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterEventTypes;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object getDefaultFilterRequestOrigins(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterRequestOrigins;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object getDefaultFilterRequestTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterRequestTypes;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object getDefaultFilterResourceTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$b) self).defaultFilterResourceTypes;
        return o0;
    }

    /** g()Z */
    public static int getDefaultShowUniqueUrlsOnly(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.FilteringLogManager$b) self).defaultShowUniqueUrlsOnly;
        return i0;
    }
}
