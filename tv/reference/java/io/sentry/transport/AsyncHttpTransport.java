package io.sentry.transport;

import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class AsyncHttpTransport implements ITransport {

    /* JADX INFO: renamed from: e */
    public final QueuedThreadPoolExecutor f15947e;

    /* JADX INFO: renamed from: i */
    public final IEnvelopeCache f15948i;

    /* JADX INFO: renamed from: j */
    public final SentryOptions f15949j;

    /* JADX INFO: renamed from: k */
    public final RateLimiter f15950k;

    /* JADX INFO: renamed from: l */
    public final ITransportGate f15951l;

    /* JADX INFO: renamed from: m */
    public final HttpConnection f15952m;

    /* JADX INFO: renamed from: n */
    public volatile Runnable f15953n;

    /* JADX INFO: renamed from: io.sentry.transport.e$b */
    /* JADX INFO: compiled from: AsyncHttpTransport.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f15954e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryAsyncConnection-");
            int i9 = this.f15954e;
            this.f15954e = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.e$c */
    /* JADX INFO: compiled from: AsyncHttpTransport.java */
    public final class c implements Runnable {

        /* JADX INFO: renamed from: e */
        public final SentryEnvelope f15955e;

        /* JADX INFO: renamed from: i */
        public final Hint f15956i;

        /* JADX INFO: renamed from: j */
        public final IEnvelopeCache f15957j;

        /* JADX INFO: renamed from: k */
        public final TransportResult f15958k = TransportResult.m18384a();

        public c(SentryEnvelope sentryEnvelope, Hint hint, IEnvelopeCache iEnvelopeCache) {
            this.f15955e = (SentryEnvelope) Objects.m18574c(sentryEnvelope, "Envelope is required.");
            this.f15956i = hint;
            this.f15957j = (IEnvelopeCache) Objects.m18574c(iEnvelopeCache, "EnvelopeCache is required.");
        }

        /* JADX INFO: renamed from: j */
        public final TransportResult m18419j() {
            TransportResult transportResult = this.f15958k;
            this.f15955e.m15865b().m15891d(null);
            this.f15957j.mo16720S(this.f15955e, this.f15956i);
            HintUtils.m18551o(this.f15956i, DiskFlushNotification.class, new HintUtils.a() { // from class: io.sentry.transport.g
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f15962a.m18420k((DiskFlushNotification) obj);
                }
            });
            if (!AsyncHttpTransport.this.f15951l.mo16537a()) {
                HintUtils.m18552p(this.f15956i, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.k
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Retryable) obj).mo16711c(true);
                    }
                }, new HintUtils.b() { // from class: io.sentry.transport.l
                    @Override // io.sentry.util.HintUtils.b
                    /* JADX INFO: renamed from: a */
                    public final void mo18425a(Object obj, Class cls) {
                        this.f15967a.m18423p(obj, cls);
                    }
                });
                return transportResult;
            }
            final SentryEnvelope sentryEnvelopeMo17448d = AsyncHttpTransport.this.f15949j.getClientReportRecorder().mo17448d(this.f15955e);
            try {
                sentryEnvelopeMo17448d.m15865b().m15891d(DateUtils.m17638j(AsyncHttpTransport.this.f15949j.getDateProvider().now().mo17505j()));
                TransportResult transportResultM18436h = AsyncHttpTransport.this.f15952m.m18436h(sentryEnvelopeMo17448d);
                if (transportResultM18436h.mo18388d()) {
                    this.f15957j.mo17406o(this.f15955e);
                    return transportResultM18436h;
                }
                String str = "The transport failed to send the envelope with response code " + transportResultM18436h.mo18387c();
                AsyncHttpTransport.this.f15949j.getLogger().mo15857c(SentryLevel.ERROR, str, new Object[0]);
                if (transportResultM18436h.mo18387c() >= 400 && transportResultM18436h.mo18387c() != 429) {
                    HintUtils.m18550n(this.f15956i, Retryable.class, new HintUtils.c() { // from class: io.sentry.transport.h
                        @Override // io.sentry.util.HintUtils.c
                        public final void accept(Object obj) {
                            this.f15963a.m18421l(sentryEnvelopeMo17448d, obj);
                        }
                    });
                }
                throw new IllegalStateException(str);
            } catch (IOException e9) {
                HintUtils.m18552p(this.f15956i, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.i
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Retryable) obj).mo16711c(true);
                    }
                }, new HintUtils.b() { // from class: io.sentry.transport.j
                    @Override // io.sentry.util.HintUtils.b
                    /* JADX INFO: renamed from: a */
                    public final void mo18425a(Object obj, Class cls) {
                        this.f15965a.m18422n(sentryEnvelopeMo17448d, obj, cls);
                    }
                });
                throw new IllegalStateException("Sending the event failed.", e9);
            }
        }

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ void m18420k(DiskFlushNotification diskFlushNotification) {
            if (!diskFlushNotification.mo16201f(this.f15955e.m15865b().m15888a())) {
                AsyncHttpTransport.this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            } else {
                diskFlushNotification.mo17561b();
                AsyncHttpTransport.this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Disk flush envelope fired", new Object[0]);
            }
        }

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ void m18421l(SentryEnvelope sentryEnvelope, Object obj) {
            AsyncHttpTransport.this.f15949j.getClientReportRecorder().mo17446b(DiscardReason.NETWORK_ERROR, sentryEnvelope);
        }

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ void m18422n(SentryEnvelope sentryEnvelope, Object obj, Class cls) {
            LogUtils.m18565a(cls, obj, AsyncHttpTransport.this.f15949j.getLogger());
            AsyncHttpTransport.this.f15949j.getClientReportRecorder().mo17446b(DiscardReason.NETWORK_ERROR, sentryEnvelope);
        }

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ void m18423p(Object obj, Class cls) {
            LogUtils.m18565a(cls, obj, AsyncHttpTransport.this.f15949j.getLogger());
            AsyncHttpTransport.this.f15949j.getClientReportRecorder().mo17446b(DiscardReason.NETWORK_ERROR, this.f15955e);
        }

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ void m18424q(TransportResult transportResult, SubmissionResult submissionResult) {
            AsyncHttpTransport.this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(transportResult.mo18388d()));
            submissionResult.mo16710b(transportResult.mo18388d());
        }

        @Override // java.lang.Runnable
        public void run() {
            AsyncHttpTransport.this.f15953n = this;
            final TransportResult transportResultM18419j = this.f15958k;
            try {
                transportResultM18419j = m18419j();
                AsyncHttpTransport.this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Envelope flushed", new Object[0]);
                HintUtils.m18551o(this.f15956i, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.f
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f15960a.m18424q(transportResultM18419j, (SubmissionResult) obj);
                    }
                });
                AsyncHttpTransport.this.f15953n = null;
            } catch (Throwable th) {
                try {
                    AsyncHttpTransport.this.f15949j.getLogger().mo15855a(SentryLevel.ERROR, th, "Envelope submission failed", new Object[0]);
                    throw th;
                } catch (Throwable th2) {
                    HintUtils.m18551o(this.f15956i, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.f
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f15960a.m18424q(transportResultM18419j, (SubmissionResult) obj);
                        }
                    });
                    AsyncHttpTransport.this.f15953n = null;
                    throw th2;
                }
            }
        }
    }

    public AsyncHttpTransport(SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, RequestDetails requestDetails) {
        this(m18392S(sentryOptions.getMaxQueueSize(), sentryOptions.getEnvelopeDiskCache(), sentryOptions.getLogger(), sentryOptions.getDateProvider()), sentryOptions, rateLimiter, iTransportGate, new HttpConnection(sentryOptions, requestDetails, rateLimiter));
    }

    /* JADX INFO: renamed from: S */
    public static QueuedThreadPoolExecutor m18392S(int i9, final IEnvelopeCache iEnvelopeCache, final ILogger iLogger, SentryDateProvider sentryDateProvider) {
        return new QueuedThreadPoolExecutor(1, i9, new b(), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                AsyncHttpTransport.m18393T(iEnvelopeCache, iLogger, runnable, threadPoolExecutor);
            }
        }, iLogger, sentryDateProvider);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m18393T(IEnvelopeCache iEnvelopeCache, ILogger iLogger, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (runnable instanceof c) {
            c cVar = (c) runnable;
            if (!HintUtils.m18544h(cVar.f15956i, Cached.class)) {
                iEnvelopeCache.mo16720S(cVar.f15955e, cVar.f15956i);
            }
            m18400s0(cVar.f15956i, true);
            iLogger.mo15857c(SentryLevel.WARNING, "Envelope rejected", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static void m18400s0(Hint hint, final boolean z9) {
        HintUtils.m18551o(hint, SubmissionResult.class, new HintUtils.a() { // from class: io.sentry.transport.c
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((SubmissionResult) obj).mo16710b(false);
            }
        });
        HintUtils.m18551o(hint, Retryable.class, new HintUtils.a() { // from class: io.sentry.transport.d
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                ((Retryable) obj).mo16711c(z9);
            }
        });
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: Q */
    public void mo18402Q(SentryEnvelope sentryEnvelope, Hint hint) {
        IEnvelopeCache iEnvelopeCacheM18439a = this.f15948i;
        boolean z9 = false;
        if (HintUtils.m18544h(hint, Cached.class)) {
            iEnvelopeCacheM18439a = NoOpEnvelopeCache.m18439a();
            this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Captured Envelope is already cached", new Object[0]);
            z9 = true;
        }
        SentryEnvelope sentryEnvelopeM18452B = this.f15950k.m18452B(sentryEnvelope, hint);
        if (sentryEnvelopeM18452B == null) {
            if (z9) {
                this.f15948i.mo17406o(sentryEnvelope);
                return;
            }
            return;
        }
        if (HintUtils.m18544h(hint, UncaughtExceptionHandlerIntegration.C5708a.class)) {
            sentryEnvelopeM18452B = this.f15949j.getClientReportRecorder().mo17448d(sentryEnvelopeM18452B);
        }
        Future<?> futureSubmit = this.f15947e.submit(new c(sentryEnvelopeM18452B, hint, iEnvelopeCacheM18439a));
        if (futureSubmit == null || !futureSubmit.isCancelled()) {
            HintUtils.m18551o(hint, Enqueable.class, new HintUtils.a() { // from class: io.sentry.transport.b
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f15945a.m18407o0((Enqueable) obj);
                }
            });
        } else {
            this.f15949j.getClientReportRecorder().mo17446b(DiscardReason.QUEUE_OVERFLOW, sentryEnvelopeM18452B);
        }
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: b */
    public void mo18403b(boolean z9) {
        long flushTimeoutMillis;
        this.f15950k.close();
        this.f15947e.shutdown();
        this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Shutting down", new Object[0]);
        if (z9) {
            flushTimeoutMillis = 0;
        } else {
            try {
                flushTimeoutMillis = this.f15949j.getFlushTimeoutMillis();
            } catch (InterruptedException unused) {
                this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (this.f15947e.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
            return;
        }
        this.f15949j.getLogger().mo15857c(SentryLevel.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
        this.f15947e.shutdownNow();
        if (this.f15953n != null) {
            this.f15947e.getRejectedExecutionHandler().rejectedExecution(this.f15953n, this.f15947e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mo18403b(false);
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: d */
    public RateLimiter mo18404d() {
        return this.f15950k;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: e */
    public boolean mo18405e() {
        return (this.f15950k.m18456S() || this.f15947e.m18442f()) ? false : true;
    }

    @Override // io.sentry.transport.ITransport
    /* JADX INFO: renamed from: g */
    public void mo18406g(long j9) {
        this.f15947e.m18444m(j9);
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m18407o0(Enqueable enqueable) {
        enqueable.mo17562d();
        this.f15949j.getLogger().mo15857c(SentryLevel.DEBUG, "Envelope enqueued", new Object[0]);
    }

    public AsyncHttpTransport(QueuedThreadPoolExecutor queuedThreadPoolExecutor, SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, HttpConnection httpConnection) {
        this.f15953n = null;
        this.f15947e = (QueuedThreadPoolExecutor) Objects.m18574c(queuedThreadPoolExecutor, "executor is required");
        this.f15948i = (IEnvelopeCache) Objects.m18574c(sentryOptions.getEnvelopeDiskCache(), "envelopeCache is required");
        this.f15949j = (SentryOptions) Objects.m18574c(sentryOptions, "options is required");
        this.f15950k = (RateLimiter) Objects.m18574c(rateLimiter, "rateLimiter is required");
        this.f15951l = (ITransportGate) Objects.m18574c(iTransportGate, "transportGate is required");
        this.f15952m = (HttpConnection) Objects.m18574c(httpConnection, "httpConnection is required");
    }
}
