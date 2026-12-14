package com.adguard.android.ui.fragment;
import e7.E;
import e.f;
import L4.e;

/** UpdatesFragment.kt */
public final class UpdatesFragment$H extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.UpdatesFragment e;

    public UpdatesFragment$H(com.adguard.android.ui.fragment.UpdatesFragment updatesFragment) {
        super(1);
        this.e = updatesFragment;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.r7;
        com.adguard.android.ui.fragment.UpdatesFragment updatesFragment = this.e;
        com.adguard.android.ui.fragment.UpdatesFragment$H$a item2 = new com.adguard.android.ui.fragment.UpdatesFragment$H$a(updatesFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
