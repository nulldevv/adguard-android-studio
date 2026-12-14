package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public FiltersGroupFragment$n$b$b$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        super(1);
        this.e = constructLEIT;
    }

    public final void a(android.net.Uri uri) {
        if (uri == null) {
            return;
        }
        String text = uri.toString();
        if (text == null) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        constructLEIT.setText((CharSequence) text);
    }

    public Object invoke(Object object) {
        android.net.Uri uri = (android.net.Uri) object;
        this.a(uri);
        e7.E item = e7.E.a;
        return item;
    }
}
