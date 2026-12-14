package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;

    public AdBlockingFragment$e(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = adBlockingFragment;
        this.i = recyclerView;
        this.j = animationView;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.C(adBlockingFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            N4.Q item2 = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.I(adBlockingFragment2, recyclerView, it);
            com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.H(adBlockingFragment2, item2);
            h5.a item3 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
            kotlin.jvm.internal.p.f((Object) animationView, "$progress");
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            android.view.View[] array = new android.view.View[1];
            array[0] = recyclerView2;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.j;
            com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$e$a item4 = new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$e$a(animationView2);
            item3.n((android.view.View) animationView, array, (t7.a) item4);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
