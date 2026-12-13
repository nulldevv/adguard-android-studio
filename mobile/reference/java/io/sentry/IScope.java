package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.V, reason: use source file name */
/* JADX INFO: compiled from: IScope.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IScope {
    /* JADX INFO: renamed from: A */
    Request mo30383A();

    /* JADX INFO: renamed from: B */
    List<EventProcessor> mo30384B();

    /* JADX INFO: renamed from: C */
    String mo30385C();

    /* JADX INFO: renamed from: D */
    void mo30386D(PropagationContext propagationContext);

    /* JADX INFO: renamed from: a */
    void mo30387a(String str, String str2);

    /* JADX INFO: renamed from: b */
    void mo30388b(String str, String str2);

    void clear();

    /* JADX INFO: renamed from: d */
    void mo30389d(SentryId sentryId);

    /* JADX INFO: renamed from: e */
    void mo30390e();

    /* JADX INFO: renamed from: f */
    Session mo30391f();

    /* JADX INFO: renamed from: g */
    Queue<Breadcrumb> mo30392g();

    Map<String, Object> getExtras();

    SentryLevel getLevel();

    /* JADX INFO: renamed from: h */
    void mo30393h(Breadcrumb breadcrumb, Hint hint);

    /* JADX INFO: renamed from: i */
    ISpan mo30394i();

    /* JADX INFO: renamed from: j */
    IScope clone();

    /* JADX INFO: renamed from: k */
    ITransaction mo30396k();

    /* JADX INFO: renamed from: l */
    SentryId mo30397l();

    /* JADX INFO: renamed from: m */
    PropagationContext mo30398m();

    /* JADX INFO: renamed from: n */
    Session mo30399n();

    /* JADX INFO: renamed from: o */
    Session mo30400o(Scope2.b bVar);

    /* JADX INFO: renamed from: p */
    Scope2.d mo30401p();

    /* JADX INFO: renamed from: q */
    void mo30402q(String str);

    /* JADX INFO: renamed from: r */
    Map<String, String> mo30403r();

    /* JADX INFO: renamed from: s */
    List<Attachment> mo30404s();

    /* JADX INFO: renamed from: t */
    Contexts mo30405t();

    /* JADX INFO: renamed from: u */
    PropagationContext mo30406u(Scope2.a aVar);

    /* JADX INFO: renamed from: v */
    String mo30407v();

    /* JADX INFO: renamed from: w */
    void mo30408w(Scope2.c cVar);

    /* JADX INFO: renamed from: x */
    void mo30409x(ITransaction iTransaction);

    /* JADX INFO: renamed from: y */
    List<String> mo30410y();

    /* JADX INFO: renamed from: z */
    User mo30411z();
}
