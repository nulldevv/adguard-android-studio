package lowered.S8;

/** SharedFlow.kt (S8.t$c) */
public final class SharedFlow$c {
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
    /** LS8/t; */
    public Object m;
    public int n;

    /** <init>(LS8/t;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.S8.SharedFlow$c) self).m = arg1;
        ((api.l7.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.S8.SharedFlow$c) self).l = arg1;
        iA1 = ((api.S8.SharedFlow$c) self).n;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.S8.SharedFlow$c) self).n = iA1;
        arg1 = ((api.S8.SharedFlow$c) self).m;
        i0 = 0;
        o0 = null;
        arg1 = api.S8.SharedFlow$t.x(arg1, o0, self);
        return arg1;
    }
}
