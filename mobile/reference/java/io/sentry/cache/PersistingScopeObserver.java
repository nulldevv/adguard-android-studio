package io.sentry.cache;

import io.sentry.Breadcrumb;
import io.sentry.IScope;
import io.sentry.JsonDeserializer2;
import io.sentry.ScopeObserverAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanContext;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.cache.q, reason: use source file name */
/* JADX INFO: compiled from: PersistingScopeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PersistingScopeObserver extends ScopeObserverAdapter {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35207a;

    public PersistingScopeObserver(SentryOptions sentryOptions) {
        this.f35207a = sentryOptions;
    }

    /* JADX INFO: renamed from: B */
    public static <T> T m31593B(SentryOptions sentryOptions, String str, Class<T> cls) {
        return (T) m31594C(sentryOptions, str, cls, null);
    }

    /* JADX INFO: renamed from: C */
    public static <T, R> T m31594C(SentryOptions sentryOptions, String str, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return (T) CacheUtils.m31572c(sentryOptions, ".scope-cache", str, cls, jsonDeserializer2);
    }

    /* JADX INFO: renamed from: E */
    public static <T> void m31595E(SentryOptions sentryOptions, T t10, String str) {
        CacheUtils.m31573d(sentryOptions, t10, ".scope-cache", str);
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m31604A(String str) {
        if (str == null) {
            m31607s("transaction.json");
        } else {
            m31606F(str, "transaction.json");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m31605D(final Runnable runnable) {
        if (Thread.currentThread().getName().contains("SentryExecutor")) {
            runnable.run();
            return;
        }
        try {
            this.f35207a.getExecutorService().submit(new Runnable() { // from class: io.sentry.cache.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35202e.m31608t(runnable);
                }
            });
        } catch (Throwable th) {
            this.f35207a.getLogger().mo30036b(SentryLevel.ERROR, "Serialization task could not be scheduled", th);
        }
    }

    /* JADX INFO: renamed from: F */
    public final <T> void m31606F(T t10, String str) {
        m31595E(this.f35207a, t10, str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: c */
    public void mo30457c(final Map<String, String> map) {
        m31605D(new Runnable() { // from class: io.sentry.cache.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f35190e.m31613y(map);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: d */
    public void mo30458d(final SentryId sentryId) {
        m31605D(new Runnable() { // from class: io.sentry.cache.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f35198e.m31612x(sentryId);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: e */
    public void mo30459e(final Collection<Breadcrumb> collection) {
        m31605D(new Runnable() { // from class: io.sentry.cache.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f35196e.m31609u(collection);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: f */
    public void mo30460f(final Map<String, Object> map) {
        m31605D(new Runnable() { // from class: io.sentry.cache.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f35194e.m31611w(map);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: g */
    public void mo30461g(final SpanContext spanContext, final IScope iScope) {
        m31605D(new Runnable() { // from class: io.sentry.cache.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f35204e.m31614z(spanContext, iScope);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: h */
    public void mo30462h(final Contexts contexts) {
        m31605D(new Runnable() { // from class: io.sentry.cache.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f35192e.m31610v(contexts);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: i */
    public void mo30463i(final String str) {
        m31605D(new Runnable() { // from class: io.sentry.cache.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f35200e.m31604A(str);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m31607s(String str) {
        CacheUtils.m31570a(this.f35207a, ".scope-cache", str);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m31608t(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.f35207a.getLogger().mo30036b(SentryLevel.ERROR, "Serialization task failed", th);
        }
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m31609u(Collection collection) {
        m31606F(collection, "breadcrumbs.json");
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m31610v(Contexts contexts) {
        m31606F(contexts, "contexts.json");
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m31611w(Map map) {
        m31606F(map, "extras.json");
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m31612x(SentryId sentryId) {
        m31606F(sentryId, "replay.json");
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m31613y(Map map) {
        m31606F(map, "tags.json");
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m31614z(SpanContext spanContext, IScope iScope) {
        if (spanContext == null) {
            m31606F(iScope.mo30398m().m30498h(), "trace.json");
        } else {
            m31606F(spanContext, "trace.json");
        }
    }
}
