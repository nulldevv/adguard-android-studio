package lowered.X7;

/** DispatchedTask.kt (X7.P) */
public abstract class DispatchedTask$P {
    public int resumeMode;

    /** e()Lr6/d; */
    public abstract Object getDelegate();

    /** k()Ljava/lang/Object; */
    public abstract Object k();

    /** <init>(I)V */
    public static void initialize(Object self, int resumeMode) throws Throwable {
        ((api.e8.Tasks$h) self).$init();
        ((api.X7.DispatchedTask$P) self).resumeMode = resumeMode;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object takenState, Object cause) throws Throwable {
        return;
    }

    /** f(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object f(Object self, Object state) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.X7.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.X7.CompletionState$w.class);
                    block = 3; continue;
                case 2:
                    state = o1;
                case 3:
                    if (state == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.X7.CompletionState$w) state).a;
                case 5:
                    return o1;
            }
        }
    }

    /** g(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object g(Object self, Object state) throws Throwable {
        return state;
    }

    /** i(Ljava/lang/Throwable;Ljava/lang/Throwable;)V */
    public static void i(Object self, Object arg1, Object finallyException) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    if (finallyException != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    if (finallyException == null) { block = 6; continue; }
                case 5:
                    api.m6.Exceptions$a.a(arg1, finallyException);
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = finallyException;
                case 8:
                    finallyException = api.X7.Exceptions$J.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fatal exception in coroutines machinery for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = ". Please read KDoc to \'handleFatalException\' method and report this incident to maintainers";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    ((api.X7.Exceptions$J) finallyException).$init(o0, arg1);
                    arg1 = ((api.X7.DispatchedTask$P) self).getDelegate();
                    arg1 = ((api.r6.Continuation$d) arg1).getContext();
                    api.X7.CoroutineExceptionHandler$F.a(arg1, finallyException);
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e8.Tasks$h) self).taskContext;
                case 1:
                    try {
                        o1 = ((api.X7.DispatchedTask$P) self).getDelegate();
                        o2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>";
                        api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.c8.DispatchedContinuation$j.class);
                        o2 = ((api.c8.DispatchedContinuation$j) o1).continuation;
                        o1 = ((api.c8.DispatchedContinuation$j) o1).countOrElement;
                        o3 = ((api.r6.Continuation$d) o2).getContext();
                        o1 = api.c8.ThreadContext$J.c(o3, o1);
                        o4 = api.c8.ThreadContext$J.a;
                        i5 = 0;
                        o5 = null;
                        if (o1 == o4) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o4 = api.X7.CoroutineContext$C.g(o2, o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                    block = 29; continue;
                case 5:
                    o4 = o5;
                case 6:
                    try {
                        o6 = ((api.r6.Continuation$d) o2).getContext();
                        o7 = ((api.X7.DispatchedTask$P) self).k();
                        o8 = ((api.X7.DispatchedTask$P) self).f(o7);
                        if (o8 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i9 = ((api.X7.DispatchedTask$P) self).resumeMode;
                        i9 = api.X7.DispatchedTask$Q.isCancellableMode(i9);
                        if (i9 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o9 = api.X7.Job$n0.d;
                        o6 = ((api.r6.CoroutineContext) o6).get(o9);
                        o6 = bridge.Runtime.cast(o6, api.X7.Job$n0.class);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o2 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o6 = o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        if (o6 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        i9 = ((api.X7.Job$n0) o6).isActive();
                        if (i9 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        o6 = ((api.X7.Job$n0) o6).B();
                        ((api.X7.DispatchedTask$P) self).a(o7, o6);
                        o7 = api.m6.Result$o.e;
                        o6 = api.m6.Result$p.a(o6);
                        o6 = api.m6.Result$o.a(o6);
                        ((api.r6.Continuation$d) o2).resumeWith(o6);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        if (o8 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o6 = api.m6.Result$o.e;
                        o6 = api.m6.Result$p.a(o8);
                        o6 = api.m6.Result$o.a(o6);
                        ((api.r6.Continuation$d) o2).resumeWith(o6);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o6 = api.m6.Result$o.e;
                        o6 = ((api.X7.DispatchedTask$P) self).g(o7);
                        o6 = api.m6.Result$o.a(o6);
                        ((api.r6.Continuation$d) o2).resumeWith(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    if (o4 == null) { block = 20; continue; }
                case 19:
                    try {
                        i2 = ((api.X7.CoroutineContext$K0) o4).J0();
                        if (i2 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        api.c8.ThreadContext$J.a(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        ((api.e8.Tasks$i) o0).a();
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    block = 24; continue;
                case 23:
                    o0 = caughtError;
                    o1 = api.m6.Result$o.e;
                    o0 = api.m6.Result$p.a(o0);
                    o0 = api.m6.Result$o.a(o0);
                case 24:
                    o0 = api.m6.Result$o.b(o0);
                    ((api.X7.DispatchedTask$P) self).i(o5, o0);
                    block = 33; continue;
                case 25:
                    if (o4 == null) { block = 27; continue; }
                case 26:
                    try {
                        i4 = ((api.X7.CoroutineContext$K0) o4).J0();
                        if (i4 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 27:
                    try {
                        api.c8.ThreadContext$J.a(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 28:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 29:
                    try {
                        o2 = api.m6.Result$o.e;
                        ((api.e8.Tasks$i) o0).a();
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 30:
                    block = 32; continue;
                case 31:
                    o0 = caughtError;
                    o2 = api.m6.Result$o.e;
                    o0 = api.m6.Result$p.a(o0);
                    o0 = api.m6.Result$o.a(o0);
                case 32:
                    o0 = api.m6.Result$o.b(o0);
                    ((api.X7.DispatchedTask$P) self).i(o1, o0);
                case 33:
                    return;
            }
        }
    }
}
