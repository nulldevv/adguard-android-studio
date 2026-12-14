package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.l;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$u$b$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment i;

    public DnsFiltersFragment$u$b$b$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(1);
        this.e = item;
        this.i = dnsFiltersFragment;
    }

    public final void a(int value) {
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.i;
        int value2 = l.T5;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) dnsFiltersFragment, value2, array, (String) null, 4, (Object) null);
        constructLEIT.z((CharSequence) text, 1);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        E item = E.a;
        return item;
    }
}
