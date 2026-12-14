package com.adguard.android.ui.fragment.preferences;
import e7.E;
import e.f;
import L4.e;

/** ConfigureUpdatesFragment.kt */
public final class ConfigureUpdatesFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment e;

    public ConfigureUpdatesFragment$d(com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment) {
        super(1);
        this.e = configureUpdatesFragment;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.r7;
        com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment configureUpdatesFragment = this.e;
        com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d$a item2 = new com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d$a(configureUpdatesFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
