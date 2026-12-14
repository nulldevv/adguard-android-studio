package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$c$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy i;
    public final boolean j;
    public final X4.a k;

    public TrackingProtectionClientHelloFragment$c$a(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy, boolean flag, X4.a item) {
        super(3);
        this.e = trackingProtectionClientHelloFragment;
        this.i = clientHelloSplitStrategy;
        this.j = flag;
        this.k = item;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = this.e;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.i;
        String text = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.C(trackingProtectionClientHelloFragment, clientHelloSplitStrategy);
        view.setMiddleTitle(text);
        view.setCompoundButtonTalkback(text);
        boolean flag = this.j;
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment2 = this.e;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy2 = this.i;
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$a$a item3 = new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$a$a(trackingProtectionClientHelloFragment2, clientHelloSplitStrategy2);
        view.v(flag, (kotlin.jvm.functions.Function1) item3);
        X4.a item4 = this.k;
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
