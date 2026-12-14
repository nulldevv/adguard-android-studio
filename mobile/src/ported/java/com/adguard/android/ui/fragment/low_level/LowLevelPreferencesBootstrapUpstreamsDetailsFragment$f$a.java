package com.adguard.android.ui.fragment.low_level;
import f7.q;
import e7.E;
import e.l;
import X4.a;
import P2.b$b;
import C5.b;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment i;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a(b item, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment) {
        super(1);
        this.e = item;
        this.i = lowLevelPreferencesBootstrapUpstreamsDetailsFragment;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        E item = E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        b item = this.e;
        Object object = item.a();
        b$b item2 = (b$b) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment = this.i;
            int value = l.Gn;
            int value2 = l.Fn;
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$b item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$b(lowLevelPreferencesBootstrapUpstreamsDetailsFragment, value, value2);
            list.add((Object) item3);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment2 = this.i;
            int value3 = l.En;
            com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = com.adguard.android.storage.DnsBootstrapUpstreamsType.Automatic;
            com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType2 = item2.b();
            if (dnsBootstrapUpstreamsType2 != dnsBootstrapUpstreamsType) {
                a item4 = item2.a();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item5 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment2, value3, dnsBootstrapUpstreamsType, false, item4);
                list.add((Object) item5);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment3 = this.i;
                int value4 = l.Sn;
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType3 = com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType4 = item2.b();
                if (dnsBootstrapUpstreamsType4 != dnsBootstrapUpstreamsType3) {
                    a item6 = item2.a();
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item7 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment3, value4, dnsBootstrapUpstreamsType3, false, item6);
                    list.add((Object) item7);
                    com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType5 = item2.b();
                    if (dnsBootstrapUpstreamsType5 != dnsBootstrapUpstreamsType3) {
                        return;
                    }
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment4 = this.i;
                    int value5 = l.Vm;
                    java.util.List list2 = item2.d();
                    String text = q.u0((Iterable) list2, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment5 = this.i;
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a item8 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment5);
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c item9 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c(lowLevelPreferencesBootstrapUpstreamsDetailsFragment4, value5, text, (kotlin.jvm.functions.Function1) item8);
                    list.add((Object) item9);
                    return;
                }
                a item10 = item2.a();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item11 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment3, value4, dnsBootstrapUpstreamsType3, true, item10);
                list.add((Object) item11);
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType6 = item2.b();
                if (dnsBootstrapUpstreamsType6 != dnsBootstrapUpstreamsType3) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment6 = this.i;
                int value6 = l.Vm;
                java.util.List list3 = item2.d();
                String text2 = q.u0((Iterable) list3, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment7 = this.i;
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a item12 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment7);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c item13 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c(lowLevelPreferencesBootstrapUpstreamsDetailsFragment6, value6, text2, (kotlin.jvm.functions.Function1) item12);
                list.add((Object) item13);
                return;
            }
            a item14 = item2.a();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item15 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment2, value3, dnsBootstrapUpstreamsType, true, item14);
            list.add((Object) item15);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment8 = this.i;
            int value7 = l.Sn;
            com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType7 = com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
            com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType8 = item2.b();
            if (dnsBootstrapUpstreamsType8 != dnsBootstrapUpstreamsType7) {
                a item16 = item2.a();
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item17 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment8, value7, dnsBootstrapUpstreamsType7, false, item16);
                list.add((Object) item17);
                com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType9 = item2.b();
                if (dnsBootstrapUpstreamsType9 != dnsBootstrapUpstreamsType7) {
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment9 = this.i;
                int value8 = l.Vm;
                java.util.List list4 = item2.d();
                String text3 = q.u0((Iterable) list4, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment10 = this.i;
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a item18 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment10);
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c item19 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c(lowLevelPreferencesBootstrapUpstreamsDetailsFragment9, value8, text3, (kotlin.jvm.functions.Function1) item18);
                list.add((Object) item19);
                return;
            }
            a item20 = item2.a();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item21 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment8, value7, dnsBootstrapUpstreamsType7, true, item20);
            list.add((Object) item21);
            com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType10 = item2.b();
            if (dnsBootstrapUpstreamsType10 != dnsBootstrapUpstreamsType7) {
                return;
            }
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment11 = this.i;
            int value9 = l.Vm;
            java.util.List list5 = item2.d();
            String text4 = q.u0((Iterable) list5, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment12 = this.i;
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a item22 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$f$a$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment12);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c item23 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$c(lowLevelPreferencesBootstrapUpstreamsDetailsFragment11, value9, text4, (kotlin.jvm.functions.Function1) item22);
            list.add((Object) item23);
            return;
        }
    }
}
