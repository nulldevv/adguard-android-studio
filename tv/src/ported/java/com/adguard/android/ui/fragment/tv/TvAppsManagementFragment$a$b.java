package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.e$c e;

    public TvAppsManagementFragment$a$b(b2.e$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        b2.e$c item = this.e;
        h.d$d item2 = item.a();
        int value = item2.c();
        b2.e$c item3 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a.g(it);
        h.d$d item4 = item3.a();
        int value2 = item4.c();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a item = (com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
