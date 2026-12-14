package com.adguard.android.ui.fragment.tv;

/** TvShareLogsFragment.kt */
public final class TvShareLogsFragment$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.TvShareLogsFragment e;

    public TvShareLogsFragment$d(com.adguard.android.ui.fragment.tv.TvShareLogsFragment tvShareLogsFragment) {
        super(0);
        this.e = tvShareLogsFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.TvShareLogsFragment tvShareLogsFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvShareLogsFragment);
        com.adguard.android.ui.fragment.tv.TvShareLogsFragment tvShareLogsFragment2 = this.e;
        android.widget.Button button = com.adguard.android.ui.fragment.tv.TvShareLogsFragment.q(tvShareLogsFragment2);
        if (button == null) {
            return;
        }
        ((android.view.View) button).requestFocus();
    }
}
