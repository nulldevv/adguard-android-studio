package io.sentry;

import io.sentry.protocol.SentryId;

/* JADX INFO: renamed from: io.sentry.H0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpSpan implements ISpan {

    /* JADX INFO: renamed from: a */
    public static final NoOpSpan f34009a = new NoOpSpan();

    /* JADX INFO: renamed from: y */
    public static NoOpSpan m30185y() {
        return f34009a;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo30110d() {
        return false;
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

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo30120i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m30185y();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo30128o(String str) {
        return m30185y();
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
        return m30185y();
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

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo30124k(String str, Number number, MeasurementUnit measurementUnit) {
    }
}
