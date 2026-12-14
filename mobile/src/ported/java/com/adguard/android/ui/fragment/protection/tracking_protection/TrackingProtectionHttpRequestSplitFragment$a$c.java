package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionHttpRequestSplitFragment.kt */
public final class TrackingProtectionHttpRequestSplitFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final X4.a i;

    public TrackingProtectionHttpRequestSplitFragment$a$c(boolean flag, X4.a item) {
        super(1);
        this.e = flag;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = it.j();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.i;
        X4.a item2 = it.i();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a item = (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
