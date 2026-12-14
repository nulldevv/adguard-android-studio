package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.l;

/** DnsCustomServerDetailsFragment.kt */
public final class DnsCustomServerDetailsFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment i;

    public DnsCustomServerDetailsFragment$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment) {
        super(1);
        this.e = constructLEIT;
        this.i = dnsCustomServerDetailsFragment;
    }

    public final void a(int value) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.i;
        int value2 = l.T5;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) dnsCustomServerDetailsFragment, value2, array, (String) null, 4, (Object) null);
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
