package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p1.c e;
    public final q1.a i;
    public final X4.a j;

    public FilterDetailsFragment$g$c(p1.c item, q1.a item2, X4.a item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        p1.c item = this.e;
        p1.c item2 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g.k(it);
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        q1.a item3 = this.i;
        q1.a item4 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g.j(it);
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = this.j;
        X4.a item6 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g.i(it);
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g item = (com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
