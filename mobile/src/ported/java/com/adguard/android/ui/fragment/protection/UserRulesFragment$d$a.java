package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final boolean i;
    public final X2.c$d j;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment k;

    public UserRulesFragment$d$a(String text, boolean flag, X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(3);
        this.e = text;
        this.i = flag;
        this.j = item;
        this.k = userRulesFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(true);
        boolean flag = this.i;
        X2.c$d item3 = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.k;
        String text2 = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a$a item4 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a$a(item3, userRulesFragment, text2);
        view.t(flag, (kotlin.jvm.functions.Function1) item4);
        String text3 = this.e;
        view.setCompoundButtonTalkback(text3);
        X2.c$d item5 = this.j;
        X4.a item6 = item5.b();
        X4.b.e((p5.b) view, item6);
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
