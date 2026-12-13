package p553z8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p323e7.Unit;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z8.c, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class locks extends locks2 {

    /* JADX INFO: renamed from: c */
    public final Runnable f42519c;

    /* JADX INFO: renamed from: d */
    public final Function1<InterruptedException, Unit> f42520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public locks(Lock lock, Runnable checkCancelled, Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        super(lock);
        Intrinsics3.m34267g(lock, "lock");
        Intrinsics3.m34267g(checkCancelled, "checkCancelled");
        Intrinsics3.m34267g(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f42519c = checkCancelled;
        this.f42520d = interruptedExceptionHandler;
    }

    @Override // p553z8.locks2, p553z8.locks4
    /* JADX INFO: renamed from: b */
    public void mo40836b() {
        while (!m40838c().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f42519c.run();
            } catch (InterruptedException e10) {
                this.f42520d.invoke(e10);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public locks(Runnable checkCancelled, Function1<? super InterruptedException, Unit> interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        Intrinsics3.m34267g(checkCancelled, "checkCancelled");
        Intrinsics3.m34267g(interruptedExceptionHandler, "interruptedExceptionHandler");
    }
}
