package i2;

/** R8$$SyntheticClass */
public final class p implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;
    public final android.widget.ImageView i;
    public final String j;

    public p(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment, android.widget.ImageView imageView, String text) {
        this.e = firewallRuleDetailsFragment;
        this.i = imageView;
        this.j = text;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        android.widget.ImageView imageView = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$a.e(firewallRuleDetailsFragment, imageView, text, view);
    }
}
