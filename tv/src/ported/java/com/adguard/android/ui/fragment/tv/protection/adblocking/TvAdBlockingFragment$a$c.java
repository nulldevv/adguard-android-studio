package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvAdBlockingFragment.kt */
public final class TvAdBlockingFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment e;

    public TvAdBlockingFragment$a$c(com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment) {
        super(1);
        this.e = tvAdBlockingFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment = this.e;
        b2.b item = com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment.n(tvAdBlockingFragment);
        item.e(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
