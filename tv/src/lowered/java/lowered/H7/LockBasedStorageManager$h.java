package lowered.H7;

/** LockBasedStorageManager.java (H7.f$h) */
public final class LockBasedStorageManager$h {
    /** LH7/f; */
    public Object e;
    /** LB6/a; */
    public Object i;
    /** Ljava/lang/Object; */
    public volatile Object j;

    /** <init>(LH7/f;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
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
                    api.H7.LockBasedStorageManager$h.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.H7.LockBasedStorageManager$h.a(i0);
                case 4:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.H7.LockBasedStorageManager$n.NOT_COMPUTED;
                    ((api.H7.LockBasedStorageManager$h) self).j = o0;
                    ((api.H7.LockBasedStorageManager$h) self).e = arg1;
                    ((api.H7.LockBasedStorageManager$h) self).i = arg2;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i1 = 2;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i3 = i0;
                    block = 8; continue;
                case 7:
                    i3 = i1;
                case 8:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (arg1 == i6) { block = 13; continue; }
                case 9:
                    if (arg1 == i1) { block = 12; continue; }
                case 10:
                    if (arg1 == i0) { block = 12; continue; }
                case 11:
                    o7 = "storageManager";
                    ((Object[]) o3)[i5] = o7;
                    block = 14; continue;
                case 12:
                    ((Object[]) o3)[i5] = o4;
                    block = 14; continue;
                case 13:
                    o7 = "computable";
                    ((Object[]) o3)[i5] = o7;
                case 14:
                    if (arg1 == i1) { block = 18; continue; }
                case 15:
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    ((Object[]) o3)[i6] = o4;
                    block = 19; continue;
                case 17:
                    o4 = "renderDebugInformation";
                    ((Object[]) o3)[i6] = o4;
                    block = 19; continue;
                case 18:
                    o4 = "recursionDetected";
                    ((Object[]) o3)[i6] = o4;
                case 19:
                    if (arg1 == i1) { block = 22; continue; }
                case 20:
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    o4 = "<init>";
                    ((Object[]) o3)[i1] = o4;
                case 22:
                    o2 = api.java.lang.String.format(o2, o3);
                    if (arg1 == i1) { block = 25; continue; }
                case 23:
                    if (arg1 == i0) { block = 25; continue; }
                case 24:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 26; continue;
                case 25:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 26:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        return;
    }

    /** c(Z)LH7/f$o; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.H7.LockBasedStorageManager$h) self).e;
                    o0 = "in a lazy value";
                    i1 = 0;
                    o1 = null;
                    oA1 = ((api.H7.LockBasedStorageManager) oA1).p(o0, o1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.H7.LockBasedStorageManager$h.a(i0);
                case 2:
                    return oA1;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H7.LockBasedStorageManager$h) self).j;
                    o1 = api.H7.LockBasedStorageManager$n.NOT_COMPUTED;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.H7.LockBasedStorageManager$h) self).j;
                    o1 = api.H7.LockBasedStorageManager$n.COMPUTING;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H7.LockBasedStorageManager$h) self).j;
                    i1 = (o0 instanceof api.H7.LockBasedStorageManager$n ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.S7.WrappedValues.f(o0);
                    return o0;
                case 2:
                    o0 = ((api.H7.LockBasedStorageManager$h) self).e;
                    o0 = ((api.H7.LockBasedStorageManager) o0).a;
                    ((api.H7.k) o0).b();
                case 3:
                    try {
                        o0 = ((api.H7.LockBasedStorageManager$h) self).j;
                        i1 = (o0 instanceof api.H7.LockBasedStorageManager$n ? 1 : 0);
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o0 = api.S7.WrappedValues.f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = ((api.H7.LockBasedStorageManager$h) self).e;
                    o1 = ((api.H7.LockBasedStorageManager) o1).a;
                    ((api.H7.k) o1).a();
                    return o0;
                case 6:
                    o0 = caughtError;
                    block = 22; continue;
                case 7:
                    try {
                        o1 = api.H7.LockBasedStorageManager$n.COMPUTING;
                        if (o0 != o1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o2 = api.H7.LockBasedStorageManager$n.RECURSION_WAS_DETECTED;
                        ((api.H7.LockBasedStorageManager$h) self).j = o2;
                        i2 = 1;
                        o2 = ((api.H7.LockBasedStorageManager$h) self).c(i2);
                        i3 = ((api.H7.LockBasedStorageManager$o) o2).c();
                        if (i3 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.H7.LockBasedStorageManager$o) o2).b();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o2 = api.H7.LockBasedStorageManager$n.RECURSION_WAS_DETECTED;
                        if (o0 != o2) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i0 = 0;
                        o0 = null;
                        o0 = ((api.H7.LockBasedStorageManager$h) self).c(i0);
                        i2 = ((api.H7.LockBasedStorageManager$o) o0).c();
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.H7.LockBasedStorageManager$o) o0).b();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.H7.LockBasedStorageManager$h) self).j = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o0 = ((api.H7.LockBasedStorageManager$h) self).i;
                        o0 = ((api.B6.Functions$a) o0).invoke();
                        ((api.H7.LockBasedStorageManager$h) self).b(o0);
                        ((api.H7.LockBasedStorageManager$h) self).j = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 5; continue;
                case 16:
                    o0 = caughtError;
                case 17:
                    try {
                        i1 = api.S7.d.a(o0);
                        if (i1 != 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        o1 = ((api.H7.LockBasedStorageManager$h) self).j;
                        o2 = api.H7.LockBasedStorageManager$n.COMPUTING;
                        if (o1 != o2) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        o1 = api.S7.WrappedValues.c(o0);
                        ((api.H7.LockBasedStorageManager$h) self).j = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    try {
                        o1 = ((api.H7.LockBasedStorageManager$h) self).e;
                        o1 = api.H7.LockBasedStorageManager.k(o1);
                        o0 = ((api.H7.LockBasedStorageManager$f) o1).a(o0);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 21:
                    try {
                        o1 = api.H7.LockBasedStorageManager$n.NOT_COMPUTED;
                        ((api.H7.LockBasedStorageManager$h) self).j = o1;
                        o0 = bridge.Runtime.cast(o0, api.java.lang.RuntimeException.class);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    o1 = ((api.H7.LockBasedStorageManager$h) self).e;
                    o1 = ((api.H7.LockBasedStorageManager) o1).a;
                    ((api.H7.k) o1).a();
                    throw (Throwable) o0;
            }
        }
    }
}
