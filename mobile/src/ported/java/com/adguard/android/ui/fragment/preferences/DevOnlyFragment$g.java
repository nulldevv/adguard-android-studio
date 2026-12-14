package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.b;
import C4.a;

/** DevOnlyFragment.kt */
public final class DevOnlyFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DevOnlyFragment e;

    public DevOnlyFragment$g(com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment) {
        super(1);
        this.e = devOnlyFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        d item3 = ((a) item).v();
        int value = l.dz;
        item3.h(value);
        int value2 = g.I3;
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment = this.e;
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a item4 = new com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a(item2, devOnlyFragment);
        item.C(value2, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$b item5 = new com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$b(item2, devOnlyFragment2);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
