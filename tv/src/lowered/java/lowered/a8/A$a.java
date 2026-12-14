package lowered.a8;

/** a8.A$a */
public final class A$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** La8/A; */
    public Object k;
    public int l;

    /** <init>(La8/A;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.a8.A$a) self).k = arg1;
        ((api.t6.d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.a8.A$a) self).j = arg1;
        iA1 = ((api.a8.A$a) self).l;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.a8.A$a) self).l = iA1;
        arg1 = ((api.a8.A$a) self).k;
        arg1 = ((api.a8.A) arg1).b(self);
        return arg1;
    }
}
