package io.sentry;

/* JADX INFO: renamed from: io.sentry.a0, reason: use source file name */
/* JADX INFO: compiled from: ISpan.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ISpan {
    /* JADX INFO: renamed from: a */
    void mo30104a(SpanStatus spanStatus);

    /* JADX INFO: renamed from: b */
    TraceContext mo30106b();

    /* JADX INFO: renamed from: c */
    void mo30108c(String str, Object obj);

    /* JADX INFO: renamed from: d */
    boolean mo30110d();

    /* JADX INFO: renamed from: f */
    boolean mo30114f(SentryDate sentryDate);

    /* JADX INFO: renamed from: g */
    void mo30116g(Throwable th);

    String getDescription();

    /* JADX INFO: renamed from: h */
    void mo30118h(SpanStatus spanStatus);

    /* JADX INFO: renamed from: i */
    ISpan mo30120i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter);

    /* JADX INFO: renamed from: j */
    void mo30122j();

    /* JADX INFO: renamed from: k */
    void mo30124k(String str, Number number, MeasurementUnit measurementUnit);

    /* JADX INFO: renamed from: m */
    void mo30126m(String str);

    /* JADX INFO: renamed from: o */
    ISpan mo30128o(String str);

    /* JADX INFO: renamed from: q */
    SpanContext mo30130q();

    /* JADX INFO: renamed from: r */
    SpanStatus mo30131r();

    /* JADX INFO: renamed from: s */
    SentryDate mo30132s();

    /* JADX INFO: renamed from: t */
    void mo30133t(String str, Number number);

    /* JADX INFO: renamed from: u */
    void mo30134u(SpanStatus spanStatus, SentryDate sentryDate);

    /* JADX INFO: renamed from: v */
    ISpan mo30135v(String str, String str2);

    /* JADX INFO: renamed from: x */
    SentryDate mo30137x();
}
