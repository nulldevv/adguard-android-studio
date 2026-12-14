package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W2.b e;

    public StatisticsFragment$a$b(W2.b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        W2.b item = this.e;
        String text = item.d();
        W2.b item2 = it.i();
        String text2 = item2.d();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$a item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
