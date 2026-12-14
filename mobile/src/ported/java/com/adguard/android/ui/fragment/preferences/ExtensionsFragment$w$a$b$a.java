package com.adguard.android.ui.fragment.preferences;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import W1.F0;
import E4.i;
import D4.j;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final int i;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment j;

    public ExtensionsFragment$w$a$b$a(kotlin.jvm.internal.G item, int value, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = extensionsFragment;
    }

    public static void a(kotlin.jvm.internal.G item, int value, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, p item2, j item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b$a.c(item, value, extensionsFragment, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, int value, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, p dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$selectedType");
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item3 = (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d) object;
        int[] array = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b$a$a.a;
        int value2 = ((Enum) item3).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            dialog.e(value);
            return;
        }
        if (value3 == 2) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item4 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.Userscript;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment.O(extensionsFragment, item4);
            ((y4.d) dialog).dismiss();
            return;
        }
        if (value3 == 3) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item5 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d.Userstyle;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment.O(extensionsFragment, item5);
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.St;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        int value2 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.j;
        F0 item4 = new F0(item3, value2, extensionsFragment);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
