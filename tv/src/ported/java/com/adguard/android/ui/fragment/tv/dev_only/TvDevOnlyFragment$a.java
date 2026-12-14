package com.adguard.android.ui.fragment.tv.dev_only;

/** TvDevOnlyFragment.kt */
public final class TvDevOnlyFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment e;

    public TvDevOnlyFragment$a(com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment tvDevOnlyFragment) {
        super(1);
        this.e = tvDevOnlyFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment tvDevOnlyFragment = this.e;
        t.a item = com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment.r(tvDevOnlyFragment);
        item.f(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
