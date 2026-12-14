package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.recyclerview.widget.RecyclerView e;
    public final com.adguard.android.ui.fragment.ApplySettingsFragment i;
    public final I2.j$f j;

    public ApplySettingsFragment$k(androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, I2.j$f item) {
        super(1);
        this.e = recyclerView;
        this.i = applySettingsFragment;
        this.j = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        androidx.recyclerview.widget.RecyclerView recyclerView = this.e;
        android.view.View[] array = new android.view.View[0];
        W4.o.f((android.view.View) recyclerView, array, (android.view.View) null, 2, (Object) null);
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.i;
        I2.j$f item2 = this.j;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.e;
        com.adguard.android.ui.fragment.ApplySettingsFragment$k$a item3 = new com.adguard.android.ui.fragment.ApplySettingsFragment$k$a(applySettingsFragment, item2, recyclerView2);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.ApplySettingsFragment$k$b item4 = com.adguard.android.ui.fragment.ApplySettingsFragment$k$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
