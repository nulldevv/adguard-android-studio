package lowered.P8;

/** DebugStrings.kt (P8.K) */
public final class DebugStrings {

    /** a(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getClassSimpleName(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getSimpleName();
        return arg1;
    }

    /** b(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getHexAddress(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.java.lang.System.identityHashCode(arg1);
        arg1 = api.java.lang.Integer.toHexString(iA0);
        return arg1;
    }

    /** c(Lj7/d;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.U8.DispatchedContinuation$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 10; continue;
                case 2:
                    i0 = 64;
                case 3:
                    try {
                        o1 = api.e7.Result$o.e;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append$2(arg1);
                        ((api.java.lang.StringBuilder) o1).append$3(i0);
                        o2 = api.P8.DebugStrings.getHexAddress(arg1);
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = api.e7.Result$o.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    o2 = api.e7.Result$o.e;
                    o1 = api.e7.Result$p.a(o1);
                    o1 = api.e7.Result$o.a(o1);
                case 6:
                    o2 = api.e7.Result$o.b(o1);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    arg1 = api.P8.DebugStrings.getHexAddress(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 9:
                    arg1 = o1;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                case 10:
                    return arg1;
            }
        }
    }
}
