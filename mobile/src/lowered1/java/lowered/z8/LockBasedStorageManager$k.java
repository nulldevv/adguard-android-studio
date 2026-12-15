package lowered.z8;

/** LockBasedStorageManager.java (z8.f$k) */
public final class LockBasedStorageManager$k {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lz8/f;Lt7/a;)V */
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
                    api.z8.LockBasedStorageManager$k.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.z8.LockBasedStorageManager$k.a(i0);
                case 4:
                    ((api.z8.LockBasedStorageManager$i) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i0;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (arg1 == i5) { block = 10; continue; }
                case 7:
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    o6 = "storageManager";
                    ((Object[]) o2)[i4] = o6;
                    block = 11; continue;
                case 9:
                    ((Object[]) o2)[i4] = o3;
                    block = 11; continue;
                case 10:
                    o6 = "computable";
                    ((Object[]) o2)[i4] = o6;
                case 11:
                    if (arg1 == i0) { block = 13; continue; }
                case 12:
                    ((Object[]) o2)[i5] = o3;
                    block = 14; continue;
                case 13:
                    o3 = "invoke";
                    ((Object[]) o2)[i5] = o3;
                case 14:
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    o3 = "<init>";
                    ((Object[]) o2)[i0] = o3;
                case 16:
                    o1 = api.java.lang.String.format(o1, o2);
                    if (arg1 == i0) { block = 18; continue; }
                case 17:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 19; continue;
                case 18:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 19:
                    throw (Throwable) oA0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z8.LockBasedStorageManager$i) self).$parent$invoke();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    api.z8.LockBasedStorageManager$k.a(i1);
                case 2:
                    return o0;
            }
        }
    }
}
