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
/* JADX INFO: loaded from: classes2.dex */
public final class PersistingScopeObserver extends ScopeObserverAdapter {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f15355a;

    public PersistingScopeObserver(SentryOptions sentryOptions) {
        this.f15355a = sentryOptions;
    }

    /* JADX INFO: renamed from: B */
    public static <T> T m17413B(SentryOptions sentryOptions, String str, Class<T> cls) {
        return (T) m17414C(sentryOptions, str, cls, null);
    }

    /* JADX INFO: renamed from: C */
    public static <T, R> T m17414C(SentryOptions sentryOptions, String str, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return (T) CacheUtils.m17392c(sentryOptions, ".scope-cache", str, cls, jsonDeserializer2);
    }

    /* JADX INFO: renamed from: E */
    public static <T> void m17415E(SentryOptions sentryOptions, T t9, String str) {
        CacheUtils.m17393d(sentryOptions, t9, ".scope-cache", str);
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m17424A(String str) {
        if (str == null) {
            m17427s("transaction.json");
        } else {
            m17426F(str, "transaction.json");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m17425D(final Runnable runnable) {
        if (Thread.currentThread().getName().contains("SentryExecutor")) {
            runnable.run();
            return;
        }
        try {
            this.f15355a.getExecutorService().submit(new Runnable() { // from class: io.sentry.cache.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15350e.m17428t(runnable);
                }
            });
        } catch (Throwable th) {
            this.f15355a.getLogger().mo15856b(SentryLevel.ERROR, "Serialization task could not be scheduled", th);
        }
    }

    /* JADX INFO: renamed from: F */
    public final <T> void m17426F(T t9, String str) {
        m17415E(this.f15355a, t9, str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: c */
    public void mo16277c(final Map<String, String> map) {
        m17425D(new Runnable() { // from class: io.sentry.cache.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f15338e.m17433y(map);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: d */
    public void mo16278d(final SentryId sentryId) {
        m17425D(new Runnable() { // from class: io.sentry.cache.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f15346e.m17432x(sentryId);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: e */
    public void mo16279e(final Collection<Breadcrumb> collection) {
        m17425D(new Runnable() { // from class: io.sentry.cache.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f15344e.m17429u(collection);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: f */
    public void mo16280f(final Map<String, Object> map) {
        m17425D(new Runnable() { // from class: io.sentry.cache.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f15342e.m17431w(map);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: g */
    public void mo16281g(final SpanContext spanContext, final IScope iScope) {
        m17425D(new Runnable() { // from class: io.sentry.cache.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f15352e.m17434z(spanContext, iScope);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: h */
    public void mo16282h(final Contexts contexts) {
        m17425D(new Runnable() { // from class: io.sentry.cache.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f15340e.m17430v(contexts);
            }
        });
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: i */
    public void mo16283i(final String str) {
        m17425D(new Runnable() { // from class: io.sentry.cache.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f15348e.m17424A(str);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m17427s(String str) {
        CacheUtils.m17390a(this.f15355a, ".scope-cache", str);
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m17428t(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.f15355a.getLogger().mo15856b(SentryLevel.ERROR, "Serialization task failed", th);
        }
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m17429u(Collection collection) {
        m17426F(collection, "breadcrumbs.json");
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m17430v(Contexts contexts) {
        m17426F(contexts, "contexts.json");
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m17431w(Map map) {
        m17426F(map, "extras.json");
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m17432x(SentryId sentryId) {
        m17426F(sentryId, "replay.json");
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m17433y(Map map) {
        m17426F(map, "tags.json");
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m17434z(SpanContext spanContext, IScope iScope) {
        if (spanContext == null) {
            m17426F(iScope.mo16218m().m16318h(), "trace.json");
        } else {
            m17426F(spanContext, "trace.json");
        }
    }
}
