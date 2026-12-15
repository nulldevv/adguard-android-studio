package lowered.H7;

/** LockBasedStorageManager.java (H7.f) */
public final class LockBasedStorageManager {
    public static String d;
    /** LH7/n; */
    public static Object e;
    /** LH7/k; */
    public Object a;
    /** LH7/f$f; */
    public Object b;
    public String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.H7.LockBasedStorageManager.class;
        o0 = ((api.java.lang.Class) o0).getCanonicalName();
        o1 = ".";
        o2 = "";
        o0 = api.V7.o.Z0(o0, o1, o2);
        api.H7.LockBasedStorageManager.d = o0;
        o0 = api.H7.LockBasedStorageManager$a.$allocate();
        o1 = api.H7.LockBasedStorageManager$f.a;
        o2 = api.H7.e.b;
        o3 = "NO_LOCKS";
        ((api.H7.LockBasedStorageManager$a) o0).$init(o3, o1, o2);
        api.H7.LockBasedStorageManager.e = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.H7.LockBasedStorageManager) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Ljava/lang/String;LH7/f$f;LH7/k;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 5;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    api.H7.LockBasedStorageManager.j(i0);
                case 6:
                    ((api.java.lang.Object) self).$init();
                    ((api.H7.LockBasedStorageManager) self).a = arg3;
                    ((api.H7.LockBasedStorageManager) self).b = arg2;
                    ((api.H7.LockBasedStorageManager) self).c = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;LH7/f$f;LH7/k;LH7/f$a;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.H7.LockBasedStorageManager) self).$init$2(arg1, arg2, arg3);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.H7.LockBasedStorageManager$f.a;
        o1 = api.H7.k.a;
        arg2 = ((api.H7.k$a) o1).a(arg2, arg3);
        ((api.H7.LockBasedStorageManager) self).$init$2(arg1, o0, arg2);
        return;
    }

    /** j(I)V */
    public static void j(int arg1) throws Throwable {
        Object o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 37;
                    i1 = 20;
                    i2 = 13;
                    i3 = 10;
                    if (arg1 == i3) { block = 5; continue; }
                case 1:
                    if (arg1 == i2) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 6; continue;
                case 5:
                    o4 = "@NotNull method %s.%s must not return null";
                case 6:
                    i5 = 3;
                    i6 = 2;
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i7 = i5;
                    block = 12; continue;
                case 11:
                    i7 = i6;
                case 12:
                    o7 = new api.java.lang.Object[i7];
                    o8 = "compute";
                    o9 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    i10 = 1;
                    i11 = 0;
                    o11 = null;
                    if (arg1 == i10) { block = 27; continue; }
                case 13:
                    if (arg1 == i5) { block = 27; continue; }
                case 14:
                    i5 = 5;
                    if (arg1 == i5) { block = 27; continue; }
                case 15:
                    i5 = 6;
                    if (arg1 == i5) { block = 26; continue; }
                case 16:
                    switch (arg1) {
                        case 8: block = 27; continue;
                        case 9: block = 25; continue;
                        case 10: block = 24; continue;
                        case 11: block = 25; continue;
                        case 12: block = 23; continue;
                        case 13: block = 24; continue;
                        case 14: block = 25; continue;
                        case 15: block = 22; continue;
                        case 16: block = 25; continue;
                        case 17: block = 23; continue;
                        case 18: block = 22; continue;
                        case 19: block = 25; continue;
                        case 20: block = 24; continue;
                        case 21: block = 25; continue;
                        case 22: block = 22; continue;
                        case 23: block = 21; continue;
                        case 24: block = 21; continue;
                        case 25: block = 23; continue;
                        case 26: block = 21; continue;
                        case 27: block = 23; continue;
                        case 28: block = 21; continue;
                        case 29: block = 20; continue;
                        case 30: block = 21; continue;
                        case 31: block = 21; continue;
                        case 32: block = 21; continue;
                        case 33: block = 20; continue;
                        case 34: block = 21; continue;
                        case 35: block = 19; continue;
                        case 36: block = 18; continue;
                        case 37: block = 24; continue;
                    }
                case 17:
                    o5 = "debugText";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 18:
                    o5 = "throwable";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 19:
                    o5 = "source";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 20:
                    o5 = "postCompute";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 21:
                    o5 = "computable";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 22:
                    o5 = "map";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 23:
                    o5 = "onRecursiveCall";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 24:
                    ((Object[]) o7)[i11] = o9;
                    block = 28; continue;
                case 25:
                    ((Object[]) o7)[i11] = o8;
                    block = 28; continue;
                case 26:
                    o5 = "lock";
                    ((Object[]) o7)[i11] = o5;
                    block = 28; continue;
                case 27:
                    o5 = "exceptionHandlingStrategy";
                    ((Object[]) o7)[i11] = o5;
                case 28:
                    o5 = "createMemoizedFunction";
                    o11 = "createMemoizedFunctionWithNullableValues";
                    o12 = "sanitizeStackTrace";
                    if (arg1 == i3) { block = 35; continue; }
                case 29:
                    if (arg1 == i2) { block = 35; continue; }
                case 30:
                    if (arg1 == i1) { block = 34; continue; }
                case 31:
                    if (arg1 == i0) { block = 33; continue; }
                case 32:
                    ((Object[]) o7)[i10] = o9;
                    block = 36; continue;
                case 33:
                    ((Object[]) o7)[i10] = o12;
                    block = 36; continue;
                case 34:
                    ((Object[]) o7)[i10] = o11;
                    block = 36; continue;
                case 35:
                    ((Object[]) o7)[i10] = o5;
                case 36:
                    switch (arg1) {
                        case 4: block = 50; continue;
                        case 5: block = 50; continue;
                        case 6: block = 50; continue;
                        case 7: block = 49; continue;
                        case 8: block = 49; continue;
                        case 9: block = 48; continue;
                        case 10: block = 51; continue;
                        case 11: block = 48; continue;
                        case 12: block = 48; continue;
                        case 13: block = 51; continue;
                        case 14: block = 48; continue;
                        case 15: block = 48; continue;
                        case 16: block = 48; continue;
                        case 17: block = 48; continue;
                        case 18: block = 48; continue;
                        case 19: block = 47; continue;
                        case 20: block = 51; continue;
                        case 21: block = 47; continue;
                        case 22: block = 47; continue;
                        case 23: block = 46; continue;
                        case 24: block = 46; continue;
                        case 25: block = 46; continue;
                        case 26: block = 45; continue;
                        case 27: block = 45; continue;
                        case 28: block = 44; continue;
                        case 29: block = 44; continue;
                        case 30: block = 43; continue;
                        case 31: block = 42; continue;
                        case 32: block = 41; continue;
                        case 33: block = 41; continue;
                        case 34: block = 40; continue;
                        case 35: block = 39; continue;
                        case 36: block = 38; continue;
                        case 37: block = 51; continue;
                    }
                case 37:
                    o5 = "createWithExceptionHandling";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 38:
                    ((Object[]) o7)[i6] = o12;
                    block = 51; continue;
                case 39:
                    o5 = "recursionDetectedDefault";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 40:
                    ((Object[]) o7)[i6] = o8;
                    block = 51; continue;
                case 41:
                    o5 = "createNullableLazyValueWithPostCompute";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 42:
                    o5 = "createRecursionTolerantNullableLazyValue";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 43:
                    o5 = "createNullableLazyValue";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 44:
                    o5 = "createLazyValueWithPostCompute";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 45:
                    o5 = "createRecursionTolerantLazyValue";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 46:
                    o5 = "createLazyValue";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 47:
                    ((Object[]) o7)[i6] = o11;
                    block = 51; continue;
                case 48:
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 49:
                    o5 = "replaceExceptionHandling";
                    ((Object[]) o7)[i6] = o5;
                    block = 51; continue;
                case 50:
                    o5 = "<init>";
                    ((Object[]) o7)[i6] = o5;
                case 51:
                    o4 = api.java.lang.String.format(o4, o7);
                    if (arg1 == i3) { block = 56; continue; }
                case 52:
                    if (arg1 == i2) { block = 56; continue; }
                case 53:
                    if (arg1 == i1) { block = 56; continue; }
                case 54:
                    if (arg1 == i0) { block = 56; continue; }
                case 55:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 57; continue;
                case 56:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 57:
                    throw (Throwable) oA0;
            }
        }
    }

    /** k(LH7/f;)LH7/f$f; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.H7.LockBasedStorageManager) arg1).b;
        return arg1;
    }

    /** l(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = api.H7.LockBasedStorageManager.q(arg1);
        return arg1;
    }

    /** m()Ljava/util/concurrent/ConcurrentMap; */
    public static Object m() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        i1 = 0x3f800000;
        i2 = 2;
        i3 = 3;
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(i3, Float.intBitsToFloat(i1), i2);
        return o0;
    }

    /** q(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 36;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.java.lang.StackTraceElement) o3).getClassName();
                    o4 = api.H7.LockBasedStorageManager.d;
                    i3 = ((api.java.lang.String) o3).startsWith(o4);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    i2 = -1;
                case 8:
                    o0 = api.java.util.Arrays.asList(o0);
                    o0 = ((api.java.util.List) o0).subList(i2, i1);
                    i1 = ((api.java.util.List) o0).size();
                    o1 = new api.java.lang.StackTraceElement[i1];
                    o0 = ((api.java.util.List) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.StackTraceElement[].class);
                    ((api.java.lang.Throwable) arg1).setStackTrace(o0);
                    return arg1;
            }
        }
    }

    /** a(LB6/a;)LH7/i; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 23;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = api.H7.LockBasedStorageManager$j.$allocate();
                    ((api.H7.LockBasedStorageManager$j) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** b()LH7/b; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.H7.LockBasedStorageManager$e.$allocate();
        o1 = api.H7.LockBasedStorageManager.m();
        i2 = 0;
        o2 = null;
        ((api.H7.LockBasedStorageManager$e) o0).$init(self, o1, o2);
        return o0;
    }

    /** c()LH7/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.H7.LockBasedStorageManager$d.$allocate();
        o1 = api.H7.LockBasedStorageManager.m();
        i2 = 0;
        o2 = null;
        ((api.H7.LockBasedStorageManager$d) o0).$init(self, o1, o2);
        return o0;
    }

    /** d(LB6/a;)LH7/j; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 30;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = api.H7.LockBasedStorageManager$h.$allocate();
                    ((api.H7.LockBasedStorageManager$h) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** e(LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LH7/i; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 28;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 29;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    o0 = api.H7.LockBasedStorageManager$c.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    ((api.H7.LockBasedStorageManager$c) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** f(LB6/a;Ljava/lang/Object;)LH7/i; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 26;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 27;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    o0 = api.H7.LockBasedStorageManager$b.$allocate();
                    ((api.H7.LockBasedStorageManager$b) o0).$init(self, self, arg1, arg2);
                    return o0;
            }
        }
    }

    /** g(Lkotlin/jvm/functions/Function1;)LH7/g; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = api.H7.LockBasedStorageManager.m();
                    arg1 = ((api.H7.LockBasedStorageManager) self).n(arg1, o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 10;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** h(LB6/a;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 34;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = ((api.H7.LockBasedStorageManager) self).a;
                    ((api.H7.k) o0).b();
                case 3:
                    try {
                        arg1 = ((api.B6.Functions$a) arg1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = ((api.H7.LockBasedStorageManager) self).a;
                    ((api.H7.k) o0).a();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        o0 = ((api.H7.LockBasedStorageManager) self).b;
                        arg1 = ((api.H7.LockBasedStorageManager$f) o0).a(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    arg1 = caughtError;
                    o0 = ((api.H7.LockBasedStorageManager) self).a;
                    ((api.H7.k) o0).a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)LH7/h; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = api.H7.LockBasedStorageManager.m();
                    arg1 = ((api.H7.LockBasedStorageManager) self).o(arg1, o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** n(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/ConcurrentMap;)LH7/g; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 15;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    o0 = api.H7.LockBasedStorageManager$m.$allocate();
                    ((api.H7.LockBasedStorageManager$m) o0).$init(self, arg2, arg1);
                    return o0;
            }
        }
    }

    /** o(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/ConcurrentMap;)LH7/h; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 21;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 22;
                    api.H7.LockBasedStorageManager.j(i0);
                case 4:
                    o0 = api.H7.LockBasedStorageManager$l.$allocate();
                    ((api.H7.LockBasedStorageManager$l) o0).$init(self, arg2, arg1);
                    return o0;
            }
        }
    }

    /** p(Ljava/lang/String;Ljava/lang/Object;)LH7/f$o; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 35;
                    api.H7.LockBasedStorageManager.j(i0);
                case 2:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Recursion detected ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg1 = "";
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o2 = "on input: ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " under ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    arg1 = api.H7.LockBasedStorageManager.q(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.AssertionError.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.java.lang.Object) self).$hashCode();
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " (";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.H7.LockBasedStorageManager) self).c;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
