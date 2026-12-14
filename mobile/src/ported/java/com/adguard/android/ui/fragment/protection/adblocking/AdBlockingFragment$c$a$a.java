package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment e;

    public AdBlockingFragment$c$a$a(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment) {
        super(1);
        this.e = adBlockingFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment = this.e;
        I2.d item = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.D(adBlockingFragment);
        item.j(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
