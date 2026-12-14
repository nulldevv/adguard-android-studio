package com.adguard.android.ui.fragment.protection.dns;
import y4.d$b;
import y4.b;
import i5.d;
import h2.f;
import f7.q;
import e7.E;
import e.l;
import L2.a;
import D4.j;
import D4.e;

/** AutomaticDnsFragment.kt */
public final class AutomaticDnsFragment$n$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment i;

    public AutomaticDnsFragment$n$b$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment) {
        super(1);
        this.e = item;
        this.i = automaticDnsFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment, b item2, j item3) {
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$b$a.c(item, automaticDnsFragment, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) automaticDnsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            java.util.List list = q.m();
            boolean flag = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.H(automaticDnsFragment, list);
            if (flag) {
                Object object2 = item.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
                if (constructLEIT2 == null) {
                    a item3 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                    item3.t(list);
                    ((y4.d) dialog).dismiss();
                    return;
                }
                constructLEIT2.v();
                a item4 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                item4.t(list);
                ((y4.d) dialog).dismiss();
                return;
            }
            Object object3 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object3;
            if (constructLEIT3 == null) {
                return;
            }
            int value = l.t3;
            constructLEIT3.y(value, 1);
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            java.util.List list2 = q.m();
            boolean flag2 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.H(automaticDnsFragment, list2);
            if (flag2) {
                Object object4 = item.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object4;
                if (constructLEIT4 == null) {
                    a item5 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                    item5.t(list2);
                    ((y4.d) dialog).dismiss();
                    return;
                }
                constructLEIT4.v();
                a item6 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                item6.t(list2);
                ((y4.d) dialog).dismiss();
                return;
            }
            Object object5 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT5 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object5;
            if (constructLEIT5 == null) {
                return;
            }
            int value2 = l.t3;
            constructLEIT5.y(value2, 1);
            return;
        }
        java.util.List list3 = x3.e.e((CharSequence) text, "\n", false, 2, (Object) null);
        if (list3 != null) {
            boolean flag3 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.H(automaticDnsFragment, list3);
            if (flag3) {
                Object object6 = item.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT6 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object6;
                if (constructLEIT6 == null) {
                    a item7 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                    item7.t(list3);
                    ((y4.d) dialog).dismiss();
                    return;
                }
                constructLEIT6.v();
                a item8 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                item8.t(list3);
                ((y4.d) dialog).dismiss();
                return;
            }
            Object object7 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT7 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object7;
            if (constructLEIT7 == null) {
                return;
            }
            int value3 = l.t3;
            constructLEIT7.y(value3, 1);
            return;
        }
        java.util.List list4 = q.m();
        boolean flag4 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.H(automaticDnsFragment, list4);
        if (flag4) {
            Object object8 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT8 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object8;
            if (constructLEIT8 == null) {
                a item9 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
                item9.t(list4);
                ((y4.d) dialog).dismiss();
                return;
            }
            constructLEIT8.v();
            a item10 = com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment.C(automaticDnsFragment);
            item10.t(list4);
            ((y4.d) dialog).dismiss();
            return;
        }
        Object object9 = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT9 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object9;
        if (constructLEIT9 == null) {
            return;
        }
        int value4 = l.t3;
        constructLEIT9.y(value4, 1);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.s3;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment = this.i;
        f item4 = new f(item3, automaticDnsFragment);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
