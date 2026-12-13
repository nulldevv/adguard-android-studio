package io.sentry;

/* JADX INFO: renamed from: io.sentry.a3, reason: use source file name */
/* JADX INFO: compiled from: TransactionOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TransactionOptions extends SpanOptions {

    /* JADX INFO: renamed from: d */
    public CustomSamplingContext f34211d = null;

    /* JADX INFO: renamed from: e */
    public boolean f34212e = false;

    /* JADX INFO: renamed from: f */
    public SentryDate f34213f = null;

    /* JADX INFO: renamed from: g */
    public boolean f34214g = false;

    /* JADX INFO: renamed from: h */
    public boolean f34215h = false;

    /* JADX INFO: renamed from: i */
    public Long f34216i = null;

    /* JADX INFO: renamed from: j */
    public Long f34217j = null;

    /* JADX INFO: renamed from: k */
    public TransactionFinishedCallback f34218k = null;

    /* JADX INFO: renamed from: e */
    public CustomSamplingContext m30608e() {
        return this.f34211d;
    }

    /* JADX INFO: renamed from: f */
    public Long m30609f() {
        return this.f34217j;
    }

    /* JADX INFO: renamed from: g */
    public Long m30610g() {
        return this.f34216i;
    }

    /* JADX INFO: renamed from: h */
    public SentryDate m30611h() {
        return this.f34213f;
    }

    /* JADX INFO: renamed from: i */
    public TransactionFinishedCallback m30612i() {
        return this.f34218k;
    }

    /* JADX INFO: renamed from: j */
    public boolean m30613j() {
        return this.f34214g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m30614k() {
        return this.f34212e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m30615l() {
        return this.f34215h;
    }

    /* JADX INFO: renamed from: m */
    public void m30616m(boolean z9) {
        this.f34214g = z9;
    }

    /* JADX INFO: renamed from: n */
    public void m30617n(Long l10) {
        this.f34217j = l10;
    }

    /* JADX INFO: renamed from: o */
    public void m30618o(Long l10) {
        this.f34216i = l10;
    }

    /* JADX INFO: renamed from: p */
    public void m30619p(SentryDate sentryDate) {
        this.f34213f = sentryDate;
    }

    /* JADX INFO: renamed from: q */
    public void m30620q(TransactionFinishedCallback transactionFinishedCallback) {
        this.f34218k = transactionFinishedCallback;
    }

    /* JADX INFO: renamed from: r */
    public void m30621r(boolean z9) {
        this.f34215h = z9;
    }
}
