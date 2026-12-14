package com.adguard.android.ui.fragment.preferences.filters;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$n$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;
    public final kotlin.jvm.functions.Function2 j;

    public FiltersGroupFragment$n$c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, kotlin.jvm.functions.Function2 function2) {
        super(1);
        this.e = item;
        this.i = filtersGroupFragment;
        this.j = function2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        d item4 = item.j();
        int value = l.h8;
        item4.h(value);
        int value2 = g.m;
        kotlin.jvm.internal.G item5 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a item6 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$a(item2, item3, item5);
        item.e(value2, (kotlin.jvm.functions.Function1) item6);
        kotlin.jvm.internal.G item7 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        kotlin.jvm.functions.Function2 function2 = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b item8 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$n$c$b(item2, item7, filtersGroupFragment, function2, item3);
        item.d((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
