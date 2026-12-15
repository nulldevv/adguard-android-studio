package lowered.H7;

/** locks.kt (H7.c) */
public final class c {
    /** Ljava/lang/Runnable; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;

    /** <init>(Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "checkCancelled";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "interruptedExceptionHandler";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.H7.c) self).$init(o0, arg1, arg2);
        return;
    }

    /** <init>(Ljava/util/concurrent/locks/Lock;Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "lock";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "checkCancelled";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "interruptedExceptionHandler";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.H7.d) self).$init(arg1);
        ((api.H7.c) self).c = arg2;
        ((api.H7.c) self).d = arg3;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.H7.d) self).c();
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l2 = 50L;
                        i0 = ((api.java.util.concurrent.locks.Lock) o0).tryLock(l2, o1);
                        if (i0 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.H7.c) self).c;
                        ((api.java.lang.Runnable) o0).run();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 0; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.H7.c) self).d;
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                case 4:
                    return;
            }
        }
    }
}
