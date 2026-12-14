package lowered.androidx.work.impl.utils.futures;

/** androidx.work.impl.utils.futures.AbstractFuture$Cancellation */
public final class AbstractFuture$Cancellation {
    /** Landroidx/work/impl/utils/futures/AbstractFuture$Cancellation; */
    public static Object CAUSELESS_CANCELLED;
    /** Landroidx/work/impl/utils/futures/AbstractFuture$Cancellation; */
    public static Object CAUSELESS_INTERRUPTED;
    /** Ljava/lang/Throwable; */
    public Object cause;
    public boolean wasInterrupted;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.work.impl.utils.futures.AbstractFuture.GENERATE_CANCELLATION_CAUSES;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.CAUSELESS_CANCELLED = o1;
                    api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.CAUSELESS_INTERRUPTED = o1;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation) o0).$init(i2, o1);
                    api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.CAUSELESS_CANCELLED = o0;
                    o0 = api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.$allocate();
                    i2 = 1;
                    ((api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation) o0).$init(i2, o1);
                    api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation.CAUSELESS_INTERRUPTED = o0;
                case 3:
                    return;
            }
        }
    }

    /** <init>(ZLjava/lang/Throwable;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation) self).wasInterrupted = arg1;
        ((api.androidx.work.impl.utils.futures.AbstractFuture$Cancellation) self).cause = arg2;
        return;
    }
}
