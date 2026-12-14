package com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.recyclerview.widget.RecyclerView e;
    public final com.adguard.android.ui.fragment.ImportSettingsByLinkFragment i;
    public final I2.L$f j;

    public ImportSettingsByLinkFragment$h(androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment, I2.L$f item) {
        super(1);
        this.e = recyclerView;
        this.i = importSettingsByLinkFragment;
        this.j = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        androidx.recyclerview.widget.RecyclerView recyclerView = this.e;
        android.view.View[] array = new android.view.View[0];
        W4.o.f((android.view.View) recyclerView, array, (android.view.View) null, 2, (Object) null);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment importSettingsByLinkFragment = this.i;
        I2.L$f item2 = this.j;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.e;
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a item3 = new com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$a(importSettingsByLinkFragment, item2, recyclerView2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$b item4 = com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$h$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
