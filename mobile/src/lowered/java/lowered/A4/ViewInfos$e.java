package lowered.A4;

/** ViewInfos.kt (A4.e) */
public final class ViewInfos$e {
    /** LC4/e; */
    public Object viewPackager;
    public int styleId;

    /** <init>(LC4/e;I)V */
    public static void initialize(Object self, Object viewPackager, int styleId) throws Throwable {
        Object o0 = null;
        o0 = "viewPackager";
        api.kotlin.jvm.internal.Intrinsics.g(viewPackager, o0);
        o0 = api.A4.F$a.Message;
        ((api.A4.ViewInfos$i) self).$init(o0);
        ((api.A4.ViewInfos$e) self).viewPackager = viewPackager;
        ((api.A4.ViewInfos$e) self).styleId = styleId;
        return;
    }

    /** d()I */
    public static int getStyleId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.ViewInfos$e) self).styleId;
        return i0;
    }

    /** e()LC4/e; */
    public static Object getViewPackager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$e) self).viewPackager;
        return o0;
    }
}
