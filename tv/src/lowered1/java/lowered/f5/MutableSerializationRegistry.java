package lowered.f5;

/** MutableSerializationRegistry.java (f5.i) */
public final class MutableSerializationRegistry {
    /** Lf5/i; */
    public static Object b;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.f5.MutableSerializationRegistry.$allocate();
        ((api.f5.MutableSerializationRegistry) o0).$init();
        api.f5.MutableSerializationRegistry.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o1 = api.f5.SerializationRegistry$b.$allocate();
        ((api.f5.SerializationRegistry$b) o1).$init();
        o1 = ((api.f5.SerializationRegistry$b) o1).e();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(o1);
        ((api.f5.MutableSerializationRegistry) self).a = o0;
        return;
    }

    /** a()Lf5/i; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.f5.MutableSerializationRegistry.b;
        return o0;
    }

    /** b(Lf5/q;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.f5.MutableSerializationRegistry) self).a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f5.SerializationRegistry.class);
        iA1 = ((api.f5.SerializationRegistry) o0).e(arg1);
        return iA1;
    }

    /** c(Lf5/q;LX4/y;)LX4/g; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.f5.MutableSerializationRegistry) self).a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f5.SerializationRegistry.class);
        arg1 = ((api.f5.SerializationRegistry) o0).f(arg1, arg2);
        return arg1;
    }

    /** d(Lf5/o;LX4/y;)LX4/g; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.f5.MutableSerializationRegistry) self).b(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    try {
                        o0 = api.f5.LegacyProtoKey.$allocate();
                        ((api.f5.LegacyProtoKey) o0).$init(arg1, arg2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    arg1 = caughtError;
                    arg2 = api.f5.TinkBugException.$allocate();
                    o0 = "Creating a LegacyProtoKey failed";
                    ((api.f5.TinkBugException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 5:
                    arg1 = ((api.f5.MutableSerializationRegistry) self).c(arg1, arg2);
                    return arg1;
                case 6:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "access cannot be null";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Lf5/b;)V */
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
                        o0 = api.f5.SerializationRegistry$b.$allocate();
                        o1 = ((api.f5.MutableSerializationRegistry) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.SerializationRegistry.class);
                        ((api.f5.SerializationRegistry$b) o0).$init(o1);
                        arg1 = ((api.f5.SerializationRegistry$b) o0).f(arg1);
                        arg1 = ((api.f5.SerializationRegistry$b) arg1).e();
                        o0 = ((api.f5.MutableSerializationRegistry) self).a;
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

    /** f(Lf5/c;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.f5.SerializationRegistry$b.$allocate();
                        o1 = ((api.f5.MutableSerializationRegistry) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.SerializationRegistry.class);
                        ((api.f5.SerializationRegistry$b) o0).$init(o1);
                        arg1 = ((api.f5.SerializationRegistry$b) o0).g(arg1);
                        arg1 = ((api.f5.SerializationRegistry$b) arg1).e();
                        o0 = ((api.f5.MutableSerializationRegistry) self).a;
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

    /** g(Lf5/j;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.f5.SerializationRegistry$b.$allocate();
                        o1 = ((api.f5.MutableSerializationRegistry) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.SerializationRegistry.class);
                        ((api.f5.SerializationRegistry$b) o0).$init(o1);
                        arg1 = ((api.f5.SerializationRegistry$b) o0).h(arg1);
                        arg1 = ((api.f5.SerializationRegistry$b) arg1).e();
                        o0 = ((api.f5.MutableSerializationRegistry) self).a;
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

    /** h(Lf5/k;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.f5.SerializationRegistry$b.$allocate();
                        o1 = ((api.f5.MutableSerializationRegistry) self).a;
                        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.f5.SerializationRegistry.class);
                        ((api.f5.SerializationRegistry$b) o0).$init(o1);
                        arg1 = ((api.f5.SerializationRegistry$b) o0).i(arg1);
                        arg1 = ((api.f5.SerializationRegistry$b) arg1).e();
                        o0 = ((api.f5.MutableSerializationRegistry) self).a;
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
}
