package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import I2.P$a;
import C4.f;
import C4.b;
import C4.a;

/** PreferencesFragment.kt */
public final class PreferencesFragment$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final P$a i;
    public final androidx.fragment.app.FragmentActivity j;

    public PreferencesFragment$z(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = preferencesFragment;
        this.i = item;
        this.j = fragmentActivity;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.rr;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.pr;
        item3.g(value2);
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        P$a item4 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a item5 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a(preferencesFragment, item4, fragmentActivity);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
