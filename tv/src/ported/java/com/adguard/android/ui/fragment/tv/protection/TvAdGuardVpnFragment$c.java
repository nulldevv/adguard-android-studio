package com.adguard.android.ui.fragment.tv.protection;

/** TvAdGuardVpnFragment.kt */
public final class TvAdGuardVpnFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment e;

    public TvAdGuardVpnFragment$c(com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment) {
        super(1);
        this.e = tvAdGuardVpnFragment;
    }

    public final void a(b2.c$c config) {
        kotlin.jvm.internal.p.f((Object) config, "config");
        com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.r(tvAdGuardVpnFragment);
        if (animationView != null) {
            com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment2 = this.e;
            android.view.View view = com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.p(tvAdGuardVpnFragment2);
            if (view != null) {
                com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment tvAdGuardVpnFragment3 = this.e;
                com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment.o(tvAdGuardVpnFragment3, config);
                d4.a item = d4.a.a;
                d4.a.o(item, (android.view.View) animationView, view, (B6.a) null, 4, (Object) null);
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        b2.c$c item = (b2.c$c) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
