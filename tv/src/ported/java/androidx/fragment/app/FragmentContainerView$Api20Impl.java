package androidx.fragment.app;

/** FragmentContainerView.kt */
public final class FragmentContainerView$Api20Impl {
    public static final androidx.fragment.app.FragmentContainerView$Api20Impl INSTANCE;

    static {
        androidx.fragment.app.FragmentContainerView$Api20Impl api20Impl = new androidx.fragment.app.FragmentContainerView$Api20Impl();
        INSTANCE = api20Impl;
    }

    private FragmentContainerView$Api20Impl() {}

    public final android.view.WindowInsets onApplyWindowInsets(android.view.View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, android.view.View v, android.view.WindowInsets insets) {
        kotlin.jvm.internal.p.f((Object) onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
        kotlin.jvm.internal.p.f((Object) v, "v");
        kotlin.jvm.internal.p.f((Object) insets, "insets");
        android.view.WindowInsets windowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(v, insets);
        kotlin.jvm.internal.p.e((Object) windowInsets, "onApplyWindowInsetsListe\u2026lyWindowInsets(v, insets)");
        return windowInsets;
    }
}
