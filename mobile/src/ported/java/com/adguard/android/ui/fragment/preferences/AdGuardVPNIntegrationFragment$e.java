package com.adguard.android.ui.fragment.preferences;

/** AdGuardVPNIntegrationFragment.kt */
public final class AdGuardVPNIntegrationFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment e;

    public AdGuardVPNIntegrationFragment$e(com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
        super(1);
        this.e = adGuardVPNIntegrationFragment;
    }

    public final void a(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.H(adGuardVPNIntegrationFragment);
        com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment2 = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.x(adGuardVPNIntegrationFragment2);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.B(adGuardVPNIntegrationFragment3);
            if (recyclerView == null) {
                Object object = holder.a();
                I2.e$b item2 = (I2.e$b) object;
                I2.e$b$h item3 = I2.e$b$h.a;
                boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (!flag) {
                    boolean flag2 = item2 instanceof I2.e$b$i;
                    if (!flag2) {
                        return;
                    }
                    com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment4 = this.e;
                    com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.G(adGuardVPNIntegrationFragment4, (android.view.View) null);
                    return;
                }
                com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment5 = this.e;
                com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.F(adGuardVPNIntegrationFragment5, (android.view.View) null);
                return;
            }
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment6 = this.e;
            N4.Q item4 = com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.E(adGuardVPNIntegrationFragment6, holder, recyclerView);
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.D(adGuardVPNIntegrationFragment6, item4);
            Object object2 = holder.a();
            I2.e$b item5 = (I2.e$b) object2;
            I2.e$b$h item6 = I2.e$b$h.a;
            boolean flag3 = kotlin.jvm.internal.p.b((Object) item5, (Object) item6);
            if (!flag3) {
                boolean flag4 = item5 instanceof I2.e$b$i;
                if (!flag4) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment7 = this.e;
                com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.G(adGuardVPNIntegrationFragment7, (android.view.View) null);
                return;
            }
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment8 = this.e;
            com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment.F(adGuardVPNIntegrationFragment8, (android.view.View) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
