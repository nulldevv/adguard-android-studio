package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.TransactionEnd;
import io.sentry.protocol.Mechanism;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class AnrIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: l */
    @SuppressLint({"StaticFieldLeak"})
    public static ANRWatchDog f34243l;

    /* JADX INFO: renamed from: m */
    public static final Object f34244m = new Object();

    /* JADX INFO: renamed from: e */
    public final Context f34245e;

    /* JADX INFO: renamed from: i */
    public boolean f34246i = false;

    /* JADX INFO: renamed from: j */
    public final Object f34247j = new Object();

    /* JADX INFO: renamed from: k */
    public SentryOptions f34248k;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrIntegration$a */
    public static final class C8651a implements AbnormalExit, TransactionEnd {

        /* JADX INFO: renamed from: a */
        public final boolean f34249a;

        public C8651a(boolean z9) {
            this.f34249a = z9;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: c */
        public Long mo30674c() {
            return null;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: d */
        public boolean mo30675d() {
            return true;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: g */
        public String mo30676g() {
            return this.f34249a ? "anr_background" : "anr_foreground";
        }
    }

    public AnrIntegration(Context context) {
        this.f34245e = ContextUtils2.m30824a(context);
    }

    /* JADX INFO: renamed from: K */
    public final void m30669K(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            IntegrationUtils.m32738a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34330e.m30673p(iHub, sentryAndroidOptions);
                    }
                });
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void m30668D(IHub iHub, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
        boolean zEquals = Boolean.TRUE.equals(AppState.m30787a().m30788b());
        SentryEvent sentryEvent = new SentryEvent(m30672n(zEquals, sentryAndroidOptions, applicationNotResponding));
        sentryEvent.m30589B0(SentryLevel.ERROR);
        iHub.mo30219z(sentryEvent, HintUtils.m32721e(new C8651a(zEquals)));
    }

    /* JADX INFO: renamed from: R */
    public final void m30671R(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        synchronized (f34244m) {
            try {
                if (f34243l == null) {
                    ILogger logger = sentryAndroidOptions.getLogger();
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    logger.mo30037c(sentryLevel, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                    ANRWatchDog aNRWatchDog = new ANRWatchDog(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new ANRWatchDog.a() { // from class: io.sentry.android.core.G
                        @Override // io.sentry.android.core.ANRWatchDog.a
                        /* JADX INFO: renamed from: a */
                        public final void mo30724a(ApplicationNotResponding applicationNotResponding) {
                            this.f34333a.m30668D(iHub, sentryAndroidOptions, applicationNotResponding);
                        }
                    }, sentryAndroidOptions.getLogger(), this.f34245e);
                    f34243l = aNRWatchDog;
                    aNRWatchDog.start();
                    sentryAndroidOptions.getLogger().mo30037c(sentryLevel, "AnrIntegration installed.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f34247j) {
            this.f34246i = true;
        }
        synchronized (f34244m) {
            try {
                ANRWatchDog aNRWatchDog = f34243l;
                if (aNRWatchDog != null) {
                    aNRWatchDog.interrupt();
                    f34243l = null;
                    SentryOptions sentryOptions = this.f34248k;
                    if (sentryOptions != null) {
                        sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m30672n(boolean z9, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
        if (z9) {
            str = "Background " + str;
        }
        ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(str, applicationNotResponding.m30697a());
        Mechanism mechanism = new Mechanism();
        mechanism.m32101j("ANR");
        return new ExceptionMechanismException(mechanism, applicationNotResponding2, applicationNotResponding2.m30697a(), true);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m30673p(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
        synchronized (this.f34247j) {
            try {
                if (!this.f34246i) {
                    m30671R(iHub, sentryAndroidOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public final void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34248k = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required");
        m30669K(iHub, (SentryAndroidOptions) sentryOptions);
    }
}
