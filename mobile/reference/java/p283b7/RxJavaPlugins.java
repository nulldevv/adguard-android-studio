package p283b7;

import java.util.Objects;
import java.util.concurrent.Executor;
import p157P6.Observable;
import p157P6.Observer2;
import p157P6.Scheduler2;
import p177R6.CompositeException;
import p177R6.MissingBackpressureException;
import p177R6.OnErrorNotImplementedException;
import p177R6.UndeliverableException;
import p187S6.Consumer2;
import p187S6.Function2;
import p187S6.Supplier2;
import p247Y6.ExecutorScheduler;
import p257Z6.ExceptionHelper;

/* JADX INFO: renamed from: b7.a, reason: use source file name */
/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RxJavaPlugins {

    /* JADX INFO: renamed from: a */
    public static volatile Consumer2<? super Throwable> f14314a;

    /* JADX INFO: renamed from: b */
    public static volatile Function2<? super Runnable, ? extends Runnable> f14315b;

    /* JADX INFO: renamed from: c */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f14316c;

    /* JADX INFO: renamed from: d */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f14317d;

    /* JADX INFO: renamed from: e */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f14318e;

    /* JADX INFO: renamed from: f */
    public static volatile Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> f14319f;

    /* JADX INFO: renamed from: g */
    public static volatile Function2<? super Scheduler2, ? extends Scheduler2> f14320g;

    /* JADX INFO: renamed from: h */
    public static volatile Function2<? super Observable, ? extends Observable> f14321h;

    /* JADX INFO: renamed from: a */
    public static <T, R> R m15676a(Function2<T, R> function2, T t10) {
        try {
            return function2.apply(t10);
        } catch (Throwable th) {
            throw ExceptionHelper.m14088d(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m15677b(Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2, Supplier2<Scheduler2> supplier2) {
        Object objM15676a = m15676a(function2, supplier2);
        Objects.requireNonNull(objM15676a, "Scheduler Supplier result can't be null");
        return (Scheduler2) objM15676a;
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m15678c(Supplier2<Scheduler2> supplier2) {
        try {
            Scheduler2 scheduler2 = supplier2.get();
            Objects.requireNonNull(scheduler2, "Scheduler Supplier result can't be null");
            return scheduler2;
        } catch (Throwable th) {
            throw ExceptionHelper.m14088d(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Scheduler2 m15679d(Executor executor, boolean z9, boolean z10) {
        return new ExecutorScheduler(executor, z9, z10);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m15680e(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f14316c;
        return function2 == null ? m15678c(supplier2) : m15677b(function2, supplier2);
    }

    /* JADX INFO: renamed from: f */
    public static Scheduler2 m15681f(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f14318e;
        return function2 == null ? m15678c(supplier2) : m15677b(function2, supplier2);
    }

    /* JADX INFO: renamed from: g */
    public static Scheduler2 m15682g(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f14319f;
        return function2 == null ? m15678c(supplier2) : m15677b(function2, supplier2);
    }

    /* JADX INFO: renamed from: h */
    public static Scheduler2 m15683h(Supplier2<Scheduler2> supplier2) {
        Objects.requireNonNull(supplier2, "Scheduler Supplier can't be null");
        Function2<? super Supplier2<Scheduler2>, ? extends Scheduler2> function2 = f14317d;
        return function2 == null ? m15678c(supplier2) : m15677b(function2, supplier2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m15684i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* JADX INFO: renamed from: j */
    public static <T> Observable<T> m15685j(Observable<T> observable) {
        Function2<? super Observable, ? extends Observable> function2 = f14321h;
        return function2 != null ? (Observable) m15676a(function2, observable) : observable;
    }

    /* JADX INFO: renamed from: k */
    public static void m15686k(Throwable th) {
        Consumer2<? super Throwable> consumer2 = f14314a;
        if (th == null) {
            th = ExceptionHelper.m14085a("onError called with a null Throwable.");
        } else if (!m15684i(th)) {
            th = new UndeliverableException(th);
        }
        if (consumer2 != null) {
            try {
                consumer2.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m15690o(th2);
            }
        }
        th.printStackTrace();
        m15690o(th);
    }

    /* JADX INFO: renamed from: l */
    public static Runnable m15687l(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        Function2<? super Runnable, ? extends Runnable> function2 = f14315b;
        return function2 == null ? runnable : (Runnable) m15676a(function2, runnable);
    }

    /* JADX INFO: renamed from: m */
    public static Scheduler2 m15688m(Scheduler2 scheduler2) {
        Function2<? super Scheduler2, ? extends Scheduler2> function2 = f14320g;
        return function2 == null ? scheduler2 : (Scheduler2) m15676a(function2, scheduler2);
    }

    /* JADX INFO: renamed from: o */
    public static void m15690o(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* JADX INFO: renamed from: n */
    public static <T> Observer2<? super T> m15689n(Observable<T> observable, Observer2<? super T> observer2) {
        return observer2;
    }
}
