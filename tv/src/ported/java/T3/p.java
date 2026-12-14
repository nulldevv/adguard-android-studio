package T3;

/** VisibilityExtensions.kt */
public final class p {
    private p() {}

    public static final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        if (!flag) {
            view.setVisibility(4);
            return;
        }
        view.setVisibility(8);
    }

    public static void b(android.view.View view, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            T3.p.a(view, flag);
            return;
        }
        T3.p.a(view, true);
    }

    public static final void c(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        view.setVisibility(0);
    }
}
