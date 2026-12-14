package com.adguard.android.ui.fragment.protection.firewall;
import x5.n;
import t7.o;
import e7.E;
import e.f;
import X4.b;
import X4.a;
import N4.e0$a;
import N4.P$b;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$k$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final String i;
    public final a j;
    public final String k;

    public FirewallRuleDetailsFragment$k$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, String text, a item, String text2) {
        super(3);
        this.e = firewallRuleDetailsFragment;
        this.i = text;
        this.j = item;
        this.k = text2;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.W0;
        android.view.View view2 = item.b(value);
        android.widget.ImageView imageView = (android.widget.ImageView) view2;
        if (imageView == null) {
            int value2 = f.z9;
            android.view.View view3 = item.b(value2);
            android.widget.TextView textView = (android.widget.TextView) view3;
            if (textView != null) {
                String text = this.k;
                textView.setText((CharSequence) text);
                com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
                android.view.View view4 = ((androidx.fragment.app.Fragment) firewallRuleDetailsFragment).getView();
                if (view4 != null) {
                    String text2 = this.k;
                    view4.setContentDescription((CharSequence) text2);
                    return;
                }
                return;
            }
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
            android.view.View view5 = ((androidx.fragment.app.Fragment) firewallRuleDetailsFragment2).getView();
            if (view5 != null) {
                String text3 = this.k;
                view5.setContentDescription((CharSequence) text3);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
        n item3 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.K(firewallRuleDetailsFragment3);
        String text4 = this.i;
        a item4 = this.j;
        android.graphics.drawable.Drawable drawable = b.c(item3, text4, item4);
        imageView.setImageDrawable(drawable);
        int value3 = f.z9;
        android.view.View view6 = item.b(value3);
        android.widget.TextView textView2 = (android.widget.TextView) view6;
        if (textView2 != null) {
            String text5 = this.k;
            textView2.setText((CharSequence) text5);
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.e;
            android.view.View view7 = ((androidx.fragment.app.Fragment) firewallRuleDetailsFragment4).getView();
            if (view7 != null) {
                String text6 = this.k;
                view7.setContentDescription((CharSequence) text6);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment5 = this.e;
        android.view.View view8 = ((androidx.fragment.app.Fragment) firewallRuleDetailsFragment5).getView();
        if (view8 != null) {
            String text7 = this.k;
            view8.setContentDescription((CharSequence) text7);
            return;
        }
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.a(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
