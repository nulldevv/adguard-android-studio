package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$g$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final com.adguard.android.management.filtering.StealthModeLevel i;
    public final boolean j;
    public final X4.a k;

    public TrackingProtectionFragment$g$a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel, boolean flag, X4.a item) {
        super(3);
        this.e = trackingProtectionFragment;
        this.i = stealthModeLevel;
        this.j = flag;
        this.k = item;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.i;
        android.content.Context context = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.J(trackingProtectionFragment, stealthModeLevel, context);
        view.setMiddleTitle(text);
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment2 = this.e;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel2 = this.i;
        android.content.Context context2 = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
        CharSequence charSequence = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.I(trackingProtectionFragment2, stealthModeLevel2, context2);
        view.setMiddleSummary(charSequence);
        boolean flag = this.j;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment3 = this.e;
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel3 = this.i;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$a$a item3 = new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$a$a(trackingProtectionFragment3, stealthModeLevel3);
        view.v(flag, (kotlin.jvm.functions.Function1) item3);
        view.setCompoundButtonTalkback(text);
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
