package lowered.A4;

/** ViewInfos.kt (A4.g) */
public final class ViewInfos$g {
    /** Li5/d; */
    public Object textLambda;
    public int styleId;

    /** <init>(Li5/d;I)V */
    public static void initialize(Object self, Object textLambda, int styleId) throws Throwable {
        Object o0 = null;
        o0 = "textLambda";
        api.kotlin.jvm.internal.Intrinsics.g(textLambda, o0);
        o0 = api.A4.F$a.Title;
        ((api.A4.ViewInfos$i) self).$init(o0);
        ((api.A4.ViewInfos$g) self).textLambda = textLambda;
        ((api.A4.ViewInfos$g) self).styleId = styleId;
        return;
    }

    /** d()I */
    public static int getStyleId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.ViewInfos$g) self).styleId;
        return i0;
    }

    /** e()Li5/d; */
    public static Object getTextLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.ViewInfos$g) self).textLambda;
        return o0;
    }
}
