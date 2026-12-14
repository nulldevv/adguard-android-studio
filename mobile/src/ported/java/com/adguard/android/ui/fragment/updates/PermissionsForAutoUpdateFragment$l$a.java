package com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt */
public final class PermissionsForAutoUpdateFragment$l$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment e;

    public PermissionsForAutoUpdateFragment$l$a(com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
        super(0);
        this.e = permissionsForAutoUpdateFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.F(permissionsForAutoUpdateFragment);
        if (animationView != null) {
            ((android.view.View) animationView).setVisibility(0);
            com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment2 = this.e;
            android.widget.LinearLayout linearLayout = com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.C(permissionsForAutoUpdateFragment2);
            if (linearLayout != null) {
                ((android.view.View) linearLayout).setVisibility(8);
                return;
            }
            return;
        }
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment3 = this.e;
        android.widget.LinearLayout linearLayout2 = com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.C(permissionsForAutoUpdateFragment3);
        if (linearLayout2 != null) {
            ((android.view.View) linearLayout2).setVisibility(8);
            return;
        }
    }
}
