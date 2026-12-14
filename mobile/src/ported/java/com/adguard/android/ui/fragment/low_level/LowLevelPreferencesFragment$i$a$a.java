package com.adguard.android.ui.fragment.low_level;
import y4.d$b;
import y4.b;
import v3.s;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;
import C3.n;
import C3.a;

/** LowLevelPreferencesFragment.kt */
public final class LowLevelPreferencesFragment$i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment e;

    public LowLevelPreferencesFragment$i$a$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment) {
        super(1);
        this.e = lowLevelPreferencesFragment;
    }

    public static void a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment, b item, j item2) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a$a.c(lowLevelPreferencesFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) lowLevelPreferencesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        P2.e item2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.F(lowLevelPreferencesFragment);
        item2.s();
        ((y4.d) dialog).dismiss();
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$b item3 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment.q;
        a item4 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$b.a(item3);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a$a$a item5 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$i$a$a$a.e;
        s.a((androidx.fragment.app.Fragment) lowLevelPreferencesFragment, (n) item4, (kotlin.jvm.functions.Function1) item5);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Zp;
        item2.h(value);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment = this.e;
        T1.e item3 = new T1.e(lowLevelPreferencesFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
