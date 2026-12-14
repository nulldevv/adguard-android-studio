package com.adguard.android.ui.fragment.protection.firewall;
import z.e;
import x3.c;
import e7.E;
import e.f;
import J3.k;

/** AppRulesFragment.kt */
public final class AppRulesFragment$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment e;

    public AppRulesFragment$r(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = appRulesFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.e;
        int value = f.L4;
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.e;
        e item = appRulesFragment2.Y();
        android.os.Bundle bundle2 = c.i(bundle, (k) item);
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.J(appRulesFragment, value, bundle2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
