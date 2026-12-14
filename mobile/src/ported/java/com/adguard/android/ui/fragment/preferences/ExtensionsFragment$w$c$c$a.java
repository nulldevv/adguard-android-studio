package com.adguard.android.ui.fragment.preferences;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import W1.L0;
import I2.w;
import E4.i;
import D4.j;
import C.c;
import C.a;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$c$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final int j;

    public ExtensionsFragment$w$c$c$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, int value) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
        this.j = value;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, int value, p item2, j item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$a.c(item, extensionsFragment, value, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, int value, p dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$extension");
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        a item3 = (a) object;
        if (item3 == null) {
            return;
        }
        c item4 = item3.d();
        String text = item4.j();
        if (text != null) {
            w item5 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
            c item6 = item3.d();
            String text2 = item6.j();
            kotlin.jvm.internal.p.d((Object) text2);
            boolean flag = item5.l(text2);
            if (!flag) {
                Object object2 = item.e;
                a item7 = (a) object2;
                if (item7 == null) {
                    ((y4.d) dialog).dismiss();
                    return;
                }
                w item8 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
                item8.k(item7);
                android.view.View view = ((androidx.fragment.app.Fragment) extensionsFragment).getView();
                if (view == null) {
                    ((y4.d) dialog).dismiss();
                    return;
                }
                kotlin.jvm.internal.p.d((Object) view);
                h item9 = new h(view);
                int value2 = l.yi;
                String text3 = ((androidx.fragment.app.Fragment) extensionsFragment).getString(value2);
                kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
                b item10 = ((b) item9).v(text3);
                h item11 = (h) item10;
                ((b) item11).y();
                ((y4.d) dialog).dismiss();
                return;
            }
            dialog.e(value);
            return;
        }
        ((y4.d) dialog).dismiss();
        w item12 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
        c item13 = item3.d();
        String text4 = item13.j();
        kotlin.jvm.internal.p.d((Object) text4);
        boolean flag2 = item12.l(text4);
        if (!flag2) {
            Object object3 = item.e;
            a item14 = (a) object3;
            if (item14 == null) {
                ((y4.d) dialog).dismiss();
                return;
            }
            w item15 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(extensionsFragment);
            item15.k(item14);
            android.view.View view2 = ((androidx.fragment.app.Fragment) extensionsFragment).getView();
            if (view2 == null) {
                ((y4.d) dialog).dismiss();
                return;
            }
            kotlin.jvm.internal.p.d((Object) view2);
            h item16 = new h(view2);
            int value3 = l.yi;
            String text5 = ((androidx.fragment.app.Fragment) extensionsFragment).getString(value3);
            kotlin.jvm.internal.p.f((Object) text5, "getString(...)");
            b item17 = ((b) item16).v(text5);
            h item18 = (h) item17;
            ((b) item18).y();
            ((y4.d) dialog).dismiss();
            return;
        }
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Ph;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        int value2 = this.j;
        L0 item4 = new L0(item3, extensionsFragment, value2);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
