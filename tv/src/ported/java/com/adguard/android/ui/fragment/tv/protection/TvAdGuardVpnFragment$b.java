package com.adguard.android.ui.fragment.tv.protection;

/** TvAdGuardVpnFragment.kt */
public final class TvAdGuardVpnFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment e;

    public TvAdGuardVpnFragment$b(com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment) {
        super(1);
        this.e = tvAdGuardVpnFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.q(tvAdGuardVpnFragment);
        if (tvConstructITS == null) {
            com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment2 = this.e;
            b2.c item = com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.s(tvAdGuardVpnFragment2);
            item.k();
            return;
        }
        boolean flag2 = (flag ^ true);
        tvConstructITS.setCheckedQuietly(flag2);
        com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment3 = this.e;
        b2.c item2 = com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.s(tvAdGuardVpnFragment3);
        item2.k();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
