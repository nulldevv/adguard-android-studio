package lowered.androidx.concurrent.futures;

/** CallbackToFutureAdapter.java (androidx.concurrent.futures.CallbackToFutureAdapter) */
public final class CallbackToFutureAdapter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getFuture(Landroidx/concurrent/futures/CallbackToFutureAdapter$Resolver;)LW4/a; */
    public static Object getFuture(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer.$allocate();
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o0).$init();
                    o1 = api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture.$allocate();
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture) o1).$init(o0);
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o0).future = o1;
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o0).tag = o2;
                case 1:
                    try {
                        arg1 = ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Resolver) arg1).attachCompleter(o0);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o0).tag = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    ((api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture) o1).setException(arg1);
                case 5:
                    return o1;
            }
        }
    }
}
