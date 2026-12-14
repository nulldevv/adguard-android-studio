package com.adguard.android.ui.fragment.statistics;
import t7.o;
import l2.M;
import e7.E;
import e.f;
import V2.j;
import N4.e0$a;
import N4.P$b;

/** DomainStatisticsFragment.kt */
public final class DomainStatisticsFragment$p$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment i;

    public DomainStatisticsFragment$p$a(String text, com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment) {
        super(3);
        this.e = text;
        this.i = domainStatisticsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a.c(domainStatisticsFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) domainStatisticsFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) domainStatisticsFragment);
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
            int value2 = f.h3;
            android.view.View view3 = item.b(value2);
            java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view3);
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.i;
            String text2 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.x(domainStatisticsFragment);
            if (text2 == null) {
                int value3 = f.n1;
                android.view.View view4 = item.b(value3);
                if (view4 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment2 = this.i;
                M item3 = new M(domainStatisticsFragment2);
                view4.setOnClickListener((android.view.View.OnClickListener) item3);
                return;
            }
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment3 = this.i;
            String text3 = this.e;
            j item4 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.D(domainStatisticsFragment3);
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a$a item5 = new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a$a(weakReference);
            item4.i(text2, text3, (kotlin.jvm.functions.Function1) item5);
            int value4 = f.n1;
            android.view.View view5 = item.b(value4);
            if (view5 == null) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment4 = this.i;
            M item6 = new M(domainStatisticsFragment4);
            view5.setOnClickListener((android.view.View.OnClickListener) item6);
            return;
        }
        int value5 = f.h3;
        android.view.View view6 = item.b(value5);
        java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) view6);
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment5 = this.i;
        String text4 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.x(domainStatisticsFragment5);
        if (text4 == null) {
            int value6 = f.n1;
            android.view.View view7 = item.b(value6);
            if (view7 == null) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment6 = this.i;
            M item7 = new M(domainStatisticsFragment6);
            view7.setOnClickListener((android.view.View.OnClickListener) item7);
            return;
        }
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment7 = this.i;
        String text5 = this.e;
        j item8 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.D(domainStatisticsFragment7);
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a$a item9 = new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a$a(weakReference2);
        item8.i(text4, text5, (kotlin.jvm.functions.Function1) item9);
        int value7 = f.n1;
        android.view.View view8 = item.b(value7);
        if (view8 == null) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment8 = this.i;
        M item10 = new M(domainStatisticsFragment8);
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
