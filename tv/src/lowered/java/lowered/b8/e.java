package lowered.b8;

/** b8.e */
public final class e {

    /** a(La8/f;Lr6/g;)La8/f; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.b8.e.d(arg1, arg2);
        return arg1;
    }

    /** b(Lr6/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.c8.J.c(arg1, arg3);
                case 1:
                    try {
                        o0 = api.b8.t.$allocate();
                        ((api.b8.t) o0).$init(arg5, arg1);
                        i1 = 2;
                        arg4 = api.kotlin.jvm.internal.L.f(arg4, i1);
                        arg4 = bridge.Runtime.cast(arg4, api.kotlin.jvm.functions.Function2.class);
                        arg2 = ((api.kotlin.jvm.functions.Function2) arg4).invoke(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    api.c8.J.a(arg1, arg3);
                    arg1 = api.s6.b.d();
                    if (arg2 != arg1) { block = 4; continue; }
                case 3:
                    api.t6.h.c(arg5);
                case 4:
                    return arg2;
                case 5:
                    arg2 = caughtError;
                    api.c8.J.a(arg1, arg3);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(Lr6/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lr6/d;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.c8.J.b(arg1);
                case 2:
                    arg1 = api.b8.e.b(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** d(La8/f;Lr6/g;)La8/f; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.b8.s ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.b8.v.$allocate();
                    ((api.b8.v) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }
}
