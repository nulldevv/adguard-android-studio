package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import P1.e;
import C4.f;
import C4.b;
import C4.a;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;

    public ApplySettingsFragment$l(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment) {
        super(1);
        this.e = applySettingsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, y4.b item) {
        com.adguard.android.ui.fragment.ApplySettingsFragment$l.c(applySettingsFragment, item);
    }

    public static final void c(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) applySettingsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.ApplySettingsFragment.A(applySettingsFragment);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.F2;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.E2;
        item3.g(value2);
        com.adguard.android.ui.fragment.ApplySettingsFragment$l$a item4 = com.adguard.android.ui.fragment.ApplySettingsFragment$l$a.e;
        item.A((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
        e item5 = new e(applySettingsFragment);
        ((a) item).w((d$c) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
