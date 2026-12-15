package lowered.P8;

/** JobSupport.kt (P8.u0) */
public final class JobSupport$u0 {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object i;
    /** Ljava/lang/Object; */
    public volatile Object _parentHandle;
    /** Ljava/lang/Object; */
    public volatile Object _state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "_state";
        o1 = api.P8.JobSupport$u0.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.P8.JobSupport$u0.e = o0;
        o0 = "_parentHandle";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.P8.JobSupport$u0.i = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int active) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (active == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.P8.JobSupport$v0.c();
                    block = 3; continue;
                case 2:
                    oA1 = api.P8.JobSupport$v0.d();
                case 3:
                    ((api.P8.JobSupport$u0) self)._state = oA1;
                    return;
            }
        }
    }

    /** q(LP8/u0;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.P8.JobSupport$u0) arg1).B();
        return arg1;
    }

    /** r(LP8/u0;LP8/u0$b;LP8/s;Ljava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.P8.JobSupport$u0) arg1).F(arg2, arg3, arg4);
        return;
    }

    /** y0(LP8/u0;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException; */
    public static Object y0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    arg1 = ((api.P8.JobSupport$u0) arg1).w0(arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: toCancellationException";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(Ljava/lang/Throwable;)Z */
    public static int A(Object self, Object cause) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.JobSupport$u0) self).isScopedCoroutine();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (cause instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    o2 = ((api.P8.JobSupport$u0) self).getParentHandle();
                    if (o2 == null) { block = 10; continue; }
                case 3:
                    o3 = api.P8.Job$z0.e;
                    if (o2 != o3) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA1 = ((api.P8.Job$r) o2).d(cause);
                    if (iA1 != 0) { block = 9; continue; }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    return i1;
                case 10:
                    return i0;
            }
        }
    }

    /** A0(LP8/i0;Ljava/lang/Object;)Z */
    public static int A0(Object self, Object state, Object update) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.JobSupport$u0.e;
                    o1 = api.P8.JobSupport$v0.g(update);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, state, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    state = null;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.P8.JobSupport$u0) self).k0(o0);
                    ((api.P8.JobSupport$u0) self).m0(update);
                    ((api.P8.JobSupport$u0) self).E(state, update);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** B()Ljava/lang/String; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Job was cancelled";
        return o0;
    }

    /** B0(LP8/i0;Ljava/lang/Throwable;)Z */
    public static int B0(Object self, Object state, Object rootCause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).P(state);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.P8.JobSupport$b.$allocate();
                    ((api.P8.JobSupport$b) o2).$init(o0, i1, rootCause);
                    o3 = api.P8.JobSupport$u0.e;
                    iA1 = api.androidx.concurrent.futures.a.a(o3, self, state, o2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    ((api.P8.JobSupport$u0) self).i0(o0, rootCause);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** C(Ljava/lang/Throwable;)Z */
    public static int C(Object self, Object cause) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (cause instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = ((api.P8.JobSupport$u0) self).x(cause);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.P8.JobSupport$u0) self).getHandlesException();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object C0(Object self, Object state, Object proposedUpdate) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    state = api.P8.JobSupport$v0.a();
                    return state;
                case 2:
                    i0 = (state instanceof api.P8.JobSupport$W ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = (state instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = (state instanceof api.P8.JobSupport$s ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = (proposedUpdate instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    state = bridge.Runtime.cast(state, api.P8.JobSupport$i0.class);
                    iA1 = ((api.P8.JobSupport$u0) self).A0(state, proposedUpdate);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return proposedUpdate;
                case 8:
                    state = api.P8.JobSupport$v0.b();
                    return state;
                case 9:
                    state = bridge.Runtime.cast(state, api.P8.JobSupport$i0.class);
                    state = ((api.P8.JobSupport$u0) self).D0(state, proposedUpdate);
                    return state;
            }
        }
    }

    /** D()Ljava/util/concurrent/CancellationException; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$b ? 1 : 0);
                    o2 = "Job is still new or active: ";
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$b.class);
                    o0 = ((api.P8.JobSupport$b) o0).e();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.P8.DebugStrings.getClassSimpleName(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " is cancelling";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.P8.JobSupport$u0) self).w0(o0, o1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 6:
                    i1 = (o0 instanceof api.P8.CompletionState$w ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.P8.CompletionState$w.class);
                    o0 = ((api.P8.CompletionState$w) o0).a;
                    i1 = 1;
                    o0 = api.P8.JobSupport$u0.y0(self, o0, o2, i1, o2);
                    block = 9; continue;
                case 8:
                    o0 = api.P8.Exceptions$o0.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.P8.DebugStrings.getClassSimpleName(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " has completed normally";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.P8.Exceptions$o0) o0).$init(o1, o2, self);
                case 9:
                    return o0;
                case 10:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** D0(LP8/i0;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object D0(Object self, Object state, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).P(state);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    state = api.P8.JobSupport$v0.b();
                    return state;
                case 2:
                    i1 = (state instanceof api.P8.JobSupport$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = state;
                    o1 = bridge.Runtime.cast(o1, api.P8.JobSupport$b.class);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.P8.JobSupport$b.$allocate();
                    ((api.P8.JobSupport$b) o1).$init(o0, i3, o2);
                case 7:
                    o3 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o3).$init();
                    bridge.Runtime.lock(o1);
                case 8:
                    try {
                        i4 = ((api.P8.JobSupport$b) o1).h();
                        if (i4 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        state = api.P8.JobSupport$v0.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o1);
                    return state;
                case 11:
                    state = caughtError;
                    block = 31; continue;
                case 12:
                    i4 = 1;
                case 13:
                    try {
                        ((api.P8.JobSupport$b) o1).k(i4);
                        if (o1 == state) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o5 = api.P8.JobSupport$u0.e;
                        i5 = api.androidx.concurrent.futures.a.a(o5, self, state, o1);
                        if (i5 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        state = api.P8.JobSupport$v0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o1);
                    return state;
                case 17:
                    try {
                        i5 = ((api.P8.JobSupport$b) o1).g();
                        i6 = (proposedUpdate instanceof api.P8.CompletionState$w ? 1 : 0);
                        if (i6 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        o6 = proposedUpdate;
                        o6 = bridge.Runtime.cast(o6, api.P8.CompletionState$w.class);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        o6 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        if (o6 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        o6 = ((api.P8.CompletionState$w) o6).a;
                        ((api.P8.JobSupport$b) o1).a(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.P8.JobSupport$b) o1).e();
                        i4 = i4 ^ i5;
                        if (i4 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        o2 = o6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        ((api.kotlin.jvm.internal.Ref$G) o3).e = o2;
                        o3 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    bridge.Runtime.unlock(o1);
                    if (o2 == null) { block = 27; continue; }
                case 26:
                    ((api.P8.JobSupport$u0) self).i0(o0, o2);
                case 27:
                    state = ((api.P8.JobSupport$u0) self).I(state);
                    if (state == null) { block = 30; continue; }
                case 28:
                    iA1 = ((api.P8.JobSupport$u0) self).E0(o1, state, proposedUpdate);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    state = api.P8.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    return state;
                case 30:
                    state = ((api.P8.JobSupport$u0) self).H(o1, proposedUpdate);
                    return state;
                case 31:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) state;
            }
        }
    }

    /** E(LP8/i0;Ljava/lang/Object;)V */
    public static void E(Object self, Object state, Object update) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getParentHandle();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.Job$U) o0).dispose();
                    o0 = api.P8.Job$z0.e;
                    ((api.P8.JobSupport$u0) self).setParentHandle(o0);
                case 2:
                    i0 = (update instanceof api.P8.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    update = bridge.Runtime.cast(update, api.P8.CompletionState$w.class);
                    block = 5; continue;
                case 4:
                    update = o1;
                case 5:
                    if (update == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.P8.CompletionState$w) update).a;
                case 7:
                    iA2 = (state instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    try {
                        update = state;
                        update = bridge.Runtime.cast(update, api.P8.JobSupport$t0.class);
                        ((api.P8.CompletionHandler$y) update).t(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 13; continue;
                case 10:
                    update = caughtError;
                    o0 = api.P8.Exceptions$z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(state);
                    state = " for ";
                    ((api.java.lang.StringBuilder) o1).append(state);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    state = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.P8.Exceptions$z) o0).$init(state, update);
                    ((api.P8.JobSupport$u0) self).U(o0);
                    block = 13; continue;
                case 11:
                    state = ((api.P8.JobSupport$i0) state).b();
                    if (state == null) { block = 13; continue; }
                case 12:
                    ((api.P8.JobSupport$u0) self).j0(state, o1);
                case 13:
                    return;
            }
        }
    }

    /** E0(LP8/u0$b;LP8/s;Ljava/lang/Object;)Z */
    public static int E0(Object self, Object state, Object child, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$s) child).l;
                    o3 = api.P8.JobSupport$a.$allocate();
                    ((api.P8.JobSupport$a) o3).$init(self, state, child, proposedUpdate);
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.P8.Job$a.d(o0, i1, i2, o3, i4, o5);
                    o1 = api.P8.Job$z0.e;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    child = ((api.P8.JobSupport$u0) self).h0(child);
                    if (child != null) { block = 0; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    return iA1;
            }
        }
    }

    /** F(LP8/u0$b;LP8/s;Ljava/lang/Object;)V */
    public static void F(Object self, Object state, Object lastChild, Object proposedUpdate) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    lastChild = ((api.P8.JobSupport$u0) self).h0(lastChild);
                    if (lastChild == null) { block = 3; continue; }
                case 1:
                    iA2 = ((api.P8.JobSupport$u0) self).E0(state, lastChild, proposedUpdate);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    state = ((api.P8.JobSupport$u0) self).H(state, proposedUpdate);
                    ((api.P8.JobSupport$u0) self).u(state);
                    return;
            }
        }
    }

    /** G(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object G(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cause != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = (cause instanceof api.java.lang.Throwable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    cause = bridge.Runtime.cast(cause, api.java.lang.Throwable.class);
                    if (cause != null) { block = 6; continue; }
                case 4:
                    cause = api.P8.Exceptions$o0.$allocate();
                    o0 = api.P8.JobSupport$u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.P8.Exceptions$o0) cause).$init(o0, o1, self);
                    block = 6; continue;
                case 5:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.ParentJob";
                    api.kotlin.jvm.internal.Intrinsics.e(cause, o0);
                    cause = bridge.Runtime.cast(cause, api.P8.Job$B0.class);
                    cause = ((api.P8.Job$B0) cause).x0();
                case 6:
                    return cause;
            }
        }
    }

    /** H(LP8/u0$b;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object H(Object self, Object state, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (proposedUpdate instanceof api.P8.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = proposedUpdate;
                    o0 = bridge.Runtime.cast(o0, api.P8.CompletionState$w.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.P8.CompletionState$w) o0).a;
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    bridge.Runtime.lock(state);
                case 7:
                    try {
                        i2 = ((api.P8.JobSupport$b) state).g();
                        o3 = ((api.P8.JobSupport$b) state).j(o0);
                        o4 = ((api.P8.JobSupport$u0) self).L(state, o3);
                        if (o4 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.P8.JobSupport$u0) self).t(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    proposedUpdate = caughtError;
                    block = 23; continue;
                case 11:
                    bridge.Runtime.unlock(state);
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    if (o4 != o0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    proposedUpdate = api.P8.CompletionState$w.$allocate();
                    i0 = 0;
                    o0 = null;
                    i3 = 2;
                    ((api.P8.CompletionState$w) proposedUpdate).$init(o4, i0, i3, o1);
                case 16:
                    if (o4 == null) { block = 20; continue; }
                case 17:
                    i0 = ((api.P8.JobSupport$u0) self).A(o4);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    i0 = ((api.P8.JobSupport$u0) self).T(o4);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally";
                    api.kotlin.jvm.internal.Intrinsics.e(proposedUpdate, o0);
                    o0 = proposedUpdate;
                    o0 = bridge.Runtime.cast(o0, api.P8.CompletionState$w.class);
                    ((api.P8.CompletionState$w) o0).b();
                case 20:
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    ((api.P8.JobSupport$u0) self).k0(o4);
                case 22:
                    ((api.P8.JobSupport$u0) self).m0(proposedUpdate);
                    o0 = api.P8.JobSupport$u0.e;
                    o1 = api.P8.JobSupport$v0.g(proposedUpdate);
                    api.androidx.concurrent.futures.a.a(o0, self, state, o1);
                    ((api.P8.JobSupport$u0) self).E(state, proposedUpdate);
                    return proposedUpdate;
                case 23:
                    bridge.Runtime.unlock(state);
                    throw (Throwable) proposedUpdate;
            }
        }
    }

    /** I(LP8/i0;)LP8/s; */
    public static Object I(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.P8.JobSupport$s ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = state;
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$s.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    state = ((api.P8.JobSupport$i0) state).b();
                    if (state == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.P8.JobSupport$u0) self).h0(state);
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    return o1;
            }
        }
    }

    /** J(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object getExceptionOrNull(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P8.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.P8.CompletionState$w.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.P8.CompletionState$w) arg1).a;
                case 5:
                    return o1;
            }
        }
    }

    /** L(LP8/u0$b;Ljava/util/List;)Ljava/lang/Throwable; */
    public static Object L(Object self, Object state, Object exceptions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) exceptions).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.P8.JobSupport$b) state).g();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    state = api.P8.Exceptions$o0.$allocate();
                    exceptions = api.P8.JobSupport$u0.q(self);
                    ((api.P8.Exceptions$o0) state).$init(exceptions, o1, self);
                    return state;
                case 3:
                    return o1;
                case 4:
                    state = ((api.java.lang.Iterable) exceptions).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) state).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) state).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Throwable.class);
                    i2 = (o2 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    o1 = o0;
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Throwable.class);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    iA1 = 0;
                    state = null;
                    state = ((api.java.util.List) exceptions).get(iA1);
                    state = bridge.Runtime.cast(state, api.java.lang.Throwable.class);
                    return state;
            }
        }
    }

    /** M()Z */
    public static int getHandlesException(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** O()Z */
    public static int getOnCancelComplete(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** P(LP8/i0;)LP8/y0; */
    public static Object P(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$i0) state).b();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = (state instanceof api.P8.JobSupport$W ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.P8.JobSupport$y0.$allocate();
                    ((api.P8.JobSupport$y0) o0).$init();
                    block = 6; continue;
                case 3:
                    i0 = (state instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    state = bridge.Runtime.cast(state, api.P8.JobSupport$t0.class);
                    ((api.P8.JobSupport$u0) self).q0(state);
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "State should have list: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(state);
                    state = ((api.java.lang.StringBuilder) o1).$toString();
                    state = ((api.java.lang.Object) state).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(state);
                    throw (Throwable) o0;
                case 6:
                    return o0;
            }
        }
    }

    /** Q()LP8/r; */
    public static Object getParentHandle(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.JobSupport$u0.i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.P8.Job$r.class);
        return o0;
    }

    /** S()Ljava/lang/Object; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.JobSupport$u0.e;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.U8.Atomic$y ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.U8.Atomic$y.class);
                    ((api.U8.Atomic$y) o1).a(self);
                    block = 1; continue;
            }
        }
    }

    /** T(Ljava/lang/Throwable;)Z */
    public static int T(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** U(Ljava/lang/Throwable;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        throw (Throwable) arg1;
    }

    /** V(LP8/n0;)V */
    public static void V(Object self, Object parent) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (parent != null) { block = 2; continue; }
                case 1:
                    parent = api.P8.Job$z0.e;
                    ((api.P8.JobSupport$u0) self).setParentHandle(parent);
                    return;
                case 2:
                    ((api.P8.Job$n0) parent).start();
                    parent = ((api.P8.Job$n0) parent).l0(self);
                    ((api.P8.JobSupport$u0) self).setParentHandle(parent);
                    i0 = ((api.P8.JobSupport$u0) self).isCompleted();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.P8.Job$U) parent).dispose();
                    parent = api.P8.Job$z0.e;
                    ((api.P8.JobSupport$u0) self).setParentHandle(parent);
                case 4:
                    return;
            }
        }
    }

    /** W()Z */
    public static int isCancelled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = (o0 instanceof api.P8.JobSupport$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$b.class);
                    i0 = ((api.P8.JobSupport$b) o0).g();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** X(Lkotlin/jvm/functions/Function1;)LP8/U; */
    public static Object X(Object self, Object handler) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        handler = ((api.P8.JobSupport$u0) self).v(i0, i1, handler);
        return handler;
    }

    /** Y()Z */
    public static int isCompleted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P8.JobSupport$u0) self).getState();
        i0 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** Z()Z */
    public static int isScopedCoroutine(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.P8.JobSupport$u0) self).u0(o0);
                    if (i0 < 0) { block = 0; continue; }
                case 3:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** b0(Lj7/d;)Ljava/lang/Object; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.$allocate();
                    o1 = api.k7.b.c(arg1);
                    i2 = 1;
                    ((api.P8.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.P8.CancellableContinuationImpl$m) o0).z();
                    o1 = api.P8.JobSupport$C0.$allocate();
                    ((api.P8.JobSupport$C0) o1).$init(o0);
                    o1 = ((api.P8.JobSupport$u0) self).X(o1);
                    api.P8.CancellableContinuation$o.a(o0, o1);
                    o0 = ((api.P8.CancellableContinuationImpl$m) o0).w();
                    o1 = api.k7.b.d();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    api.l7.DebugProbes.c(arg1);
                case 2:
                    arg1 = api.k7.b.d();
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }

    /** c0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object c0(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    o2 = ((api.P8.JobSupport$u0) self).getState();
                    i3 = (o2 instanceof api.P8.JobSupport$b ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.P8.JobSupport$b.class);
                        i3 = ((api.P8.JobSupport$b) o3).i();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        cause = api.P8.JobSupport$v0.f();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o2);
                    return cause;
                case 6:
                    cause = caughtError;
                    block = 18; continue;
                case 7:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.P8.JobSupport$b.class);
                        i3 = ((api.P8.JobSupport$b) o3).g();
                        if (cause != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (i3 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        if (o1 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.P8.JobSupport$u0) self).G(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        cause = o2;
                        cause = bridge.Runtime.cast(cause, api.P8.JobSupport$b.class);
                        ((api.P8.JobSupport$b) cause).a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        cause = o2;
                        cause = bridge.Runtime.cast(cause, api.P8.JobSupport$b.class);
                        cause = ((api.P8.JobSupport$b) cause).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    i1 = i3 ^ 1;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o0 = cause;
                case 15:
                    bridge.Runtime.unlock(o2);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.P8.JobSupport$b.class);
                    cause = ((api.P8.JobSupport$b) o2).b();
                    ((api.P8.JobSupport$u0) self).i0(cause, o0);
                case 17:
                    cause = api.P8.JobSupport$v0.a();
                    return cause;
                case 18:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) cause;
                case 19:
                    i3 = (o2 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i3 == 0) { block = 29; continue; }
                case 20:
                    if (o1 != null) { block = 22; continue; }
                case 21:
                    o1 = ((api.P8.JobSupport$u0) self).G(cause);
                case 22:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.P8.JobSupport$i0.class);
                    i4 = ((api.P8.JobSupport$i0) o3).f();
                    if (i4 == 0) { block = 25; continue; }
                case 23:
                    i2 = ((api.P8.JobSupport$u0) self).B0(o3, o1);
                    if (i2 == 0) { block = 1; continue; }
                case 24:
                    cause = api.P8.JobSupport$v0.a();
                    return cause;
                case 25:
                    o3 = api.P8.CompletionState$w.$allocate();
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    ((api.P8.CompletionState$w) o3).$init(o1, i4, i5, o0);
                    o3 = ((api.P8.JobSupport$u0) self).C0(o2, o3);
                    o4 = api.P8.JobSupport$v0.a();
                    if (o3 == o4) { block = 28; continue; }
                case 26:
                    o2 = api.P8.JobSupport$v0.b();
                    if (o3 == o2) { block = 1; continue; }
                case 27:
                    return o3;
                case 28:
                    cause = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot happen in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) cause).$init(o0);
                    throw (Throwable) cause;
                case 29:
                    cause = api.P8.JobSupport$v0.f();
                    return cause;
            }
        }
    }

    /** d0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d0(Object self, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    o0 = ((api.P8.JobSupport$u0) self).C0(o0, proposedUpdate);
                    o1 = api.P8.JobSupport$v0.a();
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.P8.JobSupport$v0.b();
                    if (o0 == o1) { block = 0; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Job ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " is already complete or completing, but is being completed with ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(proposedUpdate);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    proposedUpdate = ((api.P8.JobSupport$u0) self).getExceptionOrNull(proposedUpdate);
                    ((api.java.lang.IllegalStateException) o0).$init(o1, proposedUpdate);
                    throw (Throwable) o0;
            }
        }
    }

    /** e0(Lkotlin/jvm/functions/Function1;Z)LP8/t0; */
    public static Object e0(Object self, Object handler, int onCancelling) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (onCancelling == 0) { block = 5; continue; }
                case 1:
                    onCancelling = (handler instanceof api.P8.JobSupport$p0 ? 1 : 0);
                    if (onCancelling == 0) { block = 3; continue; }
                case 2:
                    o0 = handler;
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$p0.class);
                case 3:
                    if (o0 != null) { block = 10; continue; }
                case 4:
                    o0 = api.P8.JobSupport$l0.$allocate();
                    ((api.P8.JobSupport$l0) o0).$init(handler);
                    block = 10; continue;
                case 5:
                    onCancelling = (handler instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (onCancelling == 0) { block = 7; continue; }
                case 6:
                    o0 = handler;
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$t0.class);
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.P8.JobSupport$m0.$allocate();
                    ((api.P8.JobSupport$m0) o0).$init(handler);
                case 10:
                    ((api.P8.JobSupport$t0) o0).v(self);
                    return o0;
            }
        }
    }

    /** f()Z */
    public static int isActive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$i0.class);
                    i0 = ((api.P8.JobSupport$i0) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object fold(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.P8.Job$a.b(self, arg1, arg2);
        return arg1;
    }

    /** g0()Ljava/lang/String; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.DebugStrings.getClassSimpleName(self);
        return o0;
    }

    /** get(Lj7/g$c;)Lj7/g$b; */
    public static Object get(Object self, Object arg1) throws Throwable {
        arg1 = api.P8.Job$a.c(self, arg1);
        return arg1;
    }

    /** getKey()Lj7/g$c; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.Job$n0.d;
        return o0;
    }

    /** getParent()LP8/n0; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getParentHandle();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P8.Job$r) o0).getParent();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** h0(LU8/q;)LP8/s; */
    public static Object h0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U8.LockFreeLinkedList$q) arg1).isRemoved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.U8.LockFreeLinkedList$q) arg1).getPrevNode();
                    block = 0; continue;
                case 2:
                    arg1 = ((api.U8.LockFreeLinkedList$q) arg1).getNextNode();
                    i0 = ((api.U8.LockFreeLinkedList$q) arg1).isRemoved();
                    if (i0 != 0) { block = 2; continue; }
                case 3:
                    i0 = (arg1 instanceof api.P8.JobSupport$s ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.P8.JobSupport$s.class);
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.P8.JobSupport$y0 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** i(Ljava/util/concurrent/CancellationException;)V */
    public static void i(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cause != null) { block = 2; continue; }
                case 1:
                    cause = api.P8.Exceptions$o0.$allocate();
                    o0 = api.P8.JobSupport$u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.P8.Exceptions$o0) cause).$init(o0, o1, self);
                case 2:
                    ((api.P8.JobSupport$u0) self).y(cause);
                    return;
            }
        }
    }

    /** i0(LP8/y0;Ljava/lang/Throwable;)V */
    public static void i0(Object self, Object list, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.P8.JobSupport$u0) self).k0(cause);
                    o0 = ((api.U8.LockFreeLinkedList$q) list).getNext();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.U8.LockFreeLinkedList$q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, list);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.P8.JobSupport$p0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.P8.JobSupport$t0.class);
                case 4:
                    try {
                        ((api.P8.CompletionHandler$y) o2).t(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    o3 = caughtError;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    api.e7.Exceptions$a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.P8.Exceptions$z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.P8.Exceptions$z) o1).$init(o2, o3);
                    o2 = api.e7.Unit.a;
                case 9:
                    o0 = ((api.U8.LockFreeLinkedList$q) o0).getNextNode();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.P8.JobSupport$u0) self).U(o1);
                case 12:
                    ((api.P8.JobSupport$u0) self).A(cause);
                    return;
            }
        }
    }

    /** j0(LP8/y0;Ljava/lang/Throwable;)V */
    public static void j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.LockFreeLinkedList$q) arg1).getNext();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.U8.LockFreeLinkedList$q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.P8.JobSupport$t0.class);
                case 4:
                    try {
                        ((api.P8.CompletionHandler$y) o2).t(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    o3 = caughtError;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    api.e7.Exceptions$a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.P8.Exceptions$z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.P8.Exceptions$z) o1).$init(o2, o3);
                    o2 = api.e7.Unit.a;
                case 9:
                    o0 = ((api.U8.LockFreeLinkedList$q) o0).getNextNode();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.P8.JobSupport$u0) self).U(o1);
                case 12:
                    return;
            }
        }
    }

    /** k0(Ljava/lang/Throwable;)V */
    public static void k0(Object self, Object cause) throws Throwable {
        return;
    }

    /** l0(LP8/t;)LP8/r; */
    public static Object l0(Object self, Object child) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o3 = api.P8.JobSupport$s.$allocate();
        ((api.P8.JobSupport$s) o3).$init(child);
        i4 = 2;
        i5 = 0;
        o5 = null;
        i1 = 1;
        i2 = 0;
        o2 = null;
        o0 = self;
        child = api.P8.Job$a.d(o0, i1, i2, o3, i4, o5);
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle";
        api.kotlin.jvm.internal.Intrinsics.e(child, o0);
        child = bridge.Runtime.cast(child, api.P8.Job$r.class);
        return child;
    }

    /** m0(Ljava/lang/Object;)V */
    public static void m0(Object self, Object state) throws Throwable {
        return;
    }

    /** minusKey(Lj7/g$c;)Lj7/g; */
    public static Object minusKey(Object self, Object arg1) throws Throwable {
        arg1 = api.P8.Job$a.e(self, arg1);
        return arg1;
    }

    /** n(LP8/B0;)V */
    public static void n(Object self, Object parentJob) throws Throwable {
        ((api.P8.JobSupport$u0) self).x(parentJob);
        return;
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        return;
    }

    /** o0(LP8/W;)V */
    public static void o0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.JobSupport$y0.$allocate();
                    ((api.P8.JobSupport$y0) o0).$init();
                    i1 = ((api.P8.JobSupport$W) state).f();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.P8.JobSupport$h0.$allocate();
                    ((api.P8.JobSupport$h0) o1).$init(o0);
                    o0 = o1;
                case 3:
                    o1 = api.P8.JobSupport$u0.e;
                    api.androidx.concurrent.futures.a.a(o1, self, state, o0);
                    return;
            }
        }
    }

    /** p0(Lj7/d;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.JobSupport$u0) self).a0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.j7.Continuation$d) arg1).getContext();
                    api.P8.r0.f(arg1);
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 2:
                    arg1 = ((api.P8.JobSupport$u0) self).b0(arg1);
                    o0 = api.k7.b.d();
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }

    /** plus(Lj7/g;)Lj7/g; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        arg1 = api.P8.Job$a.f(self, arg1);
        return arg1;
    }

    /** q0(LP8/t0;)V */
    public static void q0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P8.JobSupport$y0.$allocate();
        ((api.P8.JobSupport$y0) o0).$init();
        ((api.U8.LockFreeLinkedList$q) state).e(o0);
        o0 = ((api.U8.LockFreeLinkedList$q) state).getNextNode();
        o1 = api.P8.JobSupport$u0.e;
        api.androidx.concurrent.futures.a.a(o1, self, state, o0);
        return;
    }

    /** r0(LP8/t0;)V */
    public static void r0(Object self, Object node) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$t0 ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (o0 == node) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.P8.JobSupport$u0.e;
                    o2 = api.P8.JobSupport$v0.c();
                    i0 = api.androidx.concurrent.futures.a.a(o1, self, o0, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return;
                case 5:
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$i0.class);
                    o0 = ((api.P8.JobSupport$i0) o0).b();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.U8.LockFreeLinkedList$q) node).p();
                case 8:
                    return;
            }
        }
    }

    /** s(Ljava/lang/Object;LP8/y0;LP8/t0;)Z */
    public static int s(Object self, Object expect, Object list, Object node) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.LockFreeLinkedList$c.$allocate();
                    ((api.P8.LockFreeLinkedList$c) o0).$init(node, self, expect);
                case 1:
                    expect = ((api.U8.LockFreeLinkedList$q) list).getPrevNode();
                    iA1 = ((api.U8.LockFreeLinkedList$q) expect).s(node, list, o0);
                    i1 = 1;
                    if (iA1 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (iA1 == i1) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }

    /** start()Z */
    public static int start(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i0 = ((api.P8.JobSupport$u0) self).u0(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    return i1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** t(Ljava/lang/Throwable;Ljava/util/List;)V */
    public static void t(Object self, Object rootCause, Object exceptions) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) exceptions).size();
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.List) exceptions).size();
                    o1 = api.java.util.IdentityHashMap.$allocate();
                    ((api.java.util.IdentityHashMap) o1).$init(i0);
                    o0 = api.java.util.Collections.newSetFromMap(o1);
                    exceptions = ((api.java.util.List) exceptions).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) exceptions).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) exceptions).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Throwable.class);
                    if (o1 == rootCause) { block = 3; continue; }
                case 5:
                    if (o1 == rootCause) { block = 3; continue; }
                case 6:
                    i2 = (o1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 7:
                    i2 = ((api.java.util.Set) o0).add(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 8:
                    api.e7.Exceptions$a.a(rootCause, o1);
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** t0(LP8/r;)V */
    public static void setParentHandle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.P8.JobSupport$u0.i;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.P8.JobSupport$u0) self).z0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = api.P8.DebugStrings.getHexAddress(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(Ljava/lang/Object;)V */
    public static void u(Object self, Object state) throws Throwable {
        return;
    }

    /** u0(Ljava/lang/Object;)I */
    public static int u0(Object self, Object state) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.P8.JobSupport$W ? 1 : 0);
                    i1 = 1;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = state;
                    o0 = bridge.Runtime.cast(o0, api.P8.JobSupport$W.class);
                    i0 = ((api.P8.JobSupport$W) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    o0 = api.P8.JobSupport$u0.e;
                    o3 = api.P8.JobSupport$v0.c();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, state, o3);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    ((api.P8.JobSupport$u0) self).n0();
                    return i1;
                case 6:
                    i0 = (state instanceof api.P8.JobSupport$h0 ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = api.P8.JobSupport$u0.e;
                    o3 = state;
                    o3 = bridge.Runtime.cast(o3, api.P8.JobSupport$h0.class);
                    o3 = ((api.P8.JobSupport$h0) o3).b();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, state, o3);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    ((api.P8.JobSupport$u0) self).n0();
                    return i1;
                case 10:
                    return i3;
            }
        }
    }

    /** v(ZZLkotlin/jvm/functions/Function1;)LP8/U; */
    public static Object v(Object self, int onCancelling, int invokeImmediately, Object handler) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).e0(handler, onCancelling);
                case 1:
                    o1 = ((api.P8.JobSupport$u0) self).getState();
                    i2 = (o1 instanceof api.P8.JobSupport$W ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.P8.JobSupport$W.class);
                    i3 = ((api.P8.JobSupport$W) o2).f();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o2 = api.P8.JobSupport$u0.e;
                    i1 = api.androidx.concurrent.futures.a.a(o2, self, o1, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return o0;
                case 5:
                    ((api.P8.JobSupport$u0) self).o0(o2);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 32; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.P8.JobSupport$i0.class);
                    o2 = ((api.P8.JobSupport$i0) o2).b();
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.P8.JobSupport$t0.class);
                    ((api.P8.JobSupport$u0) self).q0(o1);
                    block = 1; continue;
                case 9:
                    o4 = api.P8.Job$z0.e;
                    if (onCancelling == 0) { block = 26; continue; }
                case 10:
                    i5 = (o1 instanceof api.P8.JobSupport$b ? 1 : 0);
                    if (i5 == 0) { block = 26; continue; }
                case 11:
                    bridge.Runtime.lock(o1);
                case 12:
                    try {
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.P8.JobSupport$b.class);
                        o3 = ((api.P8.JobSupport$b) o3).e();
                        if (o3 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    try {
                        i5 = (handler instanceof api.P8.JobSupport$s ? 1 : 0);
                        if (i5 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 14:
                    try {
                        o5 = o1;
                        o5 = bridge.Runtime.cast(o5, api.P8.JobSupport$b.class);
                        i5 = ((api.P8.JobSupport$b) o5).h();
                        if (i5 != 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        oA1 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        i4 = ((api.P8.JobSupport$u0) self).s(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    if (i4 != 0) { block = 20; continue; }
                case 19:
                    bridge.Runtime.unlock(o1);
                    block = 1; continue;
                case 20:
                    if (o3 != null) { block = 22; continue; }
                case 21:
                    bridge.Runtime.unlock(o1);
                    return o0;
                case 22:
                    o4 = o0;
                case 23:
                    try {
                        o5 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 24:
                    bridge.Runtime.unlock(o1);
                    block = 26; continue;
                case 25:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) oA1;
                case 26:
                    if (o3 == null) { block = 30; continue; }
                case 27:
                    if (invokeImmediately == 0) { block = 29; continue; }
                case 28:
                    ((api.kotlin.jvm.functions.Function1) handler).invoke(o3);
                case 29:
                    return o4;
                case 30:
                    i1 = ((api.P8.JobSupport$u0) self).s(o1, o2, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 31:
                    return o0;
                case 32:
                    if (invokeImmediately == 0) { block = 39; continue; }
                case 33:
                    onCancelling = (o1 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (onCancelling == 0) { block = 35; continue; }
                case 34:
                    o1 = bridge.Runtime.cast(o1, api.P8.CompletionState$w.class);
                    block = 36; continue;
                case 35:
                    o1 = o3;
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    o3 = ((api.P8.CompletionState$w) o1).a;
                case 38:
                    ((api.kotlin.jvm.functions.Function1) handler).invoke(o3);
                case 39:
                    oA1 = api.P8.Job$z0.e;
                    return oA1;
            }
        }
    }

    /** v0(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object v0(Object self, Object state) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.P8.JobSupport$b ? 1 : 0);
                    o1 = "Active";
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.P8.JobSupport$b.class);
                    i0 = ((api.P8.JobSupport$b) state).g();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = "Cancelling";
                    block = 12; continue;
                case 3:
                    iA1 = ((api.P8.JobSupport$b) state).h();
                    if (iA1 == 0) { block = 12; continue; }
                case 4:
                    o1 = "Completing";
                    block = 12; continue;
                case 5:
                    i0 = (state instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    state = bridge.Runtime.cast(state, api.P8.JobSupport$i0.class);
                    iA1 = ((api.P8.JobSupport$i0) state).f();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o1 = "New";
                    block = 12; continue;
                case 9:
                    iA1 = (state instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o1 = "Cancelled";
                    block = 12; continue;
                case 11:
                    o1 = "Completed";
                case 12:
                    return o1;
            }
        }
    }

    /** w(Ljava/lang/Throwable;)Z */
    public static int w(Object self, Object cause) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.P8.JobSupport$u0) self).x(cause);
        return iA1;
    }

    /** w0(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException; */
    public static Object w0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.CancellationException.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    o0 = api.P8.Exceptions$o0.$allocate();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.P8.JobSupport$u0.q(self);
                case 6:
                    ((api.P8.Exceptions$o0) o0).$init(arg2, arg1, self);
                case 7:
                    return o0;
            }
        }
    }

    /** x(Ljava/lang/Object;)Z */
    public static int x(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.JobSupport$v0.a();
                    i1 = ((api.P8.JobSupport$u0) self).getOnCancelComplete();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.P8.JobSupport$u0) self).z(cause);
                    o1 = api.P8.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o1 = api.P8.JobSupport$v0.a();
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.P8.JobSupport$u0) self).c0(cause);
                case 5:
                    cause = api.P8.JobSupport$v0.a();
                    if (o0 != cause) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    cause = api.P8.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    if (o0 != cause) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    cause = api.P8.JobSupport$v0.f();
                    if (o0 != cause) { block = 11; continue; }
                case 10:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 11:
                    ((api.P8.JobSupport$u0) self).u(o0);
                case 12:
                    return i2;
            }
        }
    }

    /** x0()Ljava/util/concurrent/CancellationException; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.P8.JobSupport$b.class);
                    o1 = ((api.P8.JobSupport$b) o1).e();
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.P8.CompletionState$w.class);
                    o1 = ((api.P8.CompletionState$w) o1).a;
                    block = 6; continue;
                case 4:
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 != 0) { block = 11; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    i3 = (o1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.concurrent.CancellationException.class);
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = api.P8.Exceptions$o0.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Parent job is ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o0 = ((api.P8.JobSupport$u0) self).v0(o0);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.P8.Exceptions$o0) o2).$init(o0, o1, self);
                case 10:
                    return o2;
                case 11:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot be cancelling child in this state: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** y(Ljava/lang/Throwable;)V */
    public static void y(Object self, Object cause) throws Throwable {
        ((api.P8.JobSupport$u0) self).x(cause);
        return;
    }

    /** z(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object z(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.P8.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = (o0 instanceof api.P8.JobSupport$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.P8.JobSupport$b.class);
                    i1 = ((api.P8.JobSupport$b) o1).h();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = api.P8.CompletionState$w.$allocate();
                    o2 = ((api.P8.JobSupport$u0) self).G(cause);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    ((api.P8.CompletionState$w) o1).$init(o2, i5, i3, o4);
                    o0 = ((api.P8.JobSupport$u0) self).C0(o0, o1);
                    o1 = api.P8.JobSupport$v0.b();
                    if (o0 == o1) { block = 0; continue; }
                case 5:
                    return o0;
                case 6:
                    cause = api.P8.JobSupport$v0.a();
                    return cause;
            }
        }
    }

    /** z0()Ljava/lang/String; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.P8.JobSupport$u0) self).g0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 123;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.P8.JobSupport$u0) self).getState();
        o1 = ((api.P8.JobSupport$u0) self).v0(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
