package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$a$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final String i;
    public final com.adguard.android.ui.fragment.ApplySettingsFragment j;
    public final I2.j$c k;

    public ApplySettingsFragment$a$a(String text, String text2, com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, I2.j$c item) {
        super(3);
        this.e = text;
        this.i = text2;
        this.j = applySettingsFragment;
        this.k = item;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleSummaryMaxLines(4);
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize ellipsize = com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.End;
        view.setMiddleSummaryEllipsize(ellipsize);
        String text2 = this.i;
        view.setMiddleSummary(text2);
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.j;
        I2.j item3 = com.adguard.android.ui.fragment.ApplySettingsFragment.F(applySettingsFragment);
        I2.j$c item4 = this.k;
        boolean flag = item3.p(item4);
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment2 = this.j;
        I2.j$c item5 = this.k;
        com.adguard.android.ui.fragment.ApplySettingsFragment$a$a$a item6 = new com.adguard.android.ui.fragment.ApplySettingsFragment$a$a$a(applySettingsFragment2, item5);
        view.t(flag, (kotlin.jvm.functions.Function1) item6);
        String text3 = this.e;
        view.setCompoundButtonTalkback(text3);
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
