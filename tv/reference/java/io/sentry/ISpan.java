package io.sentry;

/* JADX INFO: renamed from: io.sentry.a0, reason: use source file name */
/* JADX INFO: compiled from: ISpan.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ISpan {
    /* JADX INFO: renamed from: a */
    void mo15924a(SpanStatus spanStatus);

    /* JADX INFO: renamed from: b */
    TraceContext mo15926b();

    /* JADX INFO: renamed from: c */
    void mo15928c(String str, Object obj);

    /* JADX INFO: renamed from: d */
    boolean mo15930d();

    /* JADX INFO: renamed from: f */
    boolean mo15934f(SentryDate sentryDate);

    /* JADX INFO: renamed from: g */
    void mo15936g(Throwable th);

    String getDescription();

    /* JADX INFO: renamed from: h */
    void mo15938h(SpanStatus spanStatus);

    /* JADX INFO: renamed from: i */
    ISpan mo15940i(String str, String str2, SentryDate sentryDate, Instrumenter instrumenter);

    /* JADX INFO: renamed from: j */
    void mo15942j();

    /* JADX INFO: renamed from: k */
    void mo15944k(String str, Number number, MeasurementUnit measurementUnit);

    /* JADX INFO: renamed from: m */
    void mo15946m(String str);

    /* JADX INFO: renamed from: o */
    ISpan mo15948o(String str);

    /* JADX INFO: renamed from: q */
    SpanContext mo15950q();

    /* JADX INFO: renamed from: r */
    SpanStatus mo15951r();

    /* JADX INFO: renamed from: s */
    SentryDate mo15952s();

    /* JADX INFO: renamed from: t */
    void mo15953t(String str, Number number);

    /* JADX INFO: renamed from: u */
    void mo15954u(SpanStatus spanStatus, SentryDate sentryDate);

    /* JADX INFO: renamed from: v */
    ISpan mo15955v(String str, String str2);

    /* JADX INFO: renamed from: x */
    SentryDate mo15957x();
}
