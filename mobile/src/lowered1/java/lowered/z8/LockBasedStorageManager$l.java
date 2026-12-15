package lowered.z8;

/** LockBasedStorageManager.java (z8.f$l) */
public final class LockBasedStorageManager$l {
    /** Lz8/f; */
    public Object e;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(Lz8/f;Ljava/util/concurrent/ConcurrentMap;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.z8.LockBasedStorageManager$l.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.z8.LockBasedStorageManager$l.b(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.z8.LockBasedStorageManager$l.b(i0);
                case 6:
                    ((api.java.lang.Object) self).$init();
                    ((api.z8.LockBasedStorageManager$l) self).e = arg1;
                    ((api.z8.LockBasedStorageManager$l) self).i = arg2;
                    ((api.z8.LockBasedStorageManager$l) self).j = arg3;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i4 = i1;
                    block = 8; continue;
                case 7:
                    i4 = i3;
                case 8:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (arg1 == i7) { block = 15; continue; }
                case 9:
                    if (arg1 == i3) { block = 14; continue; }
                case 10:
                    if (arg1 == i1) { block = 13; continue; }
                case 11:
                    if (arg1 == i0) { block = 13; continue; }
                case 12:
                    o8 = "storageManager";
                    ((Object[]) o4)[i6] = o8;
                    block = 16; continue;
                case 13:
                    ((Object[]) o4)[i6] = o5;
                    block = 16; continue;
                case 14:
                    o8 = "compute";
                    ((Object[]) o4)[i6] = o8;
                    block = 16; continue;
                case 15:
                    o8 = "map";
                    ((Object[]) o4)[i6] = o8;
                case 16:
                    if (arg1 == i1) { block = 20; continue; }
                case 17:
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    ((Object[]) o4)[i7] = o5;
                    block = 21; continue;
                case 19:
                    o5 = "raceCondition";
                    ((Object[]) o4)[i7] = o5;
                    block = 21; continue;
                case 20:
                    o5 = "recursionDetected";
                    ((Object[]) o4)[i7] = o5;
                case 21:
                    if (arg1 == i1) { block = 24; continue; }
                case 22:
                    if (arg1 == i0) { block = 24; continue; }
                case 23:
                    o5 = "<init>";
                    ((Object[]) o4)[i3] = o5;
                case 24:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 27; continue; }
                case 25:
                    if (arg1 == i0) { block = 27; continue; }
                case 26:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 28; continue;
                case 27:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 28:
                    throw (Throwable) oA0;
            }
        }
    }

    /** c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/AssertionError; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.AssertionError.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Inconsistent key detected. ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = api.z8.LockBasedStorageManager$n.COMPUTING;
        ((api.java.lang.StringBuilder) o1).append$2(o2);
        o2 = " is expected, was: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        arg2 = ", most probably race condition detected on input ";
        ((api.java.lang.StringBuilder) o1).append(arg2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = " under ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.AssertionError) o0).$init(arg1);
        arg1 = api.z8.LockBasedStorageManager.l(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.AssertionError.class);
        return arg1;
    }

    /** d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/AssertionError; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Race condition detected on input ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ". Old value is ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = " under ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    arg1 = api.z8.LockBasedStorageManager.l(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.AssertionError.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 4;
                    api.z8.LockBasedStorageManager$l.b(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Object;Z)Lz8/f$o; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.z8.LockBasedStorageManager$l) self).e;
                    o0 = "";
                    arg1 = ((api.z8.LockBasedStorageManager) oA2).p(o0, arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg2 = 3;
                    api.z8.LockBasedStorageManager$l.b(arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/AssertionError; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.AssertionError.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unable to remove ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = " under ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.AssertionError) o0).$init(arg1, arg2);
        arg1 = api.z8.LockBasedStorageManager.l(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.AssertionError.class);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.z8.LockBasedStorageManager$n.COMPUTING;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    arg1 = api.K8.WrappedValues.d(o0);
                    return arg1;
                case 3:
                    o0 = ((api.z8.LockBasedStorageManager$l) self).e;
                    o0 = ((api.z8.LockBasedStorageManager) o0).a;
                    ((api.z8.k) o0).b();
                case 4:
                    try {
                        o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                        o0 = ((api.java.util.Map) o0).get(arg1);
                        o1 = api.z8.LockBasedStorageManager$n.COMPUTING;
                        if (o0 != o1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o0 = api.z8.LockBasedStorageManager$n.RECURSION_WAS_DETECTED;
                        i2 = 1;
                        o2 = ((api.z8.LockBasedStorageManager$l) self).e(arg1, i2);
                        i3 = ((api.z8.LockBasedStorageManager$o) o2).c();
                        if (i3 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$o) o2).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    o0 = ((api.z8.LockBasedStorageManager$l) self).e;
                    o0 = ((api.z8.LockBasedStorageManager) o0).a;
                    ((api.z8.k) o0).a();
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    block = 35; continue;
                case 9:
                    try {
                        o2 = api.z8.LockBasedStorageManager$n.RECURSION_WAS_DETECTED;
                        if (o0 != o2) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i2 = 0;
                        o2 = null;
                        o2 = ((api.z8.LockBasedStorageManager$l) self).e(arg1, i2);
                        i3 = ((api.z8.LockBasedStorageManager$o) o2).c();
                        if (i3 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$o) o2).b();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        if (o0 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        arg1 = api.K8.WrappedValues.d(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    block = 7; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                case 16:
                    try {
                        o2 = ((api.z8.LockBasedStorageManager$l) self).i;
                        ((api.java.util.Map) o2).put(arg1, o1);
                        o2 = ((api.z8.LockBasedStorageManager$l) self).j;
                        o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(arg1);
                        o3 = ((api.z8.LockBasedStorageManager$l) self).i;
                        o4 = api.K8.WrappedValues.b(o2);
                        o3 = ((api.java.util.Map) o3).put(arg1, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 17:
                    if (o3 != o1) { block = 19; continue; }
                case 18:
                    arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
                    arg1 = ((api.z8.LockBasedStorageManager) arg1).a;
                    ((api.z8.k) arg1).a();
                    return o2;
                case 19:
                    try {
                        o0 = ((api.z8.LockBasedStorageManager$l) self).d(arg1, o3);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    o1 = caughtError;
                case 21:
                    try {
                        i2 = api.K8.d.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    if (i2 == 0) { block = 28; continue; }
                case 23:
                    try {
                        o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                        o0 = ((api.java.util.Map) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 24:
                    try {
                        o2 = api.z8.LockBasedStorageManager$n.COMPUTING;
                        if (o0 == o2) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).c(arg1, o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.java.lang.RuntimeException.class);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        o0 = caughtError;
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).f(arg1, o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        if (o1 == o0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                        o2 = api.K8.WrappedValues.c(o1);
                        o0 = ((api.java.util.Map) o0).put(arg1, o2);
                        o2 = api.z8.LockBasedStorageManager$n.COMPUTING;
                        if (o0 == o2) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).d(arg1, o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
                        arg1 = api.z8.LockBasedStorageManager.k(arg1);
                        arg1 = ((api.z8.LockBasedStorageManager$f) arg1).a(o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                        ((api.java.util.Map) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    try {
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).e;
                        arg1 = api.z8.LockBasedStorageManager.k(arg1);
                        arg1 = ((api.z8.LockBasedStorageManager$f) arg1).a(o1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    try {
                        o0 = caughtError;
                        arg1 = ((api.z8.LockBasedStorageManager$l) self).f(arg1, o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 35:
                    o0 = ((api.z8.LockBasedStorageManager$l) self).e;
                    o0 = ((api.z8.LockBasedStorageManager) o0).a;
                    ((api.z8.k) o0).a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Ljava/lang/Object;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z8.LockBasedStorageManager$l) self).i;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.z8.LockBasedStorageManager$n.COMPUTING;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
