package lowered.z8;

/** z8.f$b */
public final class f$b {
    /** Ljava/lang/Object; */
    public Object k;
    /** Lz8/f; */
    public Object l;

    /** <init>(Lz8/f;Lz8/f;Lt7/a;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.z8.f$b) self).l = arg1;
        ((api.z8.f$b) self).k = arg4;
        ((api.z8.f$j) self).$init(arg2, arg3);
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4";
        o0 = "recursionDetected";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "@NotNull method %s.%s must not return null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** c(Z)Lz8/f$o; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.z8.f$b) self).k;
                    oA1 = api.z8.f$o.d(oA1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.z8.f$b.a(i0);
                case 2:
                    return oA1;
            }
        }
    }
}
