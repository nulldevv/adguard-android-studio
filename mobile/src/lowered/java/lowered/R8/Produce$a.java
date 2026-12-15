package lowered.R8;

/** Produce.kt (R8.p$a) */
public final class Produce$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    public int k;

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l7.ContinuationImpl$d) self).$init(arg1);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.R8.Produce$a) self).j = arg1;
        iA1 = ((api.R8.Produce$a) self).k;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.R8.Produce$a) self).k = iA1;
        iA1 = 0;
        arg1 = null;
        arg1 = api.R8.Produce$p.a(arg1, arg1, self);
        return arg1;
    }
}
