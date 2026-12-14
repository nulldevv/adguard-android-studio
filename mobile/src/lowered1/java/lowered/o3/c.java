package lowered.o3;

/** o3.c */
public final class c {
    /** Lt7/a; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** a(Lo3/i;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        ((api.o3.c) self).c(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** b()Lt7/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o3.c) self).a;
        return o0;
    }

    /** c(Lo3/i;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "status";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.o3.c) self).b;
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }
}
