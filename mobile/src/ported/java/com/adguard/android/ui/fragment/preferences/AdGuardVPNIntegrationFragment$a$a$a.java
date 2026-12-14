package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment i;

    public AdGuardVPNIntegrationFragment$a$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
        super(1);
        this.e = constructITS;
        this.i = adGuardVPNIntegrationFragment;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        constructITS.setCheckedQuietly(false);
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) adGuardVPNIntegrationFragment).getActivity();
        if (fragmentActivity == null) {
            return;
        }
        b2.a item = b2.a.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.e;
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment2 = this.i;
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$a item2 = new com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$a(adGuardVPNIntegrationFragment2);
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment3 = this.i;
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$b item3 = new com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$b(adGuardVPNIntegrationFragment3);
        item.c((android.app.Activity) fragmentActivity, (android.view.View) constructITS2, (t7.a) item2, (t7.a) item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
