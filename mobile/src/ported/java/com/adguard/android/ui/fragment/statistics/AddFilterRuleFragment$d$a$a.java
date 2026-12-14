package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment e;
    public final I2.f$d i;

    public AddFilterRuleFragment$d$a$a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment, I2.f$d item) {
        super(1);
        this.e = addFilterRuleFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment = this.e;
        I2.f item = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.I(addFilterRuleFragment);
        I2.f$d item2 = this.i;
        T2.j item3 = item2.d();
        item.A(item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
