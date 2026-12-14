package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$a$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment i;

    public AdGuardVPNIntegrationFragment$a$a$c(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
        super(1);
        this.e = constructITS;
        this.i = adGuardVPNIntegrationFragment;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        constructITS.setCheckedQuietly(false);
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.i;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.e;
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.F(adGuardVPNIntegrationFragment, (android.view.View) constructITS2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
