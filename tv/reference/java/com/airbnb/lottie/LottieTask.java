package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p185U4.Logger3;

/* JADX INFO: renamed from: com.airbnb.lottie.L, reason: use source file name */
/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieTask<T> {

    /* JADX INFO: renamed from: e */
    public static Executor f11356e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a */
    public final Set<LottieListener<T>> f11357a;

    /* JADX INFO: renamed from: b */
    public final Set<LottieListener<Throwable>> f11358b;

    /* JADX INFO: renamed from: c */
    public final Handler f11359c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public volatile LottieResult<T> f11360d;

    /* JADX INFO: renamed from: com.airbnb.lottie.L$a */
    /* JADX INFO: compiled from: LottieTask.java */
    public class a extends FutureTask<LottieResult<T>> {
        public a(Callable<LottieResult<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                LottieTask.this.m12601k(get());
            } catch (InterruptedException | ExecutionException e9) {
                LottieTask.this.m12601k(new LottieResult(e9));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: renamed from: c */
    public synchronized LottieTask<T> m12593c(LottieListener<Throwable> lottieListener) {
        try {
            LottieResult<T> lottieResult = this.f11360d;
            if (lottieResult != null && lottieResult.m12589a() != null) {
                lottieListener.onResult(lottieResult.m12589a());
            }
            this.f11358b.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized LottieTask<T> m12594d(LottieListener<T> lottieListener) {
        try {
            LottieResult<T> lottieResult = this.f11360d;
            if (lottieResult != null && lottieResult.m12590b() != null) {
                lottieListener.onResult(lottieResult.m12590b());
            }
            this.f11357a.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m12595e() {
        LottieResult<T> lottieResult = this.f11360d;
        if (lottieResult == null) {
            return;
        }
        if (lottieResult.m12590b() != null) {
            m12598h(lottieResult.m12590b());
        } else {
            m12596f(lottieResult.m12589a());
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m12596f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f11358b);
        if (arrayList.isEmpty()) {
            Logger3.m6534d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(th);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12597g() {
        this.f11359c.post(new Runnable() { // from class: com.airbnb.lottie.K
            @Override // java.lang.Runnable
            public final void run() {
                this.f11355e.m12595e();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m12598h(T t9) {
        Iterator it = new ArrayList(this.f11357a).iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(t9);
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized LottieTask<T> m12599i(LottieListener<Throwable> lottieListener) {
        this.f11358b.remove(lottieListener);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public synchronized LottieTask<T> m12600j(LottieListener<T> lottieListener) {
        this.f11357a.remove(lottieListener);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final void m12601k(@Nullable LottieResult<T> lottieResult) {
        if (this.f11360d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f11360d = lottieResult;
        m12597g();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable, boolean z9) {
        this.f11357a = new LinkedHashSet(1);
        this.f11358b = new LinkedHashSet(1);
        this.f11359c = new Handler(Looper.getMainLooper());
        this.f11360d = null;
        if (!z9) {
            f11356e.execute(new a(callable));
            return;
        }
        try {
            m12601k(callable.call());
        } catch (Throwable th) {
            m12601k(new LottieResult<>(th));
        }
    }
}
