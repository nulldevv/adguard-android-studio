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

/* JADX INFO: loaded from: classes2.dex */
public final class UncaughtExceptionHandlerIntegration implements Integration, Thread.UncaughtExceptionHandler, Closeable {

    /* JADX INFO: renamed from: e */
    public Thread.UncaughtExceptionHandler f14249e;

    /* JADX INFO: renamed from: i */
    public IHub f14250i;

    /* JADX INFO: renamed from: j */
    public SentryOptions f14251j;

    /* JADX INFO: renamed from: k */
    public boolean f14252k;

    /* JADX INFO: renamed from: l */
    public final UncaughtExceptionHandler f14253l;

    /* JADX INFO: renamed from: io.sentry.UncaughtExceptionHandlerIntegration$a */
    public static class C5708a extends BlockingFlushHint implements SessionEnd, TransactionEnd {

        /* JADX INFO: renamed from: d */
        public final AtomicReference<SentryId> f14254d;

        public C5708a(long j9, ILogger iLogger) {
            super(j9, iLogger);
            this.f14254d = new AtomicReference<>();
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: f */
        public boolean mo16201f(SentryId sentryId) {
            SentryId sentryId2 = this.f14254d.get();
            return sentryId2 != null && sentryId2.equals(sentryId);
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: h */
        public void mo16202h(SentryId sentryId) {
            this.f14254d.set(sentryId);
        }
    }

    public UncaughtExceptionHandlerIntegration() {
        this(UncaughtExceptionHandler.a.m17373c());
    }

    /* JADX INFO: renamed from: f */
    public static Throwable m16200f(Thread thread, Throwable th) {
        Mechanism mechanism = new Mechanism();
        mechanism.m17920i(Boolean.FALSE);
        mechanism.m17921j("UncaughtExceptionHandler");
        return new ExceptionMechanismException(mechanism, th, thread);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this == this.f14253l.mo17372b()) {
            this.f14253l.mo17371a(this.f14249e);
            SentryOptions sentryOptions = this.f14251j;
            if (sentryOptions != null) {
                sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        if (this.f14252k) {
            sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f14252k = true;
        this.f14250i = (IHub) Objects.m18574c(iHub, "Hub is required");
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required");
        this.f14251j = sentryOptions2;
        ILogger logger = sentryOptions2.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f14251j.isEnableUncaughtExceptionHandler()));
        if (this.f14251j.isEnableUncaughtExceptionHandler()) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandlerMo17372b = this.f14253l.mo17372b();
            if (uncaughtExceptionHandlerMo17372b != null) {
                this.f14251j.getLogger().mo15857c(sentryLevel, "default UncaughtExceptionHandler class='" + uncaughtExceptionHandlerMo17372b.getClass().getName() + "'", new Object[0]);
                if (uncaughtExceptionHandlerMo17372b instanceof UncaughtExceptionHandlerIntegration) {
                    this.f14249e = ((UncaughtExceptionHandlerIntegration) uncaughtExceptionHandlerMo17372b).f14249e;
                } else {
                    this.f14249e = uncaughtExceptionHandlerMo17372b;
                }
            }
            this.f14253l.mo17371a(this);
            this.f14251j.getLogger().mo15857c(sentryLevel, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("UncaughtExceptionHandler");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        SentryOptions sentryOptions = this.f14251j;
        if (sentryOptions == null || this.f14250i == null) {
            return;
        }
        sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "Uncaught exception received.", new Object[0]);
        try {
            C5708a c5708a = new C5708a(this.f14251j.getFlushTimeoutMillis(), this.f14251j.getLogger());
            SentryEvent sentryEvent = new SentryEvent(m16200f(thread, th));
            sentryEvent.m16409B0(SentryLevel.FATAL);
            if (this.f14250i.mo16027k() == null && sentryEvent.m18494G() != null) {
                c5708a.mo16202h(sentryEvent.m18494G());
            }
            Hint hintM18541e = HintUtils.m18541e(c5708a);
            boolean zEquals = this.f14250i.mo16039z(sentryEvent, hintM18541e).equals(SentryId.f15745i);
            EventDropReason eventDropReasonM18542f = HintUtils.m18542f(hintM18541e);
            if ((!zEquals || EventDropReason.MULTITHREADED_DEDUPLICATION.equals(eventDropReasonM18542f)) && !c5708a.mo16712e()) {
                this.f14251j.getLogger().mo15857c(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", sentryEvent.m18494G());
            }
        } catch (Throwable th2) {
            this.f14251j.getLogger().mo15856b(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        if (this.f14249e != null) {
            this.f14251j.getLogger().mo15857c(SentryLevel.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f14249e.uncaughtException(thread, th);
        } else if (this.f14251j.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }

    public UncaughtExceptionHandlerIntegration(UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f14252k = false;
        this.f14253l = (UncaughtExceptionHandler) Objects.m18574c(uncaughtExceptionHandler, "threadAdapter is required.");
    }
}
