package io.sentry.transport;

import io.sentry.DateUtils2;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.RequestDetails;
import io.sentry.SentryDateProvider;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.Cached;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.Enqueable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import io.sentry.util.LogUtils;
import io.sentry.util.Objects;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.transport.e, reason: use source file name */
/* JADX INFO: compiled from: AsyncHttpTransport.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AsyncHttpTransport implements ITransport {

    /* JADX INFO: renamed from: e */
    public final QueuedThreadPoolExecutor f35799e;

    /* JADX INFO: renamed from: i */
    public final IEnvelopeCache f35800i;

    /* JADX INFO: renamed from: j */
    public final SentryOptions f35801j;

    /* JADX INFO: renamed from: k */
    public final RateLimiter f35802k;

    /* JADX INFO: renamed from: l */
    public final ITransportGate f35803l;

    /* JADX INFO: renamed from: m */
    public final HttpConnection f35804m;

    /* JADX INFO: renamed from: n */
    public volatile Runnable f35805n;

    /* JADX INFO: renamed from: io.sentry.transport.e$b */
    /* JADX INFO: compiled from: AsyncHttpTransport.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f35806e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryAsyncConnection-");
            int i10 = this.f35806e;
            this.f35806e = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.e$c */
    /* JADX INFO: compiled from: AsyncHttpTransport.java */
    public final class c implements Runnable {

        /* JADX INFO: renamed from: e */
        public final SentryEnvelope f35807e;

        /* JADX INFO: renamed from: i */
        public final Hint f35808i;

        /* JADX INFO: renamed from: j */
        public final IEnvelopeCache f35809j;

        /* JADX INFO: renamed from: k */
        public final TransportResult f35810k = TransportResult.m32564a();

        public c(SentryEnvelope sentryEnvelope, Hint hint, IEnvelopeCache iEnvelopeCache) {
            this.f35807e = (SentryEnvelope) Objects.m32754c(sentryEnvelope, "Envelope is required.");
            this.f35808i = hint;
            this.f35809j = (IEnvelopeCache) Objects.m32754c(iEnvelopeCache, "EnvelopeCache is required.");
        }

        /* JADX INFO: renamed from: j */
        public final TransportResult m32599j() {
            TransportResult transportResult = this.f35810k;
            this.f35807e.m30045b().m30071d(null);
            this.f35809j.mo30900R(this.f35807e, this.f35808i);
            HintUtils.m32731o(this.f35808i, DiskFlushNotification.class, new HintUtils.a() { // from class: io.sentry.transport.g
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f35814a.m32600k((DiskFlushNotification) obj);
                }
            });
            if (!AsyncHttpTransport.this.f35803l.mo30717a()) {
                HintUtils.m32732p(this.f35808i, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.k
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Retryable) obj).mo30891c(true);
                    }
                }, new HintUtils.b() { // from class: io.sentry.transport.l
                    @Override // io.sentry.util.HintUtils.b
                    /* JADX INFO: renamed from: a */
                    public final void mo32605a(Object obj, Class cls) {
                        this.f35819a.m32603p(obj, cls);
                    }
                });
                return transportResult;
            }
            final SentryEnvelope sentryEnvelopeMo31628d = AsyncHttpTransport.this.f35801j.getClientReportRecorder().mo31628d(this.f35807e);
            try {
                sentryEnvelopeMo31628d.m30045b().m30071d(DateUtils2.m31818j(AsyncHttpTransport.this.f35801j.getDateProvider().now().mo31685j()));
                TransportResult transportResultM32616h = AsyncHttpTransport.this.f35804m.m32616h(sentryEnvelopeMo31628d);
                if (transportResultM32616h.mo32568d()) {
                    this.f35809j.mo31586p(this.f35807e);
                    return transportResultM32616h;
                }
                String str = "The transport failed to send the envelope with response code " + transportResultM32616h.mo32567c();
                AsyncHttpTransport.this.f35801j.getLogger().mo30037c(SentryLevel.ERROR, str, new Object[0]);
                if (transportResultM32616h.mo32567c() >= 400 && transportResultM32616h.mo32567c() != 429) {
                    HintUtils.m32730n(this.f35808i, Retryable.class, new HintUtils.c() { // from class: io.sentry.transport.h
                        @Override // io.sentry.util.HintUtils.c
                        public final void accept(Object obj) {
                            this.f35815a.m32601l(sentryEnvelopeMo31628d, obj);
                        }
                    });
                }
                throw new IllegalStateException(str);
            } catch (IOException e10) {
                HintUtils.m32732p(this.f35808i, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.i
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Retryable) obj).mo30891c(true);
                    }
                }, new HintUtils.b() { // from class: io.sentry.transport.j
                    @Override // io.sentry.util.HintUtils.b
                    /* JADX INFO: renamed from: a */
                    public final void mo32605a(Object obj, Class cls) {
                        this.f35817a.m32602n(sentryEnvelopeMo31628d, obj, cls);
                    }
                });
                throw new IllegalStateException("Sending the event failed.", e10);
            }
        }

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ void m32600k(DiskFlushNotification diskFlushNotification) {
            if (!diskFlushNotification.mo30381f(this.f35807e.m30045b().m30068a())) {
                AsyncHttpTransport.this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            } else {
                diskFlushNotification.mo31741b();
                AsyncHttpTransport.this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Disk flush envelope fired", new Object[0]);
            }
        }

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ void m32601l(SentryEnvelope sentryEnvelope, Object obj) {
            AsyncHttpTransport.this.f35801j.getClientReportRecorder().mo31626b(DiscardReason.NETWORK_ERROR, sentryEnvelope);
        }

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ void m32602n(SentryEnvelope sentryEnvelope, Object obj, Class cls) {
            LogUtils.m32745a(cls, obj, AsyncHttpTransport.this.f35801j.getLogger());
            AsyncHttpTransport.this.f35801j.getClientReportRecorder().mo31626b(DiscardReason.NETWORK_ERROR, sentryEnvelope);
        }

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ void m32603p(Object obj, Class cls) {
            LogUtils.m32745a(cls, obj, AsyncHttpTransport.this.f35801j.getLogger());
            AsyncHttpTransport.this.f35801j.getClientReportRecorder().mo31626b(DiscardReason.NETWORK_ERROR, this.f35807e);
        }

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ void m32604q(TransportResult transportResult, SubmissionResult submissionResult) {
            AsyncHttpTransport.this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(transportResult.mo32568d()));
            submissionResult.mo30890b(transportResult.mo32568d());
        }

        @Override // java.lang.Runnable
        public void run() {
            AsyncHttpTransport.this.f35805n = this;
            final TransportResult transportResultM32599j = this.f35810k;
            try {
                transportResultM32599j = m32599j();
                AsyncHttpTransport.this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Envelope flushed", new Object[0]);
                HintUtils.m32731o(this.f35808i, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.f
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f35812a.m32604q(transportResultM32599j, (SubmissionResult) obj);
                    }
                });
                AsyncHttpTransport.this.f35805n = null;
            } catch (Throwable th) {
                try {
                    AsyncHttpTransport.this.f35801j.getLogger().mo30035a(SentryLevel.ERROR, th, "Envelope submission failed", new Object[0]);
                    throw th;
                } catch (Throwable th2) {
                    HintUtils.m32731o(this.f35808i, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.f
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f35812a.m32604q(transportResultM32599j, (SubmissionResult) obj);
                        }
                    });
                    AsyncHttpTransport.this.f35805n = null;
                    throw th2;
                }
            }
        }
    }

    public AsyncHttpTransport(SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, RequestDetails requestDetails) {
        this(m32572R(sentryOptions.getMaxQueueSize(), sentryOptions.getEnvelopeDiskCache(), sentryOptions.getLogger(), sentryOptions.getDateProvider()), sentryOptions, rateLimiter, iTransportGate, new HttpConnection(sentryOptions, requestDetails, rateLimiter));
    }

    /* JADX INFO: renamed from: R */
    public static QueuedThreadPoolExecutor m32572R(int i10, final IEnvelopeCache iEnvelopeCache, final ILogger iLogger, SentryDateProvider sentryDateProvider) {
        return new QueuedThreadPoolExecutor(1, i10, new b(), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                AsyncHttpTransport.m32573X(iEnvelopeCache, iLogger, runnable, threadPoolExecutor);
            }
        }, iLogger, sentryDateProvider);
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ void m32573X(IEnvelopeCache iEnvelopeCache, ILogger iLogger, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (runnable instanceof c) {
            c cVar = (c) runnable;
            if (!HintUtils.m32724h(cVar.f35808i, Cached.class)) {
                iEnvelopeCache.mo30900R(cVar.f35807e, cVar.f35808i);
            }
            m32580s0(cVar.f35808i, true);
            iLogger.mo30037c(SentryLevel.WARNING, "Envelope rejected", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static void m32580s0(Hint hint, final boolean z9) {
        HintUtils.m32731o(hint, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.c
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((SubmissionResult) obj).mo30890b(false);
            }
        });
        HintUtils.m32731o(hint, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.d
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((Retryable) obj).mo30891c(z9);
            }
        });
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: Q */
    public void mo32582Q(SentryEnvelope sentryEnvelope, Hint hint) {
        IEnvelopeCache iEnvelopeCacheM32619a = this.f35800i;
        boolean z9 = false;
        if (HintUtils.m32724h(hint, Cached.class)) {
            iEnvelopeCacheM32619a = NoOpEnvelopeCache.m32619a();
            this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Captured Envelope is already cached", new Object[0]);
            z9 = true;
        }
        SentryEnvelope sentryEnvelopeM32631D = this.f35802k.m32631D(sentryEnvelope, hint);
        if (sentryEnvelopeM32631D == null) {
            if (z9) {
                this.f35800i.mo31586p(sentryEnvelope);
                return;
            }
            return;
        }
        if (HintUtils.m32724h(hint, UncaughtExceptionHandlerIntegration.C8623a.class)) {
            sentryEnvelopeM32631D = this.f35801j.getClientReportRecorder().mo31628d(sentryEnvelopeM32631D);
        }
        Future<?> futureSubmit = this.f35799e.submit(new c(sentryEnvelopeM32631D, hint, iEnvelopeCacheM32619a));
        if (futureSubmit == null || !futureSubmit.isCancelled()) {
            HintUtils.m32731o(hint, Enqueable.class, new HintUtils.a() { // from class: io.sentry.transport.b
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f35797a.m32587p0((Enqueable) obj);
                }
            });
        } else {
            this.f35801j.getClientReportRecorder().mo31626b(DiscardReason.QUEUE_OVERFLOW, sentryEnvelopeM32631D);
        }
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: b */
    public void mo32583b(boolean z9) {
        long flushTimeoutMillis;
        this.f35802k.close();
        this.f35799e.shutdown();
        this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Shutting down", new Object[0]);
        if (z9) {
            flushTimeoutMillis = 0;
        } else {
            try {
                flushTimeoutMillis = this.f35801j.getFlushTimeoutMillis();
            } catch (InterruptedException unused) {
                this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (this.f35799e.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
            return;
        }
        this.f35801j.getLogger().mo30037c(SentryLevel.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
        this.f35799e.shutdownNow();
        if (this.f35805n != null) {
            this.f35799e.getRejectedExecutionHandler().rejectedExecution(this.f35805n, this.f35799e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mo32583b(false);
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: d */
    public RateLimiter mo32584d() {
        return this.f35802k;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: e */
    public boolean mo32585e() {
        return (this.f35802k.m32636R() || this.f35799e.m32622f()) ? false : true;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: g */
    public void mo32586g(long j10) {
        this.f35799e.m32624n(j10);
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m32587p0(Enqueable enqueable) {
        enqueable.mo31742d();
        this.f35801j.getLogger().mo30037c(SentryLevel.DEBUG, "Envelope enqueued", new Object[0]);
    }

    public AsyncHttpTransport(QueuedThreadPoolExecutor queuedThreadPoolExecutor, SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, HttpConnection httpConnection) {
        this.f35805n = null;
        this.f35799e = (QueuedThreadPoolExecutor) Objects.m32754c(queuedThreadPoolExecutor, "executor is required");
        this.f35800i = (IEnvelopeCache) Objects.m32754c(sentryOptions.getEnvelopeDiskCache(), "envelopeCache is required");
        this.f35801j = (SentryOptions) Objects.m32754c(sentryOptions, "options is required");
        this.f35802k = (RateLimiter) Objects.m32754c(rateLimiter, "rateLimiter is required");
        this.f35803l = (ITransportGate) Objects.m32754c(iTransportGate, "transportGate is required");
        this.f35804m = (HttpConnection) Objects.m32754c(httpConnection, "httpConnection is required");
    }
}
