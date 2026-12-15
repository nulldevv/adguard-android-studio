package lowered.A4;

/** ViewInfos.kt (A4.D) */
public final class ViewInfos$D {
    /** Li5/d; */
    public Object textLambda;
    public int styleId;

    /** <init>(Li5/d;I)V */
    public static void initialize(Object self, Object textLambda, int styleId) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "textLambda";
        api.kotlin.jvm.internal.Intrinsics.g(textLambda, o0);
        o0 = api.A4.F$a.Title;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.ViewInfos$F) self).$init(o0, i3, i1, o2);
        ((api.A4.ViewInfos$D) self).textLambda = textLambda;
        ((api.A4.ViewInfos$D) self).styleId = styleId;
        return;
    }

    /** d()I */
    public static int getStyleId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.ViewInfos$D) self).styleId;
        return i0;
    }

    /** e()Li5/d; */
    public static Object getTextLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$D) self).textLambda;
        return o0;
    }
}
