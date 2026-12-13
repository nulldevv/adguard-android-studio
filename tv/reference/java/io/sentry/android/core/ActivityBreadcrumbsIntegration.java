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

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityBreadcrumbsIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e */
    public final Application f14371e;

    /* JADX INFO: renamed from: i */
    public IHub f14372i;

    /* JADX INFO: renamed from: j */
    public boolean f14373j;

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f14371e = (Application) Objects.m18574c(application, "Application is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14373j) {
            this.f14371e.unregisterActivityLifecycleCallbacks(this);
            IHub iHub = this.f14372i;
            if (iHub != null) {
                iHub.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m16442f(Activity activity, String str) {
        if (this.f14372i == null) {
            return;
        }
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m17525q(NotificationCompat.CATEGORY_NAVIGATION);
        breadcrumb.m17522n("state", str);
        breadcrumb.m17522n("screen", m16443i(activity));
        breadcrumb.m17521m("ui.lifecycle");
        breadcrumb.m17523o(SentryLevel.INFO);
        Hint hint = new Hint();
        hint.m15878k("android:activity", activity);
        this.f14372i.mo16024h(breadcrumb, hint);
    }

    /* JADX INFO: renamed from: i */
    public final String m16443i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        m16442f(activity, "created");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        m16442f(activity, "destroyed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        m16442f(activity, "paused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        m16442f(activity, "resumed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m16442f(activity, "saveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        m16442f(activity, "started");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        m16442f(activity, "stopped");
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14372i = (IHub) Objects.m18574c(iHub, "Hub is required");
        this.f14373j = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f14373j));
        if (this.f14373j) {
            this.f14371e.registerActivityLifecycleCallbacks(this);
            sentryOptions.getLogger().mo15857c(sentryLevel, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("ActivityBreadcrumbs");
        }
    }
}
