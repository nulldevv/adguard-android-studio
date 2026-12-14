package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$n$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;
    public final int j;

    public AppsManagementFragment$n$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, int value) {
        super(1);
        this.e = item;
        this.i = appsManagementFragment;
        this.j = value;
    }

    public final Integer a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.internal.G item = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
        I2.k item2 = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.S(appsManagementFragment);
        I2.k$g item3 = item2.H();
        item.e = item3;
        int value = this.j;
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        Integer integer = this.a(view);
        return integer;
    }
}
