package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$m$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c$a e;

    static {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c$a item = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$c$a();
        e = item;
    }

    public FiltersGroupFragment$m$c$a() {
        super(1);
    }

    public final Boolean a(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "list");
        int value = list.size();
        if (value != 2) {
            return Boolean.valueOf(false);
        }
        Object object = f7.q.o0(list, 0);
        boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        Object object2 = f7.q.o0(list, 1);
        boolean flag2 = object2 instanceof com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$a;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        Boolean item = this.a(list);
        return item;
    }
}
