package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final C5.a i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public HomeFragment$B(com.adguard.android.ui.fragment.HomeFragment homeFragment, C5.a item, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = homeFragment;
        this.i = item;
        this.j = recyclerView;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        C5.a item2 = this.i;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
        com.adguard.android.ui.fragment.HomeFragment$B$a item3 = new com.adguard.android.ui.fragment.HomeFragment$B$a(homeFragment, item2, recyclerView);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.HomeFragment$B$b item4 = com.adguard.android.ui.fragment.HomeFragment$B$b.e;
        ((N4.a) item).N((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.HomeFragment$B$c item5 = com.adguard.android.ui.fragment.HomeFragment$B$c.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.HomeFragment$B$d item6 = com.adguard.android.ui.fragment.HomeFragment$B$d.e;
        ((N4.a) item).p((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
