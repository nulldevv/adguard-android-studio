package lowered.n4;

/** n4.d */
public final class d {
    /** Ll4/c; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(Ll4/c;Le4/f;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.n4.d$a.$allocate();
        ((api.n4.d$a) o0).$init(arg1, arg2, arg3);
        ((api.n4.d) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ll4/c;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.n4.d) self).a = arg1;
        ((api.n4.d) self).b = arg2;
        return;
    }

    /** a(Lh4/c;)Lh4/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "info";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.n4.d) self).b;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.h4.a.class);
        return arg1;
    }

    /** d()Ll4/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.d) self).a;
        return o0;
    }

    /** e(Lo4/c;)Lo4/b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.o4.c$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.o4.e.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.o4.c$a.class);
                    o1 = api.n4.d$b.e;
                    ((api.o4.e) o0).$init(arg1, o1);
                    return o0;
                case 2:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
