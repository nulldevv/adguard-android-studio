package com.adguard.android.ui.fragment.tv;

/** TvDialogAdvancedFragment.kt */
public final class TvDialogAdvancedFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment e;

    public TvDialogAdvancedFragment$a(com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment tvDialogAdvancedFragment) {
        super(1);
        this.e = tvDialogAdvancedFragment;
    }

    public final void a(b2.i$a configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment tvDialogAdvancedFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment.r(tvDialogAdvancedFragment);
        if (tvConstructITS == null) {
            return;
        }
        boolean flag = configuration.a();
        com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment tvDialogAdvancedFragment2 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$a$a item = new com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment$a$a(tvDialogAdvancedFragment2);
        tvConstructITS.k(flag, (kotlin.jvm.functions.Function1) item);
    }

    public Object invoke(Object object) {
        b2.i$a item = (b2.i$a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
