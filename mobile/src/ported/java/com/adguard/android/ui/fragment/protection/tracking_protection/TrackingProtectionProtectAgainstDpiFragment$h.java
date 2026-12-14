package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt */
public final class TrackingProtectionProtectAgainstDpiFragment$h extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment i;
    public final android.view.View j;

    public TrackingProtectionProtectAgainstDpiFragment$h(C5.b item, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, android.view.View view) {
        super(0);
        this.e = item;
        this.i = trackingProtectionProtectAgainstDpiFragment;
        this.j = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.a0$b item2 = (I2.a0$b) object;
        if (item2 == null) {
            g5.k item3 = g5.k.a;
            android.view.View view = this.j;
            android.content.Context context = view.getContext();
            Class type = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item3, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            return;
        }
        boolean flag = item2.d();
        if (flag != true) {
            g5.k item4 = g5.k.a;
            android.view.View view2 = this.j;
            android.content.Context context2 = view2.getContext();
            Class type2 = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item4, context2, type2, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            return;
        }
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = this.i;
        I2.a0 item5 = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment.D(trackingProtectionProtectAgainstDpiFragment);
        item5.o(true);
    }
}
