package com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt */
public final class TvUserRulesFragment$c$a extends kotlin.jvm.internal.r implements B6.o {
    public final String e;
    public final boolean i;
    public final com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment j;
    public final c2.a k;

    public TvUserRulesFragment$c$a(String text, boolean flag, com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment, c2.a item) {
        super(3);
        this.e = text;
        this.i = flag;
        this.j = tvUserRulesFragment;
        this.k = item;
    }

    public final void a(L3.v$a item, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC view, L3.n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(true);
        U1.a.b((android.view.View) view);
        boolean flag = this.i;
        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment = this.j;
        String text2 = this.e;
        c2.a item3 = this.k;
        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$a$a item4 = new com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$a$a(tvUserRulesFragment, text2, item3);
        view.m(flag, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        L3.v$a item = (L3.v$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC tvConstructITC = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) object2;
        L3.n$b item2 = (L3.n$b) object3;
        this.a(item, tvConstructITC, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
