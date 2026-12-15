package com.adguard.android.ui.fragment.protection;

import D4.e;
import D4.j;
import a5.h;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import d2.K;
import e.l;
import e7.E;
import g5.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import y4.b;
import y4.d$b;

/** UserRulesFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class UserRulesFragment$K$b$a extends r implements Function1 {
    public final FragmentActivity e;
    public final View i;
    public final int j;

    public UserRulesFragment$K$b$a(FragmentActivity fragmentActivity, View view, int n2) {
        super(1);
        this.e = fragmentActivity;
        this.i = view;
        this.j = n2;
    }

    public static void a(FragmentActivity fragmentActivity, View view, int n2, b b4, j j2) {
        UserRulesFragment$K$b$a.c(fragmentActivity, view, n2, b4, j2);
    }

    public static final void c(FragmentActivity fragmentActivity, View view, int n2, b b4, j j2) {
        p.g(fragmentActivity, "$activity");
        p.g(view, "$view");
        p.g(b4, "dialog");
        p.g(j2, "<anonymous parameter 1>");
        try {
            k.a.z((Context)fragmentActivity);
        }
        catch (Throwable throwable) {
            ((h)new h(view).r(n2)).y();
        }
        b4.dismiss();
    }

    public final void b(e e3) {
        p.g(e3, "$this$positive");
        e3.d().h(l.VE);
        e3.e((d$b)new K(this.e, this.i, this.j));
    }

    public Object invoke(Object object) {
        this.b((e)object);
        return E.a;
    }
}
