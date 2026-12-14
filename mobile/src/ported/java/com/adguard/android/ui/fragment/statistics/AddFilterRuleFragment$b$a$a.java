package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment e;
    public final I2.f$c i;
    public final C5.a j;

    public AddFilterRuleFragment$b$a$a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment, I2.f$c item, C5.a item2) {
        super(1);
        this.e = addFilterRuleFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment = this.e;
        I2.f item = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.I(addFilterRuleFragment);
        I2.f$c item2 = this.i;
        T2.i item3 = item2.d();
        item.z(item3, flag);
        C5.a item4 = this.j;
        Boolean item5 = Boolean.valueOf(flag);
        item4.b((Object) item5);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
