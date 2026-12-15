package lowered.a8;

/** Channels.kt (a8.i$a) */
public final class Channels$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    public boolean k;
    /** Ljava/lang/Object; */
    public Object l;
    public int m;

    /** <init>(Lr6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.t6.ContinuationImpl$d) self).$init(arg1);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.a8.Channels$a) self).l = arg1;
        iA1 = ((api.a8.Channels$a) self).m;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.a8.Channels$a) self).m = iA1;
        iA1 = 0;
        arg1 = null;
        i0 = 0;
        o0 = null;
        arg1 = api.a8.Channels.a(arg1, arg1, i0, self);
        return arg1;
    }
}
