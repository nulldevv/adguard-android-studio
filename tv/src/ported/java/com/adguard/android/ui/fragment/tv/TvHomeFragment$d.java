package com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt */
public final class TvHomeFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment$c e;

    public TvHomeFragment$d(com.adguard.android.ui.fragment.tv.TvHomeFragment$c item) {
        super(1);
        this.e = item;
    }

    public final void a(y4.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.fragment.tv.TvHomeFragment$c item = this.e;
        Object object = it.a();
        b2.w$c item2 = (b2.w$c) object;
        if (item2 != null) {
            item.a(item2);
            return;
        }
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
