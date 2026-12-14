package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment e;
    public final android.widget.ImageView i;

    public AdBlockingFragment$b$a$a(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = adBlockingFragment;
        this.i = imageView;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment = this.e;
        I2.d item = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.D(adBlockingFragment);
        item.h(flag);
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment2 = this.e;
        android.widget.ImageView imageView = this.i;
        kotlin.jvm.internal.p.f((Object) imageView, "$adBlockingIcon");
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.G(adBlockingFragment2, imageView, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
