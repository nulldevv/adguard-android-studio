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

/* JADX INFO: loaded from: classes2.dex */
public final class AnrIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: l */
    @SuppressLint({"StaticFieldLeak"})
    public static ANRWatchDog f14391l;

    /* JADX INFO: renamed from: m */
    public static final Object f14392m = new Object();

    /* JADX INFO: renamed from: e */
    public final Context f14393e;

    /* JADX INFO: renamed from: i */
    public boolean f14394i = false;

    /* JADX INFO: renamed from: j */
    public final Object f14395j = new Object();

    /* JADX INFO: renamed from: k */
    public SentryOptions f14396k;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrIntegration$a */
    public static final class C5736a implements AbnormalExit, TransactionEnd {

        /* JADX INFO: renamed from: a */
        public final boolean f14397a;

        public C5736a(boolean z9) {
            this.f14397a = z9;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: c */
        public Long mo16494c() {
            return null;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: d */
        public boolean mo16495d() {
            return true;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: g */
        public String mo16496g() {
            return this.f14397a ? "anr_background" : "anr_foreground";
        }
    }

    public AnrIntegration(Context context) {
        this.f14393e = ContextUtils2.m16644a(context);
    }

    /* JADX INFO: renamed from: J */
    public final void m16489J(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            IntegrationUtils.m18558a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14478e.m16493o(iHub, sentryAndroidOptions);
                    }
                });
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void m16488B(IHub iHub, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
        boolean zEquals = Boolean.TRUE.equals(AppState.m16607a().m16608b());
        SentryEvent sentryEvent = new SentryEvent(m16492m(zEquals, sentryAndroidOptions, applicationNotResponding));
        sentryEvent.m16409B0(SentryLevel.ERROR);
        iHub.mo16039z(sentryEvent, HintUtils.m18541e(new C5736a(zEquals)));
    }

    /* JADX INFO: renamed from: S */
    public final void m16491S(final IHub iHub, final SentryAndroidOptions sentryAndroidOptions) {
        synchronized (f14392m) {
            try {
                if (f14391l == null) {
                    ILogger logger = sentryAndroidOptions.getLogger();
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    logger.mo15857c(sentryLevel, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                    ANRWatchDog aNRWatchDog = new ANRWatchDog(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new ANRWatchDog.a() { // from class: io.sentry.android.core.G
                        @Override // io.sentry.android.core.ANRWatchDog.a
                        /* JADX INFO: renamed from: a */
                        public final void mo16544a(ApplicationNotResponding applicationNotResponding) {
                            this.f14481a.m16488B(iHub, sentryAndroidOptions, applicationNotResponding);
                        }
                    }, sentryAndroidOptions.getLogger(), this.f14393e);
                    f14391l = aNRWatchDog;
                    aNRWatchDog.start();
                    sentryAndroidOptions.getLogger().mo15857c(sentryLevel, "AnrIntegration installed.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14395j) {
            this.f14394i = true;
        }
        synchronized (f14392m) {
            try {
                ANRWatchDog aNRWatchDog = f14391l;
                if (aNRWatchDog != null) {
                    aNRWatchDog.interrupt();
                    f14391l = null;
                    SentryOptions sentryOptions = this.f14396k;
                    if (sentryOptions != null) {
                        sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final Throwable m16492m(boolean z9, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
        if (z9) {
            str = "Background " + str;
        }
        ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(str, applicationNotResponding.m16517a());
        Mechanism mechanism = new Mechanism();
        mechanism.m17921j("ANR");
        return new ExceptionMechanismException(mechanism, applicationNotResponding2, applicationNotResponding2.m16517a(), true);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m16493o(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
        synchronized (this.f14395j) {
            try {
                if (!this.f14394i) {
                    m16491S(iHub, sentryAndroidOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public final void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14396k = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required");
        m16489J(iHub, (SentryAndroidOptions) sentryOptions);
    }
}
