package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.core.app.NotificationCompat;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.DeviceOrientations;
import io.sentry.protocol.Device;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class AppComponentsBreadcrumbsIntegration implements Integration, Closeable, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public final Context f34264e;

    /* JADX INFO: renamed from: i */
    public IHub f34265i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f34266j;

    public AppComponentsBreadcrumbsIntegration(Context context) {
        this.f34264e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "Context is required");
    }

    /* JADX INFO: renamed from: D */
    public final void m30685D(long j10, Integer num) {
        if (this.f34265i != null) {
            Breadcrumb breadcrumb = new Breadcrumb(j10);
            if (num != null) {
                if (num.intValue() < 40) {
                    return;
                } else {
                    breadcrumb.m31702n("level", num);
                }
            }
            breadcrumb.m31705q("system");
            breadcrumb.m31701m("device.event");
            breadcrumb.m31704p("Low memory");
            breadcrumb.m31702n("action", "LOW_MEMORY");
            breadcrumb.m31703o(SentryLevel.WARNING);
            this.f34265i.mo30208l(breadcrumb);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m30686K(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f34266j;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f34266j.getLogger().mo30035a(SentryLevel.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m30688R(long j10) {
        m30685D(j10, null);
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m30689X(long j10, int i10) {
        m30685D(j10, Integer.valueOf(i10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f34264e.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f34266j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30035a(SentryLevel.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f34266j;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().mo30037c(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(final Configuration configuration) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m30686K(new Runnable() { // from class: io.sentry.android.core.N
            @Override // java.lang.Runnable
            public final void run() {
                this.f34353e.m30687N(jCurrentTimeMillis, configuration);
            }
        });
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m30686K(new Runnable() { // from class: io.sentry.android.core.M
            @Override // java.lang.Runnable
            public final void run() {
                this.f34351e.m30688R(jCurrentTimeMillis);
            }
        });
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(final int i10) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m30686K(new Runnable() { // from class: io.sentry.android.core.O
            @Override // java.lang.Runnable
            public final void run() {
                this.f34380e.m30689X(jCurrentTimeMillis, i10);
            }
        });
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void m30687N(long j10, Configuration configuration) {
        if (this.f34265i != null) {
            Device.b bVarM31002a = DeviceOrientations.m31002a(this.f34264e.getResources().getConfiguration().orientation);
            String lowerCase = bVarM31002a != null ? bVarM31002a.name().toLowerCase(Locale.ROOT) : "undefined";
            Breadcrumb breadcrumb = new Breadcrumb(j10);
            breadcrumb.m31705q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m31701m("device.orientation");
            breadcrumb.m31702n("position", lowerCase);
            breadcrumb.m31703o(SentryLevel.INFO);
            Hint hint = new Hint();
            hint.m30058k("android:configuration", configuration);
            this.f34265i.mo30204h(breadcrumb, hint);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34265i = (IHub) Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34266j = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f34266j.isEnableAppComponentBreadcrumbs()));
        if (this.f34266j.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f34264e.registerComponentCallbacks(this);
                sentryOptions.getLogger().mo30037c(sentryLevel, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                IntegrationUtils.m32738a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f34266j.setEnableAppComponentBreadcrumbs(false);
                sentryOptions.getLogger().mo30035a(SentryLevel.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }
}
