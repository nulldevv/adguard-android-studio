package lowered.o2;

/** o2.D */
public final class D {
    /** Lo2/y0; */
    public Object g;
    /** Lo2/z0; */
    public Object h;
    /** Lo2/t0$b; */
    public Object i;
    /** Lo2/s0; */
    public Object j;
    /** LC5/a; */
    public Object k;

    /** <init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "descriptor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "behavior";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "snapshot";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "stateHolder";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = api.o2.D$a.$allocate();
        o1 = o0;
        o2 = arg2;
        o3 = arg1;
        o4 = arg4;
        o5 = arg3;
        o6 = arg5;
        ((api.o2.D$a) o1).$init(o2, o3, o4, o5, o6);
        o1 = ((api.o2.y0) arg1).e();
        o4 = api.o2.I.f(o1);
        o5 = api.o2.D$b.$allocate();
        ((api.o2.D$b) o5).$init(arg2, arg1, arg5);
        i7 = 18;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = o0;
        ((api.N4.q) o1).$init(o2, o3, o4, o5, i6, i7, o8);
        ((api.o2.D) self).g = arg1;
        ((api.o2.D) self).h = arg2;
        ((api.o2.D) self).i = arg3;
        ((api.o2.D) self).j = arg4;
        ((api.o2.D) self).k = arg5;
        return;
    }

    /** <init>(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.C5.a.$allocate();
                    oA6 = ((api.o2.s0) arg4).e();
                    arg7 = api.java.lang.Boolean.TRUE;
                    arg6 = api.kotlin.jvm.internal.p.b(oA6, arg7);
                    oA6 = api.java.lang.Boolean.valueOf(arg6);
                    ((api.C5.a) arg5).$init(oA6);
                case 2:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.o2.D) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** i(Lo2/D;)LC5/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.D) arg1).k;
        return arg1;
    }

    /** a()Lo2/s0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.D) self).j;
        return o0;
    }

    /** b()Lo2/y0; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.D) self).g;
        return o0;
    }
}
