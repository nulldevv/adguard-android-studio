package com.adguard.android.ui.fragment.preferences;

/** ConfigureUpdatesFragment.kt */
public final class ConfigureUpdatesFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment i;
    public final android.view.View j;
    public final androidx.recyclerview.widget.RecyclerView k;
    public final android.view.View l;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView m;

    public ConfigureUpdatesFragment$b(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment, android.view.View view, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view2, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = imageView;
        this.i = configureUpdatesFragment;
        this.j = view;
        this.k = recyclerView;
        this.l = view2;
        this.m = collapsingView;
    }

    public final void a(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        I2.q$b item = (I2.q$b) object;
        if (item != null) {
            android.widget.ImageView imageView = this.e;
            kotlin.jvm.internal.p.f((Object) imageView, "$icon");
            X4.a item2 = item.a();
            X4.b.g(imageView, item2);
            com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment = this.i;
            android.view.View view = this.j;
            com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment.I(configureUpdatesFragment, view, holder);
            com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment2 = this.i;
            N4.Q item3 = com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment.C(configureUpdatesFragment2);
            if (item3 == null) {
                com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment3 = this.i;
                androidx.recyclerview.widget.RecyclerView recyclerView = this.k;
                kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment4 = this.i;
                com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b$a item4 = new com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b$a(holder, configureUpdatesFragment4);
                N4.Q item5 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
                com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment.H(configureUpdatesFragment3, item5);
                h5.a item6 = h5.a.a;
                android.view.View view2 = this.l;
                kotlin.jvm.internal.p.f((Object) view2, "$preloader");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.m;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.k;
                android.view.View[] array = new android.view.View[2];
                array[0] = collapsingView;
                array[1] = recyclerView2;
                h5.a.q(item6, view2, array, (t7.a) null, 4, (Object) null);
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
