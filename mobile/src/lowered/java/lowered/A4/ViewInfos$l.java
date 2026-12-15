package lowered.A4;

/** ViewInfos.kt (A4.l) */
public final class ViewInfos$l {
    /** LD4/r; */
    public Object viewConfiguration;

    /** <init>(LD4/r;)V */
    public static void initialize(Object self, Object viewConfiguration) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "viewConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(viewConfiguration, o0);
        o0 = api.A4.F$a.CustomView;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.ViewInfos$F) self).$init(o0, i3, i1, o2);
        ((api.A4.ViewInfos$l) self).viewConfiguration = viewConfiguration;
        return;
    }

    /** d()LD4/r; */
    public static Object getViewConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$l) self).viewConfiguration;
        return o0;
    }
}
