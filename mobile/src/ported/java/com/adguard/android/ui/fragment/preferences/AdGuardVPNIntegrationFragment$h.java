package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$h extends kotlin.jvm.internal.r implements t7.a {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment i;

    public AdGuardVPNIntegrationFragment$h(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
        super(0);
        this.e = fragmentActivity;
        this.i = adGuardVPNIntegrationFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        kotlin.jvm.internal.p.f((Object) fragmentActivity, "$it");
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.i;
        D1.h item2 = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.z(adGuardVPNIntegrationFragment);
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment2 = this.i;
        D1.a item3 = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.y(adGuardVPNIntegrationFragment2);
        z1.i item4 = item3.m();
        String text = ((Enum) item4).name();
        java.util.Locale locale = java.util.Locale.ROOT;
        String text2 = text.toLowerCase(locale);
        kotlin.jvm.internal.p.f((Object) text2, "toLowerCase(...)");
        String text3 = item2.X("adguard_vpn_integration_screen", text2);
        g5.k.F(item, (android.content.Context) fragmentActivity, text3, (android.view.View) null, false, 12, (Object) null);
    }
}
