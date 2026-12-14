package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$r$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView e;

    public PreferencesFragment$r$a(com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(0);
        this.e = collapsingView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.e;
        ((com.google.android.material.appbar.AppBarLayout) collapsingView).setExpanded(false);
    }
}
