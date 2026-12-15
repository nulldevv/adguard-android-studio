package com.adguard.android.ui.fragment.preferences;

import N4.P$b;
import W1.D;
import X4.a;
import android.view.View;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII;
import e.b;
import e7.E;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import t7.o;

/** AppsManagementFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\b\b\u0010\t"},
    d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LN4/P$b;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class AppsManagementFragment$a$a extends r implements o {
    public final String e;
    public final Integer i;
    public final AppsManagementFragment j;
    public final String k;
    public final a l;
    public final C5.a m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;

    public AppsManagementFragment$a$a(
        String var1,
        Integer var2,
        AppsManagementFragment var3,
        String var4,
        a var5,
        C5.a var6,
        int var7,
        boolean var8,
        boolean var9,
        boolean var10,
        boolean var11
    ) {
        super(3);
        this.e = var1;
        this.i = var2;
        this.j = var3;
        this.k = var4;
        this.l = var5;
        this.m = var6;
        this.n = var7;
        this.o = var8;
        this.p = var9;
        this.q = var10;
        this.r = var11;
    }

    public static void a(AppsManagementFragment appsManagementFragment, int number, View view) {
        c(appsManagementFragment, number, view);
    }

    public static final void c(AppsManagementFragment appsManagementFragment, int number, View view) {
        kotlin.jvm.internal.p.g(appsManagementFragment, "this$0");
        AppsManagementFragment.T(appsManagementFragment, number);
        AppsManagementFragment.U(appsManagementFragment);
    }

    public final void b(N4.e0$a value, ConstructITDSIIIII view, P$b value2) {
        kotlin.jvm.internal.p.g(value, "$this$null");
        kotlin.jvm.internal.p.g(view, "view");
        kotlin.jvm.internal.p.g(value2, "<anonymous parameter 1>");
        view.setMiddleTitle(this.e);
        Integer integer = this.i;
        if (integer != null) {
            view.setMiddleSummary(integer);
            view.setMiddleSummaryColorByAttr(b.E);
        } else {
            view.setMiddleSummary(null);
        }

        p5.l$a.b(view, X4.b.c(AppsManagementFragment.L(this.j), this.k, this.l), false, 2, null);
        AppsManagementFragment.D(this.j, view, this.m, this.n, this.o, this.p, this.q, this.r);
        view.setOnClickListener(new D(this.j, this.n));
    }

    public Object invoke(Object value, Object value2, Object value3) {
        this.b((N4.e0$a)value, (ConstructITDSIIIII)value2, (P$b)value3);
        return E.a;
    }
}
