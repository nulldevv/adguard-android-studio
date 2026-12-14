package com.adguard.android.ui.fragment.preferences;
import t7.a;
import e7.E;
import e.b;
import L4.c;
import I2.P$a;

/** PreferencesFragment.kt */
public final class PreferencesFragment$x$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment i;
    public final P$a j;

    public PreferencesFragment$x$e(android.view.View view, com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item) {
        super(1);
        this.e = view;
        this.i = preferencesFragment;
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
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.i;
        P$a item2 = this.j;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e$a item3 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e$a(preferencesFragment, item2, view2);
        item.f((a) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
