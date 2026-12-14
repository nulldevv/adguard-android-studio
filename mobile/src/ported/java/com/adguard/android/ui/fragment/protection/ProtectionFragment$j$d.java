package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$j$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment e;

    public ProtectionFragment$j$d(com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment) {
        super(0);
        this.e = protectionFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) protectionFragment).getActivity();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment2 = this.e;
        z.e item2 = protectionFragment2.R();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PrivateBrowserActivity.class;
        g5.k.x(item, (android.content.Context) fragmentActivity, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0x80000, 24, (Object) null);
    }
}
