package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C.a;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;
    public final a i;

    public ExtensionEditorFragment$g(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, a item) {
        super(1);
        this.e = extensionEditorFragment;
        this.i = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((C4.a) item).v();
        int value = l.fi;
        item2.h(value);
        f item3 = ((C4.a) item).o();
        int value2 = l.di;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        a item4 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g$a item5 = new com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g$a(extensionEditorFragment, item4);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
