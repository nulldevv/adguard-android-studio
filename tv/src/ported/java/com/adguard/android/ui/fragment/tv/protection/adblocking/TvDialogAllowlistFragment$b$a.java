package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt */
public final class TvDialogAllowlistFragment$b$a extends kotlin.jvm.internal.r implements B6.o {
    public final String e;
    public final y4.a i;
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment j;

    public TvDialogAllowlistFragment$b$a(String text, y4.a item, com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment) {
        super(3);
        this.e = text;
        this.i = item;
        this.j = tvDialogAllowlistFragment;
    }

    public final void a(L3.v$a item, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC view, L3.n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(true);
        ((android.view.View) view).setFocusable(true);
        ((android.view.View) view).setFocusableInTouchMode(true);
        y4.a item3 = this.i;
        Object object = item3.a();
        Boolean item4 = (Boolean) object;
        boolean flag = item4.booleanValue();
        y4.a item5 = this.i;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment = this.j;
        String text2 = this.e;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a$a item6 = new com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a$a(item5, tvDialogAllowlistFragment, text2);
        view.m(flag, (kotlin.jvm.functions.Function1) item6);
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
