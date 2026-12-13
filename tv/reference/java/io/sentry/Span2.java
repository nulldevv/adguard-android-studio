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
/* JADX INFO: loaded from: classes2.dex */
public final class Span2 implements ISpan {

    /* JADX INFO: renamed from: a */
    public SentryDate f14180a;

    /* JADX INFO: renamed from: b */
    public SentryDate f14181b;

    /* JADX INFO: renamed from: c */
    public final SpanContext f14182c;

    /* JADX INFO: renamed from: d */
    public final SentryTracer f14183d;

    /* JADX INFO: renamed from: e */
    public Throwable f14184e;

    /* JADX INFO: renamed from: f */
    public final IHub f14185f;

    /* JADX INFO: renamed from: g */
    public boolean f14186g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f14187h;

    /* JADX INFO: renamed from: i */
    public final SpanOptions f14188i;

    /* JADX INFO: renamed from: j */
    public SpanFinishedCallback f14189j;

    /* JADX INFO: renamed from: k */
    public final Map<String, Object> f14190k;

    /* JADX INFO: renamed from: l */
    public final Map<String, MeasurementValue> f14191l;

    /* JADX INFO: renamed from: m */
    public final LazyEvaluator<LocalMetricsAggregator> f14192m;

    public Span2(SentryId sentryId, SpanId spanId, SentryTracer sentryTracer, String str, IHub iHub, SentryDate sentryDate, SpanOptions spanOptions, SpanFinishedCallback spanFinishedCallback) {
        this.f14186g = false;
        this.f14187h = new AtomicBoolean(false);
        this.f14190k = new ConcurrentHashMap();
        this.f14191l = new ConcurrentHashMap();
        this.f14192m = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.J2
            @Override // io.sentry.util.LazyEvaluator.a
            /* JADX INFO: renamed from: a */
            public final Object mo16045a() {
                return Span2.m16050N();
            }
        });
        this.f14182c = new SpanContext(sentryId, new SpanId(), str, spanId, sentryTracer.m15915Q());
        this.f14183d = (SentryTracer) Objects.m18574c(sentryTracer, "transaction is required");
        this.f14185f = (IHub) Objects.m18574c(iHub, "hub is required");
        this.f14188i = spanOptions;
        this.f14189j = spanFinishedCallback;
        if (sentryDate != null) {
            this.f14180a = sentryDate;
        } else {
            this.f14180a = iHub.mo16036v().getDateProvider().now();
        }
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ LocalMetricsAggregator m16050N() {
        return new LocalMetricsAggregator();
    }

    /* JADX INFO: renamed from: A */
    public final List<Span2> m16052A() {
        ArrayList arrayList = new ArrayList();
        for (Span2 span2 : this.f14183d.m15916R()) {
            if (span2.m16057F() != null && span2.m16057F().equals(m16060I())) {
                arrayList.add(span2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public LocalMetricsAggregator m16053B() {
        return this.f14192m.m18562a();
    }

    /* JADX INFO: renamed from: C */
    public Map<String, MeasurementValue> m16054C() {
        return this.f14191l;
    }

    /* JADX INFO: renamed from: D */
    public String m16055D() {
        return this.f14182c.m16077b();
    }

    /* JADX INFO: renamed from: E */
    public SpanOptions m16056E() {
        return this.f14188i;
    }

    /* JADX INFO: renamed from: F */
    public SpanId m16057F() {
        return this.f14182c.m16079d();
    }

    /* JADX INFO: renamed from: G */
    public TracesSamplingDecision m16058G() {
        return this.f14182c.m16082g();
    }

    /* JADX INFO: renamed from: H */
    public SpanFinishedCallback m16059H() {
        return this.f14189j;
    }

    /* JADX INFO: renamed from: I */
    public SpanId m16060I() {
        return this.f14182c.m16083h();
    }

    /* JADX INFO: renamed from: J */
    public Map<String, String> m16061J() {
        return this.f14182c.m16085j();
    }

    /* JADX INFO: renamed from: K */
    public SentryId m16062K() {
        return this.f14182c.m16086k();
    }

    /* JADX INFO: renamed from: L */
    public Boolean m16063L() {
        return this.f14182c.m16080e();
    }

    /* JADX INFO: renamed from: M */
    public Boolean m16064M() {
        return this.f14182c.m16081f();
    }

    /* JADX INFO: renamed from: O */
    public void m16065O(SpanFinishedCallback spanFinishedCallback) {
        this.f14189j = spanFinishedCallback;
    }

    /* JADX INFO: renamed from: P */
    public ISpan m16066P(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter, SpanOptions spanOptions) {
        return this.f14186g ? NoOpSpan.m16005y() : this.f14183d.m15937g0(this.f14182c.m16083h(), str, str2, sentryDate, instrumenter, spanOptions);
    }

    /* JADX INFO: renamed from: Q */
    public final void m16067Q(SentryDate sentryDate) {
        this.f14180a = sentryDate;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo15924a(SpanStatus spanStatus) {
        this.f14182c.m16090o(spanStatus);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo15928c(String str, Object obj) {
        this.f14190k.put(str, obj);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo15930d() {
        return this.f14186g;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo15934f(SentryDate sentryDate) {
        if (this.f14181b == null) {
            return false;
        }
        this.f14181b = sentryDate;
        return true;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo15936g(Throwable th) {
        this.f14184e = th;
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return this.f14182c.m16076a();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo15938h(SpanStatus spanStatus) {
        mo15954u(spanStatus, this.f14185f.mo16036v().getDateProvider().now());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo15940i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m16066P(str, str2, sentryDate, instrumenter, new SpanOptions());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo15942j() {
        mo15938h(this.f14182c.m16084i());
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo15944k(String str, Number number, MeasurementUnit measurementUnit) {
        if (mo15930d()) {
            this.f14185f.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f14191l.put(str, new MeasurementValue(number, measurementUnit.apiName()));
        if (this.f14183d.m15914P() != this) {
            this.f14183d.m15933e0(str, number, measurementUnit);
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo15946m(String str) {
        this.f14182c.m16087l(str);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo15948o(String str) {
        return mo15955v(str, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo15950q() {
        return this.f14182c;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo15951r() {
        return this.f14182c.m16084i();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo15952s() {
        return this.f14181b;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo15953t(String str, Number number) {
        if (mo15930d()) {
            this.f14185f.mo16036v().getLogger().mo15857c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f14191l.put(str, new MeasurementValue(number, null));
        if (this.f14183d.m15914P() != this) {
            this.f14183d.m15931d0(str, number);
        }
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo15954u(SpanStatus spanStatus, SentryDate sentryDate) {
        SentryDate sentryDate2;
        if (this.f14186g || !this.f14187h.compareAndSet(false, true)) {
            return;
        }
        this.f14182c.m16090o(spanStatus);
        if (sentryDate == null) {
            sentryDate = this.f14185f.mo16036v().getDateProvider().now();
        }
        this.f14181b = sentryDate;
        if (this.f14188i.m16143c() || this.f14188i.m16142b()) {
            SentryDate sentryDateMo15957x = null;
            SentryDate sentryDateMo15952s = null;
            for (Span2 span2 : this.f14183d.m15914P().m16060I().equals(m16060I()) ? this.f14183d.m15910L() : m16052A()) {
                if (sentryDateMo15957x == null || span2.mo15957x().m18739g(sentryDateMo15957x)) {
                    sentryDateMo15957x = span2.mo15957x();
                }
                if (sentryDateMo15952s == null || (span2.mo15952s() != null && span2.mo15952s().m18738f(sentryDateMo15952s))) {
                    sentryDateMo15952s = span2.mo15952s();
                }
            }
            if (this.f14188i.m16143c() && sentryDateMo15957x != null && this.f14180a.m18739g(sentryDateMo15957x)) {
                m16067Q(sentryDateMo15957x);
            }
            if (this.f14188i.m16142b() && sentryDateMo15952s != null && ((sentryDate2 = this.f14181b) == null || sentryDate2.m18738f(sentryDateMo15952s))) {
                mo15934f(sentryDateMo15952s);
            }
        }
        Throwable th = this.f14184e;
        if (th != null) {
            this.f14185f.mo16035u(th, this, this.f14183d.getName());
        }
        SpanFinishedCallback spanFinishedCallback = this.f14189j;
        if (spanFinishedCallback != null) {
            spanFinishedCallback.mo15859a(this);
        }
        this.f14186g = true;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo15955v(String str, String str2) {
        return this.f14186g ? NoOpSpan.m16005y() : this.f14183d.m15935f0(this.f14182c.m16083h(), str, str2);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo15957x() {
        return this.f14180a;
    }

    /* JADX INFO: renamed from: z */
    public Map<String, Object> m16068z() {
        return this.f14190k;
    }

    public Span2(TransactionContext transactionContext, SentryTracer sentryTracer, IHub iHub, SentryDate sentryDate, SpanOptions spanOptions) {
        this.f14186g = false;
        this.f14187h = new AtomicBoolean(false);
        this.f14190k = new ConcurrentHashMap();
        this.f14191l = new ConcurrentHashMap();
        this.f14192m = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.J2
            @Override // io.sentry.util.LazyEvaluator.a
            /* JADX INFO: renamed from: a */
            public final Object mo16045a() {
                return Span2.m16050N();
            }
        });
        this.f14182c = (SpanContext) Objects.m18574c(transactionContext, "context is required");
        this.f14183d = (SentryTracer) Objects.m18574c(sentryTracer, "sentryTracer is required");
        this.f14185f = (IHub) Objects.m18574c(iHub, "hub is required");
        this.f14189j = null;
        if (sentryDate != null) {
            this.f14180a = sentryDate;
        } else {
            this.f14180a = iHub.mo16036v().getDateProvider().now();
        }
        this.f14188i = spanOptions;
    }
}
