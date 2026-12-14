package lowered.com.airbnb.lottie;

/** com.airbnb.lottie.L$a */
public final class L$a {
    /** Lcom/airbnb/lottie/L; */
    public Object e;

    /** <init>(Lcom/airbnb/lottie/L;Ljava/util/concurrent/Callable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.L$a) self).e = arg1;
        ((api.java.util.concurrent.FutureTask) self).$init(arg2);
        return;
    }

    /** done()V */
    public static void done(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.FutureTask) self).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.com.airbnb.lottie.L$a) self).e;
                        o1 = ((api.java.util.concurrent.FutureTask) self).get();
                        o1 = bridge.Runtime.cast(o1, api.com.airbnb.lottie.J.class);
                        api.com.airbnb.lottie.L.b(o0, o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                case 6:
                    o1 = ((api.com.airbnb.lottie.L$a) self).e;
                    o2 = api.com.airbnb.lottie.J.$allocate();
                    ((api.com.airbnb.lottie.J) o2).$init(o0);
                    api.com.airbnb.lottie.L.b(o1, o2);
                case 7:
                    return;
            }
        }
    }
}
