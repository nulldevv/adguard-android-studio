package lowered.X7;

/** DispatchedTask.kt (X7.Q) */
public final class DispatchedTask$Q {

    /** a(LX7/P;I)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.DispatchedTask$P) arg1).getDelegate();
                    i1 = 4;
                    if (arg2 != i1) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 != 0) { block = 9; continue; }
                case 4:
                    i2 = (o0 instanceof api.c8.DispatchedContinuation$j ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    arg2 = api.X7.DispatchedTask$Q.isCancellableMode(arg2);
                    i2 = ((api.X7.DispatchedTask$P) arg1).resumeMode;
                    i2 = api.X7.DispatchedTask$Q.isCancellableMode(i2);
                    if (arg2 != i2) { block = 9; continue; }
                case 6:
                    oA1 = o0;
                    oA1 = bridge.Runtime.cast(oA1, api.c8.DispatchedContinuation$j.class);
                    oA1 = ((api.c8.DispatchedContinuation$j) oA1).dispatcher;
                    o0 = ((api.r6.Continuation$d) o0).getContext();
                    i1 = ((api.X7.CoroutineDispatcher) oA1).isDispatchNeeded(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.X7.CoroutineDispatcher) oA1).dispatch(o0, arg1);
                    block = 10; continue;
                case 8:
                    api.X7.DispatchedTask$Q.e(arg1);
                    block = 10; continue;
                case 9:
                    api.X7.DispatchedTask$Q.d(arg1, o0, i1);
                case 10:
                    return;
            }
        }
    }

    /** b(I)Z */
    public static int isCancellableMode(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** c(I)Z */
    public static int isReusableMode(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** d(LX7/P;Lr6/d;Z)V */
    public static void d(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.DispatchedTask$P) arg1).k();
                    o1 = ((api.X7.DispatchedTask$P) arg1).f(o0);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(o1);
                case 2:
                    arg1 = api.m6.Result$o.a(arg1);
                    block = 4; continue;
                case 3:
                    o1 = api.m6.Result$o.e;
                    arg1 = ((api.X7.DispatchedTask$P) arg1).g(o0);
                    block = 2; continue;
                case 4:
                    if (arg3 == 0) { block = 16; continue; }
                case 5:
                    oA2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, oA2);
                    arg2 = bridge.Runtime.cast(arg2, api.c8.DispatchedContinuation$j.class);
                    oA2 = ((api.c8.DispatchedContinuation$j) arg2).continuation;
                    o0 = ((api.c8.DispatchedContinuation$j) arg2).countOrElement;
                    o1 = ((api.r6.Continuation$d) oA2).getContext();
                    o0 = api.c8.ThreadContext$J.c(o1, o0);
                    o2 = api.c8.ThreadContext$J.a;
                    if (o0 == o2) { block = 7; continue; }
                case 6:
                    oA2 = api.X7.CoroutineContext$C.g(oA2, o1, o0);
                    block = 8; continue;
                case 7:
                    arg3 = 0;
                    oA2 = null;
                case 8:
                    try {
                        arg2 = ((api.c8.DispatchedContinuation$j) arg2).continuation;
                        ((api.r6.Continuation$d) arg2).resumeWith(arg1);
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    if (oA2 == null) { block = 11; continue; }
                case 10:
                    iA0 = ((api.X7.CoroutineContext$K0) oA2).J0();
                    if (iA0 == 0) { block = 17; continue; }
                case 11:
                    api.c8.ThreadContext$J.a(o1, o0);
                    block = 17; continue;
                case 12:
                    arg1 = caughtError;
                    if (oA2 == null) { block = 14; continue; }
                case 13:
                    iA1 = ((api.X7.CoroutineContext$K0) oA2).J0();
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    api.c8.ThreadContext$J.a(o1, o0);
                case 15:
                    throw (Throwable) arg1;
                case 16:
                    ((api.r6.Continuation$d) arg2).resumeWith(arg1);
                case 17:
                    return;
            }
        }
    }

    /** e(LX7/P;)V */
    public static void e(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$I0.a;
                    o0 = ((api.X7.EventLoop$I0) o0).b();
                    i1 = ((api.X7.EventLoop$X) o0).O0();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.X7.EventLoop$X) o0).H0(arg1);
                    block = 10; continue;
                case 2:
                    i1 = 1;
                    ((api.X7.EventLoop$X) o0).M0(i1);
                case 3:
                    try {
                        o2 = ((api.X7.DispatchedTask$P) arg1).getDelegate();
                        api.X7.DispatchedTask$Q.d(arg1, o2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.X7.EventLoop$X) o0).R0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    if (i2 != 0) { block = 4; continue; }
                case 6:
                    ((api.X7.EventLoop$X) o0).N(i1);
                    block = 10; continue;
                case 7:
                    o2 = caughtError;
                    i3 = 0;
                    o3 = null;
                case 8:
                    try {
                        ((api.X7.DispatchedTask$P) arg1).i(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    block = 6; continue;
                case 10:
                    return;
                case 11:
                    arg1 = caughtError;
                    ((api.X7.EventLoop$X) o0).N(i1);
                    throw (Throwable) arg1;
            }
        }
    }
}
