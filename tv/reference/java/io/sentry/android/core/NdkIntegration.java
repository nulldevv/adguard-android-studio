package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class NdkIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Class<?> f14504e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f14505i;

    public NdkIntegration(Class<?> cls) {
        this.f14504e = cls;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f14505i;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class<?> cls = this.f14504e;
        try {
            if (cls != null) {
                try {
                    try {
                        cls.getMethod("close", null).invoke(null, null);
                        this.f14505i.getLogger().mo15857c(SentryLevel.DEBUG, "NdkIntegration removed.", new Object[0]);
                    } catch (NoSuchMethodException e9) {
                        this.f14505i.getLogger().mo15856b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", e9);
                    }
                } catch (Throwable th) {
                    this.f14505i.getLogger().mo15856b(SentryLevel.ERROR, "Failed to close SentryNdk.", th);
                }
            }
        } finally {
            m16593f(this.f14505i);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m16593f(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public final void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14505i = sentryAndroidOptions;
        boolean zIsEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f14505i.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "NdkIntegration enabled: %s", Boolean.valueOf(zIsEnableNdk));
        if (!zIsEnableNdk || this.f14504e == null) {
            m16593f(this.f14505i);
            return;
        }
        if (this.f14505i.getCacheDirPath() == null) {
            this.f14505i.getLogger().mo15857c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
            m16593f(this.f14505i);
            return;
        }
        try {
            this.f14504e.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f14505i);
            this.f14505i.getLogger().mo15857c(sentryLevel, "NdkIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("Ndk");
        } catch (NoSuchMethodException e9) {
            m16593f(this.f14505i);
            this.f14505i.getLogger().mo15856b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", e9);
        } catch (Throwable th) {
            m16593f(this.f14505i);
            this.f14505i.getLogger().mo15856b(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }
}
