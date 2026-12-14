package com.adguard.android.ui.fragment.tv.user_rules;

/** TvAddUserRuleFragment.kt */
public final class TvAddUserRuleFragment$c extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment e;

    public TvAddUserRuleFragment$c(com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment tvAddUserRuleFragment) {
        super(0);
        this.e = tvAddUserRuleFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment tvAddUserRuleFragment = this.e;
        com.adguard.mobile.multikit.common.ui.extension.f.g((androidx.fragment.app.Fragment) tvAddUserRuleFragment);
        com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment tvAddUserRuleFragment2 = this.e;
        android.widget.Button button = com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment.t(tvAddUserRuleFragment2);
        if (button == null) {
            return;
        }
        ((android.view.View) button).requestFocus();
    }
}
