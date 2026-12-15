package lowered.K8;

/** DFS.java (K8.b$a) */
public final class DFS$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** [Z */
    public boolean[] b;

    /** <init>(Lkotlin/jvm/functions/Function1;[Z)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.K8.DFS$a) self).a = arg1;
        ((api.K8.DFS$a) self).b = arg2;
        ((api.K8.DFS$b) self).$init();
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K8.DFS$a) self).d();
        return o0;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K8.DFS$a) self).a;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K8.DFS$a) self).b;
                    ((byte[]) arg1)[i1] = (byte) i0;
                case 2:
                    arg1 = ((api.K8.DFS$a) self).b;
                    iA1 = ((byte[]) arg1)[i1];
                    iA1 = iA1 ^ i0;
                    return iA1;
            }
        }
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.K8.DFS$a) self).b;
        i1 = 0;
        o1 = null;
        i0 = ((byte[]) o0)[i1];
        o0 = api.java.lang.Boolean.valueOf(i0);
        return o0;
    }
}
