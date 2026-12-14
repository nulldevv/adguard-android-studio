package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final t7.a i;
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment j;

    public ExtensionDetailsFragment$m(String text, t7.a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment) {
        super(1);
        this.e = text;
        this.i = item;
        this.j = extensionDetailsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Y5;
        item2.h(value);
        f item3 = ((a) item).o();
        String text = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$a(text);
        item3.i((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b item6 = new com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b(item5, extensionDetailsFragment);
        item.A((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
