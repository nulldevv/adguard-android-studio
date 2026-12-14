package com.adguard.android.ui.fragment.statistics;
import t7.o;
import l2.F;
import g.n;
import e7.E;
import e.l;
import e.f;
import N4.e0$a;
import N4.P$b;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$q$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$q$a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(3);
        this.e = groupedStatisticsSortedBy;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q$a.c(companyStatisticsFragment, groupedStatisticsSortedBy, text, view);
    }

    private static final void c(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) companyStatisticsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy, "$sortedBy");
        kotlin.jvm.internal.p.g((Object) text, "$companyName");
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.K(companyStatisticsFragment, groupedStatisticsSortedBy, text);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.i9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            int value2 = f.G8;
            android.view.View view3 = item.b(value2);
            android.widget.TextView textView2 = (android.widget.TextView) view3;
            if (textView2 == null) {
                return;
            }
            com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
            com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
            String text = this.j;
            android.content.Context context = ((android.view.View) textView2).getContext();
            kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
            String text2 = n.a(groupedStatisticsSortedBy, context);
            textView2.setText((CharSequence) text2);
            F item3 = new F(companyStatisticsFragment, groupedStatisticsSortedBy, text);
            ((android.view.View) textView2).setOnClickListener((android.view.View.OnClickListener) item3);
            return;
        }
        int value3 = l.B4;
        textView.setText(value3);
        int value4 = f.G8;
        android.view.View view4 = item.b(value4);
        android.widget.TextView textView3 = (android.widget.TextView) view4;
        if (textView3 == null) {
            return;
        }
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.e;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment2 = this.i;
        String text3 = this.j;
        android.content.Context context2 = ((android.view.View) textView3).getContext();
        kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
        String text4 = n.a(groupedStatisticsSortedBy2, context2);
        textView3.setText((CharSequence) text4);
        F item4 = new F(companyStatisticsFragment2, groupedStatisticsSortedBy2, text3);
        ((android.view.View) textView3).setOnClickListener((android.view.View.OnClickListener) item4);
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
