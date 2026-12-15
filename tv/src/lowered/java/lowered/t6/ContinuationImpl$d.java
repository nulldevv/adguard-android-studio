package lowered.t6;

/** ContinuationImpl.kt (t6.d) */
public final class ContinuationImpl$d {
    /** Lr6/g; */
    public Object _context;
    /** Lr6/d; */
    public transient Object intercepted;

    /** <init>(Lr6/d;)V */
    public static void initialize(Object self, Object completion) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (completion == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.r6.Continuation$d) completion).getContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.t6.ContinuationImpl$d) self).$init(completion, o0);
                    return;
            }
        }
    }

    /** <init>(Lr6/d;Lr6/g;)V */
    public static void initialize$2(Object self, Object completion, Object _context) throws Throwable {
        ((api.t6.ContinuationImpl$a) self).$init(completion);
        ((api.t6.ContinuationImpl$d) self)._context = _context;
        return;
    }

    /** getContext()Lr6/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t6.ContinuationImpl$d) self)._context;
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        return o0;
    }

    /** intercepted()Lr6/d; */
    public static Object intercepted(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t6.ContinuationImpl$d) self).intercepted;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.t6.ContinuationImpl$d) self).getContext();
                    o1 = api.r6.ContinuationInterceptor.h;
                    o0 = ((api.r6.CoroutineContext) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.r6.ContinuationInterceptor.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.r6.ContinuationInterceptor) o0).interceptContinuation(self);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = self;
                case 4:
                    ((api.t6.ContinuationImpl$d) self).intercepted = o0;
                case 5:
                    return o0;
            }
        }
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t6.ContinuationImpl$d) self).intercepted;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (o0 == self) { block = 3; continue; }
                case 2:
                    o1 = ((api.t6.ContinuationImpl$d) self).getContext();
                    o2 = api.r6.ContinuationInterceptor.h;
                    o1 = ((api.r6.CoroutineContext) o1).get(o2);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = bridge.Runtime.cast(o1, api.r6.ContinuationInterceptor.class);
                    ((api.r6.ContinuationInterceptor) o1).releaseInterceptedContinuation(o0);
                case 3:
                    o0 = api.t6.ContinuationImpl$c.e;
                    ((api.t6.ContinuationImpl$d) self).intercepted = o0;
                    return;
            }
        }
    }
}
