package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public FilterDetailsFragment$i(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = filterDetailsFragment;
        this.i = recyclerView;
    }

    public final void a(I2.x$b item) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) filterDetailsFragment).getActivity();
        C5.c item2 = new C5.c((Object) fragmentActivity);
        java.util.List list = item.a();
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment2 = this.e;
        D1.h item3 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.E(filterDetailsFragment2);
        String text = item3.i();
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment3 = this.e;
        p0.a item4 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.G(filterDetailsFragment3);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        kotlin.jvm.internal.p.f((Object) recyclerView, "$recycler");
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment4 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a item5 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$i$a(filterDetailsFragment4, item);
        u2.g.f((u2.f) filterDetailsFragment, item2, list, text, item4, (android.view.View) recyclerView, (t7.a) null, (t7.a) null, (t7.a) item5, 96, (Object) null);
    }

    public Object invoke(Object object) {
        I2.x$b item = (I2.x$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
