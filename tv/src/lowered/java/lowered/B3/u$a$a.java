package lowered.B3;

/** B3.u$a$a */
public final class u$a$a {
    /** LB3/s; */
    public Object e;
    /** Lz3/b; */
    public Object i;

    /** <init>(LB3/s;Lz3/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.B3.u$a$a) self).e = arg1;
        ((api.B3.u$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.B3.u$a$a) self).invoke(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "$this$entities";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.B3.u$a$a) self).e;
        ((api.B3.s) arg1).c();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }
}
