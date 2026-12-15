package lowered.H7;

/** LockBasedStorageManager.java (H7.f$c) */
public final class LockBasedStorageManager$c {
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    /** Lkotlin/jvm/functions/Function1; */
    public Object m;
    /** LH7/f; */
    public Object n;

    /** <init>(LH7/f;LH7/f;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.H7.LockBasedStorageManager$c) self).n = arg1;
        ((api.H7.LockBasedStorageManager$c) self).l = arg4;
        ((api.H7.LockBasedStorageManager$c) self).m = arg5;
        ((api.H7.LockBasedStorageManager$k) self).$init(arg2, arg3);
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "@NotNull method %s.%s must not return null";
                    block = 3; continue;
                case 2:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i2 = 3;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
                    i4 = 0;
                    o4 = null;
                    if (arg1 == i0) { block = 8; continue; }
                case 7:
                    ((Object[]) o2)[i4] = o3;
                    block = 9; continue;
                case 8:
                    o5 = "value";
                    ((Object[]) o2)[i4] = o5;
                case 9:
                    i4 = 1;
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    o3 = "recursionDetected";
                    ((Object[]) o2)[i4] = o3;
                    block = 12; continue;
                case 11:
                    ((Object[]) o2)[i4] = o3;
                case 12:
                    if (arg1 == i0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o3 = "doPostCompute";
                    ((Object[]) o2)[i0] = o3;
                case 15:
                    o1 = api.java.lang.String.format(o1, o2);
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                    block = 18; continue;
                case 17:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                case 18:
                    throw (Throwable) oA0;
            }
        }
    }

    /** c(Z)LH7/f$o; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H7.LockBasedStorageManager$c) self).l;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    oA1 = ((api.H7.LockBasedStorageManager$h) self).$parent$c(arg1);
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    api.H7.LockBasedStorageManager$c.a(i0);
                case 3:
                    return oA1;
                case 4:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    oA1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(oA1);
                    oA1 = api.H7.LockBasedStorageManager$o.d(oA1);
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    api.H7.LockBasedStorageManager$c.a(i0);
                case 6:
                    return oA1;
            }
        }
    }

    /** d(Ljava/lang/Object;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.H7.LockBasedStorageManager$c.a(i0);
                case 2:
                    o0 = ((api.H7.LockBasedStorageManager$c) self).m;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    return;
            }
        }
    }
}
