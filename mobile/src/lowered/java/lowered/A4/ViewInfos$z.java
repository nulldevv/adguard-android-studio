package lowered.A4;

/** ViewInfos.kt (A4.z) */
public final class ViewInfos$z {
    /** LD4/p; */
    public Object recyclerConfig;

    /** <init>(LD4/p;)V */
    public static void initialize(Object self, Object recyclerConfig) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "recyclerConfig";
        api.kotlin.jvm.internal.Intrinsics.g(recyclerConfig, o0);
        o0 = api.A4.F$a.Recycler;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.ViewInfos$F) self).$init(o0, i3, i1, o2);
        ((api.A4.ViewInfos$z) self).recyclerConfig = recyclerConfig;
        return;
    }

    /** d()LD4/p; */
    public static Object getRecyclerConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$z) self).recyclerConfig;
        return o0;
    }
}
