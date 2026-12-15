package lowered.X7;

/** Executors.kt (X7.S) */
public final class Executors$S {
    /** LX7/D; */
    public Object dispatcher;

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.Executors$S) self).dispatcher;
                    o1 = api.r6.CoroutineContextImpl$h.e;
                    i0 = ((api.X7.CoroutineDispatcher) o0).isDispatchNeeded(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.X7.Executors$S) self).dispatcher;
                    ((api.X7.CoroutineDispatcher) o0).dispatch(o1, arg1);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.Runnable) arg1).run();
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.Executors$S) self).dispatcher;
        o0 = ((api.X7.CoroutineDispatcher) o0).$toString();
        return o0;
    }
}
