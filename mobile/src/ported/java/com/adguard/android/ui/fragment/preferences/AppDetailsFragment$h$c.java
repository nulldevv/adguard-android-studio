package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final I2.i$e$b i;
    public final android.view.View j;

    public AppDetailsFragment$h$c(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, I2.i$e$b item, android.view.View view) {
        super(1);
        this.e = appDetailsFragment;
        this.i = item;
        this.j = view;
    }

    public final void a(L4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        I2.i$e$b item2 = this.i;
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c$a item3 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c$a(appDetailsFragment, item2, view);
        item.f((t7.a) item3);
    }

    public Object invoke(Object object) {
        L4.c item = (L4.c) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
