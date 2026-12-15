package lowered.F2;

/** LoggerExtenstions.kt (F2.p) */
public final class LoggerExtenstions {

    /** a(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object a(Object message, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return message;
                case 2:
                    o0 = api.m6.Exceptions$a.b(arg2);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(message);
                    message = "\nError: ";
                    ((api.java.lang.StringBuilder) o1).append(message);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    message = "\nStacktrace:\n";
                    ((api.java.lang.StringBuilder) o1).append(message);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    message = ((api.java.lang.StringBuilder) o1).$toString();
                    return message;
            }
        }
    }

    /** b(LF2/n;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.F2.LogReentrancy.a;
                    i1 = ((api.F2.LogReentrancy) o0).n(arg1);
                    o2 = "unknown";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    ((api.F2.LogReentrancy) o0).f(arg1);
                    ((api.F2.LogReentrancy) o0).e(arg1);
                case 3:
                    try {
                        o2 = ((api.F2.Logger) arg1).getLabel();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    ((api.F2.LogReentrancy) o0).h(arg1);
                case 5:
                    ((api.F2.LogReentrancy) o0).i(arg1);
                    block = 8; continue;
                case 6:
                    o0 = caughtError;
                    o1 = api.F2.LogReentrancy.a;
                    ((api.F2.LogReentrancy) o1).h(arg1);
                    ((api.F2.LogReentrancy) o1).i(arg1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.F2.LogReentrancy.a;
                    ((api.F2.LogReentrancy) o0).h(arg1);
                    o0 = api.F2.LogReentrancy.a;
                    block = 5; continue;
                case 8:
                    return o2;
            }
        }
    }

    /** c(LF2/n;Ljava/lang/Exception;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.F2.LoggerExtenstions.b(arg1);
                    o1 = api.F2.LogFailures$g.a;
                    o2 = "message supplier";
                    o3 = ((api.F2.LogFailures$g) o1).f(o0, o2);
                    o3 = ((api.F2.c) o3).a();
                    o4 = api.F2.LogFailures$a$g$a.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    i4 = 1;
                    if (i3 == i4) { block = 7; continue; }
                case 1:
                    iA1 = 2;
                    if (i3 == iA1) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Logging failure: further ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o1 = " failures in ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = " are not reported";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 4:
                    try {
                        ((api.F2.Logger) arg1).error(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = api.F2.LogFailures$g.a;
                    ((api.F2.LogFailures$g) arg1).k(arg2);
                    block = 8; continue;
                case 7:
                    arg2 = ((api.F2.LogFailures$g) o1).a(o0, o2, arg2);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** d(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        arg2 = api.F2.LoggerExtenstions.a(arg2, arg3);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg3 = caughtError;
                    arg1 = api.F2.LoggerExtenstions.b(arg1);
                    o0 = api.F2.LogFailures$g.a;
                    o1 = api.F2.LogFailures$g.a;
                    o2 = "formatter";
                    o1 = ((api.F2.LogFailures$g) o1).f(arg1, o2);
                    ((api.F2.LogFailures$g) o0).h(o1, arg1, o2, arg3);
                case 4:
                    return arg2;
                case 5:
                    arg1 = caughtError;
                    throw (Throwable) arg1;
            }
        }
    }
}
