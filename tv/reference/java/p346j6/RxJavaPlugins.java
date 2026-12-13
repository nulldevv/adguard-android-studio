package p346j6;

import java.util.Objects;
import java.util.concurrent.Executor;
import p213X5.Observable;
import p213X5.Observer2;
import p213X5.Scheduler2;
import p231Z5.CompositeException;
import p231Z5.MissingBackpressureException;
import p231Z5.OnErrorNotImplementedException;
import p231Z5.UndeliverableException;
import p241a6.Consumer2;
import p241a6.Function2;
import p241a6.Supplier2;
import p316g6.ExecutorScheduler;
import p326h6.ExceptionHelper;

/* JADX INFO: renamed from: j6.a, reason: use source file name */
/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RxJavaPlugins {

    /* JADX INFO: renamed from: a */
    public static volatile Consumer2<? super Throwable> f16279a;

    /* JADX INFO: renamed from: b */
    public static volatile Function2<? super Runnable, ? extends Runnable> f16280b;

    /* JADX INFO: renamed from: c */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f16281c;

    /* JADX INFO: renamed from: d */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f16282d;

    /* JADX INFO: renamed from: e */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f16283e;

    /* JADX INFO: renamed from: f */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f16284f;

    /* JADX INFO: renamed from: g */
    public static volatile Function2<? super Scheduler2, ? extends Scheduler2> f16285g;

    /* JADX INFO: renamed from: h */
    public static volatile Function2<? super Observable, ? extends Observable> f16286h;

    /* JADX INFO: renamed from: a */
    public static <T, R> R m18847a(Function2<T, R> function2, T t9) {
        try {
            return function2.apply(t9);
        } catch (Throwable th) {
            throw ExceptionHelper.m15368d(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m18848b(Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2, Supplier2<Scheduler2> supplier2) {
        Object objM18847a = m18847a(function2, supplier2);
        Objects.requireNonNull(objM18847a, "Scheduler Supplier result can't be null");
        return (Scheduler2) objM18847a;
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m18849c(Supplier2<Scheduler2> supplier2) {
        try {
            Scheduler2 scheduler2 = supplier2.get();
            Objects.requireNonNull(scheduler2, "Scheduler Supplier result can't be null");
            return scheduler2;
        } catch (Throwable th) {
            throw ExceptionHelper.m15368d(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Scheduler2 m18850d(Executor executor, boolean z9, boolean z10) {
        return new ExecutorScheduler(executor, z9, z10);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m18851e(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f16281c;
        return function2 == null ? m18849c(supplier2) : m18848b(function2, supplier2);
    }

    /* JADX INFO: renamed from: f */
    public static Scheduler2 m18852f(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f16283e;
        return function2 == null ? m18849c(supplier2) : m18848b(function2, supplier2);
    }

    /* JADX INFO: renamed from: g */
    public static Scheduler2 m18853g(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f16284f;
        return function2 == null ? m18849c(supplier2) : m18848b(function2, supplier2);
    }

    /* JADX INFO: renamed from: h */
    public static Scheduler2 m18854h(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f16282d;
        return function2 == null ? m18849c(supplier2) : m18848b(function2, supplier2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m18855i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* JADX INFO: renamed from: j */
    public static <T> Observable<T> m18856j(Observable<T> observable) {
        Function2<? super Observable, ? extends Observable> function2 = f16286h;
        return function2 != null ? (Observable) m18847a(function2, observable) : observable;
    }

    /* JADX INFO: renamed from: k */
    public static void m18857k(Throwable th) {
        Consumer2<? super Throwable> consumer2 = f16279a;
        if (th == null) {
            th = ExceptionHelper.m15365a("onError called with a null Throwable.");
        } else if (!m18855i(th)) {
            th = new UndeliverableException(th);
        }
        if (consumer2 != null) {
            try {
                consumer2.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m18861o(th2);
            }
        }
        th.printStackTrace();
        m18861o(th);
    }

    /* JADX INFO: renamed from: l */
    public static Runnable m18858l(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        Function2<? super Runnable, ? extends Runnable> function2 = f16280b;
        return function2 == null ? runnable : (Runnable) m18847a(function2, runnable);
    }

    /* JADX INFO: renamed from: m */
    public static Scheduler2 m18859m(Scheduler2 scheduler2) {
        Function2<? super Scheduler2, ? extends Scheduler2> function2 = f16285g;
        return function2 == null ? scheduler2 : (Scheduler2) m18847a(function2, scheduler2);
    }

    /* JADX INFO: renamed from: o */
    public static void m18861o(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* JADX INFO: renamed from: n */
    public static <T> Observer2<? super T> m18860n(Observable<T> observable, Observer2<? super T> observer2) {
        return observer2;
    }
}
