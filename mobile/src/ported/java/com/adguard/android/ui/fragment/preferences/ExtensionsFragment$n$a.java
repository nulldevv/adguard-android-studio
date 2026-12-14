package com.adguard.android.ui.fragment.preferences;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final java.util.List j;

    public ExtensionsFragment$n$a(android.view.View view, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, java.util.List list) {
        super(1);
        this.e = view;
        this.i = extensionsFragment;
        this.j = list;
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
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        android.view.View view2 = this.e;
        java.util.List list = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a$a item2 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a$a(extensionsFragment, view2, list);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
