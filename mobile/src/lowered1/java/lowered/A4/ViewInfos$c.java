package lowered.A4;

/** ViewInfos.kt (A4.c) */
public final class ViewInfos$c {
    /** LE4/d; */
    public Object viewConfiguration;

    /** <init>(LE4/d;)V */
    public static void initialize(Object self, Object viewConfiguration) throws Throwable {
        Object o0 = null;
        o0 = "viewConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(viewConfiguration, o0);
        o0 = api.A4.F$a.CustomView;
        ((api.A4.ViewInfos$i) self).$init(o0);
        ((api.A4.ViewInfos$c) self).viewConfiguration = viewConfiguration;
        return;
    }

    /** d()LE4/d; */
    public static Object getViewConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$c) self).viewConfiguration;
        return o0;
    }
}
