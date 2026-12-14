package androidx.fragment.app;

/** View.kt */
public final class ViewKt {
    private ViewKt() {}

    public static final androidx.fragment.app.Fragment findFragment(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        androidx.fragment.app.Fragment fragment = androidx.fragment.app.FragmentManager.findFragment(view);
        kotlin.jvm.internal.p.e((Object) fragment, "findFragment(this)");
        return fragment;
    }
}
