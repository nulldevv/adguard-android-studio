package com.adguard.android.ui.fragment.tv.protection;

/** TvTrackingProtectionFragment.kt */
public final class TvTrackingProtectionFragment$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment e;

    public TvTrackingProtectionFragment$a$a(com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment tvTrackingProtectionFragment) {
        super(1);
        this.e = tvTrackingProtectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment tvTrackingProtectionFragment = this.e;
        b2.F item = com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment.m(tvTrackingProtectionFragment);
        item.d(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
