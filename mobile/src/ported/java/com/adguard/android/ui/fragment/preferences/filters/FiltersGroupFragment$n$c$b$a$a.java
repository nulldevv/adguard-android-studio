package com.adguard.android.ui.fragment.preferences.filters;
import e7.E;
import e.l;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$c$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$n$c$b$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = item;
        this.i = filtersGroupFragment;
    }

    public final void a(int value) {
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        int value2 = l.T5;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) filtersGroupFragment, value2, array, (String) null, 4, (Object) null);
        constructLEIT.z((CharSequence) text, 1);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        E item = E.a;
        return item;
    }
}
