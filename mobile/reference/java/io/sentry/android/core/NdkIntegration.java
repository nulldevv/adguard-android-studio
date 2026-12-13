package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class NdkIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Class<?> f34356e;

    /* JADX INFO: renamed from: i */
    public SentryAndroidOptions f34357i;

    public NdkIntegration(Class<?> cls) {
        this.f34356e = cls;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f34357i;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class<?> cls = this.f34356e;
        try {
            if (cls != null) {
                try {
                    try {
                        cls.getMethod("close", null).invoke(null, null);
                        this.f34357i.getLogger().mo30037c(SentryLevel.DEBUG, "NdkIntegration removed.", new Object[0]);
                    } catch (NoSuchMethodException e10) {
                        this.f34357i.getLogger().mo30036b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", e10);
                    }
                } catch (Throwable th) {
                    this.f34357i.getLogger().mo30036b(SentryLevel.ERROR, "Failed to close SentryNdk.", th);
                }
            }
        } finally {
            m30773f(this.f34357i);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m30773f(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public final void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34357i = sentryAndroidOptions;
        boolean zIsEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f34357i.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "NdkIntegration enabled: %s", Boolean.valueOf(zIsEnableNdk));
        if (!zIsEnableNdk || this.f34356e == null) {
            m30773f(this.f34357i);
            return;
        }
        if (this.f34357i.getCacheDirPath() == null) {
            this.f34357i.getLogger().mo30037c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
            m30773f(this.f34357i);
            return;
        }
        try {
            this.f34356e.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f34357i);
            this.f34357i.getLogger().mo30037c(sentryLevel, "NdkIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("Ndk");
        } catch (NoSuchMethodException e10) {
            m30773f(this.f34357i);
            this.f34357i.getLogger().mo30036b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", e10);
        } catch (Throwable th) {
            m30773f(this.f34357i);
            this.f34357i.getLogger().mo30036b(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }
}
