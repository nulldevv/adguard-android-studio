package com.adguard.android.ui.activity;

/** MigrationSplashActivity.kt */
public final class MigrationSplashActivity$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.activity.MigrationSplashActivity e;

    public MigrationSplashActivity$e$a(com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity) {
        super(0);
        this.e = migrationSplashActivity;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.activity.MigrationSplashActivity migrationSplashActivity = this.e;
        android.widget.ProgressBar progressBar = com.adguard.android.ui.activity.MigrationSplashActivity.x(migrationSplashActivity);
        if (progressBar != null) {
            ((android.view.View) progressBar).setVisibility(8);
            return;
        }
    }
}
