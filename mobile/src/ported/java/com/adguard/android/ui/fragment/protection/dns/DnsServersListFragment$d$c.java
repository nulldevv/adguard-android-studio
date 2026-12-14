package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.b e;
    public final C5.a i;
    public final X4.a j;

    public DnsServersListFragment$d$c(I3.b item, C5.a item2, X4.a item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I3.b item = it.k();
        String text = item.b();
        I3.b item2 = this.e;
        String text2 = item2.b();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        I3.b item3 = it.k();
        java.util.List list = item3.d();
        I3.b item4 = this.e;
        java.util.List list2 = item4.d();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        C5.a item5 = this.i;
        Object object = item5.a();
        Boolean item6 = (Boolean) object;
        boolean flag3 = item6.booleanValue();
        C5.a item7 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d.j(it);
        Object object2 = item7.a();
        Boolean item8 = (Boolean) object2;
        boolean flag4 = item8.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        X4.a item9 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d.i(it);
        X4.a item10 = this.j;
        if (item9 != item10) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d item = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
