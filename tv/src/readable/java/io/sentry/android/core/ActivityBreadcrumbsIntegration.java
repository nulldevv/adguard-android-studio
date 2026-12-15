package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import io.sentry.C;
import io.sentry.ILogger;
import io.sentry.O;
import io.sentry.e;
import io.sentry.f0;
import io.sentry.h2;
import io.sentry.q2;
import io.sentry.util.k;
import io.sentry.util.p;
import java.io.Closeable;

public final class ActivityBreadcrumbsIntegration implements f0, Closeable, ActivityLifecycleCallbacks {
    public final Application e;
    public O i;
    public boolean j;

    public ActivityBreadcrumbsIntegration(Application application) {
        this.e = (Application)p.c(application, "Application is required");
    }

    public void close() {
        if (this.j) {
            this.e.unregisterActivityLifecycleCallbacks(this);
            O value = this.i;
            if (value != null) {
                value.v().getLogger().c(h2.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    public final void f(Activity activity, String text) {
        if (this.i != null) {
            e value = new e();
            value.q("navigation");
            value.n("state", text);
            value.n("screen", this.i(activity));
            value.m("ui.lifecycle");
            value.o(h2.INFO);
            C value2 = new C();
            value2.k("android:activity", activity);
            this.i.h(value, value2);
        }
    }

    public final String i(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    public void onActivityCreated(Activity created, Bundle bundle) {
        synchronized (this) {
            this.f(created, "created");
        }
    }

    public void onActivityDestroyed(Activity destroyed) {
        synchronized (this) {
            this.f(destroyed, "destroyed");
        }
    }

    public void onActivityPaused(Activity paused) {
        synchronized (this) {
            this.f(paused, "paused");
        }
    }

    public void onActivityResumed(Activity resumed) {
        synchronized (this) {
            this.f(resumed, "resumed");
        }
    }

    public void onActivitySaveInstanceState(Activity saveInstanceState, Bundle bundle) {
        synchronized (this) {
            this.f(saveInstanceState, "saveInstanceState");
        }
    }

    public void onActivityStarted(Activity started) {
        synchronized (this) {
            this.f(started, "started");
        }
    }

    public void onActivityStopped(Activity stopped) {
        synchronized (this) {
            this.f(stopped, "stopped");
        }
    }

    public void u(O value, q2 value2) {
        SentryAndroidOptions sentryAndroidOptions;
        if (value2 instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions)value2;
        } else {
            sentryAndroidOptions = null;
        }

        sentryAndroidOptions = (SentryAndroidOptions)p.c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.i = (O)p.c(value, "Hub is required");
        this.j = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = value2.getLogger();
        h2 value3 = h2.DEBUG;
        logger.c(value3, "ActivityBreadcrumbsIntegration enabled: %s", new Object[]{this.j});
        if (this.j) {
            this.e.registerActivityLifecycleCallbacks(this);
            value2.getLogger().c(value3, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            k.a("ActivityBreadcrumbs");
        }
    }
}
