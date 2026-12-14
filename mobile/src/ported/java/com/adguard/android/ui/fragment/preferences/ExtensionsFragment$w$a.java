package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import e.g;
import F4.c;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;
    public final int i;

    public ExtensionsFragment$w$a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, int value) {
        super(1);
        this.e = extensionsFragment;
        this.i = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.ni;
        item2.h(value);
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item4 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.Import;
        item3.e = item4;
        int value2 = g.o5;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a item5 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a(extensionsFragment, item3);
        item.e(value2, (kotlin.jvm.functions.Function1) item5);
        int value3 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b(item3, value3, extensionsFragment2);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
