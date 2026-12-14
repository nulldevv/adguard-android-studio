package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$m$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.recyclerview.widget.RecyclerView e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$m$d$a(androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = recyclerView;
        this.i = filtersGroupFragment;
    }

    public final void a(N4.d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        kotlin.jvm.internal.E item2 = new kotlin.jvm.internal.E();
        item2.e = -1;
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        item3.e = "";
        C5.b item4 = new C5.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$a item5 = com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$a.e;
        ((N4.a0) item).i((kotlin.jvm.functions.Function1) item5);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b item6 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$b(item4, recyclerView, filtersGroupFragment, item2, item3);
        ((N4.a0) item).a((kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c item7 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$c(item4, filtersGroupFragment2, item2, item3);
        ((N4.a0) item).j((kotlin.jvm.functions.Function1) item7);
        i5.d item8 = ((N4.a0) item).f();
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$d item9 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a$d(item4, filtersGroupFragment3);
        ((C5.b) item8).e((Object) item9);
    }

    public Object invoke(Object object) {
        N4.d0 item = (N4.d0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
