package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$t$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$a e;

    static {
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$a item = new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$a();
        e = item;
    }

    public DnsProviderDetailsFragment$t$a$a() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, I3.c dnsServerType) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dnsServerType, "dnsServerType");
        int value = h2.J.a(dnsServerType);
        view.setMiddleTitle(value);
        int value2 = h2.J.a(dnsServerType);
        view.setCompoundButtonTalkback(value2);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        I3.c item = (I3.c) object2;
        this.a(constructRTI, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
