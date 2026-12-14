package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.f$d e;

    public AddFilterRuleFragment$d$b(I2.f$d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.f$d item = this.e;
        T2.j item2 = item.d();
        String text = item2.a();
        I2.f$d item3 = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d.i(it);
        T2.j item4 = item3.d();
        String text2 = item4.a();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d item = (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
