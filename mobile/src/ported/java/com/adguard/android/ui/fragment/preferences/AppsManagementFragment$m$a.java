package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;
    public final boolean j;
    public final int k;
    public final int l;

    public AppsManagementFragment$m$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, boolean flag, int value, int value2) {
        super(1);
        this.e = item;
        this.i = appsManagementFragment;
        this.j = flag;
        this.k = value;
        this.l = value2;
    }

    public final void a(F4.d item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onStart");
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
        boolean flag = this.j;
        int value = this.k;
        int value2 = this.l;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a item3 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a(item2, appsManagementFragment, flag, value, value2);
        item.b((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        F4.d item = (F4.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
