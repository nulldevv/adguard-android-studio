package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y4.a e;
    public final b2.e$c i;

    public TvAppsManagementFragment$a$c(y4.a item, b2.e$c item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        y4.a item = this.e;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        y4.a item3 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a.h(it);
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        b2.e$c item5 = this.i;
        h.d$d item6 = item5.a();
        String text = item6.a();
        b2.e$c item7 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a.g(it);
        h.d$d item8 = item7.a();
        String text2 = item8.a();
        boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
        if (!flag3) {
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
