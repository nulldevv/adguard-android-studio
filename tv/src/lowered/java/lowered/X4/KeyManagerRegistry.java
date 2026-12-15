package lowered.X4;

/** KeyManagerRegistry.java (X4.j) */
public final class KeyManagerRegistry {
    /** Ljava/util/logging/Logger; */
    public static Object b;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X4.KeyManagerRegistry.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        api.X4.KeyManagerRegistry.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.X4.KeyManagerRegistry) self).a = o0;
        return;
    }

    /** <init>(LX4/j;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        arg1 = ((api.X4.KeyManagerRegistry) arg1).a;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(arg1);
        ((api.X4.KeyManagerRegistry) self).a = o0;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        ((api.java.lang.Object) arg1).$getClass();
        return arg1;
    }

    /** b(Lf5/d;)LX4/j$b; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X4.KeyManagerRegistry$a.$allocate();
        ((api.X4.KeyManagerRegistry$a) o0).$init(arg1);
        return o0;
    }

    /** i(Ljava/util/Set;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i1 = 1;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class.class);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = ((api.java.lang.Class) o2).getCanonicalName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 0;
                    o1 = null;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/Class;)LX4/h; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = api.X4.KeyManagerRegistry.a(arg2);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
        arg1 = ((api.X4.KeyManagerRegistry) self).e(arg1, arg2);
        return arg1;
    }

    /** d(Ljava/lang/String;)LX4/j$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X4.KeyManagerRegistry) self).a;
                        i0 = ((api.java.util.Map) o0).containsKey(arg1);
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.X4.KeyManagerRegistry) self).a;
                        arg1 = ((api.java.util.Map) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.X4.KeyManagerRegistry$b.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "No key manager found for key type ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/Class;)LX4/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.X4.KeyManagerRegistry) self).d(arg1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.X4.KeyManagerRegistry$b) arg1).b();
                    return arg1;
                case 2:
                    o0 = ((api.X4.KeyManagerRegistry$b) arg1).d();
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.X4.KeyManagerRegistry$b) arg1).a(arg2);
                    return arg1;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Primitive type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " not supported by key manager of type ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.X4.KeyManagerRegistry$b) arg1).c();
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = ", supported primitives: ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = ((api.X4.KeyManagerRegistry$b) arg1).d();
                    arg1 = api.X4.KeyManagerRegistry.i(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Ljava/lang/String;)LX4/h; */
    public static Object f(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X4.KeyManagerRegistry) self).d(arg1);
        arg1 = ((api.X4.KeyManagerRegistry$b) arg1).b();
        return arg1;
    }

    /** g(Lf5/d;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.f5.KeyTypeManager) arg1).a();
                        i0 = ((api.c5.TinkFipsUtil$b) o0).isCompatible();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.X4.KeyManagerRegistry.b(arg1);
                        i0 = 0;
                        o0 = null;
                        ((api.X4.KeyManagerRegistry) self).h(arg1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "failed to register key manager ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        arg1 = ((api.java.lang.Object) arg1).$getClass();
                        ((api.java.lang.StringBuilder) o1).append$2(arg1);
                        arg1 = " as it is not FIPS compatible.";
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(LX4/j$b;Z)V */
    public static void h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X4.KeyManagerRegistry$b) arg1).b();
                        o0 = ((api.X4.KeyManager) o0).c();
                        o1 = ((api.X4.KeyManagerRegistry) self).a;
                        o1 = ((api.java.util.Map) o1).get(o0);
                        o1 = bridge.Runtime.cast(o1, api.X4.KeyManagerRegistry$b.class);
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.X4.KeyManagerRegistry$b) o1).c();
                        o3 = ((api.X4.KeyManagerRegistry$b) arg1).c();
                        i2 = ((api.java.lang.Object) o2).$equals(o3);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        oA2 = api.X4.KeyManagerRegistry.b;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Attempted overwrite of a registered key manager for key type ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.util.logging.Logger) oA2).warning(o2);
                        oA2 = api.java.security.GeneralSecurityException.$allocate();
                        o2 = "typeUrl (%s) is already registered with %s, cannot be re-registered with %s";
                        o1 = ((api.X4.KeyManagerRegistry$b) o1).c();
                        o1 = ((api.java.lang.Class) o1).getName();
                        arg1 = ((api.X4.KeyManagerRegistry$b) arg1).c();
                        arg1 = ((api.java.lang.Class) arg1).getName();
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) arg1};
                        arg1 = api.java.lang.String.format(o2, arg1);
                        ((api.java.security.GeneralSecurityException) oA2).$init(arg1);
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (arg2 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        oA2 = ((api.X4.KeyManagerRegistry) self).a;
                        ((api.java.util.concurrent.ConcurrentMap) oA2).putIfAbsent(o0, arg1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        oA2 = ((api.X4.KeyManagerRegistry) self).a;
                        ((api.java.util.Map) oA2).put(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.X4.KeyManagerRegistry) self).a;
        iA1 = ((api.java.util.Map) o0).containsKey(arg1);
        return iA1;
    }
}
