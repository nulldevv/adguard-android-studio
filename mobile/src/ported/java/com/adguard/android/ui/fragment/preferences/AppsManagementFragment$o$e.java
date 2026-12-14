package com.adguard.android.ui.fragment.preferences;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$o$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment i;

    public AppsManagementFragment$o$e(android.view.View view, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = view;
        this.i = appsManagementFragment;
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
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.i;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$e$a item2 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$e$a(appsManagementFragment, view2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
