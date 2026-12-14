package lowered.T8;

/** T8.e */
public final class e {

    /** a(LS8/f;Lj7/g;)LS8/f; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.T8.e.d(arg1, arg2);
        return arg1;
    }

    /** b(Lj7/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.U8.J.c(arg1, arg3);
                case 1:
                    try {
                        o0 = api.T8.t.$allocate();
                        ((api.T8.t) o0).$init(arg5, arg1);
                        i1 = 2;
                        arg4 = api.kotlin.jvm.internal.M.f(arg4, i1);
                        arg4 = bridge.Runtime.cast(arg4, api.kotlin.jvm.functions.Function2.class);
                        arg2 = ((api.kotlin.jvm.functions.Function2) arg4).invoke(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    api.U8.J.a(arg1, arg3);
                    arg1 = api.k7.b.d();
                    if (arg2 != arg1) { block = 4; continue; }
                case 3:
                    api.l7.h.c(arg5);
                case 4:
                    return arg2;
                case 5:
                    arg2 = caughtError;
                    api.U8.J.a(arg1, arg3);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(Lj7/g;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lj7/d;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.U8.J.b(arg1);
                case 2:
                    arg1 = api.T8.e.b(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** d(LS8/f;Lj7/g;)LS8/f; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.T8.s ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.T8.v.$allocate();
                    ((api.T8.v) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }
}
