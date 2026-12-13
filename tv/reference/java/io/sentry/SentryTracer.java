package io.sentry;

import io.sentry.metrics.LocalMetricsAggregator;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.sentry.D2, reason: use source file name */
/* JADX INFO: compiled from: SentryTracer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryTracer implements ITransaction {

    /* JADX INFO: renamed from: b */
    public final Span2 f14095b;

    /* JADX INFO: renamed from: d */
    public final IHub f14097d;

    /* JADX INFO: renamed from: e */
    public String f14098e;

    /* JADX INFO: renamed from: g */
    public volatile TimerTask f14100g;

    /* JADX INFO: renamed from: h */
    public volatile TimerTask f14101h;

    /* JADX INFO: renamed from: i */
    public volatile Timer f14102i;

    /* JADX INFO: renamed from: m */
    public final Baggage f14106m;

    /* JADX INFO: renamed from: n */
    public TransactionNameSource f14107n;

    /* JADX INFO: renamed from: o */
    public final Instrumenter f14108o;

    /* JADX INFO: renamed from: q */
    public final TransactionPerformanceCollector f14110q;

    /* JADX INFO: renamed from: r */
    public final TransactionOptions f14111r;

    /* JADX INFO: renamed from: a */
    public final SentryId f14094a = new SentryId();

    /* JADX INFO: renamed from: c */
    public final List<Span2> f14096c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public c f14099f = c.f14114c;

    /* JADX INFO: renamed from: j */
    public final Object f14103j = new Object();

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f14104k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f14105l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final Contexts f14109p = new Contexts();

    /* JADX INFO: renamed from: io.sentry.D2$a */
    /* JADX INFO: compiled from: SentryTracer.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SentryTracer.this.m15927b0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.D2$b */
    /* JADX INFO: compiled from: SentryTracer.java */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SentryTracer.this.m15925a0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.D2$c */
    /* JADX INFO: compiled from: SentryTracer.java */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f14114c = m15961d();

        /* JADX INFO: renamed from: a */
        public final boolean f14115a;

        /* JADX INFO: renamed from: b */
        public final SpanStatus f14116b;

        public c(boolean z9, SpanStatus spanStatus) {
            this.f14115a = z9;
            this.f14116b = spanStatus;
        }

        /* JADX INFO: renamed from: c */
        public static c m15960c(SpanStatus spanStatus) {
            return new c(true, spanStatus);
        }

        /* JADX INFO: renamed from: d */
        public static c m15961d() {
            return new c(false, null);
        }
    }

    public SentryTracer(TransactionContext transactionContext, IHub iHub, TransactionOptions transactionOptions, TransactionPerformanceCollector transactionPerformanceCollector) {
        this.f14102i = null;
        Objects.m18574c(transactionContext, "context is required");
        Objects.m18574c(iHub, "hub is required");
        this.f14095b = new Span2(transactionContext, this, iHub, transactionOptions.m16431h(), transactionOptions);
        this.f14098e = transactionContext.m16384t();
        this.f14108o = transactionContext.m16383s();
        this.f14097d = iHub;
        this.f14110q = transactionPerformanceCollector;
        this.f14107n = transactionContext.m16386v();
        this.f14111r = transactionOptions;
        if (transactionContext.m16382r() != null) {
            this.f14106m = transactionContext.m16382r();
        } else {
            this.f14106m = new Baggage(iHub.mo16036v().getLogger());
        }
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo16044d(this);
        }
        if (transactionOptions.m16430g() == null && transactionOptions.m16429f() == null) {
            return;
        }
        this.f14102i = new Timer(true);
        m15929c0();
        mo15949p();
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ void m15901Z(AtomicReference atomicReference, AtomicReference atomicReference2, IScope iScope) {
        atomicReference.set(iScope.mo16231z());
        atomicReference2.set(iScope.mo16217l());
    }

    /* JADX INFO: renamed from: F */
    public final void m15904F() {
        synchronized (this.f14103j) {
            try {
                if (this.f14101h != null) {
                    this.f14101h.cancel();
                    this.f14105l.set(false);
                    this.f14101h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m15905G() {
        synchronized (this.f14103j) {
            try {
                if (this.f14100g != null) {
                    this.f14100g.cancel();
                    this.f14104k.set(false);
                    this.f14100g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final ISpan m15906H(SpanId spanId, String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        if (this.f14095b.mo15930d()) {
            return NoOpSpan.m16005y();
        }
        if (!this.f14108o.equals(instrumenter)) {
            return NoOpSpan.m16005y();
        }
        if (this.f14096c.size() >= this.f14097d.mo16036v().getMaxSpans()) {
            this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
            return NoOpSpan.m16005y();
        }
        Objects.m18574c(spanId, "parentSpanId is required");
        Objects.m18574c(str, "operation is required");
        m15905G();
        Span2 span2 = new Span2(this.f14095b.m16062K(), spanId, this, str, this.f14097d, sentryDate, spanOptions, new SpanFinishedCallback() { // from class: io.sentry.A2
            @Override // io.sentry.SpanFinishedCallback
            /* JADX INFO: renamed from: a */
            public final void mo15859a(Span2 span3) {
                this.f14065a.m15920V(span3);
            }
        });
        span2.mo15946m(str2);
        span2.mo15928c("thread.id", String.valueOf(Thread.currentThread().getId()));
        span2.mo15928c("thread.name", this.f14097d.mo16036v().getMainThreadChecker().mo16812a() ? "main" : Thread.currentThread().getName());
        this.f14096c.add(span2);
        TransactionPerformanceCollector transactionPerformanceCollector = this.f14110q;
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo16042b(span2);
        }
        return span2;
    }

    /* JADX INFO: renamed from: I */
    public final ISpan m15907I(SpanId spanId, String str, String str2, SpanOptions spanOptions) {
        return m15906H(spanId, str, str2, null, Instrumenter.SENTRY, spanOptions);
    }

    /* JADX INFO: renamed from: J */
    public final ISpan m15908J(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        if (this.f14095b.mo15930d()) {
            return NoOpSpan.m16005y();
        }
        if (!this.f14108o.equals(instrumenter)) {
            return NoOpSpan.m16005y();
        }
        if (this.f14096c.size() < this.f14097d.mo16036v().getMaxSpans()) {
            return this.f14095b.m16066P(str, str2, sentryDate, instrumenter, spanOptions);
        }
        this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return NoOpSpan.m16005y();
    }

    /* JADX INFO: renamed from: K */
    public void m15909K(SpanStatus spanStatus, SentryDate sentryDate, boolean z9, Hint hint) {
        SentryDate sentryDateMo15952s = this.f14095b.mo15952s();
        if (sentryDate == null) {
            sentryDate = sentryDateMo15952s;
        }
        if (sentryDate == null) {
            sentryDate = this.f14097d.mo16036v().getDateProvider().now();
        }
        for (Span2 span2 : this.f14096c) {
            if (span2.m16056E().m16141a()) {
                span2.mo15954u(spanStatus != null ? spanStatus : mo15950q().f14201n, sentryDate);
            }
        }
        this.f14099f = c.m15960c(spanStatus);
        if (this.f14095b.mo15930d()) {
            return;
        }
        if (!this.f14111r.m16435l() || m15917S()) {
            final AtomicReference atomicReference = new AtomicReference();
            final SpanFinishedCallback spanFinishedCallbackM16059H = this.f14095b.m16059H();
            this.f14095b.m16065O(new SpanFinishedCallback() { // from class: io.sentry.y2
                @Override // io.sentry.SpanFinishedCallback
                /* JADX INFO: renamed from: a */
                public final void mo15859a(Span2 span3) {
                    this.f16107a.m15921W(spanFinishedCallbackM16059H, atomicReference, span3);
                }
            });
            this.f14095b.mo15954u(this.f14099f.f14116b, sentryDate);
            Boolean bool = Boolean.TRUE;
            ProfilingTraceData profilingTraceDataMo16048a = (bool.equals(m15919U()) && bool.equals(m15918T())) ? this.f14097d.mo16036v().getTransactionProfiler().mo16048a(this, (List) atomicReference.get(), this.f14097d.mo16036v()) : null;
            if (atomicReference.get() != null) {
                ((List) atomicReference.get()).clear();
            }
            this.f14097d.mo16033s(new ScopeCallback() { // from class: io.sentry.z2
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo15867a(IScope iScope) {
                    this.f16114a.m15923Y(iScope);
                }
            });
            SentryTransaction sentryTransaction = new SentryTransaction(this);
            if (this.f14102i != null) {
                synchronized (this.f14103j) {
                    try {
                        if (this.f14102i != null) {
                            m15905G();
                            m15904F();
                            this.f14102i.cancel();
                            this.f14102i = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z9 && this.f14096c.isEmpty() && this.f14111r.m16430g() != null) {
                this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "Dropping idle transaction %s because it has no child spans", this.f14098e);
            } else {
                sentryTransaction.m18105o0().putAll(this.f14095b.m16054C());
                this.f14097d.mo16038y(sentryTransaction, mo15926b(), hint, profilingTraceDataMo16048a);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public List<Span2> m15910L() {
        return this.f14096c;
    }

    /* JADX INFO: renamed from: M */
    public Contexts m15911M() {
        return this.f14109p;
    }

    /* JADX INFO: renamed from: N */
    public Map<String, Object> m15912N() {
        return this.f14095b.m16068z();
    }

    /* JADX INFO: renamed from: O */
    public LocalMetricsAggregator m15913O() {
        return this.f14095b.m16053B();
    }

    /* JADX INFO: renamed from: P */
    public Span2 m15914P() {
        return this.f14095b;
    }

    /* JADX INFO: renamed from: Q */
    public TracesSamplingDecision m15915Q() {
        return this.f14095b.m16058G();
    }

    /* JADX INFO: renamed from: R */
    public List<Span2> m15916R() {
        return this.f14096c;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m15917S() {
        ArrayList<Span2> arrayList = new ArrayList(this.f14096c);
        if (arrayList.isEmpty()) {
            return true;
        }
        for (Span2 span2 : arrayList) {
            if (!span2.mo15930d() && span2.mo15952s() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public Boolean m15918T() {
        return this.f14095b.m16063L();
    }

    /* JADX INFO: renamed from: U */
    public Boolean m15919U() {
        return this.f14095b.m16064M();
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m15920V(Span2 span2) {
        TransactionPerformanceCollector transactionPerformanceCollector = this.f14110q;
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo16041a(span2);
        }
        c cVar = this.f14099f;
        if (this.f14111r.m16430g() == null) {
            if (cVar.f14115a) {
                mo15938h(cVar.f14116b);
            }
        } else if (!this.f14111r.m16435l() || m15917S()) {
            mo15949p();
        }
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m15921W(SpanFinishedCallback spanFinishedCallback, AtomicReference atomicReference, Span2 span2) {
        if (spanFinishedCallback != null) {
            spanFinishedCallback.mo15859a(span2);
        }
        TransactionFinishedCallback transactionFinishedCallbackM16432i = this.f14111r.m16432i();
        if (transactionFinishedCallbackM16432i != null) {
            transactionFinishedCallbackM16432i.mo16393a(this);
        }
        TransactionPerformanceCollector transactionPerformanceCollector = this.f14110q;
        if (transactionPerformanceCollector != null) {
            atomicReference.set(transactionPerformanceCollector.m17658j(this));
        }
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m15922X(IScope iScope, ITransaction iTransaction) {
        if (iTransaction == this) {
            iScope.mo16210e();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m15923Y(final IScope iScope) {
        iScope.mo16228w(new Scope2.c() { // from class: io.sentry.C2
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo15895a(ITransaction iTransaction) {
                this.f14086a.m15922X(iScope, iTransaction);
            }
        });
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo15924a(SpanStatus spanStatus) {
        if (this.f14095b.mo15930d()) {
            this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The transaction is already finished. Status %s cannot be set", spanStatus == null ? "null" : spanStatus.name());
        } else {
            this.f14095b.mo15924a(spanStatus);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m15925a0() {
        SpanStatus spanStatusMo15951r = mo15951r();
        if (spanStatusMo15951r == null) {
            spanStatusMo15951r = SpanStatus.DEADLINE_EXCEEDED;
        }
        mo15932e(spanStatusMo15951r, this.f14111r.m16430g() != null, null);
        this.f14105l.set(false);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: b */
    public TraceContext mo15926b() {
        if (!this.f14097d.mo16036v().isTraceSampling()) {
            return null;
        }
        m15943j0();
        return this.f14106m.m17483H();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m15927b0() {
        SpanStatus spanStatusMo15951r = mo15951r();
        if (spanStatusMo15951r == null) {
            spanStatusMo15951r = SpanStatus.OK;
        }
        mo15938h(spanStatusMo15951r);
        this.f14104k.set(false);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo15928c(String str, Object obj) {
        if (this.f14095b.mo15930d()) {
            this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            this.f14095b.mo15928c(str, obj);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m15929c0() {
        Long lM16429f = this.f14111r.m16429f();
        if (lM16429f != null) {
            synchronized (this.f14103j) {
                try {
                    if (this.f14102i != null) {
                        m15904F();
                        this.f14105l.set(true);
                        this.f14101h = new b();
                        try {
                            this.f14102i.schedule(this.f14101h, lM16429f.longValue());
                        } catch (Throwable th) {
                            this.f14097d.mo16036v().getLogger().mo15856b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                            m15925a0();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo15930d() {
        return this.f14095b.mo15930d();
    }

    /* JADX INFO: renamed from: d0 */
    public void m15931d0(String str, Number number) {
        if (this.f14095b.m16054C().containsKey(str)) {
            return;
        }
        mo15953t(str, number);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: e */
    public void mo15932e(SpanStatus spanStatus, boolean z9, Hint hint) {
        if (mo15930d()) {
            return;
        }
        SentryDate sentryDateNow = this.f14097d.mo16036v().getDateProvider().now();
        List<Span2> list = this.f14096c;
        ListIterator<Span2> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Span2 span2Previous = listIterator.previous();
            span2Previous.m16065O(null);
            span2Previous.mo15954u(spanStatus, sentryDateNow);
        }
        m15909K(spanStatus, sentryDateNow, z9, hint);
    }

    /* JADX INFO: renamed from: e0 */
    public void m15933e0(String str, Number number, MeasurementUnit measurementUnit) {
        if (this.f14095b.m16054C().containsKey(str)) {
            return;
        }
        mo15944k(str, number, measurementUnit);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo15934f(SentryDate sentryDate) {
        return this.f14095b.mo15934f(sentryDate);
    }

    /* JADX INFO: renamed from: f0 */
    public ISpan m15935f0(SpanId spanId, String str, String str2) {
        return m15939h0(spanId, str, str2, new SpanOptions());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo15936g(Throwable th) {
        if (this.f14095b.mo15930d()) {
            this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The transaction is already finished. Throwable cannot be set", new Object[0]);
        } else {
            this.f14095b.mo15936g(th);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public ISpan m15937g0(SpanId spanId, String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return m15906H(spanId, str, str2, sentryDate, instrumenter, spanOptions);
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return this.f14095b.getDescription();
    }

    @Override // io.sentry.ITransaction
    public String getName() {
        return this.f14098e;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo15938h(SpanStatus spanStatus) {
        mo15954u(spanStatus, null);
    }

    /* JADX INFO: renamed from: h0 */
    public ISpan m15939h0(SpanId spanId, String str, String str2, SpanOptions spanOptions) {
        return m15907I(spanId, str, str2, spanOptions);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo15940i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m15941i0(str, str2, sentryDate, instrumenter, new SpanOptions());
    }

    /* JADX INFO: renamed from: i0 */
    public ISpan m15941i0(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return m15908J(str, str2, sentryDate, instrumenter, spanOptions);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo15942j() {
        mo15938h(mo15951r());
    }

    /* JADX INFO: renamed from: j0 */
    public final void m15943j0() {
        synchronized (this) {
            try {
                if (this.f14106m.m17498r()) {
                    final AtomicReference atomicReference = new AtomicReference();
                    final AtomicReference atomicReference2 = new AtomicReference();
                    this.f14097d.mo16033s(new ScopeCallback() { // from class: io.sentry.B2
                        @Override // io.sentry.ScopeCallback
                        /* JADX INFO: renamed from: a */
                        public final void mo15867a(IScope iScope) {
                            SentryTracer.m15901Z(atomicReference, atomicReference2, iScope);
                        }
                    });
                    this.f14106m.m17482G(this, (User) atomicReference.get(), (SentryId) atomicReference2.get(), this.f14097d.mo16036v(), m15915Q());
                    this.f14106m.m17484a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo15944k(String str, Number number, MeasurementUnit measurementUnit) {
        this.f14095b.mo15944k(str, number, measurementUnit);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: l */
    public Span2 mo15945l() {
        ArrayList arrayList = new ArrayList(this.f14096c);
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((Span2) arrayList.get(size)).mo15930d()) {
                return (Span2) arrayList.get(size);
            }
        }
        return null;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo15946m(String str) {
        if (this.f14095b.mo15930d()) {
            this.f14097d.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            this.f14095b.mo15946m(str);
        }
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: n */
    public SentryId mo15947n() {
        return this.f14094a;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo15948o(String str) {
        return mo15955v(str, null);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: p */
    public void mo15949p() {
        Long lM16430g;
        synchronized (this.f14103j) {
            try {
                if (this.f14102i != null && (lM16430g = this.f14111r.m16430g()) != null) {
                    m15905G();
                    this.f14104k.set(true);
                    this.f14100g = new a();
                    try {
                        this.f14102i.schedule(this.f14100g, lM16430g.longValue());
                    } catch (Throwable th) {
                        this.f14097d.mo16036v().getLogger().mo15856b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                        m15927b0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo15950q() {
        return this.f14095b.mo15950q();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo15951r() {
        return this.f14095b.mo15951r();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo15952s() {
        return this.f14095b.mo15952s();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo15953t(String str, Number number) {
        this.f14095b.mo15953t(str, number);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo15954u(SpanStatus spanStatus, SentryDate sentryDate) {
        m15909K(spanStatus, sentryDate, true, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo15955v(String str, String str2) {
        return m15941i0(str, str2, null, Instrumenter.SENTRY, new SpanOptions());
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: w */
    public TransactionNameSource mo15956w() {
        return this.f14107n;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo15957x() {
        return this.f14095b.mo15957x();
    }
}
