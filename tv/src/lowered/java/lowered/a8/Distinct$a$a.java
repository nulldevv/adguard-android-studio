package lowered.a8;

/** Distinct.kt (a8.d$a$a) */
public final class Distinct$a$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** La8/d$a; */
    public Object i;
    public int j;

    /** <init>(La8/d$a;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.a8.Distinct$a$a) self).i = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.a8.Distinct$a$a) self).e = arg1;
        iA1 = ((api.a8.Distinct$a$a) self).j;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.a8.Distinct$a$a) self).j = iA1;
        arg1 = ((api.a8.Distinct$a$a) self).i;
        i0 = 0;
        o0 = null;
        arg1 = ((api.a8.Distinct$a$d$a) arg1).emit(o0, self);
        return arg1;
    }
}
