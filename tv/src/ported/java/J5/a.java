package J5;

/** ContextExtension.kt */
public final class a {
    private a() {}

    public static final float a(android.content.Context context, int value) {
        kotlin.jvm.internal.p.f((Object) context, "$this$dimen");
        android.content.res.Resources resources = context.getResources();
        return resources.getDimension(value);
    }
}
