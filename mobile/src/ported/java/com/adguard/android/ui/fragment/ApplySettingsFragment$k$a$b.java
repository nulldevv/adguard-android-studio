package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$k$a$b extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;

    public ApplySettingsFragment$k$a$b(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment) {
        super(0);
        this.e = applySettingsFragment;
    }

    public final com.adguard.android.ui.fragment.ApplySettingsFragment$f a() {
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
        C5.b item = com.adguard.android.ui.fragment.ApplySettingsFragment.D(applySettingsFragment);
        if (item == null) {
            return com.adguard.android.ui.fragment.ApplySettingsFragment.N(applySettingsFragment, (com.adguard.android.management.filtering.StealthModeLevel) null);
        }
        Object object = item.a();
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = (com.adguard.android.management.filtering.StealthModeLevel) object;
        return com.adguard.android.ui.fragment.ApplySettingsFragment.N(applySettingsFragment, stealthModeLevel);
    }

    public Object invoke() {
        com.adguard.android.ui.fragment.ApplySettingsFragment$f item = this.a();
        return item;
    }
}
