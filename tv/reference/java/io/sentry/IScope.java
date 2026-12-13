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
/* JADX INFO: loaded from: classes2.dex */
public interface IScope {
    /* JADX INFO: renamed from: A */
    Request mo16203A();

    /* JADX INFO: renamed from: B */
    List<EventProcessor> mo16204B();

    /* JADX INFO: renamed from: C */
    String mo16205C();

    /* JADX INFO: renamed from: D */
    void mo16206D(PropagationContext propagationContext);

    /* JADX INFO: renamed from: a */
    void mo16207a(String str, String str2);

    /* JADX INFO: renamed from: b */
    void mo16208b(String str, String str2);

    void clear();

    /* JADX INFO: renamed from: d */
    void mo16209d(SentryId sentryId);

    /* JADX INFO: renamed from: e */
    void mo16210e();

    /* JADX INFO: renamed from: f */
    Session mo16211f();

    /* JADX INFO: renamed from: g */
    Queue<Breadcrumb> mo16212g();

    Map<String, Object> getExtras();

    SentryLevel getLevel();

    /* JADX INFO: renamed from: h */
    void mo16213h(Breadcrumb breadcrumb, Hint hint);

    /* JADX INFO: renamed from: i */
    ISpan mo16214i();

    /* JADX INFO: renamed from: j */
    IScope clone();

    /* JADX INFO: renamed from: k */
    ITransaction mo16216k();

    /* JADX INFO: renamed from: l */
    SentryId mo16217l();

    /* JADX INFO: renamed from: m */
    PropagationContext mo16218m();

    /* JADX INFO: renamed from: n */
    Session mo16219n();

    /* JADX INFO: renamed from: o */
    Session mo16220o(Scope2.b bVar);

    /* JADX INFO: renamed from: p */
    Scope2.d mo16221p();

    /* JADX INFO: renamed from: q */
    void mo16222q(String str);

    /* JADX INFO: renamed from: r */
    Map<String, String> mo16223r();

    /* JADX INFO: renamed from: s */
    List<Attachment> mo16224s();

    /* JADX INFO: renamed from: t */
    Contexts mo16225t();

    /* JADX INFO: renamed from: u */
    PropagationContext mo16226u(Scope2.a aVar);

    /* JADX INFO: renamed from: v */
    String mo16227v();

    /* JADX INFO: renamed from: w */
    void mo16228w(Scope2.c cVar);

    /* JADX INFO: renamed from: x */
    void mo16229x(ITransaction iTransaction);

    /* JADX INFO: renamed from: y */
    List<String> mo16230y();

    /* JADX INFO: renamed from: z */
    User mo16231z();
}
