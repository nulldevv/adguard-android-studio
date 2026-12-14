package com.adguard.android.ui.activity.tv;

/** TvLicenseOrTrialExpiredActivity.kt */
public final class TvLicenseOrTrialExpiredActivity$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity e;

    public TvLicenseOrTrialExpiredActivity$e(com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity tvLicenseOrTrialExpiredActivity) {
        super(1);
        this.e = tvLicenseOrTrialExpiredActivity;
    }

    public final void a(boolean flag) {
        if (flag) {
            c4.f item = c4.f.a;
            com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity tvLicenseOrTrialExpiredActivity = this.e;
            Class type = com.adguard.android.ui.activity.tv.TvMainActivity.class;
            c4.f.j(item, (android.content.Context) tvLicenseOrTrialExpiredActivity, type, true, (android.os.Bundle) null, 8, (Object) null);
            return;
        }
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
