package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.g1, reason: use source file name */
/* JADX INFO: compiled from: ScopeObserverAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScopeObserverAdapter implements IScopeObserver {
    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: c */
    public void mo16277c(Map<String, String> map) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: d */
    public void mo16278d(SentryId sentryId) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: e */
    public void mo16279e(Collection<Breadcrumb> collection) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: f */
    public void mo16280f(Map<String, Object> map) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: h */
    public void mo16282h(Contexts contexts) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: i */
    public void mo16283i(String str) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: l */
    public void mo16284l(Breadcrumb breadcrumb) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: a */
    public void mo16275a(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: b */
    public void mo16276b(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    /* JADX INFO: renamed from: g */
    public void mo16281g(SpanContext spanContext, IScope iScope) {
    }
}
