package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;

/* JADX INFO: renamed from: io.sentry.I0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransaction.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransaction implements ITransaction {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransaction f34014a = new NoOpTransaction();

    /* JADX INFO: renamed from: y */
    public static NoOpTransaction m30186y() {
        return f34014a;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: b */
    public TraceContext mo30106b() {
        return new TraceContext(SentryId.f35597i, "");
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo30110d() {
        return true;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo30114f(SentryDate sentryDate) {
        return false;
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return null;
    }

    @Override // io.sentry.ITransaction
    public String getName() {
        return "";
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo30120i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return NoOpSpan.m30185y();
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: l */
    public Span2 mo30125l() {
        return null;
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: n */
    public SentryId mo30127n() {
        return SentryId.f35597i;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo30128o(String str) {
        return NoOpSpan.m30185y();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo30130q() {
        return new SpanContext(SentryId.f35597i, SpanId.f34060i, "op", null, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo30131r() {
        return null;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo30132s() {
        return new SentryNanotimeDate();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo30135v(String str, String str2) {
        return NoOpSpan.m30185y();
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: w */
    public TransactionNameSource mo30136w() {
        return TransactionNameSource.CUSTOM;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo30137x() {
        return new SentryNanotimeDate();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo30122j() {
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: p */
    public void mo30129p() {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo30104a(SpanStatus spanStatus) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo30116g(Throwable th) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo30118h(SpanStatus spanStatus) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo30126m(String str) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo30108c(String str, Object obj) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo30133t(String str, Number number) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo30134u(SpanStatus spanStatus, SentryDate sentryDate) {
    }

    @Override // io.sentry.ITransaction
    /* JADX INFO: renamed from: e */
    public void mo30112e(SpanStatus spanStatus, boolean z9, Hint hint) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo30124k(String str, Number number, MeasurementUnit measurementUnit) {
    }
}
