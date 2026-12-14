package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A7.f e;
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment i;

    public AppRulesFragment$q(A7.f item, com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = item;
        this.i = appRulesFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.B$f item3 = (I2.B$f) object;
        boolean flag = item3.i();
        if (flag) {
            boolean flag2 = item3.g();
            if (flag2) {
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.i;
            I2.B item4 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
            item4.A();
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.i;
        String text = item3.h();
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.R(appRulesFragment2, text, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
