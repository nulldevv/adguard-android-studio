package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment i;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView j;

    public FilterDetailsFragment$n(C5.b item, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = item;
        this.i = filterDetailsFragment;
        this.j = collapsingView;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.i;
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a item3 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$a(item2, filterDetailsFragment, collapsingView);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b item4 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
