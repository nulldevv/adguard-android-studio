package com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt */
public final class PermissionsForAutoUpdateFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.LinearLayout e;
    public final com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment i;

    public PermissionsForAutoUpdateFragment$l(android.widget.LinearLayout linearLayout, com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
        super(1);
        this.e = linearLayout;
        this.i = permissionsForAutoUpdateFragment;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        android.widget.LinearLayout linearLayout = this.e;
        ((android.view.ViewGroup) linearLayout).removeAllViews();
        h5.a item = h5.a.a;
        android.widget.LinearLayout linearLayout2 = this.e;
        android.view.View[] array = new android.view.View[1];
        array[0] = linearLayout2;
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment = this.i;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.F(permissionsForAutoUpdateFragment);
        android.view.View[] array2 = new android.view.View[1];
        array2[0] = animationView;
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment2 = this.i;
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l$a item2 = new com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l$a(permissionsForAutoUpdateFragment2);
        h5.a.r(item, array, false, array2, false, (t7.a) item2, 10, (Object) null);
    }
}
