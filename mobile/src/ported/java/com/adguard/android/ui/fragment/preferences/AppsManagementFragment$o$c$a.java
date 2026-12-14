package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$o$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;
    public final android.view.View j;

    public AppsManagementFragment$o$c$a(C5.b item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, android.view.View view) {
        super(0);
        this.e = item;
        this.i = appsManagementFragment;
        this.j = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.k$e item2 = (I2.k$e) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
            boolean flag = item2.d();
            android.view.View view = this.j;
            com.adguard.android.ui.fragment.preferences.AppsManagementFragment.Y(appsManagementFragment, flag, view);
            return;
        }
    }
}
