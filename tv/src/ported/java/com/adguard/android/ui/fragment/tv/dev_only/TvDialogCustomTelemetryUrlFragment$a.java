package com.adguard.android.ui.fragment.tv.dev_only;

/** TvDialogCustomTelemetryUrlFragment.kt */
public final class TvDialogCustomTelemetryUrlFragment$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment e;
    public final android.widget.Button i;

    public TvDialogCustomTelemetryUrlFragment$a(com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment tvDialogCustomTelemetryUrlFragment, android.widget.Button button) {
        super(0);
        this.e = tvDialogCustomTelemetryUrlFragment;
        this.i = button;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment tvDialogCustomTelemetryUrlFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvDialogCustomTelemetryUrlFragment);
        android.widget.Button button = this.i;
        if (button == null) {
            return;
        }
        ((android.view.View) button).requestFocus();
    }
}
