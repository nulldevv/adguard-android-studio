package com.adguard.android.ui.fragment.protection.firewall;
import y4.d$b;
import i5.d;
import i2.B;
import g5.a;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import D4.j;
import D4.e;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$F$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final androidx.fragment.app.FragmentActivity i;
    public final kotlin.jvm.internal.G j;

    public FirewallRuleDetailsFragment$F$b$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, androidx.fragment.app.FragmentActivity fragmentActivity, kotlin.jvm.internal.G item) {
        super(1);
        this.e = firewallRuleDetailsFragment;
        this.i = fragmentActivity;
        this.j = item;
    }

    public static void a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, androidx.fragment.app.FragmentActivity fragmentActivity, kotlin.jvm.internal.G item, y4.b item2, j item3) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$b$a.c(firewallRuleDetailsFragment, fragmentActivity, item, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, androidx.fragment.app.FragmentActivity fragmentActivity, kotlin.jvm.internal.G item, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) firewallRuleDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) item, "$technicalInformation");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        android.view.View view = ((androidx.fragment.app.Fragment) firewallRuleDetailsFragment).getView();
        if (view == null) {
            return;
        }
        a item3 = a.a;
        Object object = item.e;
        CharSequence charSequence = (CharSequence) object;
        a.b(item3, (android.content.Context) fragmentActivity, view, charSequence, 0, 8, (Object) null);
        h item4 = new h(view);
        int value = l.Bf;
        ((b) item4).r(value);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.Z1;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        B item4 = new B(firewallRuleDetailsFragment, fragmentActivity, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
