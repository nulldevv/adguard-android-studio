package T3;

/** MakeRoundedExtensions.kt */
public final class f {
    private f() {}

    public static final android.view.ViewOutlineProvider a(float value, T3.k item) {
        T3.f$a item2 = new T3.f$a(value, item);
        return item2;
    }

    public static final void b(android.view.View view, float value, T3.k roundingStrategy) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        kotlin.jvm.internal.p.f((Object) roundingStrategy, "roundingStrategy");
        android.view.ViewOutlineProvider viewOutlineProvider = T3.f.a(value, roundingStrategy);
        view.setOutlineProvider(viewOutlineProvider);
        view.setClipToOutline(true);
    }
}
