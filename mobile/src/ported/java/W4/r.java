package W4;

/** VisibilityExtensions.kt */
public final class r {
    private r() {}

    public static final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        if (!flag) {
            view.setVisibility(4);
            return;
        }
        view.setVisibility(8);
    }

    public static void b(android.view.View view, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            W4.r.a(view, flag);
            return;
        }
        W4.r.a(view, true);
    }

    public static final void c(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        view.setVisibility(0);
    }
}
