package com.adguard.android.ui.activity;

/** LicenseOrTrialExpiredActivity.kt */
public final class LicenseOrTrialExpiredActivity$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity e;
    public final android.widget.Button i;
    public final android.widget.Button j;

    public LicenseOrTrialExpiredActivity$f(com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity, android.widget.Button button, android.widget.Button button2) {
        super(1);
        this.e = licenseOrTrialExpiredActivity;
        this.i = button;
        this.j = button2;
    }

    public final void a(I2.M$a configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        boolean flag = configuration instanceof I2.M$a$a;
        if (!flag) {
            boolean flag2 = configuration instanceof I2.M$a$b;
            if (!flag2) {
                return;
            }
            com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity = this.e;
            z.e item = licenseOrTrialExpiredActivity.T();
            com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity2 = this.e;
            com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f$a item2 = new com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f$a(licenseOrTrialExpiredActivity2);
            w2.i.b((w2.d) licenseOrTrialExpiredActivity, (android.app.Activity) licenseOrTrialExpiredActivity, item, (t7.a) item2);
            return;
        }
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity3 = this.e;
        I2.M$a$a item3 = (I2.M$a$a) configuration;
        android.widget.Button button = this.i;
        kotlin.jvm.internal.p.f((Object) button, "$positiveButton");
        android.widget.Button button2 = this.j;
        kotlin.jvm.internal.p.f((Object) button2, "$alreadyPurchasedButton");
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.R(licenseOrTrialExpiredActivity3, item3, button, button2);
    }

    public Object invoke(Object object) {
        I2.M$a item = (I2.M$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
