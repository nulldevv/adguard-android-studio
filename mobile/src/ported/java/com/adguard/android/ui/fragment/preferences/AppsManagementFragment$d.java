package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$d extends N4.v {
    public final String g;
    public final String h;
    public final int i;
    public final C5.b j;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment k;

    public AppsManagementFragment$d(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, String name, String packageName, int value, C5.b appGroupHolder) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$a(name, appsManagementFragment, packageName), (t7.a) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$b(appsManagementFragment, name, packageName, value, appGroupHolder), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$c(packageName), (kotlin.jvm.functions.Function1) null, false, 24, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) appGroupHolder, "appGroupHolder");
        this.k = appsManagementFragment;
        this.g = name;
        this.h = packageName;
        this.i = value;
        this.j = appGroupHolder;
    }

    public final String i() {
        return this.h;
    }
}
