package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment e;
    public final int i;

    public FiltersGroupFragment$n$a$a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, int value) {
        super(1);
        this.e = filtersGroupFragment;
        this.i = value;
    }

    public final Integer a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.e;
        I2.z item = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(filtersGroupFragment);
        boolean flag = item.q();
        if (!flag) {
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.e;
            g5.k item2 = g5.k.a;
            android.content.Context context = ((androidx.fragment.app.Fragment) filtersGroupFragment2).getContext();
            Class type = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item2, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            return null;
        }
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        Integer integer = this.a(view);
        return integer;
    }
}
