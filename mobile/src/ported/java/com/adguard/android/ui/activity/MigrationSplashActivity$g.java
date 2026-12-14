package com.adguard.android.ui.activity;

/** MigrationSplashActivity.kt */
public final class MigrationSplashActivity$g extends kotlin.jvm.internal.r implements t7.a {
    public final U2.a e;
    public final com.adguard.android.ui.activity.MigrationSplashActivity i;

    public MigrationSplashActivity$g(U2.a item, com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity) {
        super(0);
        this.e = item;
        this.i = migrationSplashActivity;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = com.adguard.android.ui.activity.MigrationSplashActivity.v();
        U2.a item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App is initialized, the step after the migration: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity = this.i;
        O1.c item3 = com.adguard.android.ui.activity.MigrationSplashActivity.y(migrationSplashActivity);
        com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity2 = this.i;
        U2.a item4 = this.e;
        O1.c.g(item3, (android.app.Activity) migrationSplashActivity2, item4, (android.os.Bundle) null, 4, (Object) null);
    }
}
