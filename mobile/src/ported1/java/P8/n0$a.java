package P8;

/** Job.kt */
public final class n0$a {
    private n0$a() {}

    public static void a(P8.n0 item, java.util.concurrent.CancellationException cancellationException, int value, Object object) {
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

    public static Object b(P8.n0 item, Object object, kotlin.jvm.functions.Function2 function2) {
        return j7.g$b$a.a((j7.g$b) item, object, function2);
    }

    public static j7.g$b c(P8.n0 item, j7.g$c item2) {
        return j7.g$b$a.b((j7.g$b) item, item2);
    }

    public static P8.U d(P8.n0 item, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.v(flag, flag2, function1);
            }
            return item.v(flag, true, function1);
        }
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.v(false, flag2, function1);
        }
        return item.v(false, true, function1);
    }

    public static j7.g e(P8.n0 item, j7.g$c item2) {
        return j7.g$b$a.c((j7.g$b) item, item2);
    }

    public static j7.g f(P8.n0 item, j7.g item2) {
        return j7.g$b$a.d((j7.g$b) item, item2);
    }
}
