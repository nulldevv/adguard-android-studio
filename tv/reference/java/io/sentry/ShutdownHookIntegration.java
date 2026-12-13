package io.sentry;

import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class ShutdownHookIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Runtime f14239e;

    /* JADX INFO: renamed from: i */
    public Thread f14240i;

    public ShutdownHookIntegration(Runtime runtime) {
        this.f14239e = (Runtime) Objects.m18574c(runtime, "Runtime is required");
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m16177J(IHub iHub, SentryOptions sentryOptions) {
        iHub.mo16023g(sentryOptions.getFlushTimeoutMillis());
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m16181B() {
        this.f14239e.removeShutdownHook(this.f14240i);
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m16182N(SentryOptions sentryOptions) {
        this.f14239e.addShutdownHook(this.f14240i);
        sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
        IntegrationUtils.m18558a("ShutdownHook");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f14240i != null) {
            m16183o(new Runnable() { // from class: io.sentry.G2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14154e.m16181B();
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m16183o(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException e9) {
            String message = e9.getMessage();
            if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                throw e9;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        Objects.m18574c(sentryOptions, "SentryOptions is required");
        if (!sentryOptions.isEnableShutdownHook()) {
            sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "enableShutdownHook is disabled.", new Object[0]);
        } else {
            this.f14240i = new Thread(new Runnable() { // from class: io.sentry.H2
                @Override // java.lang.Runnable
                public final void run() {
                    ShutdownHookIntegration.m16177J(iHub, sentryOptions);
                }
            });
            m16183o(new Runnable() { // from class: io.sentry.I2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14164e.m16182N(sentryOptions);
                }
            });
        }
    }

    public ShutdownHookIntegration() {
        this(Runtime.getRuntime());
    }
}
