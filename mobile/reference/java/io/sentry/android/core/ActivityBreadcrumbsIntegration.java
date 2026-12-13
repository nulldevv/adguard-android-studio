package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityBreadcrumbsIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f34223e;

    /* JADX INFO: renamed from: i */
    public IHub f34224i;

    /* JADX INFO: renamed from: j */
    public boolean f34225j;

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f34223e = (Application) Objects.m32754c(application, "Application is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34225j) {
            this.f34223e.unregisterActivityLifecycleCallbacks(this);
            IHub iHub = this.f34224i;
            if (iHub != null) {
                iHub.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m30622f(Activity activity, String str) {
        if (this.f34224i == null) {
            return;
        }
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m31705q(NotificationCompat.CATEGORY_NAVIGATION);
        breadcrumb.m31702n("state", str);
        breadcrumb.m31702n("screen", m30623i(activity));
        breadcrumb.m31701m("ui.lifecycle");
        breadcrumb.m31703o(SentryLevel.INFO);
        Hint hint = new Hint();
        hint.m30058k("android:activity", activity);
        this.f34224i.mo30204h(breadcrumb, hint);
    }

    /* JADX INFO: renamed from: i */
    public final String m30623i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        m30622f(activity, "created");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        m30622f(activity, "destroyed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        m30622f(activity, "paused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        m30622f(activity, "resumed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m30622f(activity, "saveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        m30622f(activity, "started");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        m30622f(activity, "stopped");
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34224i = (IHub) Objects.m32754c(iHub, "Hub is required");
        this.f34225j = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f34225j));
        if (this.f34225j) {
            this.f34223e.registerActivityLifecycleCallbacks(this);
            sentryOptions.getLogger().mo30037c(sentryLevel, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("ActivityBreadcrumbs");
        }
    }
}
