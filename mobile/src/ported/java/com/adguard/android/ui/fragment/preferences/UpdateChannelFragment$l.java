package com.adguard.android.ui.fragment.preferences;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment i;

    public UpdateChannelFragment$l(String text, com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment) {
        super(1);
        this.e = text;
        this.i = updateChannelFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.eE;
        item2.h(value);
        f item3 = ((a) item).o();
        String text = this.e;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$a item4 = new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$a(text);
        item3.i((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = this.i;
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b item5 = new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b(updateChannelFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
