package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.m, reason: use source file name */
/* JADX INFO: compiled from: LazyEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyEvaluator<T> {

    /* JADX INFO: renamed from: a */
    public volatile T f35866a = null;

    /* JADX INFO: renamed from: b */
    public final a<T> f35867b;

    /* JADX INFO: renamed from: io.sentry.util.m$a */
    /* JADX INFO: compiled from: LazyEvaluator.java */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        T mo30225a();
    }

    public LazyEvaluator(a<T> aVar) {
        this.f35867b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public T m32742a() {
        if (this.f35866a == null) {
            synchronized (this) {
                try {
                    if (this.f35866a == null) {
                        this.f35866a = this.f35867b.mo30225a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f35866a;
    }

    /* JADX INFO: renamed from: b */
    public void m32743b() {
        synchronized (this) {
            this.f35866a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32744c(T t10) {
        synchronized (this) {
            this.f35866a = t10;
        }
    }
}
