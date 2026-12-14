package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$l(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = appsManagementFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Ii;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.Hi;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a item4 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a(appsManagementFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
