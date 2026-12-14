package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final X4.a j;

    public DnsProviderDetailsFragment$b$c(String text, String text2, X4.a item) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.k();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = it.j();
        String text4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item = it.i();
        X4.a item2 = this.j;
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b item = (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
