package lowered.z8;

/** LockBasedStorageManager.java (z8.f$i) */
public abstract class LockBasedStorageManager$i {
    /** Lz8/l; */
    public volatile Object k;

    /** d(Ljava/lang/Object;)V */
    public abstract void d(Object arg1);

    /** <init>(Lz8/f;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.z8.LockBasedStorageManager$i.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.z8.LockBasedStorageManager$i.a(i0);
                case 4:
                    ((api.z8.LockBasedStorageManager$h) self).$init(arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    ((api.z8.LockBasedStorageManager$i) self).k = arg1;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == i2) { block = 2; continue; }
                case 1:
                    oA0 = "storageManager";
                    ((Object[]) o0)[i1] = oA0;
                    block = 3; continue;
                case 2:
                    oA0 = "computable";
                    ((Object[]) o0)[i1] = oA0;
                case 3:
                    oA0 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
                    ((Object[]) o0)[i2] = oA0;
                    arg1 = 2;
                    o1 = "<init>";
                    ((Object[]) o0)[arg1] = o1;
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z8.SingleThreadValue.$allocate();
                    ((api.z8.SingleThreadValue) o0).$init(arg1);
                    ((api.z8.LockBasedStorageManager$i) self).k = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.z8.LockBasedStorageManager$i) self).d(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.z8.LockBasedStorageManager$i) self).k = o0;
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.z8.LockBasedStorageManager$i) self).k = o0;
                    throw (Throwable) arg1;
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
                    o0 = ((api.z8.LockBasedStorageManager$i) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.z8.SingleThreadValue) o0).b();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.z8.SingleThreadValue) o0).a();
                    return o0;
                case 3:
                    o0 = ((api.z8.LockBasedStorageManager$h) self).$parent$invoke();
                    return o0;
            }
        }
    }
}
