package com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt */
public final class PrivateBrowserActivity$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.activity.PrivateBrowserActivity e;

    public PrivateBrowserActivity$f(com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity) {
        super(0);
        this.e = privateBrowserActivity;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity = this.e;
        y4.b item = com.adguard.android.ui.activity.PrivateBrowserActivity.L(privateBrowserActivity);
        if (item == null) {
            com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity2 = this.e;
            com.adguard.android.ui.activity.PrivateBrowserActivity.R(privateBrowserActivity2, (y4.b) null);
            return;
        }
        ((y4.d) item).dismiss();
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity3 = this.e;
        com.adguard.android.ui.activity.PrivateBrowserActivity.R(privateBrowserActivity3, (y4.b) null);
    }
}
