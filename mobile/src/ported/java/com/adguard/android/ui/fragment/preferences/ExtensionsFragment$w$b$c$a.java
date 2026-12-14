package com.adguard.android.ui.fragment.preferences;
import y4.p;
import y4.d$b;
import t7.a;
import m3.P;
import m3.N;
import i5.d;
import e7.E;
import e.l;
import W1.H0;
import N8.o;
import E4.i;
import D4.n$b;
import D4.n;
import D4.j;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$b$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final kotlin.jvm.internal.G j;
    public final int k;

    public ExtensionsFragment$w$b$c$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item2, int value) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
        this.j = item2;
        this.k = value;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item2, int value, p item3, j item4) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a.c(item, extensionsFragment, item2, value, item3, item4);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item2, int value, p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$extension");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            boolean flag = o.y((CharSequence) "");
            if (!flag) {
                boolean flag2 = android.webkit.URLUtil.isValidUrl("");
                if (flag2) {
                    progress.start();
                    N item3 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.K(extensionsFragment);
                    P item4 = item3.getBackground();
                    com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a item5 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a(extensionsFragment, item, progress, item2, dialog, value);
                    item4.d((a) item5);
                    return;
                }
                Object object2 = item.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
                if (constructLEIT2 == null) {
                    return;
                }
                int value2 = l.ai;
                constructLEIT2.y(value2, 1);
                return;
            }
            Object object3 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object3;
            if (constructLEIT3 == null) {
                return;
            }
            int value3 = l.bi;
            constructLEIT3.y(value3, 1);
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text != null) {
            boolean flag3 = o.y((CharSequence) text);
            if (!flag3) {
                boolean flag4 = android.webkit.URLUtil.isValidUrl(text);
                if (flag4) {
                    progress.start();
                    N item6 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.K(extensionsFragment);
                    P item7 = item6.getBackground();
                    com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a item8 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a(extensionsFragment, item, progress, item2, dialog, value);
                    item7.d((a) item8);
                    return;
                }
                Object object4 = item.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object4;
                if (constructLEIT4 == null) {
                    return;
                }
                int value4 = l.ai;
                constructLEIT4.y(value4, 1);
                return;
            }
            Object object5 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT5 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object5;
            if (constructLEIT5 == null) {
                return;
            }
            int value5 = l.bi;
            constructLEIT5.y(value5, 1);
            return;
        }
        boolean flag5 = o.y((CharSequence) "");
        if (!flag5) {
            boolean flag6 = android.webkit.URLUtil.isValidUrl("");
            if (flag6) {
                progress.start();
                N item9 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.K(extensionsFragment);
                P item10 = item9.getBackground();
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a item11 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a(extensionsFragment, item, progress, item2, dialog, value);
                item10.d((a) item11);
                return;
            }
            Object object6 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT6 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object6;
            if (constructLEIT6 == null) {
                return;
            }
            int value6 = l.ai;
            constructLEIT6.y(value6, 1);
            return;
        }
        Object object7 = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT7 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object7;
        if (constructLEIT7 == null) {
            return;
        }
        int value7 = l.bi;
        constructLEIT7.y(value7, 1);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Oh;
        item2.h(value);
        n$b item3 = n$b.a;
        item.f((n) item3);
        kotlin.jvm.internal.G item4 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        kotlin.jvm.internal.G item5 = this.j;
        int value2 = this.k;
        H0 item6 = new H0(item4, extensionsFragment, item5, value2);
        item.d((d$b) item6);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
