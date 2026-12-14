package com.adguard.android.ui.fragment.protection;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** UserRulesFragment.kt */
public final class UserRulesFragment$K extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final androidx.fragment.app.FragmentActivity i;
    public final android.view.View j;

    public UserRulesFragment$K(int value, androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view) {
        super(1);
        this.e = value;
        this.i = fragmentActivity;
        this.j = view;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.n5;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$K$a item2 = com.adguard.android.ui.fragment.protection.UserRulesFragment$K$a.e;
        item.D(value, (kotlin.jvm.functions.Function1) item2);
        d item3 = ((a) item).v();
        int value2 = l.WE;
        item3.h(value2);
        f item4 = ((a) item).o();
        int value3 = this.e;
        item4.g(value3);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        android.view.View view = this.j;
        int value4 = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b item5 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b(fragmentActivity, view, value4);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
