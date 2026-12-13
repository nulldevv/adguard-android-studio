package io.sentry;

/* JADX INFO: renamed from: io.sentry.X2, reason: use source file name */
/* JADX INFO: compiled from: TracesSamplingDecision.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TracesSamplingDecision {

    /* JADX INFO: renamed from: a */
    public final Boolean f14320a;

    /* JADX INFO: renamed from: b */
    public final Double f14321b;

    /* JADX INFO: renamed from: c */
    public final Boolean f14322c;

    /* JADX INFO: renamed from: d */
    public final Double f14323d;

    public TracesSamplingDecision(Boolean bool) {
        this(bool, null);
    }

    /* JADX INFO: renamed from: a */
    public Double m16320a() {
        return this.f14323d;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m16321b() {
        return this.f14322c;
    }

    /* JADX INFO: renamed from: c */
    public Double m16322c() {
        return this.f14321b;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m16323d() {
        return this.f14320a;
    }

    public TracesSamplingDecision(Boolean bool, Double d9) {
        this(bool, d9, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d9, Boolean bool2, Double d10) {
        this.f14320a = bool;
        this.f14321b = d9;
        this.f14322c = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f14323d = d10;
    }
}
