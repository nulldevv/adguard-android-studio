package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class CurrentActivityIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f14451e;

    public CurrentActivityIntegration(Application application) {
        this.f14451e = (Application) Objects.m18574c(application, "Application is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14451e.unregisterActivityLifecycleCallbacks(this);
        CurrentActivityHolder.m16663c().m16664a();
    }

    /* JADX INFO: renamed from: f */
    public final void m16529f(Activity activity) {
        if (CurrentActivityHolder.m16663c().m16665b() == activity) {
            CurrentActivityHolder.m16663c().m16664a();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m16530i(Activity activity) {
        CurrentActivityHolder.m16663c().m16666d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        m16530i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        m16529f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        m16529f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        m16530i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        m16530i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        m16529f(activity);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14451e.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
