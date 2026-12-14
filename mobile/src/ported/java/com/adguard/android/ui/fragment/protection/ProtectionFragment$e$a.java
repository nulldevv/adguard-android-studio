package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment e;

    public ProtectionFragment$e$a(com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment) {
        super(0);
        this.e = protectionFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.protection.ProtectionFragment.D(protectionFragment);
        if (animationView == null) {
            com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment2 = this.e;
            android.view.View view = com.adguard.android.ui.fragment.protection.ProtectionFragment.E(protectionFragment2);
            if (view == null) {
                return;
            }
            W4.r.a(view, true);
            return;
        }
        animationView.d();
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment3 = this.e;
        android.view.View view2 = com.adguard.android.ui.fragment.protection.ProtectionFragment.E(protectionFragment3);
        if (view2 == null) {
            return;
        }
        W4.r.a(view2, true);
    }
}
