package lowered.o2;

/** o2.d$a */
public final class d$a {
    public String e;
    /** Lo2/z0; */
    public Object i;
    /** Landroid/app/Activity; */
    public Object j;
    /** Lm/b; */
    public Object k;

    /** <init>(Ljava/lang/String;Lo2/z0;Landroid/app/Activity;Lm/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.o2.d$a) self).e = arg1;
        ((api.o2.d$a) self).i = arg2;
        ((api.o2.d$a) self).j = arg3;
        ((api.o2.d$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LC4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.kotlin.jvm.internal.G.$allocate();
        ((api.kotlin.jvm.internal.G) o0).$init();
        o1 = ((api.C4.a) arg1).v();
        i2 = api.e.l.sj;
        ((api.i5.d) o1).h(i2);
        o1 = ((api.C4.a) arg1).o();
        o2 = api.o2.d$a$a.e;
        ((api.C4.f) o1).j(o2);
        i1 = api.e.g.L;
        o2 = api.o2.d$a$b.$allocate();
        o3 = ((api.o2.d$a) self).e;
        ((api.o2.d$a$b) o2).$init(o0, o3);
        ((api.C4.b) arg1).C(i1, o2);
        o1 = api.o2.d$a$c.$allocate();
        o2 = ((api.o2.d$a) self).i;
        o3 = ((api.o2.d$a) self).j;
        o4 = ((api.o2.d$a) self).k;
        ((api.o2.d$a$c) o1).$init(o0, o2, o3, o4);
        ((api.C4.b) arg1).A(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.b.class);
        ((api.o2.d$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
