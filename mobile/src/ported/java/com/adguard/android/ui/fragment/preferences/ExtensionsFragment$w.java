package com.adguard.android.ui.fragment.preferences;
import y4.p;
import y4.d$e;
import y4.d$a;
import y4.d;
import g5.b$a;
import g.f;
import e7.E;
import e.l;
import W1.D0;
import W1.C0;
import N8.o;
import C4.h;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final androidx.fragment.app.FragmentActivity j;

    public ExtensionsFragment$w(String text, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = text;
        this.i = extensionsFragment;
        this.j = fragmentActivity;
    }

    public static void a(p item, b$a item2, y4.o item3) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w.e(item, item2, item3);
    }

    public static void b(kotlin.jvm.internal.G item, int value, int value2, android.content.Intent intent, android.content.Context context, p item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w.d(item, value, value2, intent, context, item2);
    }

    public static final void d(kotlin.jvm.internal.G item, int value, int value2, android.content.Intent intent, android.content.Context context, p item2) {
        kotlin.jvm.internal.p.g((Object) item, "$textSetter");
        kotlin.jvm.internal.p.g((Object) context, "<anonymous parameter 3>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 4>");
        if (value2 != -1) {
            return;
        }
        if (intent == null) {
            if (0 == 0) {
                return;
            }
            if (value != 26) {
                return;
            }
            Object object = item.e;
            kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
            if (function1 == null) {
                return;
            }
            android.net.Uri uri = intent.getData();
            function1.invoke((Object) uri);
            return;
        }
        android.net.Uri uri2 = intent.getData();
        if (uri2 == null) {
            return;
        }
        if (value != 26) {
            return;
        }
        Object object2 = item.e;
        kotlin.jvm.functions.Function1 function12 = (kotlin.jvm.functions.Function1) object2;
        if (function12 == null) {
            return;
        }
        android.net.Uri uri3 = intent.getData();
        function12.invoke((Object) uri3);
    }

    public static final void e(p dialog, b$a item, y4.o requestResult) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        kotlin.jvm.internal.p.g((Object) requestResult, "requestResult");
        int[] array = com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$e.a;
        int value = ((Enum) requestResult).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            dialog.h(26);
            return;
        }
        if (value2 == 2) {
            int value3 = l.gi;
            int value4 = l.W;
            int value5 = l.S5;
            f.a((d) dialog, value3, value4, value5);
            return;
        }
    }

    public final void c(h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        String text = this.e;
        if (text == null) {
            int value = item.e();
            int value2 = item.e();
            int value3 = item.e();
            int value4 = item.e();
            kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
            C0 item4 = new C0(item3);
            item.f((d$a) item4);
            D0 item5 = new D0();
            item.h((d$e) item5);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a(extensionsFragment, value2);
            item.a(value, "Choose a method to import an extension", (kotlin.jvm.functions.Function1) item6);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.i;
            String text2 = this.e;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b item7 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b(extensionsFragment2, item3, text2, item2, value3);
            item.a(value2, "Import an extension", (kotlin.jvm.functions.Function1) item7);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment3 = this.i;
            androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c item8 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c(item2, extensionsFragment3, fragmentActivity, value4);
            item.a(value3, "New extension", (kotlin.jvm.functions.Function1) item8);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment4 = this.i;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d item9 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d(item2, extensionsFragment4);
            item.a(value4, "Duplicate an extension", (kotlin.jvm.functions.Function1) item9);
            return;
        }
        boolean flag = o.y((CharSequence) text);
        if (!flag) {
            int value5 = item.e();
            int value6 = item.e();
            int value7 = item.e();
            int value8 = item.e();
            kotlin.jvm.internal.G item10 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item11 = new kotlin.jvm.internal.G();
            C0 item12 = new C0(item11);
            item.f((d$a) item12);
            D0 item13 = new D0();
            item.h((d$e) item13);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment5 = this.i;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a item14 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a(extensionsFragment5, value5);
            item.a(value6, "Choose a method to import an extension", (kotlin.jvm.functions.Function1) item14);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment6 = this.i;
            String text3 = this.e;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b item15 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b(extensionsFragment6, item11, text3, item10, value7);
            item.a(value5, "Import an extension", (kotlin.jvm.functions.Function1) item15);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment7 = this.i;
            androidx.fragment.app.FragmentActivity fragmentActivity2 = this.j;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c item16 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c(item10, extensionsFragment7, fragmentActivity2, value8);
            item.a(value7, "New extension", (kotlin.jvm.functions.Function1) item16);
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment8 = this.i;
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d item17 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d(item10, extensionsFragment8);
            item.a(value8, "Duplicate an extension", (kotlin.jvm.functions.Function1) item17);
            return;
        }
        int value9 = item.e();
        int value10 = item.e();
        int value11 = item.e();
        int value12 = item.e();
        kotlin.jvm.internal.G item18 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item19 = new kotlin.jvm.internal.G();
        C0 item20 = new C0(item19);
        item.f((d$a) item20);
        D0 item21 = new D0();
        item.h((d$e) item21);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment9 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a item22 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a(extensionsFragment9, value10);
        item.a(value9, "Choose a method to import an extension", (kotlin.jvm.functions.Function1) item22);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment10 = this.i;
        String text4 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b item23 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b(extensionsFragment10, item19, text4, item18, value11);
        item.a(value10, "Import an extension", (kotlin.jvm.functions.Function1) item23);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment11 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity3 = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c item24 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c(item18, extensionsFragment11, fragmentActivity3, value12);
        item.a(value11, "New extension", (kotlin.jvm.functions.Function1) item24);
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment12 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d item25 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d(item18, extensionsFragment12);
        item.a(value12, "Duplicate an extension", (kotlin.jvm.functions.Function1) item25);
    }

    public Object invoke(Object object) {
        h item = (h) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
