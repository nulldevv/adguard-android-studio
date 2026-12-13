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
import p246Y5.Logger3;

/* JADX INFO: renamed from: com.airbnb.lottie.L, reason: use source file name */
/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieTask<T> {

    /* JADX INFO: renamed from: e */
    public static Executor f25743e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a */
    public final Set<LottieListener<T>> f25744a;

    /* JADX INFO: renamed from: b */
    public final Set<LottieListener<Throwable>> f25745b;

    /* JADX INFO: renamed from: c */
    public final Handler f25746c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public volatile LottieResult<T> f25747d;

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
                LottieTask.this.m24578k(get());
            } catch (InterruptedException | ExecutionException e10) {
                LottieTask.this.m24578k(new LottieResult(e10));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: renamed from: c */
    public synchronized LottieTask<T> m24570c(LottieListener<Throwable> lottieListener) {
        try {
            LottieResult<T> lottieResult = this.f25747d;
            if (lottieResult != null && lottieResult.m24566a() != null) {
                lottieListener.onResult(lottieResult.m24566a());
            }
            this.f25745b.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized LottieTask<T> m24571d(LottieListener<T> lottieListener) {
        try {
            LottieResult<T> lottieResult = this.f25747d;
            if (lottieResult != null && lottieResult.m24567b() != null) {
                lottieListener.onResult(lottieResult.m24567b());
            }
            this.f25744a.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m24572e() {
        LottieResult<T> lottieResult = this.f25747d;
        if (lottieResult == null) {
            return;
        }
        if (lottieResult.m24567b() != null) {
            m24575h(lottieResult.m24567b());
        } else {
            m24573f(lottieResult.m24566a());
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m24573f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f25745b);
        if (arrayList.isEmpty()) {
            Logger3.m13825d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(th);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24574g() {
        this.f25746c.post(new Runnable() { // from class: com.airbnb.lottie.K
            @Override // java.lang.Runnable
            public final void run() {
                this.f25742e.m24572e();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m24575h(T t10) {
        Iterator it = new ArrayList(this.f25744a).iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(t10);
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized LottieTask<T> m24576i(LottieListener<Throwable> lottieListener) {
        this.f25745b.remove(lottieListener);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public synchronized LottieTask<T> m24577j(LottieListener<T> lottieListener) {
        this.f25744a.remove(lottieListener);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final void m24578k(@Nullable LottieResult<T> lottieResult) {
        if (this.f25747d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f25747d = lottieResult;
        m24574g();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable, boolean z9) {
        this.f25744a = new LinkedHashSet(1);
        this.f25745b = new LinkedHashSet(1);
        this.f25746c = new Handler(Looper.getMainLooper());
        this.f25747d = null;
        if (!z9) {
            f25743e.execute(new a(callable));
            return;
        }
        try {
            m24578k(callable.call());
        } catch (Throwable th) {
            m24578k(new LottieResult<>(th));
        }
    }
}
