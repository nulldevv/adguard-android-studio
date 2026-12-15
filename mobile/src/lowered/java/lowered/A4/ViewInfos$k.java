package lowered.A4;

/** ViewInfos.kt (A4.k) */
public final class ViewInfos$k {
    /** LD4/c; */
    public Object config;

    /** <init>(LD4/c;)V */
    public static void initialize(Object self, Object config) throws Throwable {
        Object o0 = null;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = api.A4.F$a.Button;
        ((api.A4.ViewInfos$j) self).$init(o0);
        ((api.A4.ViewInfos$k) self).config = config;
        return;
    }

    /** d()LD4/c; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$k) self).config;
        return o0;
    }
}
