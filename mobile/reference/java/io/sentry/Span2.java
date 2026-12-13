package io.sentry;

import io.sentry.metrics.LocalMetricsAggregator;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.K2, reason: use source file name */
/* JADX INFO: compiled from: Span.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Span2 implements ISpan {

    /* JADX INFO: renamed from: a */
    public SentryDate f34032a;

    /* JADX INFO: renamed from: b */
    public SentryDate f34033b;

    /* JADX INFO: renamed from: c */
    public final SpanContext f34034c;

    /* JADX INFO: renamed from: d */
    public final SentryTracer f34035d;

    /* JADX INFO: renamed from: e */
    public Throwable f34036e;

    /* JADX INFO: renamed from: f */
    public final IHub f34037f;

    /* JADX INFO: renamed from: g */
    public boolean f34038g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f34039h;

    /* JADX INFO: renamed from: i */
    public final SpanOptions f34040i;

    /* JADX INFO: renamed from: j */
    public SpanFinishedCallback f34041j;

    /* JADX INFO: renamed from: k */
    public final Map<String, Object> f34042k;

    /* JADX INFO: renamed from: l */
    public final Map<String, MeasurementValue> f34043l;

    /* JADX INFO: renamed from: m */
    public final LazyEvaluator<LocalMetricsAggregator> f34044m;

    public Span2(SentryId sentryId, SpanId spanId, SentryTracer sentryTracer, String str, IHub iHub, SentryDate sentryDate, SpanOptions spanOptions, SpanFinishedCallback spanFinishedCallback) {
        this.f34038g = false;
        this.f34039h = new AtomicBoolean(false);
        this.f34042k = new ConcurrentHashMap();
        this.f34043l = new ConcurrentHashMap();
        this.f34044m = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.J2
            @Override // io.sentry.util.LazyEvaluator.a
            /* JADX INFO: renamed from: a */
            public final Object mo30225a() {
                return Span2.m30230N();
            }
        });
        this.f34034c = new SpanContext(sentryId, new SpanId(), str, spanId, sentryTracer.m30095Q());
        this.f34035d = (SentryTracer) Objects.m32754c(sentryTracer, "transaction is required");
        this.f34037f = (IHub) Objects.m32754c(iHub, "hub is required");
        this.f34040i = spanOptions;
        this.f34041j = spanFinishedCallback;
        if (sentryDate != null) {
            this.f34032a = sentryDate;
        } else {
            this.f34032a = iHub.mo30216v().getDateProvider().now();
        }
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ LocalMetricsAggregator m30230N() {
        return new LocalMetricsAggregator();
    }

    /* JADX INFO: renamed from: A */
    public final List<Span2> m30232A() {
        ArrayList arrayList = new ArrayList();
        for (Span2 span2 : this.f34035d.m30096R()) {
            if (span2.m30237F() != null && span2.m30237F().equals(m30240I())) {
                arrayList.add(span2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public LocalMetricsAggregator m30233B() {
        return this.f34044m.m32742a();
    }

    /* JADX INFO: renamed from: C */
    public Map<String, MeasurementValue> m30234C() {
        return this.f34043l;
    }

    /* JADX INFO: renamed from: D */
    public String m30235D() {
        return this.f34034c.m30257b();
    }

    /* JADX INFO: renamed from: E */
    public SpanOptions m30236E() {
        return this.f34040i;
    }

    /* JADX INFO: renamed from: F */
    public SpanId m30237F() {
        return this.f34034c.m30259d();
    }

    /* JADX INFO: renamed from: G */
    public TracesSamplingDecision m30238G() {
        return this.f34034c.m30262g();
    }

    /* JADX INFO: renamed from: H */
    public SpanFinishedCallback m30239H() {
        return this.f34041j;
    }

    /* JADX INFO: renamed from: I */
    public SpanId m30240I() {
        return this.f34034c.m30263h();
    }

    /* JADX INFO: renamed from: J */
    public Map<String, String> m30241J() {
        return this.f34034c.m30265j();
    }

    /* JADX INFO: renamed from: K */
    public SentryId m30242K() {
        return this.f34034c.m30266k();
    }

    /* JADX INFO: renamed from: L */
    public Boolean m30243L() {
        return this.f34034c.m30260e();
    }

    /* JADX INFO: renamed from: M */
    public Boolean m30244M() {
        return this.f34034c.m30261f();
    }

    /* JADX INFO: renamed from: O */
    public void m30245O(SpanFinishedCallback spanFinishedCallback) {
        this.f34041j = spanFinishedCallback;
    }

    /* JADX INFO: renamed from: P */
    public ISpan m30246P(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return this.f34038g ? NoOpSpan.m30185y() : this.f34035d.m30117g0(this.f34034c.m30263h(), str, str2, sentryDate, instrumenter, spanOptions);
    }

    /* JADX INFO: renamed from: Q */
    public final void m30247Q(SentryDate sentryDate) {
        this.f34032a = sentryDate;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo30104a(SpanStatus spanStatus) {
        this.f34034c.m30270o(spanStatus);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo30108c(String str, Object obj) {
        this.f34042k.put(str, obj);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo30110d() {
        return this.f34038g;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo30114f(SentryDate sentryDate) {
        if (this.f34033b == null) {
            return false;
        }
        this.f34033b = sentryDate;
        return true;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo30116g(Throwable th) {
        this.f34036e = th;
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return this.f34034c.m30256a();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo30118h(SpanStatus spanStatus) {
        mo30134u(spanStatus, this.f34037f.mo30216v().getDateProvider().now());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo30120i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m30246P(str, str2, sentryDate, instrumenter, new SpanOptions());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo30122j() {
        mo30118h(this.f34034c.m30264i());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo30124k(String str, Number number, MeasurementUnit measurementUnit) {
        if (mo30110d()) {
            this.f34037f.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f34043l.put(str, new MeasurementValue(number, measurementUnit.apiName()));
        if (this.f34035d.m30094P() != this) {
            this.f34035d.m30113e0(str, number, measurementUnit);
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo30126m(String str) {
        this.f34034c.m30267l(str);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo30128o(String str) {
        return mo30135v(str, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo30130q() {
        return this.f34034c;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo30131r() {
        return this.f34034c.m30264i();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo30132s() {
        return this.f34033b;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo30133t(String str, Number number) {
        if (mo30110d()) {
            this.f34037f.mo30216v().getLogger().mo30037c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f34043l.put(str, new MeasurementValue(number, null));
        if (this.f34035d.m30094P() != this) {
            this.f34035d.m30111d0(str, number);
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo30134u(SpanStatus spanStatus, SentryDate sentryDate) {
        SentryDate sentryDate2;
        if (this.f34038g || !this.f34039h.compareAndSet(false, true)) {
            return;
        }
        this.f34034c.m30270o(spanStatus);
        if (sentryDate == null) {
            sentryDate = this.f34037f.mo30216v().getDateProvider().now();
        }
        this.f34033b = sentryDate;
        if (this.f34040i.m30323c() || this.f34040i.m30322b()) {
            SentryDate sentryDateMo30137x = null;
            SentryDate sentryDateMo30132s = null;
            for (Span2 span2 : this.f34035d.m30094P().m30240I().equals(m30240I()) ? this.f34035d.m30090L() : m30232A()) {
                if (sentryDateMo30137x == null || span2.mo30137x().m32919f(sentryDateMo30137x)) {
                    sentryDateMo30137x = span2.mo30137x();
                }
                if (sentryDateMo30132s == null || (span2.mo30132s() != null && span2.mo30132s().m32918e(sentryDateMo30132s))) {
                    sentryDateMo30132s = span2.mo30132s();
                }
            }
            if (this.f34040i.m30323c() && sentryDateMo30137x != null && this.f34032a.m32919f(sentryDateMo30137x)) {
                m30247Q(sentryDateMo30137x);
            }
            if (this.f34040i.m30322b() && sentryDateMo30132s != null && ((sentryDate2 = this.f34033b) == null || sentryDate2.m32918e(sentryDateMo30132s))) {
                mo30114f(sentryDateMo30132s);
            }
        }
        Throwable th = this.f34036e;
        if (th != null) {
            this.f34037f.mo30215u(th, this, this.f34035d.getName());
        }
        SpanFinishedCallback spanFinishedCallback = this.f34041j;
        if (spanFinishedCallback != null) {
            spanFinishedCallback.mo30039a(this);
        }
        this.f34038g = true;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo30135v(String str, String str2) {
        return this.f34038g ? NoOpSpan.m30185y() : this.f34035d.m30115f0(this.f34034c.m30263h(), str, str2);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo30137x() {
        return this.f34032a;
    }

    /* JADX INFO: renamed from: z */
    public Map<String, Object> m30248z() {
        return this.f34042k;
    }

    public Span2(TransactionContext transactionContext, SentryTracer sentryTracer, IHub iHub, SentryDate sentryDate, SpanOptions spanOptions) {
        this.f34038g = false;
        this.f34039h = new AtomicBoolean(false);
        this.f34042k = new ConcurrentHashMap();
        this.f34043l = new ConcurrentHashMap();
        this.f34044m = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.J2
            @Override // io.sentry.util.LazyEvaluator.a
            /* JADX INFO: renamed from: a */
            public final Object mo30225a() {
                return Span2.m30230N();
            }
        });
        this.f34034c = (SpanContext) Objects.m32754c(transactionContext, "context is required");
        this.f34035d = (SentryTracer) Objects.m32754c(sentryTracer, "sentryTracer is required");
        this.f34037f = (IHub) Objects.m32754c(iHub, "hub is required");
        this.f34041j = null;
        if (sentryDate != null) {
            this.f34032a = sentryDate;
        } else {
            this.f34032a = iHub.mo30216v().getDateProvider().now();
        }
        this.f34040i = spanOptions;
    }
}
