package io.sentry;

import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.hints.SessionEndHint;
import io.sentry.hints.SessionStartHint;
import io.sentry.metrics.MetricsApi;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;
import io.sentry.util.ExceptionUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import io.sentry.util.Pair3;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.sentry.J, reason: use source file name */
/* JADX INFO: compiled from: Hub.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Hub implements IHub, MetricsApi.a {

    /* JADX INFO: renamed from: e */
    public volatile SentryId f14166e;

    /* JADX INFO: renamed from: i */
    public final SentryOptions f14167i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f14168j;

    /* JADX INFO: renamed from: k */
    public final Stack f14169k;

    /* JADX INFO: renamed from: l */
    public final TracesSampler f14170l;

    /* JADX INFO: renamed from: m */
    public final Map<Throwable, Pair3<WeakReference<ISpan>, String>> f14171m;

    /* JADX INFO: renamed from: n */
    public final TransactionPerformanceCollector f14172n;

    /* JADX INFO: renamed from: o */
    public final MetricsApi f14173o;

    public Hub(SentryOptions sentryOptions) {
        this(sentryOptions, m16007E(sentryOptions));
    }

    /* JADX INFO: renamed from: E */
    public static Stack.a m16007E(SentryOptions sentryOptions) {
        m16010J(sentryOptions);
        return new Stack.a(sentryOptions, new SentryClient(sentryOptions), new Scope2(sentryOptions));
    }

    /* JADX INFO: renamed from: J */
    public static void m16010J(SentryOptions sentryOptions) {
        Objects.m18574c(sentryOptions, "SentryOptions is required.");
        if (sentryOptions.getDsn() == null || sentryOptions.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Hub requires a DSN to be instantiated. Considering using the NoOpHub if no DSN is available.");
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m16014A(SentryEvent sentryEvent) {
        Pair3<WeakReference<ISpan>, String> pair3;
        ISpan iSpan;
        if (!this.f14167i.isTracingEnabled() || sentryEvent.m18502O() == null || (pair3 = this.f14171m.get(ExceptionUtils.m18533a(sentryEvent.m18502O()))) == null) {
            return;
        }
        WeakReference<ISpan> weakReferenceM18575a = pair3.m18575a();
        if (sentryEvent.m18490C().m17804e() == null && weakReferenceM18575a != null && (iSpan = weakReferenceM18575a.get()) != null) {
            sentryEvent.m18490C().m17812m(iSpan.mo15950q());
        }
        String strM18576b = pair3.m18576b();
        if (sentryEvent.m16422v0() != null || strM18576b == null) {
            return;
        }
        sentryEvent.m16414G0(strM18576b);
    }

    /* JADX INFO: renamed from: B */
    public final IScope m16015B(IScope iScope, ScopeCallback scopeCallback) {
        if (scopeCallback != null) {
            try {
                IScope iScopeClone = iScope.clone();
                scopeCallback.mo15867a(iScopeClone);
                return iScopeClone;
            } catch (Throwable th) {
                this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return iScope;
    }

    /* JADX INFO: renamed from: C */
    public final SentryId m16016C(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryIdMo16308i = SentryId.f15745i;
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return sentryIdMo16308i;
        }
        if (sentryEvent == null) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "captureEvent called with null parameter.", new Object[0]);
            return sentryIdMo16308i;
        }
        try {
            m16014A(sentryEvent);
            Stack.a aVarM16167a = this.f14169k.m16167a();
            sentryIdMo16308i = aVarM16167a.m16169a().mo16308i(sentryEvent, m16015B(aVarM16167a.m16171c(), scopeCallback), hint);
            this.f14166e = sentryIdMo16308i;
            return sentryIdMo16308i;
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while capturing event with id: " + sentryEvent.m18494G(), th);
            return sentryIdMo16308i;
        }
    }

    /* JADX INFO: renamed from: D */
    public final SentryId m16017D(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryIdMo16308i = SentryId.f15745i;
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        } else if (th == null) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "captureException called with null parameter.", new Object[0]);
        } else {
            try {
                Stack.a aVarM16167a = this.f14169k.m16167a();
                SentryEvent sentryEvent = new SentryEvent(th);
                m16014A(sentryEvent);
                sentryIdMo16308i = aVarM16167a.m16169a().mo16308i(sentryEvent, m16015B(aVarM16167a.m16171c(), scopeCallback), hint);
            } catch (Throwable th2) {
                this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while capturing exception: " + th.getMessage(), th2);
            }
        }
        this.f14166e = sentryIdMo16308i;
        return sentryIdMo16308i;
    }

    /* JADX INFO: renamed from: F */
    public final ITransaction m16018F(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        final ITransaction iTransactionM16006y;
        Objects.m18574c(transactionContext, "transactionContext is required");
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            iTransactionM16006y = NoOpTransaction.m16006y();
        } else if (!this.f14167i.getInstrumenter().equals(transactionContext.m16383s())) {
            this.f14167i.getLogger().mo15857c(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", transactionContext.m16383s(), this.f14167i.getInstrumenter());
            iTransactionM16006y = NoOpTransaction.m16006y();
        } else if (this.f14167i.isTracingEnabled()) {
            TracesSamplingDecision tracesSamplingDecisionM16299b = this.f14170l.m16299b(new SamplingContext(transactionContext, transactionOptions.m16428e()));
            transactionContext.m16089n(tracesSamplingDecisionM16299b);
            SentryTracer sentryTracer = new SentryTracer(transactionContext, this, transactionOptions, this.f14172n);
            if (tracesSamplingDecisionM16299b.m16323d().booleanValue() && tracesSamplingDecisionM16299b.m16321b().booleanValue()) {
                ITransactionProfiler transactionProfiler = this.f14167i.getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.mo16049b(sentryTracer);
                } else if (transactionOptions.m16433j()) {
                    transactionProfiler.mo16049b(sentryTracer);
                }
            }
            iTransactionM16006y = sentryTracer;
        } else {
            this.f14167i.getLogger().mo15857c(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            iTransactionM16006y = NoOpTransaction.m16006y();
        }
        if (transactionOptions.m16434k()) {
            mo16033s(new ScopeCallback() { // from class: io.sentry.I
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    iScope.mo16229x(iTransactionM16006y);
                }
            });
        }
        return iTransactionM16006y;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m16019H(ISentryExecutorService iSentryExecutorService) {
        iSentryExecutorService.mo15977a(this.f14167i.getShutdownTimeoutMillis());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo16020b(boolean z9) {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (Integration integration : this.f14167i.getIntegrations()) {
                if (integration instanceof Closeable) {
                    try {
                        ((Closeable) integration).close();
                    } catch (IOException e9) {
                        this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Failed to close the integration {}.", integration, e9);
                    }
                }
            }
            mo16033s(new ScopeCallback() { // from class: io.sentry.G
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    iScope.clear();
                }
            });
            this.f14167i.getTransactionProfiler().close();
            this.f14167i.getTransactionPerformanceCollector().close();
            final ISentryExecutorService executorService = this.f14167i.getExecutorService();
            if (z9) {
                executorService.submit(new Runnable() { // from class: io.sentry.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14155e.m16019H(executorService);
                    }
                });
            } else {
                executorService.mo15977a(this.f14167i.getShutdownTimeoutMillis());
            }
            this.f14169k.m16167a().m16169a().mo16302b(z9);
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while closing the Hub.", th);
        }
        this.f14168j = false;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo16021d() {
        return this.f14169k.m16167a().m16169a().mo16304d();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo16022e() {
        return this.f14169k.m16167a().m16169a().mo16305e();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo16023g(long j9) {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f14169k.m16167a().m16169a().mo16306g(j9);
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo16024h(Breadcrumb breadcrumb, Hint hint) {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (breadcrumb == null) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            this.f14169k.m16167a().m16171c().mo16213h(breadcrumb, hint);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo16025i() {
        if (isEnabled()) {
            return this.f14169k.m16167a().m16171c().mo16214i();
        }
        this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return this.f14168j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j */
    public IHub clone() {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Disabled Hub cloned.", new Object[0]);
        }
        return new Hub(this.f14167i, new Stack(this.f14169k));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo16027k() {
        if (isEnabled()) {
            return this.f14169k.m16167a().m16171c().mo16216k();
        }
        this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo16028l(Breadcrumb breadcrumb) {
        mo16024h(breadcrumb, new Hint());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo16029m(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m18574c(sentryEnvelope, "SentryEnvelope is required.");
        SentryId sentryId = SentryId.f15745i;
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            SentryId sentryIdMo16309m = this.f14169k.m16167a().m16169a().mo16309m(sentryEnvelope, hint);
            return sentryIdMo16309m != null ? sentryIdMo16309m : sentryId;
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while capturing envelope.", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo16030n() {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        Stack.a aVarM16167a = this.f14169k.m16167a();
        Session sessionMo16219n = aVarM16167a.m16171c().mo16219n();
        if (sessionMo16219n != null) {
            aVarM16167a.m16169a().mo16301a(sessionMo16219n, HintUtils.m18541e(new SessionEndHint()));
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo16031p() {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        Stack.a aVarM16167a = this.f14169k.m16167a();
        Scope2.d dVarMo16221p = aVarM16167a.m16171c().mo16221p();
        if (dVarMo16221p == null) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        if (dVarMo16221p.m17534b() != null) {
            aVarM16167a.m16169a().mo16301a(dVarMo16221p.m17534b(), HintUtils.m18541e(new SessionEndHint()));
        }
        aVarM16167a.m16169a().mo16301a(dVarMo16221p.m17533a(), HintUtils.m18541e(new SessionStartHint()));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo16032q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return m16018F(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo16033s(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            scopeCallback.mo15867a(this.f14169k.m16167a().m16171c());
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo16034t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        SentryId sentryId = SentryId.f15745i;
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            Stack.a aVarM16167a = this.f14169k.m16167a();
            return aVarM16167a.m16169a().mo16303c(sentryReplayEvent, aVarM16167a.m16171c(), hint);
        } catch (Throwable th) {
            this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while capturing replay", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo16035u(Throwable th, ISpan iSpan, String str) {
        Objects.m18574c(th, "throwable is required");
        Objects.m18574c(iSpan, "span is required");
        Objects.m18574c(str, "transactionName is required");
        Throwable thM18533a = ExceptionUtils.m18533a(th);
        if (this.f14171m.containsKey(thM18533a)) {
            return;
        }
        this.f14171m.put(thM18533a, new Pair3<>(new WeakReference(iSpan), str));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo16036v() {
        return this.f14169k.m16167a().m16170b();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo16037x(Throwable th, Hint hint) {
        return m16017D(th, hint, null);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo16038y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        Objects.m18574c(sentryTransaction, "transaction is required");
        SentryId sentryId = SentryId.f15745i;
        if (!isEnabled()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (!sentryTransaction.m18108r0()) {
            this.f14167i.getLogger().mo15857c(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", sentryTransaction.m18494G());
            return sentryId;
        }
        if (Boolean.TRUE.equals(Boolean.valueOf(sentryTransaction.m18109s0()))) {
            try {
                Stack.a aVarM16167a = this.f14169k.m16167a();
                return aVarM16167a.m16169a().mo16307h(sentryTransaction, traceContext, aVarM16167a.m16171c(), hint, profilingTraceData);
            } catch (Throwable th) {
                this.f14167i.getLogger().mo15856b(SentryLevel.ERROR, "Error while capturing transaction with id: " + sentryTransaction.m18494G(), th);
                return sentryId;
            }
        }
        this.f14167i.getLogger().mo15857c(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", sentryTransaction.m18494G());
        if (this.f14167i.getBackpressureMonitor().mo17365a() > 0) {
            IClientReportRecorder clientReportRecorder = this.f14167i.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BACKPRESSURE;
            clientReportRecorder.mo17445a(discardReason, DataCategory.Transaction);
            this.f14167i.getClientReportRecorder().mo17447c(discardReason, DataCategory.Span, sentryTransaction.m18107q0().size() + 1);
            return sentryId;
        }
        IClientReportRecorder clientReportRecorder2 = this.f14167i.getClientReportRecorder();
        DiscardReason discardReason2 = DiscardReason.SAMPLE_RATE;
        clientReportRecorder2.mo17445a(discardReason2, DataCategory.Transaction);
        this.f14167i.getClientReportRecorder().mo17447c(discardReason2, DataCategory.Span, sentryTransaction.m18107q0().size() + 1);
        return sentryId;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo16039z(SentryEvent sentryEvent, Hint hint) {
        return m16016C(sentryEvent, hint, null);
    }

    public Hub(SentryOptions sentryOptions, Stack stack) {
        this.f14171m = Collections.synchronizedMap(new WeakHashMap());
        m16010J(sentryOptions);
        this.f14167i = sentryOptions;
        this.f14170l = new TracesSampler(sentryOptions);
        this.f14169k = stack;
        this.f14166e = SentryId.f15745i;
        this.f14172n = sentryOptions.getTransactionPerformanceCollector();
        this.f14168j = true;
        this.f14173o = new MetricsApi(this);
    }

    public Hub(SentryOptions sentryOptions, Stack.a aVar) {
        this(sentryOptions, new Stack(sentryOptions.getLogger(), aVar));
    }
}
