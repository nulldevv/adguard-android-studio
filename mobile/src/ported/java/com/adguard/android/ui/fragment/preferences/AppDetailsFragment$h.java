package com.adguard.android.ui.fragment.preferences;
import e7.E;
import e.f;
import L4.e;
import I2.i$e$b;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment e;
    public final i$e$b i;
    public final android.view.View j;

    public AppDetailsFragment$h(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, i$e$b item, android.view.View view) {
        super(1);
        this.e = appDetailsFragment;
        this.i = item;
        this.j = view;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.b1;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.e;
        i$e$b item2 = this.i;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a item3 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$a(appDetailsFragment, item2);
        item.c(value, (kotlin.jvm.functions.Function1) item3);
        int value2 = f.m8;
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment2 = this.e;
        i$e$b item4 = this.i;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b item5 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b(view, appDetailsFragment2, item4);
        item.c(value2, (kotlin.jvm.functions.Function1) item5);
        int value3 = f.s9;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment3 = this.e;
        i$e$b item6 = this.i;
        android.view.View view2 = this.j;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c item7 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$c(appDetailsFragment3, item6, view2);
        item.c(value3, (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
