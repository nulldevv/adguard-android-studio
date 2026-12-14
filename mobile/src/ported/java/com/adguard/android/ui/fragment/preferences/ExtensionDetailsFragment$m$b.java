package com.adguard.android.ui.fragment.preferences;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment i;

    public ExtensionDetailsFragment$m$b(t7.a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment) {
        super(1);
        this.e = item;
        this.i = extensionDetailsFragment;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        t7.a item2 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b$a item3 = new com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b$a(item2, extensionDetailsFragment);
        item.m((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
