package com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$m$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.recyclerview.widget.RecyclerView e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$m$d(androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(1);
        this.e = recyclerView;
        this.i = filtersGroupFragment;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        N4.Z item2 = N4.Z.Both;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a item3 = new com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$m$d$a(recyclerView, filtersGroupFragment);
        item.c(item2, (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
