package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final X4.a i;

    public TrackingProtectionFragment$e$c(boolean flag, X4.a item) {
        super(1);
        this.e = flag;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = it.i();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.i;
        X4.a item2 = it.j();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e item = (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
