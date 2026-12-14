package com.adguard.android.ui.fragment.low_level;
import e7.E;
import e.f;
import L4.e;

/** LowLevelPreferencesFragment.kt */
public final class LowLevelPreferencesFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment i;

    public LowLevelPreferencesFragment$g(android.view.View view, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment) {
        super(1);
        this.e = view;
        this.i = lowLevelPreferencesFragment;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.n8;
        android.view.View view = this.e;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment = this.i;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a item2 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a(view, lowLevelPreferencesFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
