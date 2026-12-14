package lowered.o2;

/** o2.x0$d */
public final class x0$d {
    /** Lo2/x0; */
    public Object e;
    /** Lo2/z0; */
    public Object i;

    /** <init>(Lo2/x0;Lo2/z0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.x0$d) self).e = arg1;
        ((api.o2.x0$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.x0$d) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.o2.x0$d) self).e;
        o0 = api.o2.x0.d(o0);
        i1 = 1;
        ((api.J.i) o0).R7(i1);
        o0 = ((api.o2.x0$d) self).i;
        o1 = api.o2.A0$d.$allocate();
        o2 = api.o2.K0.HttpsFilteringEnabled;
        ((api.o2.A0$d) o1).$init(o2);
        o2 = api.o2.N0$a.a;
        api.o2.c0.b(o0, o1, o2);
        return;
    }
}
