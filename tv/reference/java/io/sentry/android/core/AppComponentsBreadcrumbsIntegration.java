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

/* JADX INFO: loaded from: classes2.dex */
public final class AppComponentsBreadcrumbsIntegration implements Integration, Closeable, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public final Context f14412e;

    /* JADX INFO: renamed from: i */
    public IHub f14413i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f14414j;

    public AppComponentsBreadcrumbsIntegration(Context context) {
        this.f14412e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "Context is required");
    }

    /* JADX INFO: renamed from: B */
    public final void m16505B(long j9, Integer num) {
        if (this.f14413i != null) {
            Breadcrumb breadcrumb = new Breadcrumb(j9);
            if (num != null) {
                if (num.intValue() < 40) {
                    return;
                } else {
                    breadcrumb.m17522n("level", num);
                }
            }
            breadcrumb.m17525q("system");
            breadcrumb.m17521m("device.event");
            breadcrumb.m17524p("Low memory");
            breadcrumb.m17522n("action", "LOW_MEMORY");
            breadcrumb.m17523o(SentryLevel.WARNING);
            this.f14413i.mo16028l(breadcrumb);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m16506J(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f14414j;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f14414j.getLogger().mo15855a(SentryLevel.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m16508S(long j9) {
        m16505B(j9, null);
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ void m16509T(long j9, int i9) {
        m16505B(j9, Integer.valueOf(i9));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f14412e.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f14414j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo15855a(SentryLevel.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f14414j;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().mo15857c(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void m16507N(long j9, Configuration configuration) {
        if (this.f14413i != null) {
            Device.b bVarM16822a = DeviceOrientations.m16822a(this.f14412e.getResources().getConfiguration().orientation);
            String lowerCase = bVarM16822a != null ? bVarM16822a.name().toLowerCase(Locale.ROOT) : "undefined";
            Breadcrumb breadcrumb = new Breadcrumb(j9);
            breadcrumb.m17525q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m17521m("device.orientation");
            breadcrumb.m17522n("position", lowerCase);
            breadcrumb.m17523o(SentryLevel.INFO);
            Hint hint = new Hint();
            hint.m15878k("android:configuration", configuration);
            this.f14413i.mo16024h(breadcrumb, hint);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(final Configuration configuration) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m16506J(new Runnable() { // from class: io.sentry.android.core.N
            @Override // java.lang.Runnable
            public final void run() {
                this.f14501e.m16507N(jCurrentTimeMillis, configuration);
            }
        });
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m16506J(new Runnable() { // from class: io.sentry.android.core.M
            @Override // java.lang.Runnable
            public final void run() {
                this.f14499e.m16508S(jCurrentTimeMillis);
            }
        });
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(final int i9) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        m16506J(new Runnable() { // from class: io.sentry.android.core.O
            @Override // java.lang.Runnable
            public final void run() {
                this.f14528e.m16509T(jCurrentTimeMillis, i9);
            }
        });
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14413i = (IHub) Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14414j = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f14414j.isEnableAppComponentBreadcrumbs()));
        if (this.f14414j.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f14412e.registerComponentCallbacks(this);
                sentryOptions.getLogger().mo15857c(sentryLevel, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                IntegrationUtils.m18558a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f14414j.setEnableAppComponentBreadcrumbs(false);
                sentryOptions.getLogger().mo15855a(SentryLevel.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }
}
