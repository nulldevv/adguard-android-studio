package lowered.F2;

/** Logger.kt (F2.n$a) */
public final class Logger$a {

    /** a(LF2/n;LB6/a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "messageGetter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    try {
                        arg2 = ((api.B6.Functions$a) arg2).invoke();
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg2 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    api.F2.LoggerExtenstions.c(arg1, arg2);
                    iA1 = 0;
                    arg2 = null;
                case 6:
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    ((api.F2.Logger) arg1).debug(arg2);
                    block = 9; continue;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** b(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.F2.LoggerExtenstions.d(arg1, arg2, arg3);
        ((api.F2.Logger) arg1).debug(arg2);
        return;
    }

    /** c(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.F2.LoggerExtenstions.d(arg1, arg2, arg3);
        ((api.F2.Logger) arg1).error(arg2);
        return;
    }

    /** d(LF2/n;LB6/a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "messageGetter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    try {
                        arg2 = ((api.B6.Functions$a) arg2).invoke();
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg2 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    api.F2.LoggerExtenstions.c(arg1, arg2);
                    iA1 = 0;
                    arg2 = null;
                case 6:
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    ((api.F2.Logger) arg1).error(arg2);
                    block = 9; continue;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** e(LF2/n;Ljava/lang/String;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.F2.Logger) arg1).error(arg2);
                case 2:
                    return;
            }
        }
    }

    /** f(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.F2.Logger) arg1).error(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** g(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.F2.LoggerExtenstions.d(arg1, arg2, arg3);
        ((api.F2.Logger) arg1).info(arg2);
        return;
    }

    /** h(LF2/n;LB6/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "messageGetter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    try {
                        arg2 = ((api.B6.Functions$a) arg2).invoke();
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg2 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    api.F2.LoggerExtenstions.c(arg1, arg2);
                    iA1 = 0;
                    arg2 = null;
                case 6:
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    ((api.F2.Logger) arg1).info(arg2);
                    block = 9; continue;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** i(LF2/n;Ljava/lang/String;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.F2.Logger) arg1).info(arg2);
                case 2:
                    return;
            }
        }
    }

    /** j(LF2/n;Ljava/lang/Throwable;LB6/a;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "messageGetter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    try {
                        arg3 = ((api.B6.Functions$a) arg3).invoke();
                        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg3 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    api.F2.LoggerExtenstions.c(arg1, arg3);
                    iA2 = 0;
                    arg3 = null;
                case 6:
                    if (arg3 == null) { block = 9; continue; }
                case 7:
                    ((api.F2.Logger) arg1).info(arg3, arg2);
                    block = 9; continue;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** k(LF2/n;)Z */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = api.F2.LoggerManager.a;
        iA0 = ((api.F2.LoggerManager) arg1).isDebugEnabled();
        return iA0;
    }

    /** l(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.F2.LoggerExtenstions.d(arg1, arg2, arg3);
        ((api.F2.Logger) arg1).warn(arg2);
        return;
    }

    /** m(LF2/n;LB6/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "messageGetter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    try {
                        arg2 = ((api.B6.Functions$a) arg2).invoke();
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg2 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    api.F2.LoggerExtenstions.c(arg1, arg2);
                    iA1 = 0;
                    arg2 = null;
                case 6:
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    ((api.F2.Logger) arg1).warn(arg2);
                    block = 9; continue;
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** n(LF2/n;Ljava/lang/String;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.F2.Logger) arg1).isDebugEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.F2.Logger) arg1).warn(arg2);
                case 2:
                    return;
            }
        }
    }
}
