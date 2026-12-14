package U1;

/** FocusUtils.kt */
public final class a {
    private a() {}

    public static final void a(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    public static final void b(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        U1.a.a(view);
        int value = view.getId();
        if (value != -1) {
            int value2 = view.getId();
            view.setNextFocusLeftId(value2);
            int value3 = view.getId();
            view.setNextFocusRightId(value3);
            return;
        }
        int value4 = android.view.View.generateViewId();
        view.setId(value4);
        int value5 = view.getId();
        view.setNextFocusLeftId(value5);
        int value6 = view.getId();
        view.setNextFocusRightId(value6);
    }
}
