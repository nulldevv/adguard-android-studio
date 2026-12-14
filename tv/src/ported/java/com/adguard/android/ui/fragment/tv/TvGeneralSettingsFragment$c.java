package com.adguard.android.ui.fragment.tv;

/** TvGeneralSettingsFragment.kt */
public final class TvGeneralSettingsFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment e;

    public TvGeneralSettingsFragment$c(com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment tvGeneralSettingsFragment) {
        super(1);
        this.e = tvGeneralSettingsFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment tvGeneralSettingsFragment = this.e;
        U0.a item = com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment.f(tvGeneralSettingsFragment);
        item.Q0(flag);
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment tvGeneralSettingsFragment2 = this.e;
        M2.s item2 = com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment.e(tvGeneralSettingsFragment2);
        item2.a();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
