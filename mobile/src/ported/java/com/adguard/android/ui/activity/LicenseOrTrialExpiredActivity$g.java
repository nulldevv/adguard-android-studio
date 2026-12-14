package com.adguard.android.ui.activity;

/** LicenseOrTrialExpiredActivity.kt */
public final class LicenseOrTrialExpiredActivity$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity e;
    public final android.widget.Button i;

    public LicenseOrTrialExpiredActivity$g(com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity, android.widget.Button button) {
        super(1);
        this.e = licenseOrTrialExpiredActivity;
        this.i = button;
    }

    public final void a(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        I2.M$b item = (I2.M$b) object;
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity = this.e;
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.Q(licenseOrTrialExpiredActivity, item);
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity2 = this.e;
        android.widget.Button button = this.i;
        kotlin.jvm.internal.p.f((Object) button, "$positiveButton");
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.O(licenseOrTrialExpiredActivity2, button, item);
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
