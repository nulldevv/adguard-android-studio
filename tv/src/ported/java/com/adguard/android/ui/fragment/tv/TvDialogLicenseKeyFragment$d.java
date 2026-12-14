package com.adguard.android.ui.fragment.tv;

/** TvDialogLicenseKeyFragment.kt */
public final class TvDialogLicenseKeyFragment$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment e;

    public TvDialogLicenseKeyFragment$d(com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment tvDialogLicenseKeyFragment) {
        super(0);
        this.e = tvDialogLicenseKeyFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment tvDialogLicenseKeyFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvDialogLicenseKeyFragment);
        com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment tvDialogLicenseKeyFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.tv.TvProgressButton tvProgressButton = com.adguard.android.ui.fragment.tv.TvDialogLicenseKeyFragment.t(tvDialogLicenseKeyFragment2);
        if (tvProgressButton == null) {
            return;
        }
        ((android.view.View) tvProgressButton).requestFocus();
    }
}
