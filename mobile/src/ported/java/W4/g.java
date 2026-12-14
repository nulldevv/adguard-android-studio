package W4;

/** MakeRoundedExtensions.kt */
public final class g {
    private g() {}

    public static final android.view.ViewOutlineProvider a(float value, W4.l item) {
        W4.g$a item2 = new W4.g$a(value, item);
        return item2;
    }

    public static final void b(android.view.View view, float value, W4.l roundingStrategy) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        kotlin.jvm.internal.p.g((Object) roundingStrategy, "roundingStrategy");
        android.view.ViewOutlineProvider viewOutlineProvider = W4.g.a(value, roundingStrategy);
        view.setOutlineProvider(viewOutlineProvider);
        view.setClipToOutline(true);
    }
}
