package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.filtering.StealthModeLevel e;

    public TrackingProtectionFragment$g$b(com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel) {
        super(1);
        this.e = stealthModeLevel;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.e;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel2 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g.j(it);
        if (stealthModeLevel != stealthModeLevel2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g item = (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
