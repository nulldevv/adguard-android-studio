package com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt */
public final class BrowsingSecurityFragment$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment e;

    public BrowsingSecurityFragment$h(com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment) {
        super(0);
        this.e = browsingSecurityFragment;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment = this.e;
        I2.o item = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.G(browsingSecurityFragment);
        g5.l item2 = ((Q2.b) item).c();
        Object object = ((androidx.lifecycle.LiveData) item2).getValue();
        Boolean item3 = Boolean.FALSE;
        boolean flag = kotlin.jvm.internal.p.b(object, (Object) item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
