package lowered.x5;

/** Countable.kt (x5.e$a) */
public final class Countable$a {
    /** Lt7/a; */
    public Object valuesSupplier;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object valuesSupplier) throws Throwable {
        Object o0 = null;
        o0 = "valuesSupplier";
        api.kotlin.jvm.internal.Intrinsics.g(valuesSupplier, o0);
        ((api.java.lang.Object) self).$init();
        ((api.x5.Countable$a) self).valuesSupplier = valuesSupplier;
        return;
    }

    /** ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e; */
    public static Object ofOrNull$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    arg1 = ((api.x5.Countable$a) arg1).ofOrNull(arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: ofOrNull";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** ofOrNull(ILjava/lang/String;)Lx5/e; */
    public static Object ofOrNull(Object self, int code, Object customWarnMessageIfNotFound) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.Countable$a) self).valuesSupplier;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o3 = bridge.Runtime.cast(o3, api.x5.Countable.class);
                    i4 = ((api.x5.Countable) o3).getCode();
                    if (i4 != code) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    if (customWarnMessageIfNotFound == null) { block = 7; continue; }
                case 6:
                    oA1 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) oA1).println$2(customWarnMessageIfNotFound);
                case 7:
                    code = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }
}
