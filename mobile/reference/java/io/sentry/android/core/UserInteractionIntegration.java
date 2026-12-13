package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.gestures.NoOpWindowCallback;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import io.sentry.android.core.internal.gestures.SentryWindowCallback;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class UserInteractionIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f34432e;

    /* JADX INFO: renamed from: i */
    public IHub f34433i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f34434j;

    /* JADX INFO: renamed from: k */
    public final boolean f34435k;

    public UserInteractionIntegration(Application application, LoadClass loadClass) {
        this.f34432e = (Application) Objects.m32754c(application, "Application is required");
        this.f34435k = loadClass.m30925b("androidx.core.view.GestureDetectorCompat", this.f34434j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34432e.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f34434j;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m30815f(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f34434j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f34433i == null || this.f34434j == null) {
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            callback = new NoOpWindowCallback();
        }
        window.setCallback(new SentryWindowCallback(callback, activity, new SentryGestureListener(activity, this.f34433i, this.f34434j), this.f34434j));
    }

    /* JADX INFO: renamed from: i */
    public final void m30816i(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f34434j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "Window was null in stopTracking", new Object[0]);
                return;
            }
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof SentryWindowCallback) {
            SentryWindowCallback sentryWindowCallback = (SentryWindowCallback) callback;
            sentryWindowCallback.m30966c();
            if (sentryWindowCallback.m30964a() instanceof NoOpWindowCallback) {
                window.setCallback(null);
            } else {
                window.setCallback(sentryWindowCallback.m30964a());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m30816i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m30815f(activity);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34434j = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34433i = (IHub) Objects.m32754c(iHub, "Hub is required");
        boolean z9 = this.f34434j.isEnableUserInteractionBreadcrumbs() || this.f34434j.isEnableUserInteractionTracing();
        ILogger logger = this.f34434j.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z9));
        if (z9) {
            if (!this.f34435k) {
                sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "androidx.core is not available, UserInteractionIntegration won't be installed", new Object[0]);
                return;
            }
            this.f34432e.registerActivityLifecycleCallbacks(this);
            this.f34434j.getLogger().mo30037c(sentryLevel, "UserInteractionIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("UserInteraction");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
