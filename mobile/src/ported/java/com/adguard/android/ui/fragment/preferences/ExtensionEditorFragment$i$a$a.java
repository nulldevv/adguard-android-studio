package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import W1.w0;
import D4.j;
import D4.e;

/** ExtensionEditorFragment.kt */
public final class ExtensionEditorFragment$i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment e;

    public ExtensionEditorFragment$i$a$a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment) {
        super(1);
        this.e = extensionEditorFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i$a$a.c(extensionEditorFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) extensionEditorFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment.I(extensionEditorFragment);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.y6;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment extensionEditorFragment = this.e;
        w0 item3 = new w0(extensionEditorFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
