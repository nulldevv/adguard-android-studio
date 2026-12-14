package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.e$b e;

    public TvAppsManagementFragment$b$b(b2.e$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        b2.e$b item = this.e;
        int value = item.c();
        b2.e$b item2 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b.g(it);
        int value2 = item2.c();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b item = (com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
