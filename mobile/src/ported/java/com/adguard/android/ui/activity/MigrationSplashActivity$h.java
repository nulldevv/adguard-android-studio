package com.adguard.android.ui.activity;

/** MigrationSplashActivity.kt */
public final class MigrationSplashActivity$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.activity.MigrationSplashActivity e;

    public MigrationSplashActivity$h(com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity) {
        super(0);
        this.e = migrationSplashActivity;
    }

    public static void a(com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity, U2.b item) {
        com.adguard.android.ui.activity.MigrationSplashActivity$h.b(migrationSplashActivity, item);
    }

    public static final void b(com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity, U2.b item) {
        kotlin.jvm.internal.p.g((Object) migrationSplashActivity, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$viewModel");
        com.adguard.android.ui.activity.MigrationSplashActivity.s(migrationSplashActivity, item);
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity = this.e;
        U2.b item = com.adguard.android.ui.activity.MigrationSplashActivity.B(migrationSplashActivity);
        com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity2 = this.e;
        N1.m item2 = new N1.m(migrationSplashActivity2, item);
        ((android.app.Activity) migrationSplashActivity2).runOnUiThread((Runnable) item2);
    }
}
