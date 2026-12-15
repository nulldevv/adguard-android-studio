package lowered.b6;

/** Registry.java (b6.x) */
public final class Registry {
    /** Ljava/util/logging/Logger; */
    public static Object a;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object b;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public static Object c;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public static Object d;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public static Object e;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.b6.Registry.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        api.b6.Registry.a = o0;
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o1 = api.b6.KeyManagerRegistry.$allocate();
        ((api.b6.KeyManagerRegistry) o1).$init();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(o1);
        api.b6.Registry.b = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.b6.Registry.c = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.b6.Registry.d = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.b6.Registry.e = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.b6.Registry.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lj6/d;)Lb6/x$b; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.b6.Registry$a.$allocate();
        ((api.b6.Registry$a) o0).$init(arg1);
        return o0;
    }

    /** b(Ljava/lang/String;Ljava/util/Map;Z)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                    if (arg3 == 0) { block = 6; continue; }
                case 1:
                    try {
                        o1 = api.b6.Registry.d;
                        i2 = ((api.java.util.Map) o1).containsKey(arg1);
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.util.Map) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                        i1 = ((api.java.lang.Boolean) o1).booleanValue();
                        if (i1 == 0) { block = 4; continue; }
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
                        arg2 = api.java.security.GeneralSecurityException.$allocate();
                        oA2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA2).$init();
                        o1 = "New keys are already disallowed for key type ";
                        ((api.java.lang.StringBuilder) oA2).append(o1);
                        ((api.java.lang.StringBuilder) oA2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                        ((api.java.security.GeneralSecurityException) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (arg3 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        oA2 = api.b6.Registry.b;
                        oA2 = ((api.java.util.concurrent.atomic.AtomicReference) oA2).get();
                        oA2 = bridge.Runtime.cast(oA2, api.b6.KeyManagerRegistry.class);
                        arg3 = ((api.b6.KeyManagerRegistry) oA2).j(arg1);
                        if (arg3 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.java.util.Map) arg2).entrySet();
                        arg2 = ((api.java.util.Set) arg2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg3 = ((api.java.util.Iterator) arg2).hasNext();
                        if (arg3 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        oA2 = ((api.java.util.Iterator) arg2).next();
                        oA2 = bridge.Runtime.cast(oA2, api.java.util.Map$Entry.class);
                        o1 = api.b6.Registry.f;
                        o2 = ((api.java.util.Map$Entry) oA2).getKey();
                        i1 = ((api.java.util.Map) o1).containsKey(o2);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        arg2 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Attempted to register a new key template ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        oA2 = ((api.java.util.Map$Entry) oA2).getKey();
                        oA2 = bridge.Runtime.cast(oA2, api.java.lang.String.class);
                        ((api.java.lang.StringBuilder) o1).append(oA2);
                        oA2 = " from an existing key manager of type ";
                        ((api.java.lang.StringBuilder) o1).append(oA2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.security.GeneralSecurityException) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.java.util.Map) arg2).entrySet();
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        iA1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (iA1 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        arg2 = ((api.java.util.Iterator) arg1).next();
                        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                        oA2 = api.b6.Registry.f;
                        o1 = ((api.java.util.Map$Entry) arg2).getKey();
                        arg3 = ((api.java.util.Map) oA2).containsKey(o1);
                        if (arg3 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        oA2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA2).$init();
                        o1 = "Attempted overwrite of a registered key template ";
                        ((api.java.lang.StringBuilder) oA2).append(o1);
                        arg2 = ((api.java.util.Map$Entry) arg2).getKey();
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                        ((api.java.lang.StringBuilder) oA2).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
                case 19:
                    bridge.Runtime.unlock(o0);
                    return;
            }
        }
    }

    /** c(Lb6/g;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.j6.MutablePrimitiveRegistry.c();
        arg1 = ((api.j6.MutablePrimitiveRegistry) o0).b(arg1, arg2);
        return arg1;
    }

    /** d(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.j6.MutablePrimitiveRegistry.c();
                        arg1 = ((api.j6.MutablePrimitiveRegistry) o0).a(arg1);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/h;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.b6.Registry.b;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.b6.KeyManagerRegistry.class);
        arg1 = ((api.b6.KeyManagerRegistry) o0).c(arg1, arg3);
        arg1 = ((api.b6.KeyManager) arg1).d(arg2);
        return arg1;
    }

    /** f(Ljava/lang/String;[BLjava/lang/Class;)Ljava/lang/Object; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.e(arg2);
        arg1 = api.b6.Registry.e(arg1, arg2, arg3);
        return arg1;
    }

    /** g(Lo6/E;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.KeyData) arg1).b0();
        arg1 = ((api.o6.KeyData) arg1).c0();
        arg1 = api.b6.Registry.e(o0, arg1, arg2);
        return arg1;
    }

    /** h(Ljava/lang/String;)Lb6/h; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.b6.Registry.b;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.b6.KeyManagerRegistry.class);
        arg1 = ((api.b6.KeyManagerRegistry) o0).f(arg1);
        return arg1;
    }

    /** i()Ljava/util/Map; */
    public static Object i() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.b6.Registry.f;
                        o1 = api.java.util.Collections.unmodifiableMap(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** j(Lo6/G;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.o6.KeyTemplate) arg1).b0();
                        o1 = api.b6.Registry.h(o1);
                        o2 = api.b6.Registry.d;
                        o3 = ((api.o6.KeyTemplate) arg1).b0();
                        o2 = ((api.java.util.Map) o2).get(o3);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                        i2 = ((api.java.lang.Boolean) o2).booleanValue();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.o6.KeyTemplate) arg1).c0();
                        arg1 = ((api.b6.KeyManager) o1).a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o1 = api.java.security.GeneralSecurityException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "newKey-operation not permitted for key type ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        arg1 = ((api.o6.KeyTemplate) arg1).b0();
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.security.GeneralSecurityException) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Lo6/G;)Lo6/E; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.o6.KeyTemplate) arg1).b0();
                        o1 = api.b6.Registry.h(o1);
                        o2 = api.b6.Registry.d;
                        o3 = ((api.o6.KeyTemplate) arg1).b0();
                        o2 = ((api.java.util.Map) o2).get(o3);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                        i2 = ((api.java.lang.Boolean) o2).booleanValue();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.o6.KeyTemplate) arg1).c0();
                        arg1 = ((api.b6.KeyManager) o1).b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o1 = api.java.security.GeneralSecurityException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "newKey-operation not permitted for key type ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        arg1 = ((api.o6.KeyTemplate) arg1).b0();
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.security.GeneralSecurityException) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Lj6/d;Z)V */
    public static void l(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    try {
                        o1 = api.b6.KeyManagerRegistry.$allocate();
                        o2 = api.b6.Registry.b;
                        o3 = ((api.java.util.concurrent.atomic.AtomicReference) o2).get();
                        o3 = bridge.Runtime.cast(o3, api.b6.KeyManagerRegistry.class);
                        ((api.b6.KeyManagerRegistry) o1).$init(o3);
                        ((api.b6.KeyManagerRegistry) o1).g(arg1);
                        o3 = ((api.j6.KeyTypeManager) arg1).d();
                        if (arg2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o4 = ((api.j6.KeyTypeManager) arg1).f();
                        o4 = ((api.j6.KeyTypeManager$a) o4).c();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o4 = api.java.util.Collections.emptyMap();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.b6.Registry.b(o3, o4, arg2);
                        o4 = ((api.java.util.concurrent.atomic.AtomicReference) o2).get();
                        o4 = bridge.Runtime.cast(o4, api.b6.KeyManagerRegistry.class);
                        i4 = ((api.b6.KeyManagerRegistry) o4).j(o3);
                        if (i4 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = api.b6.Registry.c;
                        o5 = api.b6.Registry.a(arg1);
                        ((api.java.util.Map) o4).put(o3, o5);
                        if (arg2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.j6.KeyTypeManager) arg1).f();
                        arg1 = ((api.j6.KeyTypeManager$a) arg1).c();
                        api.b6.Registry.m(o3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg1 = api.b6.Registry.d;
                        oA1 = api.java.lang.Boolean.valueOf(arg2);
                        ((api.java.util.Map) arg1).put(o3, oA1);
                        ((api.java.util.concurrent.atomic.AtomicReference) o2).set(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        oA1 = "key manager must be non-null.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(Ljava/lang/String;Ljava/util/Map;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = api.b6.Registry.f;
                    o2 = ((api.java.util.Map$Entry) o0).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o0).getValue();
                    o3 = bridge.Runtime.cast(o3, api.j6.KeyTypeManager$a$a.class);
                    o3 = ((api.j6.KeyTypeManager$a$a) o3).a;
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o3).h();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.j6.KeyTypeManager$a$a.class);
                    o0 = ((api.j6.KeyTypeManager$a$a) o0).b;
                    o0 = api.b6.KeyTemplate.a(arg1, o3, o0);
                    ((api.java.util.Map) o1).put(o2, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** n(Lb6/w;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b6.Registry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.j6.MutablePrimitiveRegistry.c();
                        ((api.j6.MutablePrimitiveRegistry) o1).e(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Lb6/v;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.j6.MutablePrimitiveRegistry.c();
        arg1 = ((api.j6.MutablePrimitiveRegistry) o0).f(arg1, arg2);
        return arg1;
    }
}
