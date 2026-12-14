package com.adguard.android.ui.fragment.preferences;
import t7.a;
import e7.E;
import e.b;
import L4.c;
import I2.i$e$b;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment i;
    public final i$e$b j;

    public AppDetailsFragment$h$b(android.view.View view, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, i$e$b item) {
        super(1);
        this.e = view;
        this.i = appDetailsFragment;
        this.j = item;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.i;
        i$e$b item2 = this.j;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b$a item3 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$h$b$a(appDetailsFragment, item2, view2);
        item.f((a) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
