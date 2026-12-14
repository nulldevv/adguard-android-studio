package com.adguard.android.ui.fragment.low_level;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** LowLevelPreferencesFragment.kt */
public final class LowLevelPreferencesFragment$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment i;

    public LowLevelPreferencesFragment$g$a(android.view.View view, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment) {
        super(1);
        this.e = view;
        this.i = lowLevelPreferencesFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment lowLevelPreferencesFragment = this.i;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a$a item2 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFragment$g$a$a(lowLevelPreferencesFragment, view2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
