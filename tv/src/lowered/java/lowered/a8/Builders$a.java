package lowered.a8;

/** Builders.kt (a8.b$a) */
public final class Builders$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** La8/b; */
    public Object j;
    public int k;

    /** <init>(La8/b;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.a8.Builders$a) self).j = arg1;
        ((api.t6.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.a8.Builders$a) self).i = arg1;
        iA1 = ((api.a8.Builders$a) self).k;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.a8.Builders$a) self).k = iA1;
        arg1 = ((api.a8.Builders$a) self).j;
        i0 = 0;
        o0 = null;
        arg1 = ((api.a8.Builders$b) arg1).e(o0, self);
        return arg1;
    }
}
