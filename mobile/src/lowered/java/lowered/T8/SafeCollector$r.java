package lowered.T8;

/** SafeCollector.common.kt (T8.r) */
public final class SafeCollector$r {

    /** a(LT8/p;Lj7/g;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = api.T8.SafeCollector$a$r$a.$allocate();
                    ((api.T8.SafeCollector$a$r$a) o1).$init(arg1);
                    o0 = ((api.j7.CoroutineContext) arg2).fold(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.T8.SafeCollector$p) arg1).collectContextSize;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Flow invariant is violated:\n\t\tFlow was collected in ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.T8.SafeCollector$p) arg1).collectContext;
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ",\n\t\tbut emission happened in ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(LP8/n0;LP8/n0;)LP8/n0; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = (arg1 instanceof api.U8.Scopes$B ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    arg1 = ((api.P8.Job$n0) arg1).getParent();
                    block = 0; continue;
            }
        }
    }
}
