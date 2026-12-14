package com.adguard.android.ui.fragment;
import i5.d;
import e7.E;
import e.g;
import C4.b;
import C4.a;

/** UpdatesFragment.kt */
public final class UpdatesFragment$Z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final androidx.fragment.app.FragmentActivity i;
    public final String j;

    public UpdatesFragment$Z(String text, androidx.fragment.app.FragmentActivity fragmentActivity, String text2) {
        super(1);
        this.e = text;
        this.i = fragmentActivity;
        this.j = text2;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        String text = this.e;
        com.adguard.android.ui.fragment.UpdatesFragment$Z$a item3 = new com.adguard.android.ui.fragment.UpdatesFragment$Z$a(text);
        item2.j((kotlin.jvm.functions.Function1) item3);
        int value = g.I;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        String text2 = this.j;
        com.adguard.android.ui.fragment.UpdatesFragment$Z$b item4 = new com.adguard.android.ui.fragment.UpdatesFragment$Z$b(fragmentActivity, text2);
        item.C(value, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.UpdatesFragment$Z$c item5 = com.adguard.android.ui.fragment.UpdatesFragment$Z$c.e;
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
