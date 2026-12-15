package lowered.A4;

/** ViewInfos.kt (A4.x) */
public final class ViewInfos$x {
    /** LC4/e; */
    public Object viewPackager;
    public int styleId;

    /** <init>(LC4/e;I)V */
    public static void initialize(Object self, Object viewPackager, int styleId) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "viewPackager";
        api.kotlin.jvm.internal.Intrinsics.g(viewPackager, o0);
        o0 = api.A4.F$a.Message;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.ViewInfos$F) self).$init(o0, i3, i1, o2);
        ((api.A4.ViewInfos$x) self).viewPackager = viewPackager;
        ((api.A4.ViewInfos$x) self).styleId = styleId;
        return;
    }

    /** d()I */
    public static int getStyleId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.ViewInfos$x) self).styleId;
        return i0;
    }

    /** e()LC4/e; */
    public static Object getViewPackager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$x) self).viewPackager;
        return o0;
    }
}
