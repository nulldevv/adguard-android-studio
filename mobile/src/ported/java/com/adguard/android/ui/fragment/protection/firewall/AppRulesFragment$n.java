package com.adguard.android.ui.fragment.protection.firewall;
import e7.E;
import e.f;
import L4.e;

/** AppRulesFragment.kt */
public final class AppRulesFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment e;
    public final android.widget.ImageView i;

    public AppRulesFragment$n(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = appRulesFragment;
        this.i = imageView;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) appRulesFragment).getActivity();
        if (fragmentActivity != null) {
            int value = f.b8;
            android.widget.ImageView imageView = this.i;
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment2 = this.e;
            com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a item2 = new com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a(imageView, fragmentActivity, appRulesFragment2);
            item.c(value, (kotlin.jvm.functions.Function1) item2);
            return;
        }
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
