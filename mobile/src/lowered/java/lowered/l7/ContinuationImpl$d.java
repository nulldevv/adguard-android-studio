package lowered.l7;

/** ContinuationImpl.kt (l7.d) */
public final class ContinuationImpl$d {
    /** Lj7/g; */
    public Object _context;
    /** Lj7/d; */
    public transient Object intercepted;

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object completion) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (completion == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.j7.Continuation$d) completion).getContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.l7.ContinuationImpl$d) self).$init(completion, o0);
                    return;
            }
        }
    }

    /** <init>(Lj7/d;Lj7/g;)V */
    public static void initialize$2(Object self, Object completion, Object _context) throws Throwable {
        ((api.l7.ContinuationImpl$a) self).$init(completion);
        ((api.l7.ContinuationImpl$d) self)._context = _context;
        return;
    }

    /** getContext()Lj7/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ContinuationImpl$d) self)._context;
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        return o0;
    }

    /** intercepted()Lj7/d; */
    public static Object intercepted(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ContinuationImpl$d) self).intercepted;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.l7.ContinuationImpl$d) self).getContext();
                    o1 = api.j7.ContinuationInterceptor.h;
                    o0 = ((api.j7.CoroutineContext) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.j7.ContinuationInterceptor.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.j7.ContinuationInterceptor) o0).interceptContinuation(self);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = self;
                case 4:
                    ((api.l7.ContinuationImpl$d) self).intercepted = o0;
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
                    o0 = ((api.l7.ContinuationImpl$d) self).intercepted;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (o0 == self) { block = 3; continue; }
                case 2:
                    o1 = ((api.l7.ContinuationImpl$d) self).getContext();
                    o2 = api.j7.ContinuationInterceptor.h;
                    o1 = ((api.j7.CoroutineContext) o1).get(o2);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = bridge.Runtime.cast(o1, api.j7.ContinuationInterceptor.class);
                    ((api.j7.ContinuationInterceptor) o1).releaseInterceptedContinuation(o0);
                case 3:
                    o0 = api.l7.ContinuationImpl$c.e;
                    ((api.l7.ContinuationImpl$d) self).intercepted = o0;
                    return;
            }
        }
    }
}
