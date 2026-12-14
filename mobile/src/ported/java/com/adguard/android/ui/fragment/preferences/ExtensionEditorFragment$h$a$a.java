package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import W1.v0;
import D4.j;
import D4.e;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;

    public ExtensionEditorFragment$h$a$a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment) {
        super(1);
        this.e = extensionEditorFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h$a$a.c(extensionEditorFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) extensionEditorFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.I(extensionEditorFragment);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.t6;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        v0 item3 = new v0(extensionEditorFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
