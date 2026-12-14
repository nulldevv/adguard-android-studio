package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS i;

    public AdGuardVPNIntegrationFragment$a$a$b(com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = adGuardVPNIntegrationFragment;
        this.i = constructITS;
    }

    public final void a(boolean flag) {
        if (flag != true) {
            if (flag) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.e;
            androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) adGuardVPNIntegrationFragment).getActivity();
            if (fragmentActivity == null) {
                return;
            }
            b2.a item = b2.a.a;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.i;
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment2 = this.e;
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$b$a item2 = new com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$b$a(adGuardVPNIntegrationFragment2);
            item.b((android.app.Activity) fragmentActivity, (android.view.View) constructITS, (t7.a) item2);
            return;
        }
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment3 = this.e;
        I2.e item3 = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.C(adGuardVPNIntegrationFragment3);
        item3.o(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
