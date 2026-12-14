package com.adguard.android.ui.fragment.tv;

/** TvDialogLicenseKeyFragment.kt */
public final class TvDialogLicenseKeyFragment$c extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public TvDialogLicenseKeyFragment$c(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(0);
        this.e = constructLEIT;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructLEIT.getEditTextView();
        if (constructEditText == null) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText2 = constructLEIT2.getEditTextView();
            if (constructEditText2 == null) {
                return;
            }
            ((android.view.View) constructEditText2).requestFocus();
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.d.a((android.widget.EditText) constructEditText);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText3 = constructLEIT3.getEditTextView();
        if (constructEditText3 == null) {
            return;
        }
        ((android.view.View) constructEditText3).requestFocus();
    }
}
