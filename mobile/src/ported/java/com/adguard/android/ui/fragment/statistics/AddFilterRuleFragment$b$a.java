package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment e;
    public final I2.f$c i;
    public final C5.a j;

    public AddFilterRuleFragment$b$a(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment, I2.f$c item, C5.a item2) {
        super(3);
        this.e = addFilterRuleFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment = this.e;
        I2.f$c item3 = this.i;
        T2.i item4 = item3.d();
        android.content.Context context = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.C(addFilterRuleFragment, item4, context);
        view.setMiddleTitle(text);
        I2.f$c item5 = this.i;
        boolean flag = item5.c();
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment2 = this.e;
        I2.f$c item6 = this.i;
        C5.a item7 = this.j;
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$a$a item8 = new com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$a$a(addFilterRuleFragment2, item6, item7);
        view.t(flag, (kotlin.jvm.functions.Function1) item8);
        view.setCompoundButtonTalkback(text);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructCTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
