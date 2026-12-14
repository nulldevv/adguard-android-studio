package lowered.S8;

/** S8.d$a$a */
public final class d$a$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** LS8/d$a; */
    public Object i;
    public int j;

    /** <init>(LS8/d$a;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.S8.d$a$a) self).i = arg1;
        ((api.l7.d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.S8.d$a$a) self).e = arg1;
        iA1 = ((api.S8.d$a$a) self).j;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.S8.d$a$a) self).j = iA1;
        arg1 = ((api.S8.d$a$a) self).i;
        i0 = 0;
        o0 = null;
        arg1 = ((api.S8.d$a) arg1).emit(o0, self);
        return arg1;
    }
}
