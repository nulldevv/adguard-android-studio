package lowered.H7;

/** LockBasedStorageManager.java (H7.f$m) */
public final class LockBasedStorageManager$m {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LH7/f;Ljava/util/concurrent/ConcurrentMap;Lkotlin/jvm/functions/Function1;)V */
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
                    api.H7.LockBasedStorageManager$m.b(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.H7.LockBasedStorageManager$m.b(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.H7.LockBasedStorageManager$m.b(i0);
                case 6:
                    ((api.H7.LockBasedStorageManager$l) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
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
                    o4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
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
                    o7 = "compute";
                    ((Object[]) o3)[i6] = o7;
                    block = 13; continue;
                case 12:
                    o7 = "map";
                    ((Object[]) o3)[i6] = o7;
                case 13:
                    if (arg1 == i0) { block = 15; continue; }
                case 14:
                    ((Object[]) o3)[i5] = o4;
                    block = 16; continue;
                case 15:
                    o4 = "invoke";
                    ((Object[]) o3)[i5] = o4;
                case 16:
                    if (arg1 == i0) { block = 18; continue; }
                case 17:
                    o4 = "<init>";
                    ((Object[]) o3)[i2] = o4;
                case 18:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 20; continue; }
                case 19:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 21; continue;
                case 20:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 21:
                    throw (Throwable) oA0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.H7.LockBasedStorageManager$l) self).$parent$invoke(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.H7.LockBasedStorageManager$m.b(i0);
                case 2:
                    return arg1;
            }
        }
    }
}
