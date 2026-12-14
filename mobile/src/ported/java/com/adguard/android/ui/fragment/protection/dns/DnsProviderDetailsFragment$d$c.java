package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.e$b e;

    public DnsProviderDetailsFragment$d$c(L2.e$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        L2.e$b item = it.i();
        I3.b item2 = item.e();
        I3.c item3 = item2.c();
        L2.e$b item4 = this.e;
        I3.b item5 = item4.e();
        I3.c item6 = item5.c();
        if (item3 != item6) {
            return Boolean.valueOf(false);
        }
        L2.e$b item7 = it.i();
        X4.a item8 = item7.a();
        L2.e$b item9 = this.e;
        X4.a item10 = item9.a();
        if (item8 != item10) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d item = (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
