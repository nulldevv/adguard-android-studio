package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.Y2, reason: use source file name */
/* JADX INFO: compiled from: TransactionContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TransactionContext extends SpanContext {

    /* JADX INFO: renamed from: x */
    public static final TransactionNameSource f14330x = TransactionNameSource.CUSTOM;

    /* JADX INFO: renamed from: r */
    public String f14331r;

    /* JADX INFO: renamed from: s */
    public TransactionNameSource f14332s;

    /* JADX INFO: renamed from: t */
    public TracesSamplingDecision f14333t;

    /* JADX INFO: renamed from: u */
    public Baggage f14334u;

    /* JADX INFO: renamed from: v */
    public Instrumenter f14335v;

    /* JADX INFO: renamed from: w */
    public boolean f14336w;

    public TransactionContext(String str, String str2) {
        this(str, str2, (TracesSamplingDecision) null);
    }

    /* JADX INFO: renamed from: q */
    public static TransactionContext m16381q(PropagationContext propagationContext) {
        TracesSamplingDecision tracesSamplingDecision;
        Boolean boolM16316f = propagationContext.m16316f();
        TracesSamplingDecision tracesSamplingDecision2 = boolM16316f == null ? null : new TracesSamplingDecision(boolM16316f);
        Baggage baggageM16312b = propagationContext.m16312b();
        if (baggageM16312b != null) {
            baggageM16312b.m17484a();
            Double dM17491i = baggageM16312b.m17491i();
            Boolean boolValueOf = Boolean.valueOf(boolM16316f != null ? boolM16316f.booleanValue() : false);
            if (dM17491i != null) {
                tracesSamplingDecision = new TracesSamplingDecision(boolValueOf, dM17491i);
            } else {
                tracesSamplingDecision2 = new TracesSamplingDecision(boolValueOf);
                tracesSamplingDecision = tracesSamplingDecision2;
            }
        } else {
            tracesSamplingDecision = tracesSamplingDecision2;
        }
        return new TransactionContext(propagationContext.m16315e(), propagationContext.m16314d(), propagationContext.m16313c(), tracesSamplingDecision, baggageM16312b);
    }

    /* JADX INFO: renamed from: r */
    public Baggage m16382r() {
        return this.f14334u;
    }

    /* JADX INFO: renamed from: s */
    public Instrumenter m16383s() {
        return this.f14335v;
    }

    /* JADX INFO: renamed from: t */
    public String m16384t() {
        return this.f14331r;
    }

    /* JADX INFO: renamed from: u */
    public TracesSamplingDecision m16385u() {
        return this.f14333t;
    }

    /* JADX INFO: renamed from: v */
    public TransactionNameSource m16386v() {
        return this.f14332s;
    }

    /* JADX INFO: renamed from: w */
    public void m16387w(boolean z9) {
        this.f14336w = z9;
    }

    public TransactionContext(String str, TransactionNameSource transactionNameSource, String str2) {
        this(str, transactionNameSource, str2, null);
    }

    public TransactionContext(String str, String str2, TracesSamplingDecision tracesSamplingDecision) {
        this(str, TransactionNameSource.CUSTOM, str2, tracesSamplingDecision);
    }

    public TransactionContext(String str, TransactionNameSource transactionNameSource, String str2, TracesSamplingDecision tracesSamplingDecision) {
        super(str2);
        this.f14335v = Instrumenter.SENTRY;
        this.f14336w = false;
        this.f14331r = (String) Objects.m18574c(str, "name is required");
        this.f14332s = transactionNameSource;
        m16089n(tracesSamplingDecision);
    }

    public TransactionContext(SentryId sentryId, SpanId spanId, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision, Baggage baggage) {
        super(sentryId, spanId, "default", spanId2, null);
        this.f14335v = Instrumenter.SENTRY;
        this.f14336w = false;
        this.f14331r = "<unlabeled transaction>";
        this.f14333t = tracesSamplingDecision;
        this.f14332s = f14330x;
        this.f14334u = baggage;
    }
}
