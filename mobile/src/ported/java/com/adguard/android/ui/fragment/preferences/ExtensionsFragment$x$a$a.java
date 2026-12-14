package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import W1.O0;
import I2.w;
import D4.j;
import D4.e;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$x$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;

    public ExtensionsFragment$x$a$a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = extensionsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, y4.b item, j item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x$a$a.c(extensionsFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, y4.b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        w item2 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
        item2.s();
        ((y4.d) dialog).dismiss();
        android.view.View view = ((androidx.fragment.app.Fragment) extensionsFragment).getView();
        if (view == null) {
            return;
        }
        h item3 = new h(view);
        int value = l.xi;
        b item4 = ((b) item3).r(value);
        h item5 = (h) item4;
        ((b) item5).y();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.hi;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        O0 item3 = new O0(extensionsFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
