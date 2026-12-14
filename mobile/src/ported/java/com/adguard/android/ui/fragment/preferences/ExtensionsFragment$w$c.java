package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.g;
import F4.c;
import C5.b;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;
    public final androidx.fragment.app.FragmentActivity j;
    public final int k;

    public ExtensionsFragment$w$c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment, androidx.fragment.app.FragmentActivity fragmentActivity, int value) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
        this.j = fragmentActivity;
        this.k = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$a item4 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$a(item3, extensionsFragment);
        ((b) item2).e((Object) item4);
        int value = g.u5;
        kotlin.jvm.internal.G item5 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b(item5, extensionsFragment2, fragmentActivity);
        item.e(value, (kotlin.jvm.functions.Function1) item6);
        kotlin.jvm.internal.G item7 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment3 = this.i;
        int value2 = this.k;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c item8 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c(item7, extensionsFragment3, value2);
        item.d((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
