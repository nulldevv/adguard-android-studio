package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.g1, reason: use source file name */
/* JADX INFO: compiled from: ScopeObserverAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ScopeObserverAdapter implements IScopeObserver {
    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: c */
    public void mo30457c(Map<String, String> map) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: d */
    public void mo30458d(SentryId sentryId) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: e */
    public void mo30459e(Collection<Breadcrumb> collection) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: f */
    public void mo30460f(Map<String, Object> map) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: h */
    public void mo30462h(Contexts contexts) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: i */
    public void mo30463i(String str) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: l */
    public void mo30464l(Breadcrumb breadcrumb) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: a */
    public void mo30455a(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: b */
    public void mo30456b(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: g */
    public void mo30461g(SpanContext spanContext, IScope iScope) {
    }
}
