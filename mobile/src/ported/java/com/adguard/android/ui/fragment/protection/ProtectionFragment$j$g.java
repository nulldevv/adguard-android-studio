package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$j$g extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment e;
    public final android.view.View i;

    public ProtectionFragment$j$g(com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment, android.view.View view) {
        super(0);
        this.e = protectionFragment;
        this.i = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) protectionFragment).getActivity();
        if (fragmentActivity == null) {
            return;
        }
        b2.a item = b2.a.a;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$a item2 = new com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$a(protectionFragment2);
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment3 = this.e;
        I2.U item3 = com.adguard.android.ui.fragment.protection.ProtectionFragment.H(protectionFragment3);
        com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$b item4 = new com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$b((Object) item3);
        item.c((android.app.Activity) fragmentActivity, view, (t7.a) item2, (t7.a) item4);
    }
}
