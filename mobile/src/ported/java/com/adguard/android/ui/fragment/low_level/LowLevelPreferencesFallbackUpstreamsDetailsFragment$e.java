package com.adguard.android.ui.fragment.low_level;
import e7.E;
import e.l;
import P2.c$c;
import C5.b;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment e;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$e(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment) {
        super(1);
        this.e = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
    }

    public final void a(b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        c$c item = (c$c) object;
        if (item != null) {
            String text = item.a();
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.e;
            String text2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.B(lowLevelPreferencesFallbackUpstreamsDetailsFragment);
            boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
            if (flag) {
                boolean flag2 = item.b();
                if (!flag2) {
                    com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment2 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.C(lowLevelPreferencesFallbackUpstreamsDetailsFragment2);
                    if (constructLEIT == null) {
                        return;
                    }
                    int value = l.So;
                    constructLEIT.y(value, 1);
                    return;
                }
                com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment3 = this.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.C(lowLevelPreferencesFallbackUpstreamsDetailsFragment3);
                if (constructLEIT2 == null) {
                    return;
                }
                constructLEIT2.v();
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
