package com.adguard.android.ui.fragment.statistics;
import t7.o;
import l2.E0;
import g.n;
import e7.E;
import e.l;
import e.f;
import N4.e0$a;
import N4.P$b;

/** StatisticsFragment.kt */
public final class StatisticsFragment$r$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$r$a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(3);
        this.e = groupedStatisticsSortedBy;
        this.i = statisticsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$a.c(statisticsFragment, groupedStatisticsSortedBy, view);
    }

    private static final void c(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) statisticsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy, "$statisticsSortedBy");
        kotlin.jvm.internal.p.d((Object) view);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment.S(statisticsFragment, groupedStatisticsSortedBy, view);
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
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
            android.content.Context context = ((android.view.View) textView2).getContext();
            kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
            String text = n.a(groupedStatisticsSortedBy, context);
            textView2.setText((CharSequence) text);
            E0 item3 = new E0(statisticsFragment, groupedStatisticsSortedBy);
            ((android.view.View) textView2).setOnClickListener((android.view.View.OnClickListener) item3);
            return;
        }
        int value3 = l.iB;
        textView.setText(value3);
        int value4 = f.G8;
        android.view.View view4 = item.b(value4);
        android.widget.TextView textView3 = (android.widget.TextView) view4;
        if (textView3 == null) {
            return;
        }
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment2 = this.i;
        android.content.Context context2 = ((android.view.View) textView3).getContext();
        kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
        String text2 = n.a(groupedStatisticsSortedBy2, context2);
        textView3.setText((CharSequence) text2);
        E0 item4 = new E0(statisticsFragment2, groupedStatisticsSortedBy2);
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
