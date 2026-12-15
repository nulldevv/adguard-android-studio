package lowered.S8;

/** StateFlow.kt (S8.x$a) */
public final class StateFlow$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Ljava/lang/Object; */
    public Object k;
    /** Ljava/lang/Object; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    /** LS8/x; */
    public Object n;
    public int o;

    /** <init>(LS8/x;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.S8.StateFlow$a) self).n = arg1;
        ((api.l7.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.S8.StateFlow$a) self).m = arg1;
        iA1 = ((api.S8.StateFlow$a) self).o;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.S8.StateFlow$a) self).o = iA1;
        arg1 = ((api.S8.StateFlow$a) self).n;
        i0 = 0;
        o0 = null;
        arg1 = ((api.S8.StateFlow$x) arg1).collect(o0, self);
        return arg1;
    }
}
