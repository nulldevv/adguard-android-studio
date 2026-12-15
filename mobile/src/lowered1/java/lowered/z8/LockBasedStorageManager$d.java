package lowered.z8;

/** LockBasedStorageManager.java (z8.f$d) */
public final class LockBasedStorageManager$d {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lz8/f;Ljava/util/concurrent/ConcurrentMap;)V */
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
                    api.z8.LockBasedStorageManager$d.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.z8.LockBasedStorageManager$d.b(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.z8.LockBasedStorageManager$e) self).$init(arg1, arg2, o0);
                    return;
            }
        }
    }

    /** <init>(Lz8/f;Ljava/util/concurrent/ConcurrentMap;Lz8/f$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.z8.LockBasedStorageManager$d) self).$init(arg1, arg2);
        return;
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = i0;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    if (arg1 == i5) { block = 12; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i0) { block = 10; continue; }
                case 9:
                    o7 = "storageManager";
                    ((Object[]) o3)[i6] = o7;
                    block = 13; continue;
                case 10:
                    ((Object[]) o3)[i6] = o4;
                    block = 13; continue;
                case 11:
                    o7 = "computation";
                    ((Object[]) o3)[i6] = o7;
                    block = 13; continue;
                case 12:
                    o7 = "map";
                    ((Object[]) o3)[i6] = o7;
                case 13:
                    o6 = "computeIfAbsent";
                    if (arg1 == i0) { block = 15; continue; }
                case 14:
                    ((Object[]) o3)[i5] = o4;
                    block = 16; continue;
                case 15:
                    ((Object[]) o3)[i5] = o6;
                case 16:
                    if (arg1 == i2) { block = 19; continue; }
                case 17:
                    if (arg1 == i0) { block = 20; continue; }
                case 18:
                    o4 = "<init>";
                    ((Object[]) o3)[i2] = o4;
                    block = 20; continue;
                case 19:
                    ((Object[]) o3)[i2] = o6;
                case 20:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 23; continue;
                case 22:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 23:
                    throw (Throwable) oA0;
            }
        }
    }

    /** a(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.z8.LockBasedStorageManager$d.b(i0);
                case 2:
                    arg1 = ((api.z8.LockBasedStorageManager$e) self).$parent$a(arg1, arg2);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA2 = 3;
                    api.z8.LockBasedStorageManager$d.b(iA2);
                case 4:
                    return arg1;
            }
        }
    }
}
