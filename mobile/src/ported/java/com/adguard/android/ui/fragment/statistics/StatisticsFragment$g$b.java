package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W2.e e;

    public StatisticsFragment$g$b(W2.e item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        W2.e item = this.e;
        String text = item.e();
        W2.e item2 = it.i();
        String text2 = item2.e();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$g item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
