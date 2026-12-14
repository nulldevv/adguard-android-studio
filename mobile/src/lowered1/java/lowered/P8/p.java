package lowered.P8;

/** P8.p */
public final class p {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object c;
    public volatile int _resumed;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P8.p.class;
        o1 = "_resumed";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.P8.p.c = o0;
        return;
    }

    /** <init>(Lj7/d;Ljava/lang/Throwable;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.util.concurrent.CancellationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Continuation ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " was cancelled normally";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.util.concurrent.CancellationException) arg2).$init(arg1);
                case 2:
                    ((api.P8.w) self).$init(arg2, arg3);
                    iA1 = 0;
                    arg1 = null;
                    ((api.P8.p) self)._resumed = iA1;
                    return;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.P8.p.c;
        i1 = 0;
        o1 = null;
        i2 = 1;
        i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
        return i0;
    }
}
