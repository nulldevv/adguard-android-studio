package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import W1.u0;
import I2.v;
import D4.j;
import D4.e;
import C.a;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$g$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;
    public final a i;

    public ExtensionEditorFragment$g$a$a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, a item) {
        super(1);
        this.e = extensionEditorFragment;
        this.i = item;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, a item, b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g$a$a.c(extensionEditorFragment, item, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, a item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) extensionEditorFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$extension");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        v item3 = com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.G(extensionEditorFragment);
        item3.C(item);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.ei;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        a item3 = this.i;
        u0 item4 = new u0(extensionEditorFragment, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
