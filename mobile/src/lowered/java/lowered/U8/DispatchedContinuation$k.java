package lowered.U8;

/** DispatchedContinuation.kt (U8.k) */
public final class DispatchedContinuation$k {
    /** LU8/F; */
    public static Object UNDEFINED;
    /** LU8/F; */
    public static Object REUSABLE_CLAIMED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.U8.Symbol.$allocate();
        o1 = "UNDEFINED";
        ((api.U8.Symbol) o0).$init(o1);
        api.U8.DispatchedContinuation$k.UNDEFINED = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "REUSABLE_CLAIMED";
        ((api.U8.Symbol) o0).$init(o1);
        api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED = o0;
        return;
    }

    /** a()LU8/F; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.U8.DispatchedContinuation$k.UNDEFINED;
        return o0;
    }

    /** b(Lj7/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.U8.DispatchedContinuation$j ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.U8.DispatchedContinuation$j.class);
                    arg3 = api.P8.CompletionState$A.c(arg2, arg3);
                    o0 = ((api.U8.DispatchedContinuation$j) arg1).dispatcher;
                    o1 = ((api.U8.DispatchedContinuation$j) arg1).getContext();
                    i0 = ((api.P8.CoroutineDispatcher) o0).isDispatchNeeded(o1);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.U8.DispatchedContinuation$j) arg1)._state = arg3;
                    ((api.P8.DispatchedTask$P) arg1).resumeMode = i1;
                    arg2 = ((api.U8.DispatchedContinuation$j) arg1).dispatcher;
                    arg3 = ((api.U8.DispatchedContinuation$j) arg1).getContext();
                    ((api.P8.CoroutineDispatcher) arg2).dispatch(arg3, arg1);
                    block = 29; continue;
                case 3:
                    o0 = api.P8.EventLoop$I0.a;
                    o0 = ((api.P8.EventLoop$I0) o0).b();
                    i2 = ((api.P8.EventLoop$X) o0).T0();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.U8.DispatchedContinuation$j) arg1)._state = arg3;
                    ((api.P8.DispatchedTask$P) arg1).resumeMode = i1;
                    ((api.P8.EventLoop$X) o0).P0(arg1);
                    block = 29; continue;
                case 5:
                    ((api.P8.EventLoop$X) o0).R0(i1);
                    i2 = 0;
                    o2 = null;
                case 6:
                    try {
                        o3 = ((api.U8.DispatchedContinuation$j) arg1).getContext();
                        o4 = api.P8.Job$n0.d;
                        o3 = ((api.j7.CoroutineContext) o3).get(o4);
                        o3 = bridge.Runtime.cast(o3, api.P8.Job$n0.class);
                        if (o3 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i4 = ((api.P8.Job$n0) o3).isActive();
                        if (i4 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.P8.Job$n0) o3).D();
                        ((api.U8.DispatchedContinuation$j) arg1).a(arg3, arg2);
                        arg3 = api.e7.Result$o.e;
                        arg2 = api.e7.Result$p.a(arg2);
                        arg2 = api.e7.Result$o.a(arg2);
                        ((api.j7.Continuation$d) arg1).resumeWith(arg2);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg2 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg3 = ((api.U8.DispatchedContinuation$j) arg1).continuation;
                        o3 = ((api.U8.DispatchedContinuation$j) arg1).countOrElement;
                        o4 = ((api.j7.Continuation$d) arg3).getContext();
                        o3 = api.U8.ThreadContext$J.c(o4, o3);
                        o5 = api.U8.ThreadContext$J.a;
                        if (o3 == o5) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        arg3 = api.P8.CoroutineContext$C.g(arg3, o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = o2;
                case 14:
                    try {
                        o5 = ((api.U8.DispatchedContinuation$j) arg1).continuation;
                        ((api.j7.Continuation$d) o5).resumeWith(arg2);
                        arg2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 15:
                    if (arg3 == null) { block = 17; continue; }
                case 16:
                    try {
                        iA1 = ((api.P8.CoroutineContext$K0) arg3).J0();
                        if (iA1 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        api.U8.ThreadContext$J.a(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        iA1 = ((api.P8.EventLoop$X) o0).W0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    if (iA1 != 0) { block = 18; continue; }
                case 20:
                    ((api.P8.EventLoop$X) o0).N(i1);
                    block = 29; continue;
                case 21:
                    arg2 = caughtError;
                    if (arg3 == null) { block = 23; continue; }
                case 22:
                    try {
                        iA2 = ((api.P8.CoroutineContext$K0) arg3).J0();
                        if (iA2 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        api.U8.ThreadContext$J.a(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        ((api.P8.DispatchedTask$P) arg1).i(arg2, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    block = 20; continue;
                case 27:
                    arg1 = caughtError;
                    ((api.P8.EventLoop$X) o0).N(i1);
                    throw (Throwable) arg1;
                case 28:
                    ((api.j7.Continuation$d) arg1).resumeWith(arg2);
                case 29:
                    return;
            }
        }
    }

    /** c(Lj7/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    api.U8.DispatchedContinuation$k.b(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** d(LU8/j;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e7.Unit.a;
                    o1 = api.P8.EventLoop$I0.a;
                    o1 = ((api.P8.EventLoop$I0) o1).b();
                    i2 = ((api.P8.EventLoop$X) o1).U0();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    block = 12; continue;
                case 2:
                    i2 = ((api.P8.EventLoop$X) o1).T0();
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.U8.DispatchedContinuation$j) arg1)._state = o0;
                    ((api.P8.DispatchedTask$P) arg1).resumeMode = i4;
                    ((api.P8.EventLoop$X) o1).P0(arg1);
                    i3 = i4;
                    block = 12; continue;
                case 4:
                    ((api.P8.EventLoop$X) o1).R0(i4);
                case 5:
                    try {
                        ((api.P8.DispatchedTask$P) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.P8.EventLoop$X) o1).W0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    if (i0 != 0) { block = 6; continue; }
                case 8:
                    ((api.P8.EventLoop$X) o1).N(i4);
                    block = 12; continue;
                case 9:
                    o0 = caughtError;
                    i2 = 0;
                    o2 = null;
                case 10:
                    try {
                        ((api.P8.DispatchedTask$P) arg1).i(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    block = 8; continue;
                case 12:
                    return i3;
                case 13:
                    arg1 = caughtError;
                    ((api.P8.EventLoop$X) o1).N(i4);
                    throw (Throwable) arg1;
            }
        }
    }
}
