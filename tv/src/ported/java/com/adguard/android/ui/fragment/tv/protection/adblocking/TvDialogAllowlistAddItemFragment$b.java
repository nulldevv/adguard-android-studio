package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistAddItemFragment.kt */
public final class TvDialogAllowlistAddItemFragment$b extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment e;
    public final android.widget.Button i;

    public TvDialogAllowlistAddItemFragment$b(com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment tvDialogAllowlistAddItemFragment, android.widget.Button button) {
        super(0);
        this.e = tvDialogAllowlistAddItemFragment;
        this.i = button;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment tvDialogAllowlistAddItemFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvDialogAllowlistAddItemFragment);
        android.widget.Button button = this.i;
        if (button == null) {
            return;
        }
        ((android.view.View) button).requestFocus();
    }
}
