package lowered.w7;

/** constantValues.kt (w7.z) */
public final class z {

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.w7.B) self).$init(oA1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.O6.StandardNames$a.D0;
                    arg1 = api.R6.x.a(arg1, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.K7.ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE;
                    o0 = "ULong";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    arg1 = api.K7.ErrorUtils.d(arg1, o0);
                case 5:
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.w7.g) self).b();
        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
        l1 = ((api.java.lang.Number) o1).longValue();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ".toULong()";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
