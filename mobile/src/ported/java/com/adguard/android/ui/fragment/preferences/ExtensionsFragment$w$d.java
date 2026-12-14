package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$w$d(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.fi;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.di;
        item3.g(value2);
        kotlin.jvm.internal.G item4 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d$a item5 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d$a(item4, extensionsFragment);
        item.d((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
