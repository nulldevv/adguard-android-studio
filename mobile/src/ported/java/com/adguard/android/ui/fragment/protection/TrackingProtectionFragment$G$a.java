package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$G$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$G$a(C5.b item, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(1);
        this.e = item;
        this.i = trackingProtectionFragment;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        C5.b item = this.e;
        Object object = item.a();
        I2.b0$a item2 = (I2.b0$a) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.i;
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.E(trackingProtectionFragment, list, item2);
            com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = item2.u();
            com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel2 = com.adguard.android.management.filtering.StealthModeLevel.Custom;
            if (stealthModeLevel != stealthModeLevel2) {
                return;
            }
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment2 = this.i;
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.D(trackingProtectionFragment2, list, item2);
            return;
        }
    }
}
