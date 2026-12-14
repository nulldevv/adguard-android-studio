package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$k$a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;

    public ApplySettingsFragment$k$a$d(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment) {
        super(1);
        this.e = applySettingsFragment;
    }

    public final void a(com.adguard.android.ui.fragment.ApplySettingsFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
        C5.b item = com.adguard.android.ui.fragment.ApplySettingsFragment.D(applySettingsFragment);
        if (item == null) {
            return;
        }
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment2 = this.e;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = com.adguard.android.ui.fragment.ApplySettingsFragment.M(applySettingsFragment2, it);
        item.e((Object) stealthModeLevel);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.ApplySettingsFragment$f item = (com.adguard.android.ui.fragment.ApplySettingsFragment$f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
