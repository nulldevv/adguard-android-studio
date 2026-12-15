package lowered.A4;

/** ViewInfos.kt (A4.b) */
public final class ViewInfos$b {
    /** LE4/g; */
    public Object config;

    /** <init>(LE4/g;)V */
    public static void initialize(Object self, Object config) throws Throwable {
        Object o0 = null;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = api.A4.F$a.Button;
        ((api.A4.ViewInfos$a) self).$init(o0);
        ((api.A4.ViewInfos$b) self).config = config;
        return;
    }

    /** d()LE4/g; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$b) self).config;
        return o0;
    }
}
