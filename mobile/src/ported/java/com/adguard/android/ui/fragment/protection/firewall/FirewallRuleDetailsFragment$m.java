package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$m implements android.view.View.OnTouchListener {
    public final com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment e;

    public FirewallRuleDetailsFragment$m(com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment) {
        this.e = firewallRuleDetailsFragment;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int value = motionEvent.getAction();
        if (value != 0) {
            return false;
        }
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c item = com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.J(firewallRuleDetailsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.e;
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.U(firewallRuleDetailsFragment2, (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) null);
            return false;
        }
        com.skydoves.balloon.Balloon balloon = item.b();
        if (balloon == null) {
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.e;
            com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.U(firewallRuleDetailsFragment3, (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) null);
            return false;
        }
        balloon.D();
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.e;
        com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment.U(firewallRuleDetailsFragment4, (com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c) null);
        return false;
    }
}
