package lowered.H7;

/** LockBasedStorageManager.java (H7.f$a) */
public final class LockBasedStorageManager$a {

    /** <init>(Ljava/lang/String;LH7/f$f;LH7/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.H7.LockBasedStorageManager) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** j(I)V */
    public static void j(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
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
                    i3 = 3;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
                    i5 = 0;
                    o5 = null;
                    if (arg1 == i0) { block = 8; continue; }
                case 7:
                    o6 = "source";
                    ((Object[]) o3)[i5] = o6;
                    block = 9; continue;
                case 8:
                    ((Object[]) o3)[i5] = o4;
                case 9:
                    o5 = "recursionDetectedDefault";
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    ((Object[]) o3)[i0] = o4;
                    block = 12; continue;
                case 11:
                    ((Object[]) o3)[i0] = o5;
                case 12:
                    if (arg1 == i0) { block = 14; continue; }
                case 13:
                    ((Object[]) o3)[i2] = o5;
                case 14:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 17; continue;
                case 16:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 17:
                    throw (Throwable) oA0;
            }
        }
    }

    /** p(Ljava/lang/String;Ljava/lang/Object;)LH7/f$o; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    api.H7.LockBasedStorageManager$a.j(iA1);
                case 2:
                    arg1 = api.H7.LockBasedStorageManager$o.a();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA2 = 1;
                    api.H7.LockBasedStorageManager$a.j(iA2);
                case 4:
                    return arg1;
            }
        }
    }
}
