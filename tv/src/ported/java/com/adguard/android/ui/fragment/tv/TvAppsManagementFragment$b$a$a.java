package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment e;
    public final b2.e$b i;
    public final y4.a j;

    public TvAppsManagementFragment$b$a$a(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, b2.e$b item, y4.a item2) {
        super(1);
        this.e = tvAppsManagementFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.e;
        b2.e item = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.q(tvAppsManagementFragment);
        b2.e$b item2 = this.i;
        int value = item2.c();
        item.k(value, flag);
        y4.a item3 = this.j;
        Boolean item4 = Boolean.valueOf(flag);
        item3.b((Object) item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
