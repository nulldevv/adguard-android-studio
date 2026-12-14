package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$t(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = appsManagementFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        item2.e = true;
        kotlin.jvm.internal.D item3 = new kotlin.jvm.internal.D();
        item3.e = true;
        kotlin.jvm.internal.D item4 = new kotlin.jvm.internal.D();
        item4.e = true;
        kotlin.jvm.internal.D item5 = new kotlin.jvm.internal.D();
        item5.e = true;
        kotlin.jvm.internal.D item6 = new kotlin.jvm.internal.D();
        item6.e = true;
        d item7 = ((a) item).v();
        int value = l.ej;
        item7.h(value);
        f item8 = ((a) item).o();
        int value2 = l.Ei;
        item8.g(value2);
        int value3 = g.e5;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a item9 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a(item2, item3, item4, item5, item6, appsManagementFragment);
        item.C(value3, (kotlin.jvm.functions.Function1) item9);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
