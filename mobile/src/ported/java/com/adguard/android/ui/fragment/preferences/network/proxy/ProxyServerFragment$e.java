package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView l;

    public ProxyServerFragment$e(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = imageView;
        this.i = proxyServerFragment;
        this.j = recyclerView;
        this.k = animationView;
        this.l = collapsingView;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        I2.V$a item = (I2.V$a) object;
        if (item != null) {
            android.widget.ImageView imageView = this.e;
            kotlin.jvm.internal.p.f((Object) imageView, "$icon");
            X4.a item2 = item.a();
            X4.b.g(imageView, item2);
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.i;
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.J(proxyServerFragment, configurationHolder);
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment2 = this.i;
            N4.Q item3 = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.C(proxyServerFragment2);
            if (item3 == null) {
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment3 = this.i;
                androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
                kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                N4.Q item4 = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.I(proxyServerFragment3, recyclerView, configurationHolder);
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.H(proxyServerFragment3, item4);
                h5.a item5 = h5.a.a;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
                kotlin.jvm.internal.p.f((Object) animationView, "$progress");
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.l;
                android.view.View[] array = new android.view.View[2];
                array[0] = recyclerView2;
                array[1] = collapsingView;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.k;
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e$a item6 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e$a(animationView2);
                item5.n((android.view.View) animationView, array, (t7.a) item6);
                return;
            }
            item3.a();
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
