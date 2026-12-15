package lowered.X7;

/** CompletionState.kt (X7.p) */
public final class CompletionState$p {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object c;
    public volatile int _resumed;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X7.CompletionState$p.class;
        o1 = "_resumed";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.X7.CompletionState$p.c = o0;
        return;
    }

    /** <init>(Lr6/d;Ljava/lang/Throwable;Z)V */
    public static void initialize(Object self, Object continuation, Object cause, int handled) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cause != null) { block = 2; continue; }
                case 1:
                    cause = api.java.util.concurrent.CancellationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Continuation ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(continuation);
                    continuation = " was cancelled normally";
                    ((api.java.lang.StringBuilder) o0).append(continuation);
                    continuation = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.util.concurrent.CancellationException) cause).$init(continuation);
                case 2:
                    ((api.X7.CompletionState$w) self).$init(cause, handled);
                    iA1 = 0;
                    continuation = null;
                    ((api.X7.CompletionState$p) self)._resumed = iA1;
                    return;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.X7.CompletionState$p.c;
        i1 = 0;
        o1 = null;
        i2 = 1;
        i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
        return i0;
    }
}
