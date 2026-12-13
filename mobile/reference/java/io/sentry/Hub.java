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
/* JADX INFO: loaded from: classes3.dex */
public final class Hub implements IHub, MetricsApi.a {

    /* JADX INFO: renamed from: e */
    public volatile SentryId f34018e;

    /* JADX INFO: renamed from: i */
    public final SentryOptions f34019i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f34020j;

    /* JADX INFO: renamed from: k */
    public final Stack f34021k;

    /* JADX INFO: renamed from: l */
    public final TracesSampler f34022l;

    /* JADX INFO: renamed from: m */
    public final Map<Throwable, Pair3<WeakReference<ISpan>, String>> f34023m;

    /* JADX INFO: renamed from: n */
    public final TransactionPerformanceCollector f34024n;

    /* JADX INFO: renamed from: o */
    public final MetricsApi f34025o;

    public Hub(SentryOptions sentryOptions) {
        this(sentryOptions, m30187E(sentryOptions));
    }

    /* JADX INFO: renamed from: E */
    public static Stack.a m30187E(SentryOptions sentryOptions) {
        m30190J(sentryOptions);
        return new Stack.a(sentryOptions, new SentryClient(sentryOptions), new Scope2(sentryOptions));
    }

    /* JADX INFO: renamed from: J */
    public static void m30190J(SentryOptions sentryOptions) {
        Objects.m32754c(sentryOptions, "SentryOptions is required.");
        if (sentryOptions.getDsn() == null || sentryOptions.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Hub requires a DSN to be instantiated. Considering using the NoOpHub if no DSN is available.");
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m30194A(SentryEvent sentryEvent) {
        Pair3<WeakReference<ISpan>, String> pair3;
        ISpan iSpan;
        if (!this.f34019i.isTracingEnabled() || sentryEvent.m32682O() == null || (pair3 = this.f34023m.get(ExceptionUtils.m32713a(sentryEvent.m32682O()))) == null) {
            return;
        }
        WeakReference<ISpan> weakReferenceM32755a = pair3.m32755a();
        if (sentryEvent.m32670C().m31984e() == null && weakReferenceM32755a != null && (iSpan = weakReferenceM32755a.get()) != null) {
            sentryEvent.m32670C().m31992m(iSpan.mo30130q());
        }
        String strM32756b = pair3.m32756b();
        if (sentryEvent.m30602v0() != null || strM32756b == null) {
            return;
        }
        sentryEvent.m30594G0(strM32756b);
    }

    /* JADX INFO: renamed from: B */
    public final IScope m30195B(IScope iScope, ScopeCallback scopeCallback) {
        if (scopeCallback != null) {
            try {
                IScope iScopeClone = iScope.clone();
                scopeCallback.mo30047a(iScopeClone);
                return iScopeClone;
            } catch (Throwable th) {
                this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return iScope;
    }

    /* JADX INFO: renamed from: C */
    public final SentryId m30196C(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryIdMo30488i = SentryId.f35597i;
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return sentryIdMo30488i;
        }
        if (sentryEvent == null) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "captureEvent called with null parameter.", new Object[0]);
            return sentryIdMo30488i;
        }
        try {
            m30194A(sentryEvent);
            Stack.a aVarM30347a = this.f34021k.m30347a();
            sentryIdMo30488i = aVarM30347a.m30349a().mo30488i(sentryEvent, m30195B(aVarM30347a.m30351c(), scopeCallback), hint);
            this.f34018e = sentryIdMo30488i;
            return sentryIdMo30488i;
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while capturing event with id: " + sentryEvent.m32674G(), th);
            return sentryIdMo30488i;
        }
    }

    /* JADX INFO: renamed from: D */
    public final SentryId m30197D(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryIdMo30488i = SentryId.f35597i;
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        } else if (th == null) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "captureException called with null parameter.", new Object[0]);
        } else {
            try {
                Stack.a aVarM30347a = this.f34021k.m30347a();
                SentryEvent sentryEvent = new SentryEvent(th);
                m30194A(sentryEvent);
                sentryIdMo30488i = aVarM30347a.m30349a().mo30488i(sentryEvent, m30195B(aVarM30347a.m30351c(), scopeCallback), hint);
            } catch (Throwable th2) {
                this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while capturing exception: " + th.getMessage(), th2);
            }
        }
        this.f34018e = sentryIdMo30488i;
        return sentryIdMo30488i;
    }

    /* JADX INFO: renamed from: F */
    public final ITransaction m30198F(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        final ITransaction iTransactionM30186y;
        Objects.m32754c(transactionContext, "transactionContext is required");
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            iTransactionM30186y = NoOpTransaction.m30186y();
        } else if (!this.f34019i.getInstrumenter().equals(transactionContext.m30563s())) {
            this.f34019i.getLogger().mo30037c(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", transactionContext.m30563s(), this.f34019i.getInstrumenter());
            iTransactionM30186y = NoOpTransaction.m30186y();
        } else if (this.f34019i.isTracingEnabled()) {
            TracesSamplingDecision tracesSamplingDecisionM30479b = this.f34022l.m30479b(new SamplingContext(transactionContext, transactionOptions.m30608e()));
            transactionContext.m30269n(tracesSamplingDecisionM30479b);
            SentryTracer sentryTracer = new SentryTracer(transactionContext, this, transactionOptions, this.f34024n);
            if (tracesSamplingDecisionM30479b.m30503d().booleanValue() && tracesSamplingDecisionM30479b.m30501b().booleanValue()) {
                ITransactionProfiler transactionProfiler = this.f34019i.getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.mo30229b(sentryTracer);
                } else if (transactionOptions.m30613j()) {
                    transactionProfiler.mo30229b(sentryTracer);
                }
            }
            iTransactionM30186y = sentryTracer;
        } else {
            this.f34019i.getLogger().mo30037c(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            iTransactionM30186y = NoOpTransaction.m30186y();
        }
        if (transactionOptions.m30614k()) {
            mo30213s(new ScopeCallback() { // from class: io.sentry.I
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    iScope.mo30409x(iTransactionM30186y);
                }
            });
        }
        return iTransactionM30186y;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m30199H(ISentryExecutorService iSentryExecutorService) {
        iSentryExecutorService.mo30157a(this.f34019i.getShutdownTimeoutMillis());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: b */
    public void mo30200b(boolean z9) {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (Integration integration : this.f34019i.getIntegrations()) {
                if (integration instanceof Closeable) {
                    try {
                        ((Closeable) integration).close();
                    } catch (IOException e10) {
                        this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Failed to close the integration {}.", integration, e10);
                    }
                }
            }
            mo30213s(new ScopeCallback() { // from class: io.sentry.G
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    iScope.clear();
                }
            });
            this.f34019i.getTransactionProfiler().close();
            this.f34019i.getTransactionPerformanceCollector().close();
            final ISentryExecutorService executorService = this.f34019i.getExecutorService();
            if (z9) {
                executorService.submit(new Runnable() { // from class: io.sentry.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34007e.m30199H(executorService);
                    }
                });
            } else {
                executorService.mo30157a(this.f34019i.getShutdownTimeoutMillis());
            }
            this.f34021k.m30347a().m30349a().mo30482b(z9);
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while closing the Hub.", th);
        }
        this.f34020j = false;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: d */
    public RateLimiter mo30201d() {
        return this.f34021k.m30347a().m30349a().mo30484d();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: e */
    public boolean mo30202e() {
        return this.f34021k.m30347a().m30349a().mo30485e();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: g */
    public void mo30203g(long j10) {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f34021k.m30347a().m30349a().mo30486g(j10);
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: h */
    public void mo30204h(Breadcrumb breadcrumb, Hint hint) {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (breadcrumb == null) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            this.f34021k.m30347a().m30351c().mo30393h(breadcrumb, hint);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: i */
    public ISpan mo30205i() {
        if (isEnabled()) {
            return this.f34021k.m30347a().m30351c().mo30394i();
        }
        this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IHub
    public boolean isEnabled() {
        return this.f34020j;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: j */
    public IHub clone() {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Disabled Hub cloned.", new Object[0]);
        }
        return new Hub(this.f34019i, new Stack(this.f34021k));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: k */
    public ITransaction mo30207k() {
        if (isEnabled()) {
            return this.f34021k.m30347a().m30351c().mo30396k();
        }
        this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: l */
    public void mo30208l(Breadcrumb breadcrumb) {
        mo30204h(breadcrumb, new Hint());
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: m */
    public SentryId mo30209m(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m32754c(sentryEnvelope, "SentryEnvelope is required.");
        SentryId sentryId = SentryId.f35597i;
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            SentryId sentryIdMo30489m = this.f34021k.m30347a().m30349a().mo30489m(sentryEnvelope, hint);
            return sentryIdMo30489m != null ? sentryIdMo30489m : sentryId;
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while capturing envelope.", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: n */
    public void mo30210n() {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        Stack.a aVarM30347a = this.f34021k.m30347a();
        Session sessionMo30399n = aVarM30347a.m30351c().mo30399n();
        if (sessionMo30399n != null) {
            aVarM30347a.m30349a().mo30481a(sessionMo30399n, HintUtils.m32721e(new SessionEndHint()));
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: p */
    public void mo30211p() {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        Stack.a aVarM30347a = this.f34021k.m30347a();
        Scope2.d dVarMo30401p = aVarM30347a.m30351c().mo30401p();
        if (dVarMo30401p == null) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        if (dVarMo30401p.m31714b() != null) {
            aVarM30347a.m30349a().mo30481a(dVarMo30401p.m31714b(), HintUtils.m32721e(new SessionEndHint()));
        }
        aVarM30347a.m30349a().mo30481a(dVarMo30401p.m31713a(), HintUtils.m32721e(new SessionStartHint()));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: q */
    public ITransaction mo30212q(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return m30198F(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: s */
    public void mo30213s(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            scopeCallback.mo30047a(this.f34021k.m30347a().m30351c());
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: t */
    public SentryId mo30214t(SentryReplayEvent sentryReplayEvent, Hint hint) {
        SentryId sentryId = SentryId.f35597i;
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            Stack.a aVarM30347a = this.f34021k.m30347a();
            return aVarM30347a.m30349a().mo30483c(sentryReplayEvent, aVarM30347a.m30351c(), hint);
        } catch (Throwable th) {
            this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while capturing replay", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: u */
    public void mo30215u(Throwable th, ISpan iSpan, String str) {
        Objects.m32754c(th, "throwable is required");
        Objects.m32754c(iSpan, "span is required");
        Objects.m32754c(str, "transactionName is required");
        Throwable thM32713a = ExceptionUtils.m32713a(th);
        if (this.f34023m.containsKey(thM32713a)) {
            return;
        }
        this.f34023m.put(thM32713a, new Pair3<>(new WeakReference(iSpan), str));
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: v */
    public SentryOptions mo30216v() {
        return this.f34021k.m30347a().m30350b();
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: x */
    public SentryId mo30217x(Throwable th, Hint hint) {
        return m30197D(th, hint, null);
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: y */
    public SentryId mo30218y(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        Objects.m32754c(sentryTransaction, "transaction is required");
        SentryId sentryId = SentryId.f35597i;
        if (!isEnabled()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (!sentryTransaction.m32288r0()) {
            this.f34019i.getLogger().mo30037c(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", sentryTransaction.m32674G());
            return sentryId;
        }
        if (Boolean.TRUE.equals(Boolean.valueOf(sentryTransaction.m32289s0()))) {
            try {
                Stack.a aVarM30347a = this.f34021k.m30347a();
                return aVarM30347a.m30349a().mo30487h(sentryTransaction, traceContext, aVarM30347a.m30351c(), hint, profilingTraceData);
            } catch (Throwable th) {
                this.f34019i.getLogger().mo30036b(SentryLevel.ERROR, "Error while capturing transaction with id: " + sentryTransaction.m32674G(), th);
                return sentryId;
            }
        }
        this.f34019i.getLogger().mo30037c(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", sentryTransaction.m32674G());
        if (this.f34019i.getBackpressureMonitor().mo31545a() > 0) {
            IClientReportRecorder clientReportRecorder = this.f34019i.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BACKPRESSURE;
            clientReportRecorder.mo31625a(discardReason, DataCategory.Transaction);
            this.f34019i.getClientReportRecorder().mo31627c(discardReason, DataCategory.Span, sentryTransaction.m32287q0().size() + 1);
            return sentryId;
        }
        IClientReportRecorder clientReportRecorder2 = this.f34019i.getClientReportRecorder();
        DiscardReason discardReason2 = DiscardReason.SAMPLE_RATE;
        clientReportRecorder2.mo31625a(discardReason2, DataCategory.Transaction);
        this.f34019i.getClientReportRecorder().mo31627c(discardReason2, DataCategory.Span, sentryTransaction.m32287q0().size() + 1);
        return sentryId;
    }

    @Override // io.sentry.IHub
    /* JADX INFO: renamed from: z */
    public SentryId mo30219z(SentryEvent sentryEvent, Hint hint) {
        return m30196C(sentryEvent, hint, null);
    }

    public Hub(SentryOptions sentryOptions, Stack stack) {
        this.f34023m = Collections.synchronizedMap(new WeakHashMap());
        m30190J(sentryOptions);
        this.f34019i = sentryOptions;
        this.f34022l = new TracesSampler(sentryOptions);
        this.f34021k = stack;
        this.f34018e = SentryId.f35597i;
        this.f34024n = sentryOptions.getTransactionPerformanceCollector();
        this.f34020j = true;
        this.f34025o = new MetricsApi(this);
    }

    public Hub(SentryOptions sentryOptions, Stack.a aVar) {
        this(sentryOptions, new Stack(sentryOptions.getLogger(), aVar));
    }
}
