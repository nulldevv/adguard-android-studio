package com.adguard.android.ui.fragment.statistics;
import t7.o;
import l2.L0;
import e7.E;
import e.f;
import V2.n;
import N4.e0$a;
import N4.P$b;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$l$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment i;

    public SubdomainStatisticsFragment$l$a(String text, com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment) {
        super(3);
        this.e = text;
        this.i = subdomainStatisticsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a.c(subdomainStatisticsFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) subdomainStatisticsFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) subdomainStatisticsFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView != null) {
            String text = this.e;
            textView.setText((CharSequence) text);
            int value2 = f.g9;
            android.view.View view3 = item.b(value2);
            java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view3);
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment = this.i;
            String text2 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.x(subdomainStatisticsFragment);
            if (text2 == null) {
                int value3 = f.n1;
                android.view.View view4 = item.b(value3);
                if (view4 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment2 = this.i;
                L0 item3 = new L0(subdomainStatisticsFragment2);
                view4.setOnClickListener((android.view.View.OnClickListener) item3);
                return;
            }
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment3 = this.i;
            String text3 = this.e;
            n item4 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.D(subdomainStatisticsFragment3);
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a$a item5 = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a$a(weakReference);
            item4.i(text2, text3, (kotlin.jvm.functions.Function1) item5);
            int value4 = f.n1;
            android.view.View view5 = item.b(value4);
            if (view5 == null) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment4 = this.i;
            L0 item6 = new L0(subdomainStatisticsFragment4);
            view5.setOnClickListener((android.view.View.OnClickListener) item6);
            return;
        }
        int value5 = f.g9;
        android.view.View view6 = item.b(value5);
        java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) view6);
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment5 = this.i;
        String text4 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.x(subdomainStatisticsFragment5);
        if (text4 == null) {
            int value6 = f.n1;
            android.view.View view7 = item.b(value6);
            if (view7 == null) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment6 = this.i;
            L0 item7 = new L0(subdomainStatisticsFragment6);
            view7.setOnClickListener((android.view.View.OnClickListener) item7);
            return;
        }
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment7 = this.i;
        String text5 = this.e;
        n item8 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.D(subdomainStatisticsFragment7);
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a$a item9 = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a$a(weakReference2);
        item8.i(text4, text5, (kotlin.jvm.functions.Function1) item9);
        int value7 = f.n1;
        android.view.View view8 = item.b(value7);
        if (view8 == null) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment8 = this.i;
        L0 item10 = new L0(subdomainStatisticsFragment8);
        view8.setOnClickListener((android.view.View.OnClickListener) item10);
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
