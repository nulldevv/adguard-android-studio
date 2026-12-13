package io.sentry.android.core;

import androidx.p562lifecycle.ProcessLifecycleOwner;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.AndroidMainThreadChecker;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class AppLifecycleIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public volatile LifecycleWatcher f34267e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f34268i;

    /* JADX INFO: renamed from: j */
    public final MainLooperHandler f34269j;

    public AppLifecycleIntegration() {
        this(new MainLooperHandler());
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void m30696p() {
        LifecycleWatcher lifecycleWatcher = this.f34267e;
        if (lifecycleWatcher != null) {
            ProcessLifecycleOwner.get().getLifecycle().removeObserver(lifecycleWatcher);
            SentryAndroidOptions sentryAndroidOptions = this.f34268i;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
            }
        }
        this.f34267e = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34267e == null) {
            return;
        }
        if (AndroidMainThreadChecker.m30991b().mo30992a()) {
            m30696p();
        } else {
            this.f34269j.m30928b(new Runnable() { // from class: io.sentry.android.core.P
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34383e.m30696p();
                }
            });
        }
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m30693D(IHub iHub) {
        SentryAndroidOptions sentryAndroidOptions = this.f34268i;
        if (sentryAndroidOptions == null) {
            return;
        }
        this.f34267e = new LifecycleWatcher(iHub, sentryAndroidOptions.getSessionTrackingIntervalMillis(), this.f34268i.isEnableAutoSessionTracking(), this.f34268i.isEnableAppLifecycleBreadcrumbs());
        try {
            ProcessLifecycleOwner.get().getLifecycle().addObserver(this.f34267e);
            this.f34268i.getLogger().mo30037c(SentryLevel.DEBUG, "AppLifecycleIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("AppLifecycle");
        } catch (Throwable th) {
            this.f34267e = null;
            this.f34268i.getLogger().mo30036b(SentryLevel.ERROR, "AppLifecycleIntegration failed to get Lifecycle and could not be installed.", th);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(final IHub iHub, SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34268i = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f34268i.isEnableAutoSessionTracking()));
        this.f34268i.getLogger().mo30037c(sentryLevel, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f34268i.isEnableAppLifecycleBreadcrumbs()));
        if (this.f34268i.isEnableAutoSessionTracking() || this.f34268i.isEnableAppLifecycleBreadcrumbs()) {
            try {
                ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
                if (AndroidMainThreadChecker.m30991b().mo30992a()) {
                    m30693D(iHub);
                } else {
                    this.f34269j.m30928b(new Runnable() { // from class: io.sentry.android.core.Q
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f34391e.m30693D(iHub);
                        }
                    });
                }
            } catch (ClassNotFoundException e10) {
                sentryOptions.getLogger().mo30036b(SentryLevel.INFO, "androidx.lifecycle is not available, AppLifecycleIntegration won't be installed", e10);
            } catch (IllegalStateException e11) {
                sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "AppLifecycleIntegration could not be installed", e11);
            }
        }
    }

    public AppLifecycleIntegration(MainLooperHandler mainLooperHandler) {
        this.f34269j = mainLooperHandler;
    }
}
