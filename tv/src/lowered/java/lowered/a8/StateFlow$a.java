package lowered.a8;

/** StateFlow.kt (a8.x$a) */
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
    /** La8/x; */
    public Object n;
    public int o;

    /** <init>(La8/x;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.a8.StateFlow$a) self).n = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.a8.StateFlow$a) self).m = arg1;
        iA1 = ((api.a8.StateFlow$a) self).o;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.a8.StateFlow$a) self).o = iA1;
        arg1 = ((api.a8.StateFlow$a) self).n;
        i0 = 0;
        o0 = null;
        arg1 = ((api.a8.StateFlow$x) arg1).collect(o0, self);
        return arg1;
    }
}
