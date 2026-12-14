package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$o(C5.b item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a item3 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a(item2, extensionsFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        C5.b item4 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b item5 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b(item4, extensionsFragment2);
        ((N4.a) item).v((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
