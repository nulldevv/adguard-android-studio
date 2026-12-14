package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final boolean i;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment j;
    public final X4.a k;
    public final com.adguard.android.storage.DnsBootstrapUpstreamsType l;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a(int value, boolean flag, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment, X4.a item, com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
        super(3);
        this.e = value;
        this.i = flag;
        this.j = lowLevelPreferencesBootstrapUpstreamsDetailsFragment;
        this.k = item;
        this.l = dnsBootstrapUpstreamsType;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        boolean flag = this.i;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment = this.j;
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.l;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a$a item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a$a(lowLevelPreferencesBootstrapUpstreamsDetailsFragment, dnsBootstrapUpstreamsType);
        view.v(flag, (kotlin.jvm.functions.Function1) item3);
        int value2 = this.e;
        view.setCompoundButtonTalkback(value2);
        boolean flag2 = this.i;
        if (!flag2) {
            X4.a item4 = this.k;
            X4.b.e((p5.b) view, item4);
            return;
        }
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment2 = this.j;
        String text = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment.B(lowLevelPreferencesBootstrapUpstreamsDetailsFragment2);
        if (text == null) {
            X4.a item5 = this.k;
            X4.b.e((p5.b) view, item5);
            return;
        }
        String[] array = new String[] {"\n"};
        java.util.List list = N8.o.D0((CharSequence) text, array, false, 0, 6, (Object) null);
        if (list == null) {
            X4.a item6 = this.k;
            X4.b.e((p5.b) view, item6);
            return;
        }
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment3 = this.j;
        P2.b item7 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment.E(lowLevelPreferencesBootstrapUpstreamsDetailsFragment3);
        item7.k(list);
        X4.a item8 = this.k;
        X4.b.e((p5.b) view, item8);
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
