package com.adguard.android.ui.activity.tv;

/** TvMigrationSplashActivity.kt */
public final class TvMigrationSplashActivity$g extends kotlin.jvm.internal.r implements B6.a {
    public final Z1.a e;
    public final com.adguard.android.ui.activity.tv.TvMigrationSplashActivity i;

    public TvMigrationSplashActivity$g(Z1.a item, com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity) {
        super(0);
        this.e = item;
        this.i = tvMigrationSplashActivity;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.p();
        Z1.a item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App is initialized, the step after the migration: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity = this.i;
        D1.b item3 = com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.r(tvMigrationSplashActivity);
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity2 = this.i;
        Z1.a item4 = this.e;
        D1.b.g(item3, (android.app.Activity) tvMigrationSplashActivity2, item4, (android.os.Bundle) null, 4, (Object) null);
    }
}
