package com.adguard.android.ui.fragment.statistics;

import D4.e;
import D4.j;
import e.l;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import l2.c0;
import y4.b;

/** RecentActivityFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class RecentActivityFragment$k$a$a extends r implements Function1 {
    public final RecentActivityFragment e;

    public RecentActivityFragment$k$a$a(RecentActivityFragment recentActivityFragment) {
        super(1);
        this.e = recentActivityFragment;
    }

    public static void a(RecentActivityFragment recentActivityFragment, b value, j value2) {
        c(recentActivityFragment, value, value2);
    }

    public static final void c(RecentActivityFragment recentActivityFragment, b dialog, j value) {
        p.g(recentActivityFragment, "this$0");
        p.g(dialog, "dialog");
        p.g(value, "<anonymous parameter 1>");
        RecentActivityFragment.L(recentActivityFragment).M();
        dialog.dismiss();
    }

    public final void b(e value) {
        p.g(value, "$this$negative");
        value.d().h(l.Bv);
        value.e(new c0(this.e));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}
