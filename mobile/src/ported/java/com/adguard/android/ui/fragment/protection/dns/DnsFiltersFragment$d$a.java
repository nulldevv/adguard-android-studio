package com.adguard.android.ui.fragment.protection.dns;
import t7.o;
import h2.s;
import e7.E;
import e.l;
import e.f;
import N4.e0$a;
import N4.P$b;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$d$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;

    public DnsFiltersFragment$d$a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(3);
        this.e = dnsFiltersFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, android.view.View view) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d$a.c(dnsFiltersFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) dnsFiltersFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) dnsFiltersFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            int value2 = f.n1;
            android.view.View view3 = item.b(value2);
            android.widget.ImageView imageView = (android.widget.ImageView) view3;
            if (imageView == null) {
                int value3 = f.m9;
                android.view.View view4 = item.b(value3);
                android.widget.TextView textView2 = (android.widget.TextView) view4;
                if (textView2 == null) {
                    return;
                }
                int value4 = l.eu;
                textView2.setText(value4);
                return;
            }
            com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
            s item3 = new s(dnsFiltersFragment);
            ((android.view.View) imageView).setOnClickListener((android.view.View.OnClickListener) item3);
            int value5 = f.m9;
            android.view.View view5 = item.b(value5);
            android.widget.TextView textView3 = (android.widget.TextView) view5;
            if (textView3 == null) {
                return;
            }
            int value6 = l.eu;
            textView3.setText(value6);
            return;
        }
        int value7 = l.hu;
        textView.setText(value7);
        int value8 = f.n1;
        android.view.View view6 = item.b(value8);
        android.widget.ImageView imageView2 = (android.widget.ImageView) view6;
        if (imageView2 == null) {
            int value9 = f.m9;
            android.view.View view7 = item.b(value9);
            android.widget.TextView textView4 = (android.widget.TextView) view7;
            if (textView4 == null) {
                return;
            }
            int value10 = l.eu;
            textView4.setText(value10);
            return;
        }
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment2 = this.e;
        s item4 = new s(dnsFiltersFragment2);
        ((android.view.View) imageView2).setOnClickListener((android.view.View.OnClickListener) item4);
        int value11 = f.m9;
        android.view.View view8 = item.b(value11);
        android.widget.TextView textView5 = (android.widget.TextView) view8;
        if (textView5 == null) {
            return;
        }
        int value12 = l.eu;
        textView5.setText(value12);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
