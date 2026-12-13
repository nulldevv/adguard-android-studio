package io.sentry;

import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class ShutdownHookIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Runtime f34091e;

    /* JADX INFO: renamed from: i */
    public Thread f34092i;

    public ShutdownHookIntegration(Runtime runtime) {
        this.f34091e = (Runtime) Objects.m32754c(runtime, "Runtime is required");
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m30357K(IHub iHub, SentryOptions sentryOptions) {
        iHub.mo30203g(sentryOptions.getFlushTimeoutMillis());
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m30361D() {
        this.f34091e.removeShutdownHook(this.f34092i);
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m30362N(SentryOptions sentryOptions) {
        this.f34091e.addShutdownHook(this.f34092i);
        sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
        IntegrationUtils.m32738a("ShutdownHook");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34092i != null) {
            m30363p(new Runnable() { // from class: io.sentry.G2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34006e.m30361D();
                }
            });
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m30363p(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException e10) {
            String message = e10.getMessage();
            if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                throw e10;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        Objects.m32754c(sentryOptions, "SentryOptions is required");
        if (!sentryOptions.isEnableShutdownHook()) {
            sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "enableShutdownHook is disabled.", new Object[0]);
        } else {
            this.f34092i = new Thread(new Runnable() { // from class: io.sentry.H2
                @Override // java.lang.Runnable
                public final void run() {
                    ShutdownHookIntegration.m30357K(iHub, sentryOptions);
                }
            });
            m30363p(new Runnable() { // from class: io.sentry.I2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34016e.m30362N(sentryOptions);
                }
            });
        }
    }

    public ShutdownHookIntegration() {
        this(Runtime.getRuntime());
    }
}
