package lowered.o2;

/** o2.a0$x1$a$a */
public final class a0$x1$a$a {
    /** Ly/c; */
    public Object e;
    /** Lo2/a0; */
    public Object i;
    /** Lt7/a; */
    public Object j;

    /** <init>(Ly/c;Lo2/a0;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.a0$x1$a$a) self).e = arg1;
        ((api.o2.a0$x1$a$a) self).i = arg2;
        ((api.o2.a0$x1$a$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.a0$x1$a$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.o2.a0$x1$a$a) self).e;
        i1 = 1;
        ((api.y.c) o0).L6(i1);
        o0 = ((api.o2.a0$x1$a$a) self).i;
        o0 = api.o2.a0.o(o0);
        o0 = ((api.m3.N) o0).a();
        o1 = api.o2.a0$x1$a$a$a.$allocate();
        o2 = ((api.o2.a0$x1$a$a) self).j;
        ((api.o2.a0$x1$a$a$a) o1).$init(o2);
        api.m3.M.a(o0, o1);
        return;
    }
}
