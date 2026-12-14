package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$b$c$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment e;
    public final kotlin.jvm.internal.G i;
    public final D4.j j;
    public final kotlin.jvm.internal.G k;
    public final y4.p l;
    public final int m;

    public ExtensionsFragment$w$b$c$a$a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, kotlin.jvm.internal.G item, D4.j item2, kotlin.jvm.internal.G item3, y4.p item4, int value) {
        super(0);
        this.e = extensionsFragment;
        this.i = item;
        this.j = item2;
        this.k = item3;
        this.l = item4;
        this.m = value;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, C.d$a item, kotlin.jvm.internal.G item2) {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a.b(extensionsFragment, item, item2);
    }

    public static final void b(com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, C.d$a item, kotlin.jvm.internal.G item2) {
        kotlin.jvm.internal.p.g((Object) extensionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$result");
        kotlin.jvm.internal.p.g((Object) item2, "$input");
        String text = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.Z(extensionsFragment, item);
        if (text == null) {
            return;
        }
        Object object = item2.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        constructLEIT.z((CharSequence) text, 1);
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.e;
        kotlin.jvm.internal.G item = this.i;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            C.d$a item2 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.H(extensionsFragment, "");
            D4.j item3 = this.j;
            item3.stop();
            boolean flag = item2 instanceof C.d$a$c;
            if (!flag) {
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.e;
                android.view.View view = ((androidx.fragment.app.Fragment) extensionsFragment2).getView();
                if (view == null) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment3 = this.e;
                kotlin.jvm.internal.G item4 = this.i;
                W1.I0 item5 = new W1.I0(extensionsFragment3, item2, item4);
                view.post((Runnable) item5);
                return;
            }
            kotlin.jvm.internal.G item6 = this.k;
            C.d$a$c item7 = (C.d$a$c) item2;
            C.a item8 = item7.a();
            item6.e = item8;
            y4.p item9 = this.l;
            int value = this.m;
            item9.e(value);
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text != null) {
            C.d$a item10 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.H(extensionsFragment, text);
            D4.j item11 = this.j;
            item11.stop();
            boolean flag2 = item10 instanceof C.d$a$c;
            if (!flag2) {
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment4 = this.e;
                android.view.View view2 = ((androidx.fragment.app.Fragment) extensionsFragment4).getView();
                if (view2 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment5 = this.e;
                kotlin.jvm.internal.G item12 = this.i;
                W1.I0 item13 = new W1.I0(extensionsFragment5, item10, item12);
                view2.post((Runnable) item13);
                return;
            }
            kotlin.jvm.internal.G item14 = this.k;
            C.d$a$c item15 = (C.d$a$c) item10;
            C.a item16 = item15.a();
            item14.e = item16;
            y4.p item17 = this.l;
            int value2 = this.m;
            item17.e(value2);
            return;
        }
        C.d$a item18 = com.adguard.android.ui.fragment.preferences.ExtensionsFragment.H(extensionsFragment, "");
        D4.j item19 = this.j;
        item19.stop();
        boolean flag3 = item18 instanceof C.d$a$c;
        if (!flag3) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment6 = this.e;
            android.view.View view3 = ((androidx.fragment.app.Fragment) extensionsFragment6).getView();
            if (view3 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment7 = this.e;
            kotlin.jvm.internal.G item20 = this.i;
            W1.I0 item21 = new W1.I0(extensionsFragment7, item18, item20);
            view3.post((Runnable) item21);
            return;
        }
        kotlin.jvm.internal.G item22 = this.k;
        C.d$a$c item23 = (C.d$a$c) item18;
        C.a item24 = item23.a();
        item22.e = item24;
        y4.p item25 = this.l;
        int value3 = this.m;
        item25.e(value3);
    }
}
