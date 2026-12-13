package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.BlockingFlushHint;
import io.sentry.hints.EventDropReason;
import io.sentry.hints.SessionEnd;
import io.sentry.hints.TransactionEnd;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.SentryId;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class UncaughtExceptionHandlerIntegration implements Integration, Thread.UncaughtExceptionHandler, Closeable {

    /* JADX INFO: renamed from: e */
    public Thread.UncaughtExceptionHandler f34101e;

    /* JADX INFO: renamed from: i */
    public IHub f34102i;

    /* JADX INFO: renamed from: j */
    public SentryOptions f34103j;

    /* JADX INFO: renamed from: k */
    public boolean f34104k;

    /* JADX INFO: renamed from: l */
    public final UncaughtExceptionHandler f34105l;

    /* JADX INFO: renamed from: io.sentry.UncaughtExceptionHandlerIntegration$a */
    public static class C8623a extends BlockingFlushHint implements SessionEnd, TransactionEnd {

        /* JADX INFO: renamed from: d */
        public final AtomicReference<SentryId> f34106d;

        public C8623a(long j10, ILogger iLogger) {
            super(j10, iLogger);
            this.f34106d = new AtomicReference<>();
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: f */
        public boolean mo30381f(SentryId sentryId) {
            SentryId sentryId2 = this.f34106d.get();
            return sentryId2 != null && sentryId2.equals(sentryId);
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: h */
        public void mo30382h(SentryId sentryId) {
            this.f34106d.set(sentryId);
        }
    }

    public UncaughtExceptionHandlerIntegration() {
        this(UncaughtExceptionHandler.a.m31553c());
    }

    /* JADX INFO: renamed from: f */
    public static Throwable m30380f(Thread thread, Throwable th) {
        Mechanism mechanism = new Mechanism();
        mechanism.m32100i(Boolean.FALSE);
        mechanism.m32101j("UncaughtExceptionHandler");
        return new ExceptionMechanismException(mechanism, th, thread);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this == this.f34105l.mo31552b()) {
            this.f34105l.mo31551a(this.f34101e);
            SentryOptions sentryOptions = this.f34103j;
            if (sentryOptions != null) {
                sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        SentryOptions sentryOptions = this.f34103j;
        if (sentryOptions == null || this.f34102i == null) {
            return;
        }
        sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "Uncaught exception received.", new Object[0]);
        try {
            C8623a c8623a = new C8623a(this.f34103j.getFlushTimeoutMillis(), this.f34103j.getLogger());
            SentryEvent sentryEvent = new SentryEvent(m30380f(thread, th));
            sentryEvent.m30589B0(SentryLevel.FATAL);
            if (this.f34102i.mo30207k() == null && sentryEvent.m32674G() != null) {
                c8623a.mo30382h(sentryEvent.m32674G());
            }
            Hint hintM32721e = HintUtils.m32721e(c8623a);
            boolean zEquals = this.f34102i.mo30219z(sentryEvent, hintM32721e).equals(SentryId.f35597i);
            EventDropReason eventDropReasonM32722f = HintUtils.m32722f(hintM32721e);
            if ((!zEquals || EventDropReason.MULTITHREADED_DEDUPLICATION.equals(eventDropReasonM32722f)) && !c8623a.mo30892e()) {
                this.f34103j.getLogger().mo30037c(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", sentryEvent.m32674G());
            }
        } catch (Throwable th2) {
            this.f34103j.getLogger().mo30036b(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        if (this.f34101e != null) {
            this.f34103j.getLogger().mo30037c(SentryLevel.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f34101e.uncaughtException(thread, th);
        } else if (this.f34103j.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        if (this.f34104k) {
            sentryOptions.getLogger().mo30037c(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f34104k = true;
        this.f34102i = (IHub) Objects.m32754c(iHub, "Hub is required");
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required");
        this.f34103j = sentryOptions2;
        ILogger logger = sentryOptions2.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f34103j.isEnableUncaughtExceptionHandler()));
        if (this.f34103j.isEnableUncaughtExceptionHandler()) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandlerMo31552b = this.f34105l.mo31552b();
            if (uncaughtExceptionHandlerMo31552b != null) {
                this.f34103j.getLogger().mo30037c(sentryLevel, "default UncaughtExceptionHandler class='" + uncaughtExceptionHandlerMo31552b.getClass().getName() + "'", new Object[0]);
                if (uncaughtExceptionHandlerMo31552b instanceof UncaughtExceptionHandlerIntegration) {
                    this.f34101e = ((UncaughtExceptionHandlerIntegration) uncaughtExceptionHandlerMo31552b).f34101e;
                } else {
                    this.f34101e = uncaughtExceptionHandlerMo31552b;
                }
            }
            this.f34105l.mo31551a(this);
            this.f34103j.getLogger().mo30037c(sentryLevel, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("UncaughtExceptionHandler");
        }
    }

    public UncaughtExceptionHandlerIntegration(UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f34104k = false;
        this.f34105l = (UncaughtExceptionHandler) Objects.m32754c(uncaughtExceptionHandler, "threadAdapter is required.");
    }
}
