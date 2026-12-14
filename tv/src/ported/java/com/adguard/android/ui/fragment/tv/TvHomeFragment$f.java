package com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt */
public final class TvHomeFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment e;

    public TvHomeFragment$f(com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment) {
        super(1);
        this.e = tvHomeFragment;
    }

    public final void a(y4.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment = this.e;
        com.adguard.android.ui.fragment.tv.TvHomeFragment$a item = com.adguard.android.ui.fragment.tv.TvHomeFragment.o(tvHomeFragment);
        if (item == null) {
            return;
        }
        item.e(it);
    }

    public Object invoke(Object object) {
        y4.a item = (y4.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
