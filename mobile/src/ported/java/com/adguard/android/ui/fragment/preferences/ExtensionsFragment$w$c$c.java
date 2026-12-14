package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final int j;

    public ExtensionsFragment$w$c$c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, int value) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
        this.j = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.u(true);
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        int value = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$a item3 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$a(item2, extensionsFragment, value);
        item.q((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$b item4 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$b.e;
        item.o((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
