package p195V5;

import java.util.concurrent.Callable;
import p213X5.Scheduler2;
import p231Z5.C1959b;
import p241a6.Function2;

/* JADX INFO: renamed from: V5.a, reason: use source file name */
/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RxAndroidPlugins {

    /* JADX INFO: renamed from: a */
    public static volatile Function2<Callable<Scheduler2>, Scheduler2> f5948a;

    /* JADX INFO: renamed from: b */
    public static volatile Function2<Scheduler2, Scheduler2> f5949b;

    /* JADX INFO: renamed from: a */
    public static <T, R> R m6973a(Function2<T, R> function2, T t9) {
        try {
            return function2.apply(t9);
        } catch (Throwable th) {
            throw C1959b.m8484a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler2 m6974b(Function2<Callable<Scheduler2>, Scheduler2> function2, Callable<Scheduler2> callable) {
        Scheduler2 scheduler2 = (Scheduler2) m6973a(function2, callable);
        if (scheduler2 != null) {
            return scheduler2;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* JADX INFO: renamed from: c */
    public static Scheduler2 m6975c(Callable<Scheduler2> callable) {
        try {
            Scheduler2 scheduler2Call = callable.call();
            if (scheduler2Call != null) {
                return scheduler2Call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw C1959b.m8484a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Scheduler2 m6976d(Callable<Scheduler2> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function2<Callable<Scheduler2>, Scheduler2> function2 = f5948a;
        return function2 == null ? m6975c(callable) : m6974b(function2, callable);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler2 m6977e(Scheduler2 scheduler2) {
        if (scheduler2 == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function2<Scheduler2, Scheduler2> function2 = f5949b;
        return function2 == null ? scheduler2 : (Scheduler2) m6973a(function2, scheduler2);
    }
}
