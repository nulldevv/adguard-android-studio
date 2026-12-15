package lowered.V8;

/** Cancellable.kt (V8.a) */
public final class Cancellable {

    /** a(Lj7/d;Ljava/lang/Throwable;)V */
    public static void a(Object completion, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.e7.Result$o.e;
        o0 = api.e7.Result$p.a(arg2);
        o0 = api.e7.Result$o.a(o0);
        ((api.j7.Continuation$d) completion).resumeWith(o0);
        throw (Throwable) arg2;
    }

    /** b(Lj7/d;Lj7/d;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.k7.b.c(arg1);
                        o0 = api.e7.Result$o.e;
                        o0 = api.e7.Unit.a;
                        o0 = api.e7.Result$o.a(o0);
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        api.U8.DispatchedContinuation$k.c(arg1, o0, o2, i1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    api.V8.Cancellable.a(arg2, arg1);
                case 3:
                    return;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;Lj7/d;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.k7.b.a(arg1, arg2);
                        arg1 = api.k7.b.c(arg1);
                        o0 = api.e7.Result$o.e;
                        o0 = api.e7.Unit.a;
                        o0 = api.e7.Result$o.a(o0);
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        api.U8.DispatchedContinuation$k.c(arg1, o0, o2, i1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    api.V8.Cancellable.a(arg2, arg1);
                case 3:
                    return;
            }
        }
    }

    /** d(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.k7.b.b(arg1, arg2, arg3);
                        arg1 = api.k7.b.c(arg1);
                        arg2 = api.e7.Result$o.e;
                        arg2 = api.e7.Unit.a;
                        arg2 = api.e7.Result$o.a(arg2);
                        api.U8.DispatchedContinuation$k.b(arg1, arg2, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    api.V8.Cancellable.a(arg3, arg1);
                case 3:
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    api.V8.Cancellable.d(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }
}
