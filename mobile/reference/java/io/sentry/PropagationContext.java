package io.sentry;

import io.sentry.protocol.SentryId;

/* JADX INFO: renamed from: io.sentry.X0, reason: use source file name */
/* JADX INFO: compiled from: PropagationContext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PropagationContext {

    /* JADX INFO: renamed from: a */
    public SentryId f34163a;

    /* JADX INFO: renamed from: b */
    public SpanId f34164b;

    /* JADX INFO: renamed from: c */
    public SpanId f34165c;

    /* JADX INFO: renamed from: d */
    public Boolean f34166d;

    /* JADX INFO: renamed from: e */
    public Baggage f34167e;

    public PropagationContext() {
        this(new SentryId(), new SpanId(), null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static Baggage m30491a(Baggage baggage) {
        if (baggage != null) {
            return new Baggage(baggage);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Baggage m30492b() {
        return this.f34167e;
    }

    /* JADX INFO: renamed from: c */
    public SpanId m30493c() {
        return this.f34165c;
    }

    /* JADX INFO: renamed from: d */
    public SpanId m30494d() {
        return this.f34164b;
    }

    /* JADX INFO: renamed from: e */
    public SentryId m30495e() {
        return this.f34163a;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m30496f() {
        return this.f34166d;
    }

    /* JADX INFO: renamed from: g */
    public void m30497g(Baggage baggage) {
        this.f34167e = baggage;
    }

    /* JADX INFO: renamed from: h */
    public SpanContext m30498h() {
        SpanContext spanContext = new SpanContext(this.f34163a, this.f34164b, "default", null, null);
        spanContext.m30268m("auto");
        return spanContext;
    }

    /* JADX INFO: renamed from: i */
    public TraceContext m30499i() {
        Baggage baggage = this.f34167e;
        if (baggage != null) {
            return baggage.m31663H();
        }
        return null;
    }

    public PropagationContext(PropagationContext propagationContext) {
        this(propagationContext.m30495e(), propagationContext.m30494d(), propagationContext.m30493c(), m30491a(propagationContext.m30492b()), propagationContext.m30496f());
    }

    public PropagationContext(SentryId sentryId, SpanId spanId, SpanId spanId2, Baggage baggage, Boolean bool) {
        this.f34163a = sentryId;
        this.f34164b = spanId;
        this.f34165c = spanId2;
        this.f34167e = baggage;
        this.f34166d = bool;
    }
}
