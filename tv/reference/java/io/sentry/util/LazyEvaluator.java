package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.m, reason: use source file name */
/* JADX INFO: compiled from: LazyEvaluator.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LazyEvaluator<T> {

    /* JADX INFO: renamed from: a */
    public volatile T f16014a = null;

    /* JADX INFO: renamed from: b */
    public final a<T> f16015b;

    /* JADX INFO: renamed from: io.sentry.util.m$a */
    /* JADX INFO: compiled from: LazyEvaluator.java */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        T mo16045a();
    }

    public LazyEvaluator(a<T> aVar) {
        this.f16015b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public T m18562a() {
        if (this.f16014a == null) {
            synchronized (this) {
                try {
                    if (this.f16014a == null) {
                        this.f16014a = this.f16015b.mo16045a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16014a;
    }

    /* JADX INFO: renamed from: b */
    public void m18563b() {
        synchronized (this) {
            this.f16014a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18564c(T t9) {
        synchronized (this) {
            this.f16014a = t9;
        }
    }
}
