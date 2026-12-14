package com.adguard.android.ui.fragment.protection.firewall;
import y4.d$b;
import y4.b;
import i5.d;
import i2.g;
import e7.E;
import e.l;
import I2.B;
import D4.j;
import D4.e;

/** AppRulesFragment.kt */
public final class AppRulesFragment$n$a$a$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment e;

    public AppRulesFragment$n$a$a$a$a$a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment) {
        super(1);
        this.e = appRulesFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, b item, j item2) {
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a$a$a$a$a.c(appRulesFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) appRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        B item2 = com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.I(appRulesFragment);
        boolean flag = item2.w();
        if (flag) {
            ((y4.d) dialog).dismiss();
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment.Q(appRulesFragment);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Q8;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment appRulesFragment = this.e;
        g item3 = new g(appRulesFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
