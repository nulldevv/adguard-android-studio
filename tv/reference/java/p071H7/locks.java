package p071H7;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H7.c, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class locks extends locks2 {

    /* JADX INFO: renamed from: c */
    public final Runnable f1944c;

    /* JADX INFO: renamed from: d */
    public final Function1<InterruptedException, Unit> f1945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public locks(Lock lock, Runnable checkCancelled, Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        super(lock);
        Intrinsics.m19859f(lock, "lock");
        Intrinsics.m19859f(checkCancelled, "checkCancelled");
        Intrinsics.m19859f(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f1944c = checkCancelled;
        this.f1945d = interruptedExceptionHandler;
    }

    @Override // p071H7.locks2, p071H7.locks4
    /* JADX INFO: renamed from: b */
    public void mo2294b() {
        while (!m2296c().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f1944c.run();
            } catch (InterruptedException e9) {
                this.f1945d.invoke(e9);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public locks(Runnable checkCancelled, Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        Intrinsics.m19859f(checkCancelled, "checkCancelled");
        Intrinsics.m19859f(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
