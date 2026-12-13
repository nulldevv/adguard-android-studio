package io.sentry;

/* JADX INFO: renamed from: io.sentry.a3, reason: use source file name */
/* JADX INFO: compiled from: TransactionOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TransactionOptions extends SpanOptions {

    /* JADX INFO: renamed from: d */
    public CustomSamplingContext f14359d = null;

    /* JADX INFO: renamed from: e */
    public boolean f14360e = false;

    /* JADX INFO: renamed from: f */
    public SentryDate f14361f = null;

    /* JADX INFO: renamed from: g */
    public boolean f14362g = false;

    /* JADX INFO: renamed from: h */
    public boolean f14363h = false;

    /* JADX INFO: renamed from: i */
    public Long f14364i = null;

    /* JADX INFO: renamed from: j */
    public Long f14365j = null;

    /* JADX INFO: renamed from: k */
    public TransactionFinishedCallback f14366k = null;

    /* JADX INFO: renamed from: e */
    public CustomSamplingContext m16428e() {
        return this.f14359d;
    }

    /* JADX INFO: renamed from: f */
    public Long m16429f() {
        return this.f14365j;
    }

    /* JADX INFO: renamed from: g */
    public Long m16430g() {
        return this.f14364i;
    }

    /* JADX INFO: renamed from: h */
    public SentryDate m16431h() {
        return this.f14361f;
    }

    /* JADX INFO: renamed from: i */
    public TransactionFinishedCallback m16432i() {
        return this.f14366k;
    }

    /* JADX INFO: renamed from: j */
    public boolean m16433j() {
        return this.f14362g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m16434k() {
        return this.f14360e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m16435l() {
        return this.f14363h;
    }

    /* JADX INFO: renamed from: m */
    public void m16436m(boolean z9) {
        this.f14362g = z9;
    }

    /* JADX INFO: renamed from: n */
    public void m16437n(Long l9) {
        this.f14365j = l9;
    }

    /* JADX INFO: renamed from: o */
    public void m16438o(Long l9) {
        this.f14364i = l9;
    }

    /* JADX INFO: renamed from: p */
    public void m16439p(SentryDate sentryDate) {
        this.f14361f = sentryDate;
    }

    /* JADX INFO: renamed from: q */
    public void m16440q(TransactionFinishedCallback transactionFinishedCallback) {
        this.f14366k = transactionFinishedCallback;
    }

    /* JADX INFO: renamed from: r */
    public void m16441r(boolean z9) {
        this.f14363h = z9;
    }
}
