package com.adguard.android.ui.fragment.protection.firewall;
import x5.n;
import t7.o;
import i2.v;
import i2.u;
import e7.E;
import e.l;
import e.f;
import X4.b;
import X4.a;
import N4.e0$a;
import N4.P$b;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$i$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final String i;
    public final a j;
    public final String k;

    public FirewallRuleDetailsFragment$i$a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, String text, a item, String text2) {
        super(3);
        this.e = firewallRuleDetailsFragment;
        this.i = text;
        this.j = item;
        this.k = text2;
    }

    public static void a(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i$a.e(firewallRuleDetailsFragment, view);
    }

    public static void b(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i$a.d(firewallRuleDetailsFragment, view);
    }

    public static final void d(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) firewallRuleDetailsFragment, "this$0");
        t7.a item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.N(firewallRuleDetailsFragment);
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public static final void e(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) firewallRuleDetailsFragment, "this$0");
        t7.a item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.N(firewallRuleDetailsFragment);
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public final void c(e0$a item, android.view.View view, P$b item2) {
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
            if (textView == null) {
                int value3 = f.m9;
                android.view.View view4 = item.b(value3);
                android.widget.TextView textView2 = (android.widget.TextView) view4;
                if (textView2 != null) {
                    com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
                    int value4 = l.d9;
                    Object[] array = new Object[0];
                    String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallRuleDetailsFragment, value4, array, (String) null, 4, (Object) null);
                    textView2.setText((CharSequence) text);
                    return;
                }
                return;
            }
            String text2 = this.k;
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
            textView.setText((CharSequence) text2);
            v item3 = new v(firewallRuleDetailsFragment2);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item3);
            int value5 = f.m9;
            android.view.View view5 = item.b(value5);
            android.widget.TextView textView3 = (android.widget.TextView) view5;
            if (textView3 != null) {
                com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
                int value6 = l.d9;
                Object[] array2 = new Object[0];
                String text3 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallRuleDetailsFragment3, value6, array2, (String) null, 4, (Object) null);
                textView3.setText((CharSequence) text3);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.e;
        String text4 = this.i;
        a item4 = this.j;
        n item5 = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.K(firewallRuleDetailsFragment4);
        android.graphics.drawable.Drawable drawable = b.c(item5, text4, item4);
        imageView.setImageDrawable(drawable);
        u item6 = new u(firewallRuleDetailsFragment4);
        ((android.view.View) imageView).setOnClickListener((android.view.View.OnClickListener) item6);
        int value7 = f.z9;
        android.view.View view6 = item.b(value7);
        android.widget.TextView textView4 = (android.widget.TextView) view6;
        if (textView4 == null) {
            int value8 = f.m9;
            android.view.View view7 = item.b(value8);
            android.widget.TextView textView5 = (android.widget.TextView) view7;
            if (textView5 != null) {
                com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment5 = this.e;
                int value9 = l.d9;
                Object[] array3 = new Object[0];
                String text5 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallRuleDetailsFragment5, value9, array3, (String) null, 4, (Object) null);
                textView5.setText((CharSequence) text5);
                return;
            }
            return;
        }
        String text6 = this.k;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment6 = this.e;
        textView4.setText((CharSequence) text6);
        v item7 = new v(firewallRuleDetailsFragment6);
        ((android.view.View) textView4).setOnClickListener((android.view.View.OnClickListener) item7);
        int value10 = f.m9;
        android.view.View view8 = item.b(value10);
        android.widget.TextView textView6 = (android.widget.TextView) view8;
        if (textView6 != null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment7 = this.e;
            int value11 = l.d9;
            Object[] array4 = new Object[0];
            String text7 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) firewallRuleDetailsFragment7, value11, array4, (String) null, 4, (Object) null);
            textView6.setText((CharSequence) text7);
            return;
        }
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.c(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
