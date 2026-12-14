package lowered.v1;

/** v1.e */
public final class e {

    /** <init>(Landroid/content/Context;Lm3/N;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.v1.d) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/N;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = "base";
                case 2:
                    ((api.v1.e) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.v1.d) self).$parent$a();
        o0 = api.v3.d.a;
        o1 = api.m1.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        ((api.v3.d) o0).f(o1, o2);
        o1 = api.O0.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        o1 = api.x1.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.v1.d) self).$parent$d();
        o0 = api.v3.d.a;
        o1 = ((api.W3.c) self).u();
        o4 = api.v1.e$a.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }
}
