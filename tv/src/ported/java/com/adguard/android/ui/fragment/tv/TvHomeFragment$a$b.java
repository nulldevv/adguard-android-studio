package com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt */
public final class TvHomeFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvHomeFragment e;

    public TvHomeFragment$a$b(com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment) {
        super(1);
        this.e = tvHomeFragment;
    }

    public final void a(boolean flag) {
        if (!flag) {
            com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment = this.e;
            b2.w item = com.adguard.android.ui.fragment.tv.TvHomeFragment.p(tvHomeFragment);
            item.w();
            return;
        }
        com.adguard.android.ui.fragment.tv.TvHomeFragment tvHomeFragment2 = this.e;
        b2.w item2 = com.adguard.android.ui.fragment.tv.TvHomeFragment.p(tvHomeFragment2);
        item2.v();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
