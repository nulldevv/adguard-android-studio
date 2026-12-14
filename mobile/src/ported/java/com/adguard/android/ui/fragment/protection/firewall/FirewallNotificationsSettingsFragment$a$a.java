package com.adguard.android.ui.fragment.protection.firewall;
import x5.n;
import t7.o;
import p5.m;
import p5.l$a;
import e7.E;
import e.l;
import X4.b;
import X4.a;
import N4.e0$a;
import N4.P$b;
import I2.D$c;

/** FirewallNotificationsSettingsFragment.kt */
public final class FirewallNotificationsSettingsFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment e;
    public final D$c i;

    public FirewallNotificationsSettingsFragment$a$a(com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, D$c item) {
        super(3);
        this.e = firewallNotificationsSettingsFragment;
        this.i = item;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.e;
        n item3 = com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment.B(firewallNotificationsSettingsFragment);
        D$c item4 = this.i;
        String text = item4.d();
        D$c item5 = this.i;
        a item6 = item5.a();
        android.graphics.drawable.Drawable drawable = b.c(item3, text, item6);
        l$a.b((p5.l) view, drawable, false, 2, (Object) null);
        D$c item7 = this.i;
        String text2 = item7.b();
        view.setMiddleTitle(text2);
        D$c item8 = this.i;
        boolean flag = item8.e();
        if (flag) {
            view.setMiddleNote((String) null);
            D$c item9 = this.i;
            boolean flag2 = item9.c();
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = this.e;
            D$c item10 = this.i;
            com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a$a item11 = new com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a$a(firewallNotificationsSettingsFragment2, item10);
            view.w(flag2, (kotlin.jvm.functions.Function1) item11);
            D$c item12 = this.i;
            a item13 = item12.a();
            b.h((m) view, item13);
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment3 = this.e;
        int value = l.Vf;
        Object[] array = new Object[0];
        String text3 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallNotificationsSettingsFragment3, value, array, (String) null, 4, (Object) null);
        view.setMiddleNote(text3);
        D$c item14 = this.i;
        boolean flag3 = item14.c();
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment4 = this.e;
        D$c item15 = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a$a item16 = new com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a$a(firewallNotificationsSettingsFragment4, item15);
        view.w(flag3, (kotlin.jvm.functions.Function1) item16);
        D$c item17 = this.i;
        a item18 = item17.a();
        b.h((m) view, item18);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructITS, item2);
        E item3 = E.a;
        return item3;
    }
}
