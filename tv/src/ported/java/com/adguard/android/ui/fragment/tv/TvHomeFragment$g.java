package com.adguard.android.ui.fragment.tv;
import m6.E;
import e.g;
import b2.w$d$b;
import b2.w$d$a;
import b2.w$d;

/** TvHomeFragment.kt */
public final class TvHomeFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment e;

    public TvHomeFragment$g(com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment) {
        super(1);
        this.e = tvHomeFragment;
    }

    public final void a(w$d effect) {
        kotlin.jvm.internal.p.f((Object) effect, "effect");
        w$d$a item = w$d$a.a;
        boolean flag = kotlin.jvm.internal.p.a((Object) effect, (Object) item);
        if (!flag) {
            w$d$b item2 = w$d$b.a;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) effect, (Object) item2);
            if (!flag2) {
                return;
            }
            com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment = this.e;
            int value = g.w;
            com.adguard.android.ui.fragment.tv.TvHomeFragment.r(tvHomeFragment, value);
            return;
        }
        com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment2 = this.e;
        int value2 = g.v;
        com.adguard.android.ui.fragment.tv.TvHomeFragment.r(tvHomeFragment2, value2);
    }

    public Object invoke(Object object) {
        w$d item = (w$d) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
