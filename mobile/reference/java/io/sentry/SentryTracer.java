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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryTracer implements ITransaction {

    /* JADX INFO: renamed from: b */
    public final Span2 f33947b;

    /* JADX INFO: renamed from: d */
    public final IHub f33949d;

    /* JADX INFO: renamed from: e */
    public String f33950e;

    /* JADX INFO: renamed from: g */
    public volatile TimerTask f33952g;

    /* JADX INFO: renamed from: h */
    public volatile TimerTask f33953h;

    /* JADX INFO: renamed from: i */
    public volatile Timer f33954i;

    /* JADX INFO: renamed from: m */
    public final Baggage f33958m;

    /* JADX INFO: renamed from: n */
    public TransactionNameSource f33959n;

    /* JADX INFO: renamed from: o */
    public final Instrumenter f33960o;

    /* JADX INFO: renamed from: q */
    public final TransactionPerformanceCollector f33962q;

    /* JADX INFO: renamed from: r */
    public final TransactionOptions f33963r;

    /* JADX INFO: renamed from: a */
    public final SentryId f33946a = new SentryId();

    /* JADX INFO: renamed from: c */
    public final List<Span2> f33948c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public c f33951f = c.f33966c;

    /* JADX INFO: renamed from: j */
    public final Object f33955j = new Object();

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f33956k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f33957l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final Contexts f33961p = new Contexts();

    /* JADX INFO: renamed from: io.sentry.D2$a */
    /* JADX INFO: compiled from: SentryTracer.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SentryTracer.this.m30107b0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.D2$b */
    /* JADX INFO: compiled from: SentryTracer.java */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SentryTracer.this.m30105a0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.D2$c */
    /* JADX INFO: compiled from: SentryTracer.java */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f33966c = m30141d();

        /* JADX INFO: renamed from: a */
        public final boolean f33967a;

        /* JADX INFO: renamed from: b */
        public final SpanStatus f33968b;

        public c(boolean z9, SpanStatus spanStatus) {
            this.f33967a = z9;
            this.f33968b = spanStatus;
        }

        /* JADX INFO: renamed from: c */
        public static c m30140c(SpanStatus spanStatus) {
            return new c(true, spanStatus);
        }

        /* JADX INFO: renamed from: d */
        public static c m30141d() {
            return new c(false, null);
        }
    }

    public SentryTracer(TransactionContext transactionContext, IHub iHub, TransactionOptions transactionOptions, TransactionPerformanceCollector transactionPerformanceCollector) {
        this.f33954i = null;
        Objects.m32754c(transactionContext, "context is required");
        Objects.m32754c(iHub, "hub is required");
        this.f33947b = new Span2(transactionContext, this, iHub, transactionOptions.m30611h(), transactionOptions);
        this.f33950e = transactionContext.m30564t();
        this.f33960o = transactionContext.m30563s();
        this.f33949d = iHub;
        this.f33962q = transactionPerformanceCollector;
        this.f33959n = transactionContext.m30566v();
        this.f33963r = transactionOptions;
        if (transactionContext.m30562r() != null) {
            this.f33958m = transactionContext.m30562r();
        } else {
            this.f33958m = new Baggage(iHub.mo30216v().getLogger());
        }
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo30224d(this);
        }
        if (transactionOptions.m30610g() == null && transactionOptions.m30609f() == null) {
            return;
        }
        this.f33954i = new Timer(true);
        m30109c0();
        mo30129p();
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ void m30081Z(AtomicReference atomicReference, AtomicReference atomicReference2, IScope iScope) {
        atomicReference.set(iScope.mo30411z());
        atomicReference2.set(iScope.mo30397l());
    }

    /* JADX INFO: renamed from: F */
    public final void m30084F() {
        synchronized (this.f33955j) {
            try {
                if (this.f33953h != null) {
                    this.f33953h.cancel();
                    this.f33957l.set(false);
                    this.f33953h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m30085G() {
        synchronized (this.f33955j) {
            try {
                if (this.f33952g != null) {
                    this.f33952g.cancel();
                    this.f33956k.set(false);
                    this.f33952g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final ISpan m30086H(SpanId spanId, String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        if (this.f33947b.mo30110d()) {
            return NoOpSpan.m30185y();
        }
        if (!this.f33960o.equals(instrumenter)) {
            return NoOpSpan.m30185y();
        }
        if (this.f33948c.size() >= this.f33949d.mo30216v().getMaxSpans()) {
            this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
            return NoOpSpan.m30185y();
        }
        Objects.m32754c(spanId, "parentSpanId is required");
        Objects.m32754c(str, "operation is required");
        m30085G();
        Span2 span2 = new Span2(this.f33947b.m30242K(), spanId, this, str, this.f33949d, sentryDate, spanOptions, new SpanFinishedCallback() { // from class: io.sentry.A2
            @Override // io.sentry.SpanFinishedCallback
            /* JADX INFO: renamed from: a */
            public final void mo30039a(Span2 span3) {
                this.f33917a.m30100V(span3);
            }
        });
        span2.mo30126m(str2);
        span2.mo30108c("thread.id", String.valueOf(Thread.currentThread().getId()));
        span2.mo30108c("thread.name", this.f33949d.mo30216v().getMainThreadChecker().mo30992a() ? "main" : Thread.currentThread().getName());
        this.f33948c.add(span2);
        TransactionPerformanceCollector transactionPerformanceCollector = this.f33962q;
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo30222b(span2);
        }
        return span2;
    }

    /* JADX INFO: renamed from: I */
    public final ISpan m30087I(SpanId spanId, String str, String str2, SpanOptions spanOptions) {
        return m30086H(spanId, str, str2, null, Instrumenter.SENTRY, spanOptions);
    }

    /* JADX INFO: renamed from: J */
    public final ISpan m30088J(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        if (this.f33947b.mo30110d()) {
            return NoOpSpan.m30185y();
        }
        if (!this.f33960o.equals(instrumenter)) {
            return NoOpSpan.m30185y();
        }
        if (this.f33948c.size() < this.f33949d.mo30216v().getMaxSpans()) {
            return this.f33947b.m30246P(str, str2, sentryDate, instrumenter, spanOptions);
        }
        this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return NoOpSpan.m30185y();
    }

    /* JADX INFO: renamed from: K */
    public void m30089K(SpanStatus spanStatus, SentryDate sentryDate, boolean z9, Hint hint) {
        SentryDate sentryDateMo30132s = this.f33947b.mo30132s();
        if (sentryDate == null) {
            sentryDate = sentryDateMo30132s;
        }
        if (sentryDate == null) {
            sentryDate = this.f33949d.mo30216v().getDateProvider().now();
        }
        for (Span2 span2 : this.f33948c) {
            if (span2.m30236E().m30321a()) {
                span2.mo30134u(spanStatus != null ? spanStatus : mo30130q().f34053n, sentryDate);
            }
        }
        this.f33951f = c.m30140c(spanStatus);
        if (this.f33947b.mo30110d()) {
            return;
        }
        if (!this.f33963r.m30615l() || m30097S()) {
            final AtomicReference atomicReference = new AtomicReference();
            final SpanFinishedCallback spanFinishedCallbackM30239H = this.f33947b.m30239H();
            this.f33947b.m30245O(new SpanFinishedCallback() { // from class: io.sentry.y2
                @Override // io.sentry.SpanFinishedCallback
                /* JADX INFO: renamed from: a */
                public final void mo30039a(Span2 span3) {
                    this.f35959a.m30101W(spanFinishedCallbackM30239H, atomicReference, span3);
                }
            });
            this.f33947b.mo30134u(this.f33951f.f33968b, sentryDate);
            Boolean bool = Boolean.TRUE;
            ProfilingTraceData profilingTraceDataMo30228a = (bool.equals(m30099U()) && bool.equals(m30098T())) ? this.f33949d.mo30216v().getTransactionProfiler().mo30228a(this, (List) atomicReference.get(), this.f33949d.mo30216v()) : null;
            if (atomicReference.get() != null) {
                ((List) atomicReference.get()).clear();
            }
            this.f33949d.mo30213s(new ScopeCallback() { // from class: io.sentry.z2
                @Override // io.sentry.ScopeCallback
                /* JADX INFO: renamed from: a */
                public final void mo30047a(IScope iScope) {
                    this.f35966a.m30103Y(iScope);
                }
            });
            SentryTransaction sentryTransaction = new SentryTransaction(this);
            if (this.f33954i != null) {
                synchronized (this.f33955j) {
                    try {
                        if (this.f33954i != null) {
                            m30085G();
                            m30084F();
                            this.f33954i.cancel();
                            this.f33954i = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z9 && this.f33948c.isEmpty() && this.f33963r.m30610g() != null) {
                this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "Dropping idle transaction %s because it has no child spans", this.f33950e);
            } else {
                sentryTransaction.m32285o0().putAll(this.f33947b.m30234C());
                this.f33949d.mo30218y(sentryTransaction, mo30106b(), hint, profilingTraceDataMo30228a);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public List<Span2> m30090L() {
        return this.f33948c;
    }

    /* JADX INFO: renamed from: M */
    public Contexts m30091M() {
        return this.f33961p;
    }

    /* JADX INFO: renamed from: N */
    public Map<String, Object> m30092N() {
        return this.f33947b.m30248z();
    }

    /* JADX INFO: renamed from: O */
    public LocalMetricsAggregator m30093O() {
        return this.f33947b.m30233B();
    }

    /* JADX INFO: renamed from: P */
    public Span2 m30094P() {
        return this.f33947b;
    }

    /* JADX INFO: renamed from: Q */
    public TracesSamplingDecision m30095Q() {
        return this.f33947b.m30238G();
    }

    /* JADX INFO: renamed from: R */
    public List<Span2> m30096R() {
        return this.f33948c;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m30097S() {
        ArrayList<Span2> arrayList = new ArrayList(this.f33948c);
        if (arrayList.isEmpty()) {
            return true;
        }
        for (Span2 span2 : arrayList) {
            if (!span2.mo30110d() && span2.mo30132s() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public Boolean m30098T() {
        return this.f33947b.m30243L();
    }

    /* JADX INFO: renamed from: U */
    public Boolean m30099U() {
        return this.f33947b.m30244M();
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m30100V(Span2 span2) {
        TransactionPerformanceCollector transactionPerformanceCollector = this.f33962q;
        if (transactionPerformanceCollector != null) {
            transactionPerformanceCollector.mo30221a(span2);
        }
        c cVar = this.f33951f;
        if (this.f33963r.m30610g() == null) {
            if (cVar.f33967a) {
                mo30118h(cVar.f33968b);
            }
        } else if (!this.f33963r.m30615l() || m30097S()) {
            mo30129p();
        }
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m30101W(SpanFinishedCallback spanFinishedCallback, AtomicReference atomicReference, Span2 span2) {
        if (spanFinishedCallback != null) {
            spanFinishedCallback.mo30039a(span2);
        }
        TransactionFinishedCallback transactionFinishedCallbackM30612i = this.f33963r.m30612i();
        if (transactionFinishedCallbackM30612i != null) {
            transactionFinishedCallbackM30612i.mo30573a(this);
        }
        TransactionPerformanceCollector transactionPerformanceCollector = this.f33962q;
        if (transactionPerformanceCollector != null) {
            atomicReference.set(transactionPerformanceCollector.m31838j(this));
        }
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m30102X(IScope iScope, ITransaction iTransaction) {
        if (iTransaction == this) {
            iScope.mo30390e();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m30103Y(final IScope iScope) {
        iScope.mo30408w(new Scope2.c() { // from class: io.sentry.C2
            @Override // io.sentry.Scope2.c
            /* JADX INFO: renamed from: a */
            public final void mo30075a(ITransaction iTransaction) {
                this.f33938a.m30102X(iScope, iTransaction);
            }
        });
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo30104a(SpanStatus spanStatus) {
        if (this.f33947b.mo30110d()) {
            this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The transaction is already finished. Status %s cannot be set", spanStatus == null ? "null" : spanStatus.name());
        } else {
            this.f33947b.mo30104a(spanStatus);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m30105a0() {
        SpanStatus spanStatusMo30131r = mo30131r();
        if (spanStatusMo30131r == null) {
            spanStatusMo30131r = SpanStatus.DEADLINE_EXCEEDED;
        }
        mo30112e(spanStatusMo30131r, this.f33963r.m30610g() != null, null);
        this.f33957l.set(false);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: b */
    public TraceContext mo30106b() {
        if (!this.f33949d.mo30216v().isTraceSampling()) {
            return null;
        }
        m30123j0();
        return this.f33958m.m31663H();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m30107b0() {
        SpanStatus spanStatusMo30131r = mo30131r();
        if (spanStatusMo30131r == null) {
            spanStatusMo30131r = SpanStatus.OK;
        }
        mo30118h(spanStatusMo30131r);
        this.f33956k.set(false);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo30108c(String str, Object obj) {
        if (this.f33947b.mo30110d()) {
            this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            this.f33947b.mo30108c(str, obj);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m30109c0() {
        Long lM30609f = this.f33963r.m30609f();
        if (lM30609f != null) {
            synchronized (this.f33955j) {
                try {
                    if (this.f33954i != null) {
                        m30084F();
                        this.f33957l.set(true);
                        this.f33953h = new b();
                        try {
                            this.f33954i.schedule(this.f33953h, lM30609f.longValue());
                        } catch (Throwable th) {
                            this.f33949d.mo30216v().getLogger().mo30036b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                            m30105a0();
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
    public boolean mo30110d() {
        return this.f33947b.mo30110d();
    }

    /* JADX INFO: renamed from: d0 */
    public void m30111d0(String str, Number number) {
        if (this.f33947b.m30234C().containsKey(str)) {
            return;
        }
        mo30133t(str, number);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: e */
    public void mo30112e(SpanStatus spanStatus, boolean z9, Hint hint) {
        if (mo30110d()) {
            return;
        }
        SentryDate sentryDateNow = this.f33949d.mo30216v().getDateProvider().now();
        List<Span2> list = this.f33948c;
        ListIterator<Span2> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Span2 span2Previous = listIterator.previous();
            span2Previous.m30245O(null);
            span2Previous.mo30134u(spanStatus, sentryDateNow);
        }
        m30089K(spanStatus, sentryDateNow, z9, hint);
    }

    /* JADX INFO: renamed from: e0 */
    public void m30113e0(String str, Number number, MeasurementUnit measurementUnit) {
        if (this.f33947b.m30234C().containsKey(str)) {
            return;
        }
        mo30124k(str, number, measurementUnit);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo30114f(SentryDate sentryDate) {
        return this.f33947b.mo30114f(sentryDate);
    }

    /* JADX INFO: renamed from: f0 */
    public ISpan m30115f0(SpanId spanId, String str, String str2) {
        return m30119h0(spanId, str, str2, new SpanOptions());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo30116g(Throwable th) {
        if (this.f33947b.mo30110d()) {
            this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The transaction is already finished. Throwable cannot be set", new Object[0]);
        } else {
            this.f33947b.mo30116g(th);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public ISpan m30117g0(SpanId spanId, String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return m30086H(spanId, str, str2, sentryDate, instrumenter, spanOptions);
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return this.f33947b.getDescription();
    }

    @Override // io.sentry.ITransaction
    public String getName() {
        return this.f33950e;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo30118h(SpanStatus spanStatus) {
        mo30134u(spanStatus, null);
    }

    /* JADX INFO: renamed from: h0 */
    public ISpan m30119h0(SpanId spanId, String str, String str2, SpanOptions spanOptions) {
        return m30087I(spanId, str, str2, spanOptions);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo30120i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m30121i0(str, str2, sentryDate, instrumenter, new SpanOptions());
    }

    /* JADX INFO: renamed from: i0 */
    public ISpan m30121i0(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return m30088J(str, str2, sentryDate, instrumenter, spanOptions);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo30122j() {
        mo30118h(mo30131r());
    }

    /* JADX INFO: renamed from: j0 */
    public final void m30123j0() {
        synchronized (this) {
            try {
                if (this.f33958m.m31678r()) {
                    final AtomicReference atomicReference = new AtomicReference();
                    final AtomicReference atomicReference2 = new AtomicReference();
                    this.f33949d.mo30213s(new ScopeCallback() { // from class: io.sentry.B2
                        @Override // io.sentry.ScopeCallback
                        /* JADX INFO: renamed from: a */
                        public final void mo30047a(IScope iScope) {
                            SentryTracer.m30081Z(atomicReference, atomicReference2, iScope);
                        }
                    });
                    this.f33958m.m31662G(this, (User) atomicReference.get(), (SentryId) atomicReference2.get(), this.f33949d.mo30216v(), m30095Q());
                    this.f33958m.m31664a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo30124k(String str, Number number, MeasurementUnit measurementUnit) {
        this.f33947b.mo30124k(str, number, measurementUnit);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: l */
    public Span2 mo30125l() {
        ArrayList arrayList = new ArrayList(this.f33948c);
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((Span2) arrayList.get(size)).mo30110d()) {
                return (Span2) arrayList.get(size);
            }
        }
        return null;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo30126m(String str) {
        if (this.f33947b.mo30110d()) {
            this.f33949d.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            this.f33947b.mo30126m(str);
        }
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: n */
    public SentryId mo30127n() {
        return this.f33946a;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo30128o(String str) {
        return mo30135v(str, null);
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: p */
    public void mo30129p() {
        Long lM30610g;
        synchronized (this.f33955j) {
            try {
                if (this.f33954i != null && (lM30610g = this.f33963r.m30610g()) != null) {
                    m30085G();
                    this.f33956k.set(true);
                    this.f33952g = new a();
                    try {
                        this.f33954i.schedule(this.f33952g, lM30610g.longValue());
                    } catch (Throwable th) {
                        this.f33949d.mo30216v().getLogger().mo30036b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                        m30107b0();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo30130q() {
        return this.f33947b.mo30130q();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo30131r() {
        return this.f33947b.mo30131r();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo30132s() {
        return this.f33947b.mo30132s();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo30133t(String str, Number number) {
        this.f33947b.mo30133t(str, number);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo30134u(SpanStatus spanStatus, SentryDate sentryDate) {
        m30089K(spanStatus, sentryDate, true, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo30135v(String str, String str2) {
        return m30121i0(str, str2, null, Instrumenter.SENTRY, new SpanOptions());
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: w */
    public TransactionNameSource mo30136w() {
        return this.f33959n;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo30137x() {
        return this.f33947b.mo30137x();
    }
}
