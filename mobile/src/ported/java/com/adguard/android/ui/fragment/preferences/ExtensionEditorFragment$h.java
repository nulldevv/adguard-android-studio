package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;

    public ExtensionEditorFragment$h(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment) {
        super(1);
        this.e = extensionEditorFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.v6;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.u6;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h$a(extensionEditorFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
