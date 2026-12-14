package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ExtensionsFragment$w$b$b$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(1);
        this.e = constructLEIT;
    }

    public final void a(android.net.Uri uri) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        if (uri == null) {
            constructLEIT.setText((CharSequence) "");
            return;
        }
        String text = uri.toString();
        if (text != null) {
            constructLEIT.setText((CharSequence) text);
            return;
        }
        constructLEIT.setText((CharSequence) "");
    }

    public Object invoke(Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        this.a(uri);
        e7.E item = e7.E.a;
        return item;
    }
}
