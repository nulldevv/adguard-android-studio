package com.adguard.android.ui.fragment.tv;
import m6.E;
import j4.b$a;
import j4.b;
import e.d;
import b2.r;
import L3.v$a;
import L3.n$b;
import G1.D;
import B6.o;

/** TvDialogRemoveCustomServersFragment.kt */
public final class TvDialogRemoveCustomServersFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment i;
    public final int j;

    public TvDialogRemoveCustomServersFragment$a$a(String text, com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment, int value) {
        super(3);
        this.e = text;
        this.i = tvDialogRemoveCustomServersFragment;
        this.j = value;
    }

    public static void a(com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment, int value, android.view.View view) {
        com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$a$a.c(tvDialogRemoveCustomServersFragment, value, view);
    }

    public static final void c(com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment, int value, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) tvDialogRemoveCustomServersFragment, "this$0");
        r item = com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment.u(tvDialogRemoveCustomServersFragment);
        item.e(value);
    }

    public final void b(v$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(false);
        view.setMiddleTitleMaxLines(2);
        int value = d.t;
        b$a.a((b) view, value, false, 2, (Object) null);
        com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment tvDialogRemoveCustomServersFragment = this.i;
        int value2 = this.j;
        D item3 = new D(tvDialogRemoveCustomServersFragment, value2);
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
