package com.adguard.android.ui.fragment.tv.dev_only;

/** TvDevNameFragment.kt */
public final class TvDevNameFragment$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment e;

    public TvDevNameFragment$a(com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment tvDevNameFragment) {
        super(0);
        this.e = tvDevNameFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment tvDevNameFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvDevNameFragment);
        com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment tvDevNameFragment2 = this.e;
        android.widget.Button button = com.adguard.android.ui.fragment.tv.dev_only.TvDevNameFragment.s(tvDevNameFragment2);
        if (button == null) {
            return;
        }
        ((android.view.View) button).requestFocus();
    }
}
