package lowered.o2;

/** o2.g$d$a */
public final class g$d$a {
    /** Lo2/g; */
    public Object e;
    /** Lo2/z0; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;

    /** <init>(Lo2/g;Lo2/z0;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.g$d$a) self).e = arg1;
        ((api.o2.g$d$a) self).i = arg2;
        ((api.o2.g$d$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.g$d$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.o2.g$d$a) self).e;
        o0 = api.o2.g.c(o0);
        o0 = ((api.m.b) o0).J();
        o1 = ((api.o2.g$d$a) self).e;
        o1 = api.o2.g.d(o1);
        o1 = ((api.m3.N) o1).a();
        o2 = api.o2.g$d$a$a.$allocate();
        o3 = ((api.o2.g$d$a) self).i;
        o4 = ((api.o2.g$d$a) self).e;
        o5 = ((api.o2.g$d$a) self).j;
        ((api.o2.g$d$a$a) o2).$init(o3, o4, o0, o5);
        api.m3.M.a(o1, o2);
        return;
    }
}
