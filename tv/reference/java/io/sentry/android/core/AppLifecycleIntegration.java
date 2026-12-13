package io.sentry.android.core;

import androidx.p516lifecycle.ProcessLifecycleOwner;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.AndroidMainThreadChecker;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class AppLifecycleIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public volatile LifecycleWatcher f14415e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f14416i;

    /* JADX INFO: renamed from: j */
    public final MainLooperHandler f14417j;

    public AppLifecycleIntegration() {
        this(new MainLooperHandler());
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void m16516o() {
        LifecycleWatcher lifecycleWatcher = this.f14415e;
        if (lifecycleWatcher != null) {
            ProcessLifecycleOwner.get().getLifecycle().removeObserver(lifecycleWatcher);
            SentryAndroidOptions sentryAndroidOptions = this.f14416i;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
            }
        }
        this.f14415e = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14415e == null) {
            return;
        }
        if (AndroidMainThreadChecker.m16811b().mo16812a()) {
            m16516o();
        } else {
            this.f14417j.m16748b(new Runnable() { // from class: io.sentry.android.core.P
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14531e.m16516o();
                }
            });
        }
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m16513B(IHub iHub) {
        SentryAndroidOptions sentryAndroidOptions = this.f14416i;
        if (sentryAndroidOptions == null) {
            return;
        }
        this.f14415e = new LifecycleWatcher(iHub, sentryAndroidOptions.getSessionTrackingIntervalMillis(), this.f14416i.isEnableAutoSessionTracking(), this.f14416i.isEnableAppLifecycleBreadcrumbs());
        try {
            ProcessLifecycleOwner.get().getLifecycle().addObserver(this.f14415e);
            this.f14416i.getLogger().mo15857c(SentryLevel.DEBUG, "AppLifecycleIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("AppLifecycle");
        } catch (Throwable th) {
            this.f14415e = null;
            this.f14416i.getLogger().mo15856b(SentryLevel.ERROR, "AppLifecycleIntegration failed to get Lifecycle and could not be installed.", th);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(final IHub iHub, SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14416i = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f14416i.isEnableAutoSessionTracking()));
        this.f14416i.getLogger().mo15857c(sentryLevel, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f14416i.isEnableAppLifecycleBreadcrumbs()));
        if (this.f14416i.isEnableAutoSessionTracking() || this.f14416i.isEnableAppLifecycleBreadcrumbs()) {
            try {
                ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
                if (AndroidMainThreadChecker.m16811b().mo16812a()) {
                    m16513B(iHub);
                } else {
                    this.f14417j.m16748b(new Runnable() { // from class: io.sentry.android.core.Q
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14539e.m16513B(iHub);
                        }
                    });
                }
            } catch (ClassNotFoundException e9) {
                sentryOptions.getLogger().mo15856b(SentryLevel.INFO, "androidx.lifecycle is not available, AppLifecycleIntegration won't be installed", e9);
            } catch (IllegalStateException e10) {
                sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "AppLifecycleIntegration could not be installed", e10);
            }
        }
    }

    public AppLifecycleIntegration(MainLooperHandler mainLooperHandler) {
        this.f14417j = mainLooperHandler;
    }
}
