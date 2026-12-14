package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$o extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$o(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        P2.c$b item2 = (P2.c$b) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.f();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
