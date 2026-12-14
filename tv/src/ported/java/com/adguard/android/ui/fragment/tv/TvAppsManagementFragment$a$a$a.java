package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment e;
    public final b2.e$c i;
    public final y4.a j;

    public TvAppsManagementFragment$a$a$a(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, b2.e$c item, y4.a item2) {
        super(1);
        this.e = tvAppsManagementFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.e;
        b2.e item = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.q(tvAppsManagementFragment);
        b2.e$c item2 = this.i;
        h.d$d item3 = item2.a();
        int value = item3.c();
        item.k(value, flag);
        y4.a item4 = this.j;
        Boolean item5 = Boolean.valueOf(flag);
        item4.b((Object) item5);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
