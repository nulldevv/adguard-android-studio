package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment e;

    public AdGuardVPNIntegrationFragment$d(com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
        super(1);
        this.e = adGuardVPNIntegrationFragment;
    }

    public final void a(I2.e$c effect) {
        kotlin.jvm.internal.p.g((Object) effect, "effect");
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) adGuardVPNIntegrationFragment).getContext();
        if (context != null) {
            boolean flag = effect instanceof I2.e$c$a;
            if (!flag) {
                boolean flag2 = effect instanceof I2.e$c$b;
                if (!flag2) {
                    return;
                }
                g5.k item = g5.k.a;
                I2.e$c$b item2 = (I2.e$c$b) effect;
                String text = item2.a();
                g5.k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
                return;
            }
            g5.k item3 = g5.k.a;
            I2.e$c$a item4 = (I2.e$c$a) effect;
            String text2 = item4.b();
            g5.d item5 = item4.a();
            item3.C(context, text2, item5);
            return;
        }
    }

    public Object invoke(Object object) {
        I2.e$c item = (I2.e$c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
