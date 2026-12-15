package lowered.S8;

/** Share.kt (S8.A$a) */
public final class Share$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** LS8/A; */
    public Object k;
    public int l;

    /** <init>(LS8/A;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.S8.Share$a) self).k = arg1;
        ((api.l7.ContinuationImpl$d) self).$init(arg2);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.S8.Share$a) self).j = arg1;
        iA1 = ((api.S8.Share$a) self).l;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.S8.Share$a) self).l = iA1;
        arg1 = ((api.S8.Share$a) self).k;
        arg1 = ((api.S8.Share$A) arg1).b(self);
        return arg1;
    }
}
