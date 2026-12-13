package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.Y2, reason: use source file name */
/* JADX INFO: compiled from: TransactionContext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TransactionContext extends SpanContext {

    /* JADX INFO: renamed from: x */
    public static final TransactionNameSource f34182x = TransactionNameSource.CUSTOM;

    /* JADX INFO: renamed from: r */
    public String f34183r;

    /* JADX INFO: renamed from: s */
    public TransactionNameSource f34184s;

    /* JADX INFO: renamed from: t */
    public TracesSamplingDecision f34185t;

    /* JADX INFO: renamed from: u */
    public Baggage f34186u;

    /* JADX INFO: renamed from: v */
    public Instrumenter f34187v;

    /* JADX INFO: renamed from: w */
    public boolean f34188w;

    public TransactionContext(String str, String str2) {
        this(str, str2, (TracesSamplingDecision) null);
    }

    /* JADX INFO: renamed from: q */
    public static TransactionContext m30561q(PropagationContext propagationContext) {
        TracesSamplingDecision tracesSamplingDecision;
        Boolean boolM30496f = propagationContext.m30496f();
        TracesSamplingDecision tracesSamplingDecision2 = boolM30496f == null ? null : new TracesSamplingDecision(boolM30496f);
        Baggage baggageM30492b = propagationContext.m30492b();
        if (baggageM30492b != null) {
            baggageM30492b.m31664a();
            Double dM31671i = baggageM30492b.m31671i();
            Boolean boolValueOf = Boolean.valueOf(boolM30496f != null ? boolM30496f.booleanValue() : false);
            if (dM31671i != null) {
                tracesSamplingDecision = new TracesSamplingDecision(boolValueOf, dM31671i);
            } else {
                tracesSamplingDecision2 = new TracesSamplingDecision(boolValueOf);
                tracesSamplingDecision = tracesSamplingDecision2;
            }
        } else {
            tracesSamplingDecision = tracesSamplingDecision2;
        }
        return new TransactionContext(propagationContext.m30495e(), propagationContext.m30494d(), propagationContext.m30493c(), tracesSamplingDecision, baggageM30492b);
    }

    /* JADX INFO: renamed from: r */
    public Baggage m30562r() {
        return this.f34186u;
    }

    /* JADX INFO: renamed from: s */
    public Instrumenter m30563s() {
        return this.f34187v;
    }

    /* JADX INFO: renamed from: t */
    public String m30564t() {
        return this.f34183r;
    }

    /* JADX INFO: renamed from: u */
    public TracesSamplingDecision m30565u() {
        return this.f34185t;
    }

    /* JADX INFO: renamed from: v */
    public TransactionNameSource m30566v() {
        return this.f34184s;
    }

    /* JADX INFO: renamed from: w */
    public void m30567w(boolean z9) {
        this.f34188w = z9;
    }

    public TransactionContext(String str, TransactionNameSource transactionNameSource, String str2) {
        this(str, transactionNameSource, str2, null);
    }

    public TransactionContext(String str, String str2, TracesSamplingDecision tracesSamplingDecision) {
        this(str, TransactionNameSource.CUSTOM, str2, tracesSamplingDecision);
    }

    public TransactionContext(String str, TransactionNameSource transactionNameSource, String str2, TracesSamplingDecision tracesSamplingDecision) {
        super(str2);
        this.f34187v = Instrumenter.SENTRY;
        this.f34188w = false;
        this.f34183r = (String) Objects.m32754c(str, "name is required");
        this.f34184s = transactionNameSource;
        m30269n(tracesSamplingDecision);
    }

    public TransactionContext(SentryId sentryId, SpanId spanId, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision, Baggage baggage) {
        super(sentryId, spanId, "default", spanId2, null);
        this.f34187v = Instrumenter.SENTRY;
        this.f34188w = false;
        this.f34183r = "<unlabeled transaction>";
        this.f34185t = tracesSamplingDecision;
        this.f34184s = f34182x;
        this.f34186u = baggage;
    }
}
