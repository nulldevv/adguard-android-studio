package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$F$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment i;
    public final kotlin.jvm.internal.G j;

    public FirewallRuleDetailsFragment$F$a$a(java.util.List list, com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, kotlin.jvm.internal.G item) {
        super(1);
        this.e = list;
        this.i = firewallRuleDetailsFragment;
        this.j = item;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.i;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a$a item = new com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a$a(firewallRuleDetailsFragment, context);
        String text = f7.q.u0((Iterable) list, (CharSequence) "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 30, (Object) null);
        kotlin.jvm.internal.G item2 = this.j;
        item2.e = text;
        return text;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
