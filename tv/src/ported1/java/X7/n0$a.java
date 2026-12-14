package X7;

/** Job.kt */
public final class n0$a {
    private n0$a() {}

    public static void a(X7.n0 item, java.util.concurrent.CancellationException cancellationException, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.i(cancellationException);
            return;
        }
        item.i((java.util.concurrent.CancellationException) null);
    }

    public static Object b(X7.n0 item, Object object, kotlin.jvm.functions.Function2 function2) {
        return r6.g$b$a.a((r6.g$b) item, object, function2);
    }

    public static r6.g$b c(X7.n0 item, r6.g$c item2) {
        return r6.g$b$a.b((r6.g$b) item, item2);
    }

    public static X7.U d(X7.n0 item, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.u(flag, flag2, function1);
            }
            return item.u(flag, true, function1);
        }
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.u(false, flag2, function1);
        }
        return item.u(false, true, function1);
    }

    public static r6.g e(X7.n0 item, r6.g$c item2) {
        return r6.g$b$a.c((r6.g$b) item, item2);
    }

    public static r6.g f(X7.n0 item, r6.g item2) {
        return r6.g$b$a.d((r6.g$b) item, item2);
    }
}
