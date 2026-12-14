package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public TrackingProtectionFragment$c$b(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.k();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c item = (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
