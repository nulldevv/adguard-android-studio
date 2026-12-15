package lowered.U8;

/** OnUndeliveredElement.kt (U8.x) */
public final class OnUndeliveredElement$x {

    /** a(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lj7/g;)Lkotlin/jvm/functions/Function1; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.U8.OnUndeliveredElement$a.$allocate();
        ((api.U8.OnUndeliveredElement$a) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** b(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lj7/g;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.U8.OnUndeliveredElement$x.c(arg1, arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.P8.CoroutineExceptionHandler$F.a(arg3, arg1);
                case 2:
                    return;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LU8/Q;)LU8/Q; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    arg1 = caughtError;
                    if (arg3 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Throwable) arg3).getCause();
                    if (o0 == arg1) { block = 6; continue; }
                case 4:
                    api.e7.Exceptions$a.a(arg3, arg1);
                case 5:
                    return arg3;
                case 6:
                    arg3 = api.U8.OnUndeliveredElement$Q.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Exception in undelivered element handler for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.U8.OnUndeliveredElement$Q) arg3).$init(arg2, arg1);
                    return arg3;
            }
        }
    }

    /** d(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LU8/Q;ILjava/lang/Object;)LU8/Q; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = api.U8.OnUndeliveredElement$x.c(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }
}
