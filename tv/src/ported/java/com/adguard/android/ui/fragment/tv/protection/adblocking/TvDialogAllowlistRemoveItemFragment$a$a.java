package com.adguard.android.ui.fragment.tv.protection.adblocking;
import m6.E;
import j4.b$a;
import j4.b;
import e.d;
import b2.k;
import L3.v$a;
import L3.n$b;
import L1.h;
import B6.o;

/** TvDialogAllowlistRemoveItemFragment.kt */
public final class TvDialogAllowlistRemoveItemFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment i;

    public TvDialogAllowlistRemoveItemFragment$a$a(String text, com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment) {
        super(3);
        this.e = text;
        this.i = tvDialogAllowlistRemoveItemFragment;
    }

    public static void a(com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment, String text, android.view.View view) {
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$a$a.c(tvDialogAllowlistRemoveItemFragment, text, view);
    }

    public static final void c(com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment, String text, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) tvDialogAllowlistRemoveItemFragment, "this$0");
        kotlin.jvm.internal.p.f((Object) text, "$host");
        k item = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment.u(tvDialogAllowlistRemoveItemFragment);
        item.i(text);
    }

    public final void b(v$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(true);
        int value = d.t;
        b$a.a((b) view, value, false, 2, (Object) null);
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment = this.i;
        String text2 = this.e;
        h item3 = new h(tvDialogAllowlistRemoveItemFragment, text2);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item3);
        ((android.view.View) view).setFocusable(true);
        ((android.view.View) view).setFocusableInTouchMode(true);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        v$a item = (v$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        n$b item2 = (n$b) object3;
        this.b(item, constructITI, item2);
        E item3 = E.a;
        return item3;
    }
}
