package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$u$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public DnsFiltersFragment$u$a$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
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
