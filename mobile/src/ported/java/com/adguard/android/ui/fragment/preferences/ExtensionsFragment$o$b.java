package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$o$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$o$b(C5.b item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        N4.Z item2 = N4.Z.Both;
        C5.b item3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a(item3, extensionsFragment);
        item.c(item2, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
