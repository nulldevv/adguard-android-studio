package lowered.r2;

/** r2.c */
public final class c {
    /** LB6/a; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** a(Lr2/i;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        ((api.r2.c) self).c(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** b()LB6/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r2.c) self).a;
        return o0;
    }

    /** c(Lr2/i;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "status";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.r2.c) self).b;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }
}
