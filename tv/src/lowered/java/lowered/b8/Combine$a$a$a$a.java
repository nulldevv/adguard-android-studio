package lowered.b8;

/** Combine.kt (b8.i$a$a$a$a) */
public final class Combine$a$a$a$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Lb8/i$a$a$a; */
    public Object i;
    public int j;

    /** <init>(Lb8/i$a$a$a;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.b8.Combine$a$a$a$a) self).i = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.b8.Combine$a$a$a$a) self).e = arg1;
        iA1 = ((api.b8.Combine$a$a$a$a) self).j;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.b8.Combine$a$a$a$a) self).j = iA1;
        arg1 = ((api.b8.Combine$a$a$a$a) self).i;
        i0 = 0;
        o0 = null;
        arg1 = ((api.b8.Combine$a$a$a) arg1).emit(o0, self);
        return arg1;
    }
}
