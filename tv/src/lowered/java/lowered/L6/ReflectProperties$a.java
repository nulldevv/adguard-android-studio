package lowered.L6;

/** ReflectProperties.java (L6.H$a) */
public final class ReflectProperties$a {
    /** LB6/a; */
    public Object i;
    /** Ljava/lang/ref/SoftReference; */
    public volatile Object j;

    /** <init>(Ljava/lang/Object;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.L6.ReflectProperties$a.d(i0);
                case 2:
                    ((api.L6.ReflectProperties$b) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.L6.ReflectProperties$a) self).j = o0;
                    ((api.L6.ReflectProperties$a) self).i = arg2;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.ref.SoftReference.$allocate();
                    arg1 = ((api.L6.ReflectProperties$b) self).a(arg1);
                    ((api.java.lang.ref.SoftReference) arg2).$init(arg1);
                    ((api.L6.ReflectProperties$a) self).j = arg2;
                case 4:
                    return;
            }
        }
    }

    /** d(I)V */
    public static void d(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal";
        o0 = "<init>";
        o1 = "initializer";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.ReflectProperties$a) self).j;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.SoftReference) o0).get();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.L6.ReflectProperties$b) self).c(o0);
                    return o0;
                case 3:
                    o0 = ((api.L6.ReflectProperties$a) self).i;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o1 = api.java.lang.ref.SoftReference.$allocate();
                    o2 = ((api.L6.ReflectProperties$b) self).a(o0);
                    ((api.java.lang.ref.SoftReference) o1).$init(o2);
                    ((api.L6.ReflectProperties$a) self).j = o1;
                    return o0;
            }
        }
    }
}
