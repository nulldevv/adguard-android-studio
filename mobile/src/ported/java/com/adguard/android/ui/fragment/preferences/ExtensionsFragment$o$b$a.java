package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import N4.d0;
import N4.a0;
import C5.b;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$o$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$o$b$a(b item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public final void a(d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        kotlin.jvm.internal.E item2 = new kotlin.jvm.internal.E();
        item2.e = -1;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a item3 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a.e;
        ((a0) item).i((kotlin.jvm.functions.Function1) item3);
        b item4 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b item5 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b(item4, extensionsFragment, item2);
        ((a0) item).a((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c(extensionsFragment2, item2);
        ((a0) item).j((kotlin.jvm.functions.Function1) item6);
        d item7 = ((a0) item).f();
        int value = l.vi;
        item7.h(value);
    }

    public Object invoke(Object object) {
        d0 item = (d0) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
