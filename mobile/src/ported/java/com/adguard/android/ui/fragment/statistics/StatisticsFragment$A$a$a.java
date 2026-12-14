package com.adguard.android.ui.fragment.statistics;
import y4.d$b;
import y4.b;
import l2.G0;
import i5.d;
import e7.E;
import e.l;
import V2.m;
import D4.j;
import D4.e;

/** StatisticsFragment.kt */
public final class StatisticsFragment$A$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;

    public StatisticsFragment$A$a$a(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = statisticsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, b item, j item2) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a$a.c(statisticsFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) statisticsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        m item2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment);
        item2.j();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.BA;
        item2.h(value);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        G0 item3 = new G0(statisticsFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
