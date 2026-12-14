package B6;

/** ContextExtension.kt */
public final class a {
    private a() {}

    public static final float a(android.content.Context context, int value) {
        kotlin.jvm.internal.p.g((Object) context, "$this$dimen");
        android.content.res.Resources resources = context.getResources();
        return resources.getDimension(value);
    }

    public static final android.graphics.Point b(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$displaySize");
        android.content.res.Resources resources = context.getResources();
        kotlin.jvm.internal.p.f((Object) resources, "resources");
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int value = displayMetrics.widthPixels;
        android.content.res.Resources resources2 = context.getResources();
        kotlin.jvm.internal.p.f((Object) resources2, "resources");
        android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
        int value2 = displayMetrics2.heightPixels;
        return new android.graphics.Point(value, value2);
    }

    public static final boolean c(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$isFinishing");
        boolean flag = context instanceof android.app.Activity;
        if (!flag) {
            return false;
        }
        android.app.Activity activity = (android.app.Activity) context;
        boolean flag2 = activity.isFinishing();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public static final float d(android.content.Context resources, float value) {
        kotlin.jvm.internal.p.g((Object) resources, "$this$px2Sp");
        android.content.res.Resources resources2 = resources.getResources();
        kotlin.jvm.internal.p.f((Object) resources2, "resources");
        android.util.DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
        float value2 = displayMetrics.scaledDensity;
        return (value / value2);
    }
}
