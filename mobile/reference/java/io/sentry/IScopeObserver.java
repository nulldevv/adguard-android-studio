package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.W, reason: use source file name */
/* JADX INFO: compiled from: IScopeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IScopeObserver {
    /* JADX INFO: renamed from: a */
    void mo30455a(String str, String str2);

    /* JADX INFO: renamed from: b */
    void mo30456b(String str, String str2);

    /* JADX INFO: renamed from: c */
    void mo30457c(Map<String, String> map);

    /* JADX INFO: renamed from: d */
    void mo30458d(SentryId sentryId);

    /* JADX INFO: renamed from: e */
    void mo30459e(Collection<Breadcrumb> collection);

    /* JADX INFO: renamed from: f */
    void mo30460f(Map<String, Object> map);

    /* JADX INFO: renamed from: g */
    void mo30461g(SpanContext spanContext, IScope iScope);

    /* JADX INFO: renamed from: h */
    void mo30462h(Contexts contexts);

    /* JADX INFO: renamed from: i */
    void mo30463i(String str);

    /* JADX INFO: renamed from: l */
    void mo30464l(Breadcrumb breadcrumb);
}
