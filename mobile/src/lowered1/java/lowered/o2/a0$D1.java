package lowered.o2;

/** o2.a0$D1 */
public final class a0$D1 {
    /** LQ0/a; */
    public Object e;
    /** Lo/a; */
    public Object i;
    public String j;
    /** LZ0/a; */
    public Object k;

    /** <init>(LQ0/a;Lo/a;Ljava/lang/String;LZ0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.a0$D1) self).e = arg1;
        ((api.o2.a0$D1) self).i = arg2;
        ((api.o2.a0$D1) self).j = arg3;
        ((api.o2.a0$D1) self).k = arg4;
        iA1 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(ZLo2/z0;)Lo2/N0; */
    public static Object a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA1 = null;
        int i4 = 0;
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.o2.a0$D1$a.$allocate();
        o2 = ((api.o2.a0$D1) self).e;
        o3 = ((api.o2.a0$D1) self).i;
        o5 = ((api.o2.a0$D1) self).j;
        o6 = ((api.o2.a0$D1) self).k;
        o1 = arg2;
        i4 = arg1;
        ((api.o2.a0$D1$a) o1).$init(o2, o3, i4, o5, o6);
        oA1 = api.o2.c0.d(arg2);
        return oA1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        arg2 = bridge.Runtime.cast(arg2, api.o2.z0.class);
        arg1 = ((api.o2.a0$D1) self).a(iA1, arg2);
        return arg1;
    }
}
