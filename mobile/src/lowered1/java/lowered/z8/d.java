package lowered.z8;

/** locks.kt (z8.d) */
public final class d {
    /** Ljava/util/concurrent/locks/Lock; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.z8.d) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/locks/Lock;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "lock";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z8.d) self).b = arg1;
        return;
    }

    /** <init>(Ljava/util/concurrent/locks/Lock;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
                    ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
                case 2:
                    ((api.z8.d) self).$init(arg1);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z8.d) self).b;
        ((api.java.util.concurrent.locks.Lock) o0).unlock();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z8.d) self).b;
        ((api.java.util.concurrent.locks.Lock) o0).lock();
        return;
    }

    /** c()Ljava/util/concurrent/locks/Lock; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z8.d) self).b;
        return o0;
    }
}
