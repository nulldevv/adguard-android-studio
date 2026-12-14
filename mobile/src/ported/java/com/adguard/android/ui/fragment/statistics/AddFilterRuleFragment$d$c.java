package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.f$d e;

    public AddFilterRuleFragment$d$c(I2.f$d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.f$d item = this.e;
        boolean flag = item.c();
        I2.f$d item2 = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d.i(it);
        boolean flag2 = item2.c();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d item = (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
