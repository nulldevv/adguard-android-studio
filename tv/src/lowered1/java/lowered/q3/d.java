package lowered.q3;

/** q3.d */
public final class d {
    /** Lo3/a; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(Lo3/a;Lh3/f;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.q3.d$a.$allocate();
        ((api.q3.d$a) o0).$init(arg1, arg2, arg3);
        ((api.q3.d) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lo3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q3.d) self).a = arg1;
        ((api.q3.d) self).b = arg2;
        return;
    }

    /** a(Lr3/c;)Lr3/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.r3.c$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.r3.e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.r3.c$a.class);
                    o1 = api.q3.d$b.e;
                    ((api.r3.e) o0).$init(arg1, o1);
                    return o0;
                case 2:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lk3/c;)Lk3/a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "info";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.q3.d) self).b;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k3.a.class);
        return arg1;
    }

    /** d()Lo3/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q3.d) self).a;
        return o0;
    }
}
