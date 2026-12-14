package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import W1.r0;
import D4.j;
import D4.e;

/** ExtensionDetailsFragment.kt */
public final class ExtensionDetailsFragment$m$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment i;

    public ExtensionDetailsFragment$m$b$a(a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment) {
        super(1);
        this.e = item;
        this.i = extensionDetailsFragment;
    }

    public static void a(a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment$m$b$a.c(item, extensionDetailsFragment, item2, item3);
    }

    private static final void c(a item, com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$payload");
        kotlin.jvm.internal.p.g((Object) extensionDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        item.invoke();
        ((y4.d) dialog).dismiss();
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) extensionDetailsFragment);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.W5;
        item2.h(value);
        a item3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionDetailsFragment extensionDetailsFragment = this.i;
        r0 item4 = new r0(item3, extensionDetailsFragment);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
