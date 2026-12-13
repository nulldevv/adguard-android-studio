package io.sentry;

/* JADX INFO: renamed from: io.sentry.X2, reason: use source file name */
/* JADX INFO: compiled from: TracesSamplingDecision.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TracesSamplingDecision {

    /* JADX INFO: renamed from: a */
    public final Boolean f34172a;

    /* JADX INFO: renamed from: b */
    public final Double f34173b;

    /* JADX INFO: renamed from: c */
    public final Boolean f34174c;

    /* JADX INFO: renamed from: d */
    public final Double f34175d;

    public TracesSamplingDecision(Boolean bool) {
        this(bool, null);
    }

    /* JADX INFO: renamed from: a */
    public Double m30500a() {
        return this.f34175d;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m30501b() {
        return this.f34174c;
    }

    /* JADX INFO: renamed from: c */
    public Double m30502c() {
        return this.f34173b;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m30503d() {
        return this.f34172a;
    }

    public TracesSamplingDecision(Boolean bool, Double d10) {
        this(bool, d10, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d10, Boolean bool2, Double d11) {
        this.f34172a = bool;
        this.f34173b = d10;
        this.f34174c = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f34175d = d11;
    }
}
