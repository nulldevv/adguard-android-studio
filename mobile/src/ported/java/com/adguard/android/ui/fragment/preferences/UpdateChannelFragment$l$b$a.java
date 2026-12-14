package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import e7.E;
import e.l;
import b2.x;
import b2.w;
import W1.T0;
import I2.c0;
import D4.j;
import D4.e;

/** UpdateChannelFragment.kt */
public final class UpdateChannelFragment$l$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.UpdateChannelFragment e;

    public UpdateChannelFragment$l$b$a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment) {
        super(1);
        this.e = updateChannelFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$a.c(updateChannelFragment, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) updateChannelFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        c0 item2 = com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.C(updateChannelFragment);
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$a$a item3 = new com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$a$a((Object) item2);
        x.n((w) updateChannelFragment, (androidx.fragment.app.Fragment) updateChannelFragment, 1911, (a) item3);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.bE;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.UpdateChannelFragment updateChannelFragment = this.e;
        T0 item3 = new T0(updateChannelFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
