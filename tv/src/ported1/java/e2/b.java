package e2;

/** PixelConverter.kt */
public final class b {
    public static final e2.b a;

    static {
        e2.b item = new e2.b();
        a = item;
    }

    public b() {}

    public final int a(android.content.Context context, float value) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        android.content.res.Resources resources = context.getResources();
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float value2 = displayMetrics.scaledDensity;
        float value3 = (value * value2);
        return D6.a.d(value3);
    }
}
