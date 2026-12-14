package com.adguard.android.ui.activity;

/** PrivateBrowserActivity.kt */
public final class PrivateBrowserActivity$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.activity.PrivateBrowserActivity e;
    public final long i;

    public PrivateBrowserActivity$h(com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity, long value) {
        super(0);
        this.e = privateBrowserActivity;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = com.adguard.android.ui.activity.PrivateBrowserActivity.M();
        item.debug("Splash: cookies cleared callback invoked");
        com.adguard.android.ui.activity.PrivateBrowserActivity privateBrowserActivity = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = privateBrowserActivity.d0();
        long value = this.i;
        browserViewModel.a0(value);
    }
}
