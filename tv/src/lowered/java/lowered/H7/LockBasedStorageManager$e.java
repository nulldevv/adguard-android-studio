package lowered.H7;

/** LockBasedStorageManager.java (H7.f$e) */
public final class LockBasedStorageManager$e {

    /** <init>(LH7/f;Ljava/util/concurrent/ConcurrentMap;)V */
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
                    api.H7.LockBasedStorageManager$e.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.H7.LockBasedStorageManager$e.b(i0);
                case 4:
                    o0 = api.H7.LockBasedStorageManager$e$a.$allocate();
                    ((api.H7.LockBasedStorageManager$e$a) o0).$init();
                    ((api.H7.LockBasedStorageManager$l) self).$init(arg1, arg2, o0);
                    return;
            }
        }
    }

    /** <init>(LH7/f;Ljava/util/concurrent/ConcurrentMap;LH7/f$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.H7.LockBasedStorageManager$e) self).$init(arg1, arg2);
        return;
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    if (arg1 == i1) { block = 4; continue; }
                case 1:
                    if (arg1 == i3) { block = 3; continue; }
                case 2:
                    o4 = "storageManager";
                    ((Object[]) o0)[i2] = o4;
                    block = 5; continue;
                case 3:
                    o4 = "computation";
                    ((Object[]) o0)[i2] = o4;
                    block = 5; continue;
                case 4:
                    o4 = "map";
                    ((Object[]) o0)[i2] = o4;
                case 5:
                    o2 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
                    ((Object[]) o0)[i1] = o2;
                    if (arg1 == i3) { block = 7; continue; }
                case 6:
                    oA0 = "<init>";
                    ((Object[]) o0)[i3] = oA0;
                    block = 8; continue;
                case 7:
                    oA0 = "computeIfAbsent";
                    ((Object[]) o0)[i3] = oA0;
                case 8:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** a(Ljava/lang/Object;LB6/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.H7.LockBasedStorageManager$e.b(i0);
                case 2:
                    o0 = api.H7.LockBasedStorageManager$g.$allocate();
                    ((api.H7.LockBasedStorageManager$g) o0).$init(arg1, arg2);
                    arg1 = ((api.H7.LockBasedStorageManager$l) self).invoke(o0);
                    return arg1;
            }
        }
    }
}
