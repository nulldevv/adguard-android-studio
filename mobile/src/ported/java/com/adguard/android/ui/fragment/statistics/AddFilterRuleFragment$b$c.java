package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;

    public AddFilterRuleFragment$b$c(C5.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = this.e;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        C5.a item3 = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b.i(it);
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b item = (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
