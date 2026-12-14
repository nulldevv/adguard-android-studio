package com.adguard.android.ui.activity.tv;

/** TvMigrationSplashActivity.kt */
public final class TvMigrationSplashActivity$h extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.ui.activity.tv.TvMigrationSplashActivity e;

    public TvMigrationSplashActivity$h(com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity) {
        super(0);
        this.e = tvMigrationSplashActivity;
    }

    public static void a(com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity, Z1.b item) {
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity$h.b(tvMigrationSplashActivity, item);
    }

    public static final void b(com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity, Z1.b item) {
        kotlin.jvm.internal.p.f((Object) tvMigrationSplashActivity, "this$0");
        kotlin.jvm.internal.p.f((Object) item, "$viewModel");
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.l(tvMigrationSplashActivity, item);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity = this.e;
        Z1.b item = com.adguard.android.ui.activity.tv.TvMigrationSplashActivity.u(tvMigrationSplashActivity);
        com.adguard.android.ui.activity.tv.TvMigrationSplashActivity tvMigrationSplashActivity2 = this.e;
        E1.g item2 = new E1.g(tvMigrationSplashActivity2, item);
        ((android.app.Activity) tvMigrationSplashActivity2).runOnUiThread((Runnable) item2);
    }
}
