package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final I2.f$d e;
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment i;

    public AddFilterRuleFragment$d$a(I2.f$d item, com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment) {
        super(3);
        this.e = item;
        this.i = addFilterRuleFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        I2.f$d item3 = this.e;
        T2.j item4 = item3.d();
        String text = item4.a();
        view.setMiddleTitle(text);
        I2.f$d item5 = this.e;
        boolean flag = item5.c();
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment = this.i;
        I2.f$d item6 = this.e;
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$a$a item7 = new com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$d$a$a(addFilterRuleFragment, item6);
        view.v(flag, (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
