package lowered.y7;

/** y7.c$b */
public final class c$b {
    /** Lkotlin/jvm/internal/F; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.y7.c$b) self).a = arg1;
        ((api.y7.c$b) self).b = arg2;
        ((api.S7.b$b) self).$init();
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y7.c$b) self).f();
        return o0;
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R6.b.class);
        ((api.y7.c$b) self).d(arg1);
        return;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.R6.b.class);
        iA1 = ((api.y7.c$b) self).e(arg1);
        return iA1;
    }

    /** d(LR6/b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.y7.c$b) self).a;
                    o0 = ((api.kotlin.jvm.internal.F) o0).e;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.y7.c$b) self).b;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.y7.c$b) self).a;
                    ((api.kotlin.jvm.internal.F) o0).e = arg1;
                case 3:
                    return;
            }
        }
    }

    /** e(LR6/b;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.y7.c$b) self).a;
                    arg1 = ((api.kotlin.jvm.internal.F) arg1).e;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** f()LR6/b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y7.c$b) self).a;
        o0 = ((api.kotlin.jvm.internal.F) o0).e;
        o0 = bridge.Runtime.cast(o0, api.R6.b.class);
        return o0;
    }
}
