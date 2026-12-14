package com.adguard.android.ui.fragment.preferences;
import e7.E;
import e.f;
import L4.e;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final java.util.List j;

    public ExtensionsFragment$n(android.view.View view, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, java.util.List list) {
        super(1);
        this.e = view;
        this.i = extensionsFragment;
        this.j = list;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.e8;
        android.view.View view = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        java.util.List list = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a item2 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a(view, extensionsFragment, list);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
