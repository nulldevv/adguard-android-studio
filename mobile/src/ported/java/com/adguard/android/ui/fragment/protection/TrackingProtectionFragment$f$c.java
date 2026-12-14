package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;

    public TrackingProtectionFragment$f$c(java.util.List list) {
        super(1);
        this.e = list;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.List list = this.e;
        int value = list.size();
        java.util.List list2 = it.i();
        int value2 = list2.size();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f item = (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
