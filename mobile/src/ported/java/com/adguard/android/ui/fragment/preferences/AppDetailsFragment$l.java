package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment i;

    public AppDetailsFragment$l(String text, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment) {
        super(1);
        this.e = text;
        this.i = appDetailsFragment;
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
        int value = l.Ch;
        item7.h(value);
        f item8 = ((a) item).o();
        String text = this.e;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$a item9 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$a(text);
        item8.i((kotlin.jvm.functions.Function1) item9);
        int value2 = g.S4;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.i;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b item10 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b(item2, item3, item4, item5, item6, appDetailsFragment);
        item.C(value2, (kotlin.jvm.functions.Function1) item10);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
