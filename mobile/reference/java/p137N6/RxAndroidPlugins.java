package p137N6;

import java.util.concurrent.Callable;
import p157P6.Scheduler2;
import p177R6.C1895b;
import p187S6.Function2;

/* JADX INFO: renamed from: N6.a, reason: use source file name */
/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RxAndroidPlugins {

    /* JADX INFO: renamed from: a */
    public static volatile Function2<Callable<Scheduler2>, Scheduler2> f7591a;

    /* JADX INFO: renamed from: b */
    public static volatile Function2<Scheduler2, Scheduler2> f7592b;

    /* JADX INFO: renamed from: a */
    public static <T, R> R m8820a(Function2<T, R> function2, T t10) {
        try {
            return function2.apply(t10);
        } catch (Throwable th) {
            throw C1895b.m10371a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m8821b(Function2<Callable<Scheduler2>, Scheduler2> function2, Callable<Scheduler2> callable) {
        Scheduler2 scheduler2 = (Scheduler2) m8820a(function2, callable);
        if (scheduler2 != null) {
            return scheduler2;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m8822c(Callable<Scheduler2> callable) {
        try {
            Scheduler2 scheduler2Call = callable.call();
            if (scheduler2Call != null) {
                return scheduler2Call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw C1895b.m10371a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Scheduler2 m8823d(Callable<Scheduler2> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function2<Callable<Scheduler2>, Scheduler2> function2 = f7591a;
        return function2 == null ? m8822c(callable) : m8821b(function2, callable);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m8824e(Scheduler2 scheduler2) {
        if (scheduler2 == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function2<Scheduler2, Scheduler2> function2 = f7592b;
        return function2 == null ? scheduler2 : (Scheduler2) m8820a(function2, scheduler2);
    }
}
