package lowered.M6;

/** M6.h$a */
public final class h$a {
    /** Ljava/lang/Object; */
    public Object d;

    /** <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "unboxMethod";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.n6.q.m();
        i1 = 0;
        o1 = null;
        ((api.M6.h) self).$init(arg1, o0, o1);
        ((api.M6.h$a) self).d = arg2;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.M6.h) self).c(arg1);
        o0 = ((api.M6.h$a) self).d;
        arg1 = ((api.M6.h) self).b(o0, arg1);
        return arg1;
    }
}
