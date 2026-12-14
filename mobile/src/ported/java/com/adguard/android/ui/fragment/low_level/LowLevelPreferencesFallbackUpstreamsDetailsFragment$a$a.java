package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final boolean i;
    public final X4.a j;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment k;
    public final com.adguard.android.storage.DnsFallbackUpstreamsType l;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a(int value, boolean flag, X4.a item, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment, com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        super(3);
        this.e = value;
        this.i = flag;
        this.j = item;
        this.k = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
        this.l = dnsFallbackUpstreamsType;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        boolean flag = this.i;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.k;
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.l;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a$a item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a$a(lowLevelPreferencesFallbackUpstreamsDetailsFragment, dnsFallbackUpstreamsType);
        view.v(flag, (kotlin.jvm.functions.Function1) item3);
        int value2 = this.e;
        view.setCompoundButtonTalkback(value2);
        X4.a item4 = this.j;
        X4.b.e((p5.b) view, item4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
