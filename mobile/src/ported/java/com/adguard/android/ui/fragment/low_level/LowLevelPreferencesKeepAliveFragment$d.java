package com.adguard.android.ui.fragment.low_level;
import e7.E;
import e.l;
import N8.o;

/** LowLevelPreferencesKeepAliveFragment.kt */
public final class LowLevelPreferencesKeepAliveFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d e;

    static {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d item = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d();
        e = item;
    }

    public LowLevelPreferencesKeepAliveFragment$d() {
        super(1);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        kotlin.jvm.internal.p.g((Object) constructLEIT, "$this$null");
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            return;
        }
        Integer integer = o.m(text);
        if (integer != null) {
            constructLEIT.v();
            return;
        }
        int value = ((CharSequence) text).length();
        if (value != 0) {
            android.content.Context context = ((android.view.View) constructLEIT).getContext();
            int value2 = l.Gp;
            String text2 = context.getString(value2);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            constructLEIT.z((CharSequence) text2, 1);
            return;
        }
        constructLEIT.v();
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        this.a(constructLEIT);
        E item = E.a;
        return item;
    }
}
