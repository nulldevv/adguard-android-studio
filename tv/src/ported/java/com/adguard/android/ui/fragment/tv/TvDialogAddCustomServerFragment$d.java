package com.adguard.android.ui.fragment.tv;

/** TvDialogAddCustomServerFragment.kt */
public final class TvDialogAddCustomServerFragment$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment e;

    public TvDialogAddCustomServerFragment$d(com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment tvDialogAddCustomServerFragment) {
        super(0);
        this.e = tvDialogAddCustomServerFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment tvDialogAddCustomServerFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT = com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.v(tvDialogAddCustomServerFragment);
        if (tVConstructLEIT == null) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) tVConstructLEIT).getEditTextView();
        if (constructEditText == null) {
            return;
        }
        ((android.view.View) constructEditText).requestFocus();
    }
}
