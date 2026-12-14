package lowered.f5;

/** f5.h */
public final class h {
    /** Lf5/h; */
    public static Object b;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.f5.h.$allocate();
        ((api.f5.h) o0).$init();
        api.f5.h.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o1 = api.f5.n$b.$allocate();
        ((api.f5.n$b) o1).$init();
        o1 = ((api.f5.n$b) o1).c();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(o1);
        ((api.f5.h) self).a = o0;
        return;
    }

    /** c()Lf5/h; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.f5.h.b;
        return o0;
    }

    /** a(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.h) self).a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f5.n.class);
        arg1 = ((api.f5.n) o0).c(arg1);
        return arg1;
    }

    /** b(LX4/g;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.h) self).a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f5.n.class);
        arg1 = ((api.f5.n) o0).d(arg1, arg2);
        return arg1;
    }

    /** d(Lf5/l;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.f5.n$b.$allocate();
                        o1 = ((api.f5.h) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.n.class);
                        ((api.f5.n$b) o0).$init(o1);
                        arg1 = ((api.f5.n$b) o0).d(arg1);
                        arg1 = ((api.f5.n$b) arg1).c();
                        o0 = ((api.f5.h) self).a;
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).set(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LX4/w;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.f5.n$b.$allocate();
                        o1 = ((api.f5.h) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.n.class);
                        ((api.f5.n$b) o0).$init(o1);
                        arg1 = ((api.f5.n$b) o0).e(arg1);
                        arg1 = ((api.f5.n$b) arg1).c();
                        o0 = ((api.f5.h) self).a;
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).set(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(LX4/v;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.h) self).a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f5.n.class);
        arg1 = ((api.f5.n) o0).e(arg1, arg2);
        return arg1;
    }
}
