package com.adguard.android.ui.fragment.updates;

/** PermissionsForAutoUpdateFragment.kt */
public final class PermissionsForAutoUpdateFragment$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment i;

    public PermissionsForAutoUpdateFragment$f$a(android.app.Activity activity, com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
        super(1);
        this.e = activity;
        this.i = permissionsForAutoUpdateFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        g5.k item = g5.k.a;
        android.app.Activity activity = this.e;
        com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment = this.i;
        D1.h item2 = com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment.D(permissionsForAutoUpdateFragment);
        String text = item2.e();
        g5.k.F(item, (android.content.Context) activity, text, (android.view.View) null, false, 12, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
