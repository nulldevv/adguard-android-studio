package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$h$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final I2.i$e$b i;
    public final android.view.View j;

    public AppDetailsFragment$h$b$a(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, I2.i$e$b item, android.view.View view) {
        super(0);
        this.e = appDetailsFragment;
        this.i = item;
        this.j = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        I2.i$e$b item = this.i;
        String text = item.c();
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment.R(appDetailsFragment, text, view);
    }
}
