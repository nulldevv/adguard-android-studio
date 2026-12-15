package lowered.X7;

/** CoroutineContext.kt (X7.K0) */
public final class CoroutineContext$K0 {
    /** Ljava/lang/ThreadLocal; */
    public Object threadStateToRecover;
    public volatile boolean threadLocalIsSet;

    /** <init>(Lr6/g;Lr6/d;)V */
    public static void initialize(Object self, Object context, Object uCont) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CoroutineContext$L0.e;
                    o1 = ((api.r6.CoroutineContext) context).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.r6.CoroutineContext) context).plus(o0);
                    block = 3; continue;
                case 2:
                    o0 = context;
                case 3:
                    ((api.c8.Scopes$B) self).$init(o0, uCont);
                    o0 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o0).$init();
                    ((api.X7.CoroutineContext$K0) self).threadStateToRecover = o0;
                    uCont = ((api.r6.Continuation$d) uCont).getContext();
                    o0 = api.r6.ContinuationInterceptor.h;
                    uCont = ((api.r6.CoroutineContext) uCont).get(o0);
                    iA2 = (uCont instanceof api.X7.CoroutineDispatcher ? 1 : 0);
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    iA2 = 0;
                    uCont = null;
                    uCont = api.c8.ThreadContext$J.c(context, uCont);
                    api.c8.ThreadContext$J.a(context, uCont);
                    ((api.X7.CoroutineContext$K0) self).K0(context, uCont);
                case 5:
                    return;
            }
        }
    }

    /** F0(Ljava/lang/Object;)V */
    public static void F0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.CoroutineContext$K0) self).threadLocalIsSet;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.X7.CoroutineContext$K0) self).threadStateToRecover;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.m6.Tuples$n.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.r6.CoroutineContext.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    api.c8.ThreadContext$J.a(o1, o0);
                case 3:
                    o0 = ((api.X7.CoroutineContext$K0) self).threadStateToRecover;
                    ((api.java.lang.ThreadLocal) o0).remove();
                case 4:
                    o0 = ((api.c8.Scopes$B) self).k;
                    state = api.X7.CompletionState$A.a(state, o0);
                    o0 = ((api.c8.Scopes$B) self).k;
                    o1 = ((api.r6.Continuation$d) o0).getContext();
                    i2 = 0;
                    o2 = null;
                    o3 = api.c8.ThreadContext$J.c(o1, o2);
                    o4 = api.c8.ThreadContext$J.a;
                    if (o3 == o4) { block = 6; continue; }
                case 5:
                    o2 = api.X7.CoroutineContext$C.g(o0, o1, o3);
                case 6:
                    try {
                        o0 = ((api.c8.Scopes$B) self).k;
                        ((api.r6.Continuation$d) o0).resumeWith(state);
                        state = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.X7.CoroutineContext$K0) o2).J0();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    api.c8.ThreadContext$J.a(o1, o3);
                case 10:
                    return;
                case 11:
                    state = caughtError;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.X7.CoroutineContext$K0) o2).J0();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    api.c8.ThreadContext$J.a(o1, o3);
                case 14:
                    throw (Throwable) state;
            }
        }
    }

    /** J0()Z */
    public static int J0(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.CoroutineContext$K0) self).threadLocalIsSet;
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.CoroutineContext$K0) self).threadStateToRecover;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o2 = ((api.X7.CoroutineContext$K0) self).threadStateToRecover;
                    ((api.java.lang.ThreadLocal) o2).remove();
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** K0(Lr6/g;Ljava/lang/Object;)V */
    public static void K0(Object self, Object context, Object oldValue) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.X7.CoroutineContext$K0) self).threadLocalIsSet = i0;
        o0 = ((api.X7.CoroutineContext$K0) self).threadStateToRecover;
        context = api.m6.Tuples$t.a(context, oldValue);
        ((api.java.lang.ThreadLocal) o0).set(context);
        return;
    }
}
