package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.W, reason: use source file name */
/* JADX INFO: compiled from: IScopeObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public interface IScopeObserver {
    /* JADX INFO: renamed from: a */
    void mo16275a(String str, String str2);

    /* JADX INFO: renamed from: b */
    void mo16276b(String str, String str2);

    /* JADX INFO: renamed from: c */
    void mo16277c(Map<String, String> map);

    /* JADX INFO: renamed from: d */
    void mo16278d(SentryId sentryId);

    /* JADX INFO: renamed from: e */
    void mo16279e(Collection<Breadcrumb> collection);

    /* JADX INFO: renamed from: f */
    void mo16280f(Map<String, Object> map);

    /* JADX INFO: renamed from: g */
    void mo16281g(SpanContext spanContext, IScope iScope);

    /* JADX INFO: renamed from: h */
    void mo16282h(Contexts contexts);

    /* JADX INFO: renamed from: i */
    void mo16283i(String str);

    /* JADX INFO: renamed from: l */
    void mo16284l(Breadcrumb breadcrumb);
}
