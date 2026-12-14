package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final kotlin.jvm.internal.G j;
    public final int k;

    public ExtensionsFragment$w$b$c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item2, int value) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
        this.j = item2;
        this.k = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.w(true);
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        int value = this.k;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a(item2, extensionsFragment, item3, value);
        item.q((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$b item5 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$b.e;
        item.o((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
