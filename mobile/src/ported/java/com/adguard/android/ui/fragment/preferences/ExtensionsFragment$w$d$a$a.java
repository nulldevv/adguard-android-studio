package com.adguard.android.ui.fragment.preferences;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import W1.N0;
import I2.w;
import E4.i;
import D4.j;
import C.a;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$w$d$a$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, p item2, j item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d$a$a.c(item, extensionsFragment, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, p dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$extension");
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        a item3 = (a) object;
        if (item3 == null) {
            android.view.View view = ((androidx.fragment.app.Fragment) extensionsFragment).getView();
            if (view == null) {
                ((y4.d) dialog).dismiss();
                return;
            }
            h item4 = new h(view);
            int value = l.zi;
            String text = ((androidx.fragment.app.Fragment) extensionsFragment).getString(value);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            b item5 = ((b) item4).v(text);
            h item6 = (h) item5;
            ((b) item6).y();
            ((y4.d) dialog).dismiss();
            return;
        }
        w item7 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
        item7.p(item3);
        android.view.View view2 = ((androidx.fragment.app.Fragment) extensionsFragment).getView();
        if (view2 == null) {
            ((y4.d) dialog).dismiss();
            return;
        }
        h item8 = new h(view2);
        int value2 = l.zi;
        String text2 = ((androidx.fragment.app.Fragment) extensionsFragment).getString(value2);
        kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
        b item9 = ((b) item8).v(text2);
        h item10 = (h) item9;
        ((b) item10).y();
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.ei;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        N0 item4 = new N0(item3, extensionsFragment);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
