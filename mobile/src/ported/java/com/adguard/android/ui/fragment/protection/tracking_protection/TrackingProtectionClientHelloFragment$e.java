package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment e;
    public final android.view.View i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;

    public TrackingProtectionClientHelloFragment$e(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, android.view.View view, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = trackingProtectionClientHelloFragment;
        this.i = view;
        this.j = recyclerView;
        this.k = animationView;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.H(trackingProtectionClientHelloFragment, view, it);
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment2 = this.e;
        N4.Q item = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.B(trackingProtectionClientHelloFragment2);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            N4.Q item2 = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.G(trackingProtectionClientHelloFragment3, recyclerView, it);
            com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.F(trackingProtectionClientHelloFragment3, item2);
            h5.a item3 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
            android.view.View[] array = new android.view.View[1];
            array[0] = animationView;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
            android.view.View[] array2 = new android.view.View[1];
            array2[0] = recyclerView2;
            com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e$a item4 = new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e$a(animationView);
            item3.o(array, true, array2, true, (t7.a) item4);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
