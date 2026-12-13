package io.sentry;

import io.sentry.protocol.SentryId;

/* JADX INFO: renamed from: io.sentry.H0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpSpan implements ISpan {

    /* JADX INFO: renamed from: a */
    public static final NoOpSpan f14157a = new NoOpSpan();

    /* JADX INFO: renamed from: y */
    public static NoOpSpan m16005y() {
        return f14157a;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: d */
    public boolean mo15930d() {
        return false;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: f */
    public boolean mo15934f(SentryDate sentryDate) {
        return false;
    }

    @Override // io.sentry.ISpan
    public String getDescription() {
        return null;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: i */
    public ISpan mo15940i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter) {
        return m16005y();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: o */
    public ISpan mo15948o(String str) {
        return m16005y();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: q */
    public SpanContext mo15950q() {
        return new SpanContext(SentryId.f15745i, SpanId.f14208i, "op", null, null);
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: r */
    public SpanStatus mo15951r() {
        return null;
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: s */
    public SentryDate mo15952s() {
        return new SentryNanotimeDate();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: v */
    public ISpan mo15955v(String str, String str2) {
        return m16005y();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: x */
    public SentryDate mo15957x() {
        return new SentryNanotimeDate();
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: j */
    public void mo15942j() {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: a */
    public void mo15924a(SpanStatus spanStatus) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: g */
    public void mo15936g(Throwable th) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: h */
    public void mo15938h(SpanStatus spanStatus) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: m */
    public void mo15946m(String str) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: c */
    public void mo15928c(String str, Object obj) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: t */
    public void mo15953t(String str, Number number) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: u */
    public void mo15954u(SpanStatus spanStatus, SentryDate sentryDate) {
    }

    @Override // io.sentry.ISpan
    /* JADX INFO: renamed from: k */
    public void mo15944k(String str, Number number, MeasurementUnit measurementUnit) {
    }
}
