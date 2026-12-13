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

/* JADX INFO: loaded from: classes3.dex */
public final class CurrentActivityIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f34303e;

    public CurrentActivityIntegration(Application application) {
        this.f34303e = (Application) Objects.m32754c(application, "Application is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34303e.unregisterActivityLifecycleCallbacks(this);
        CurrentActivityHolder.m30843c().m30844a();
    }

    /* JADX INFO: renamed from: f */
    public final void m30709f(Activity activity) {
        if (CurrentActivityHolder.m30843c().m30845b() == activity) {
            CurrentActivityHolder.m30843c().m30844a();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m30710i(Activity activity) {
        CurrentActivityHolder.m30843c().m30846d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        m30710i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        m30709f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        m30709f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        m30710i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        m30710i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        m30709f(activity);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34303e.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
