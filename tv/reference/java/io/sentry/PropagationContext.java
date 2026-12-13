package io.sentry;

import io.sentry.protocol.SentryId;

/* JADX INFO: renamed from: io.sentry.X0, reason: use source file name */
/* JADX INFO: compiled from: PropagationContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PropagationContext {

    /* JADX INFO: renamed from: a */
    public SentryId f14311a;

    /* JADX INFO: renamed from: b */
    public SpanId f14312b;

    /* JADX INFO: renamed from: c */
    public SpanId f14313c;

    /* JADX INFO: renamed from: d */
    public Boolean f14314d;

    /* JADX INFO: renamed from: e */
    public Baggage f14315e;

    public PropagationContext() {
        this(new SentryId(), new SpanId(), null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static Baggage m16311a(Baggage baggage) {
        if (baggage != null) {
            return new Baggage(baggage);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Baggage m16312b() {
        return this.f14315e;
    }

    /* JADX INFO: renamed from: c */
    public SpanId m16313c() {
        return this.f14313c;
    }

    /* JADX INFO: renamed from: d */
    public SpanId m16314d() {
        return this.f14312b;
    }

    /* JADX INFO: renamed from: e */
    public SentryId m16315e() {
        return this.f14311a;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m16316f() {
        return this.f14314d;
    }

    /* JADX INFO: renamed from: g */
    public void m16317g(Baggage baggage) {
        this.f14315e = baggage;
    }

    /* JADX INFO: renamed from: h */
    public SpanContext m16318h() {
        SpanContext spanContext = new SpanContext(this.f14311a, this.f14312b, "default", null, null);
        spanContext.m16088m("auto");
        return spanContext;
    }

    /* JADX INFO: renamed from: i */
    public TraceContext m16319i() {
        Baggage baggage = this.f14315e;
        if (baggage != null) {
            return baggage.m17483H();
        }
        return null;
    }

    public PropagationContext(PropagationContext propagationContext) {
        this(propagationContext.m16315e(), propagationContext.m16314d(), propagationContext.m16313c(), m16311a(propagationContext.m16312b()), propagationContext.m16316f());
    }

    public PropagationContext(SentryId sentryId, SpanId spanId, SpanId spanId2, Baggage baggage, Boolean bool) {
        this.f14311a = sentryId;
        this.f14312b = spanId;
        this.f14313c = spanId2;
        this.f14315e = baggage;
        this.f14314d = bool;
    }
}
