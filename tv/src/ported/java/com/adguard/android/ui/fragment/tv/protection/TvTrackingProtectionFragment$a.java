package com.adguard.android.ui.fragment.tv.protection;

/** TvTrackingProtectionFragment.kt */
public final class TvTrackingProtectionFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView e;
    public final androidx.constraintlayout.widget.ConstraintLayout i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS j;
    public final com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment k;

    public TvTrackingProtectionFragment$a(com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, androidx.constraintlayout.widget.ConstraintLayout constraintLayout, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS, com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment tvTrackingProtectionFragment) {
        super(1);
        this.e = animationView;
        this.i = constraintLayout;
        this.j = tvConstructITS;
        this.k = tvTrackingProtectionFragment;
    }

    public final void a(b2.F$a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        d4.a item = d4.a.a;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.e;
        kotlin.jvm.internal.p.e((Object) animationView, "$progress");
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.i;
        kotlin.jvm.internal.p.e((Object) constraintLayout, "$container");
        d4.a.o(item, (android.view.View) animationView, (android.view.View) constraintLayout, (B6.a) null, 4, (Object) null);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = this.j;
        boolean flag = it.a();
        com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment tvTrackingProtectionFragment = this.k;
        com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a$a item2 = new com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a$a(tvTrackingProtectionFragment);
        tvConstructITS.k(flag, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        b2.F$a item = (b2.F$a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
