package com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt */
public final class TvAppsManagementFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvAppsManagementFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public TvAppsManagementFragment$d(com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = tvAppsManagementFragment;
        this.i = animationView;
        this.j = recyclerView;
    }

    public final void a(y4.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment = this.e;
        L3.o item = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.o(tvAppsManagementFragment);
        if (item == null) {
            d4.a item2 = d4.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
            kotlin.jvm.internal.p.e((Object) animationView, "$progress");
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            kotlin.jvm.internal.p.e((Object) recyclerView, "$recyclerView");
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.i;
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d$a item3 = new com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d$a(animationView2);
            item2.m((android.view.View) animationView, (android.view.View) recyclerView, (B6.a) item3);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment tvAppsManagementFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
            kotlin.jvm.internal.p.e((Object) recyclerView2, "$recyclerView");
            L3.o item4 = com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.s(tvAppsManagementFragment2, recyclerView2, it);
            com.adguard.android.ui.fragment.tv.TvAppsManagementFragment.r(tvAppsManagementFragment2, item4);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
