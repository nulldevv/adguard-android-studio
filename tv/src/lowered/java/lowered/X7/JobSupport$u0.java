package lowered.X7;

/** JobSupport.kt (X7.u0) */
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
        o1 = api.X7.JobSupport$u0.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.JobSupport$u0.e = o0;
        o0 = "_parentHandle";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.JobSupport$u0.i = o0;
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
                    oA1 = api.X7.JobSupport$v0.c();
                    block = 3; continue;
                case 2:
                    oA1 = api.X7.JobSupport$v0.d();
                case 3:
                    ((api.X7.JobSupport$u0) self)._state = oA1;
                    return;
            }
        }
    }

    /** q(LX7/u0;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.X7.JobSupport$u0) arg1).C();
        return arg1;
    }

    /** r(LX7/u0;LX7/u0$b;LX7/s;Ljava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.X7.JobSupport$u0) arg1).F(arg2, arg3, arg4);
        return;
    }

    /** y0(LX7/u0;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException; */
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
                    arg1 = ((api.X7.JobSupport$u0) arg1).x0(arg2, arg3);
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
                    i0 = ((api.X7.JobSupport$u0) self).isScopedCoroutine();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (cause instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    o2 = ((api.X7.JobSupport$u0) self).getParentHandle();
                    if (o2 == null) { block = 10; continue; }
                case 3:
                    o3 = api.X7.Job$z0.e;
                    if (o2 != o3) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA1 = ((api.X7.Job$r) o2).d(cause);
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

    /** A0(LX7/i0;Ljava/lang/Object;)Z */
    public static int A0(Object self, Object state, Object update) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.JobSupport$u0.e;
                    o1 = api.X7.JobSupport$v0.g(update);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, state, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    state = null;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.X7.JobSupport$u0) self).l0(o0);
                    ((api.X7.JobSupport$u0) self).m0(update);
                    ((api.X7.JobSupport$u0) self).E(state, update);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** B()Ljava/util/concurrent/CancellationException; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$b ? 1 : 0);
                    o2 = "Job is still new or active: ";
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$b.class);
                    o0 = ((api.X7.JobSupport$b) o0).e();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.X7.DebugStrings.getClassSimpleName(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " is cancelling";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.X7.JobSupport$u0) self).x0(o0, o1);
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
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 6:
                    i1 = (o0 instanceof api.X7.CompletionState$w ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.X7.CompletionState$w.class);
                    o0 = ((api.X7.CompletionState$w) o0).a;
                    i1 = 1;
                    o0 = api.X7.JobSupport$u0.y0(self, o0, o2, i1, o2);
                    block = 9; continue;
                case 8:
                    o0 = api.X7.Exceptions$o0.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.X7.DebugStrings.getClassSimpleName(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " has completed normally";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X7.Exceptions$o0) o0).$init(o1, o2, self);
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

    /** B0(LX7/i0;Ljava/lang/Throwable;)Z */
    public static int B0(Object self, Object state, Object rootCause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).P(state);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.X7.JobSupport$b.$allocate();
                    ((api.X7.JobSupport$b) o2).$init(o0, i1, rootCause);
                    o3 = api.X7.JobSupport$u0.e;
                    iA1 = api.androidx.concurrent.futures.a.a(o3, self, state, o2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    ((api.X7.JobSupport$u0) self).j0(o0, rootCause);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** C()Ljava/lang/String; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Job was cancelled";
        return o0;
    }

    /** C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object C0(Object self, Object state, Object proposedUpdate) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    state = api.X7.JobSupport$v0.a();
                    return state;
                case 2:
                    i0 = (state instanceof api.X7.JobSupport$W ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = (state instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = (state instanceof api.X7.JobSupport$s ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = (proposedUpdate instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    state = bridge.Runtime.cast(state, api.X7.JobSupport$i0.class);
                    iA1 = ((api.X7.JobSupport$u0) self).A0(state, proposedUpdate);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return proposedUpdate;
                case 8:
                    state = api.X7.JobSupport$v0.b();
                    return state;
                case 9:
                    state = bridge.Runtime.cast(state, api.X7.JobSupport$i0.class);
                    state = ((api.X7.JobSupport$u0) self).D0(state, proposedUpdate);
                    return state;
            }
        }
    }

    /** D(Ljava/lang/Throwable;)Z */
    public static int D(Object self, Object cause) throws Throwable {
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
                    iA1 = ((api.X7.JobSupport$u0) self).x(cause);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.X7.JobSupport$u0) self).getHandlesException();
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

    /** D0(LX7/i0;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object D0(Object self, Object state, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).P(state);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    state = api.X7.JobSupport$v0.b();
                    return state;
                case 2:
                    i1 = (state instanceof api.X7.JobSupport$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = state;
                    o1 = bridge.Runtime.cast(o1, api.X7.JobSupport$b.class);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.X7.JobSupport$b.$allocate();
                    ((api.X7.JobSupport$b) o1).$init(o0, i3, o2);
                case 7:
                    o3 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o3).$init();
                    bridge.Runtime.lock(o1);
                case 8:
                    try {
                        i4 = ((api.X7.JobSupport$b) o1).h();
                        if (i4 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        state = api.X7.JobSupport$v0.a();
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
                        ((api.X7.JobSupport$b) o1).k(i4);
                        if (o1 == state) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o5 = api.X7.JobSupport$u0.e;
                        i5 = api.androidx.concurrent.futures.a.a(o5, self, state, o1);
                        if (i5 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        state = api.X7.JobSupport$v0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o1);
                    return state;
                case 17:
                    try {
                        i5 = ((api.X7.JobSupport$b) o1).g();
                        i6 = (proposedUpdate instanceof api.X7.CompletionState$w ? 1 : 0);
                        if (i6 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        o6 = proposedUpdate;
                        o6 = bridge.Runtime.cast(o6, api.X7.CompletionState$w.class);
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
                        o6 = ((api.X7.CompletionState$w) o6).a;
                        ((api.X7.JobSupport$b) o1).a(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.X7.JobSupport$b) o1).e();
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
                        ((api.kotlin.jvm.internal.Ref$F) o3).e = o2;
                        o3 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    bridge.Runtime.unlock(o1);
                    if (o2 == null) { block = 27; continue; }
                case 26:
                    ((api.X7.JobSupport$u0) self).j0(o0, o2);
                case 27:
                    state = ((api.X7.JobSupport$u0) self).I(state);
                    if (state == null) { block = 30; continue; }
                case 28:
                    iA1 = ((api.X7.JobSupport$u0) self).E0(o1, state, proposedUpdate);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    state = api.X7.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    return state;
                case 30:
                    state = ((api.X7.JobSupport$u0) self).H(o1, proposedUpdate);
                    return state;
                case 31:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) state;
            }
        }
    }

    /** E(LX7/i0;Ljava/lang/Object;)V */
    public static void E(Object self, Object state, Object update) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getParentHandle();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.X7.Job$U) o0).dispose();
                    o0 = api.X7.Job$z0.e;
                    ((api.X7.JobSupport$u0) self).setParentHandle(o0);
                case 2:
                    i0 = (update instanceof api.X7.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    update = bridge.Runtime.cast(update, api.X7.CompletionState$w.class);
                    block = 5; continue;
                case 4:
                    update = o1;
                case 5:
                    if (update == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.X7.CompletionState$w) update).a;
                case 7:
                    iA2 = (state instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    try {
                        update = state;
                        update = bridge.Runtime.cast(update, api.X7.JobSupport$t0.class);
                        ((api.X7.CompletionHandler$y) update).t(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 13; continue;
                case 10:
                    update = caughtError;
                    o0 = api.X7.Exceptions$z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(state);
                    state = " for ";
                    ((api.java.lang.StringBuilder) o1).append(state);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    state = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X7.Exceptions$z) o0).$init(state, update);
                    ((api.X7.JobSupport$u0) self).V(o0);
                    block = 13; continue;
                case 11:
                    state = ((api.X7.JobSupport$i0) state).b();
                    if (state == null) { block = 13; continue; }
                case 12:
                    ((api.X7.JobSupport$u0) self).k0(state, o1);
                case 13:
                    return;
            }
        }
    }

    /** E0(LX7/u0$b;LX7/s;Ljava/lang/Object;)Z */
    public static int E0(Object self, Object state, Object child, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$s) child).l;
                    o3 = api.X7.JobSupport$a.$allocate();
                    ((api.X7.JobSupport$a) o3).$init(self, state, child, proposedUpdate);
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.X7.Job$a.d(o0, i1, i2, o3, i4, o5);
                    o1 = api.X7.Job$z0.e;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    child = ((api.X7.JobSupport$u0) self).i0(child);
                    if (child != null) { block = 0; continue; }
                case 3:
                    iA1 = 0;
                    state = null;
                    return iA1;
            }
        }
    }

    /** F(LX7/u0$b;LX7/s;Ljava/lang/Object;)V */
    public static void F(Object self, Object state, Object lastChild, Object proposedUpdate) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    lastChild = ((api.X7.JobSupport$u0) self).i0(lastChild);
                    if (lastChild == null) { block = 3; continue; }
                case 1:
                    iA2 = ((api.X7.JobSupport$u0) self).E0(state, lastChild, proposedUpdate);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    state = ((api.X7.JobSupport$u0) self).H(state, proposedUpdate);
                    ((api.X7.JobSupport$u0) self).v(state);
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
                    cause = api.X7.Exceptions$o0.$allocate();
                    o0 = api.X7.JobSupport$u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.X7.Exceptions$o0) cause).$init(o0, o1, self);
                    block = 6; continue;
                case 5:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.ParentJob";
                    api.kotlin.jvm.internal.Intrinsics.d(cause, o0);
                    cause = bridge.Runtime.cast(cause, api.X7.Job$B0.class);
                    cause = ((api.X7.Job$B0) cause).g0();
                case 6:
                    return cause;
            }
        }
    }

    /** H(LX7/u0$b;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object H(Object self, Object state, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (proposedUpdate instanceof api.X7.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = proposedUpdate;
                    o0 = bridge.Runtime.cast(o0, api.X7.CompletionState$w.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.X7.CompletionState$w) o0).a;
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    bridge.Runtime.lock(state);
                case 7:
                    try {
                        i2 = ((api.X7.JobSupport$b) state).g();
                        o3 = ((api.X7.JobSupport$b) state).j(o0);
                        o4 = ((api.X7.JobSupport$u0) self).L(state, o3);
                        if (o4 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.X7.JobSupport$u0) self).t(o4, o3);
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
                    proposedUpdate = api.X7.CompletionState$w.$allocate();
                    i0 = 0;
                    o0 = null;
                    i3 = 2;
                    ((api.X7.CompletionState$w) proposedUpdate).$init(o4, i0, i3, o1);
                case 16:
                    if (o4 == null) { block = 20; continue; }
                case 17:
                    i0 = ((api.X7.JobSupport$u0) self).A(o4);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    i0 = ((api.X7.JobSupport$u0) self).U(o4);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally";
                    api.kotlin.jvm.internal.Intrinsics.d(proposedUpdate, o0);
                    o0 = proposedUpdate;
                    o0 = bridge.Runtime.cast(o0, api.X7.CompletionState$w.class);
                    ((api.X7.CompletionState$w) o0).b();
                case 20:
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    ((api.X7.JobSupport$u0) self).l0(o4);
                case 22:
                    ((api.X7.JobSupport$u0) self).m0(proposedUpdate);
                    o0 = api.X7.JobSupport$u0.e;
                    o1 = api.X7.JobSupport$v0.g(proposedUpdate);
                    api.androidx.concurrent.futures.a.a(o0, self, state, o1);
                    ((api.X7.JobSupport$u0) self).E(state, proposedUpdate);
                    return proposedUpdate;
                case 23:
                    bridge.Runtime.unlock(state);
                    throw (Throwable) proposedUpdate;
            }
        }
    }

    /** I(LX7/i0;)LX7/s; */
    public static Object I(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.X7.JobSupport$s ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = state;
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$s.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    state = ((api.X7.JobSupport$i0) state).b();
                    if (state == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.X7.JobSupport$u0) self).i0(state);
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    return o1;
            }
        }
    }

    /** K(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object getExceptionOrNull(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.CompletionState$w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CompletionState$w.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.X7.CompletionState$w) arg1).a;
                case 5:
                    return o1;
            }
        }
    }

    /** L(LX7/u0$b;Ljava/util/List;)Ljava/lang/Throwable; */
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
                    iA1 = ((api.X7.JobSupport$b) state).g();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    state = api.X7.Exceptions$o0.$allocate();
                    exceptions = api.X7.JobSupport$u0.q(self);
                    ((api.X7.Exceptions$o0) state).$init(exceptions, o1, self);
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

    /** P(LX7/i0;)LX7/y0; */
    public static Object P(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$i0) state).b();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = (state instanceof api.X7.JobSupport$W ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.X7.JobSupport$y0.$allocate();
                    ((api.X7.JobSupport$y0) o0).$init();
                    block = 6; continue;
                case 3:
                    i0 = (state instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    state = bridge.Runtime.cast(state, api.X7.JobSupport$t0.class);
                    ((api.X7.JobSupport$u0) self).q0(state);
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

    /** Q()LX7/r; */
    public static Object getParentHandle(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.JobSupport$u0.i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.X7.Job$r.class);
        return o0;
    }

    /** R()Ljava/lang/Object; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.JobSupport$u0.e;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.c8.Atomic$y ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.c8.Atomic$y.class);
                    ((api.c8.Atomic$y) o1).a(self);
                    block = 1; continue;
            }
        }
    }

    /** T(Lkotlin/jvm/functions/Function1;)LX7/U; */
    public static Object T(Object self, Object handler) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        handler = ((api.X7.JobSupport$u0) self).u(i0, i1, handler);
        return handler;
    }

    /** U(Ljava/lang/Throwable;)Z */
    public static int U(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** V(Ljava/lang/Throwable;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        throw (Throwable) arg1;
    }

    /** X(LX7/n0;)V */
    public static void X(Object self, Object parent) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (parent != null) { block = 2; continue; }
                case 1:
                    parent = api.X7.Job$z0.e;
                    ((api.X7.JobSupport$u0) self).setParentHandle(parent);
                    return;
                case 2:
                    ((api.X7.Job$n0) parent).start();
                    parent = ((api.X7.Job$n0) parent).o0(self);
                    ((api.X7.JobSupport$u0) self).setParentHandle(parent);
                    i0 = ((api.X7.JobSupport$u0) self).isCompleted();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.X7.Job$U) parent).dispose();
                    parent = api.X7.Job$z0.e;
                    ((api.X7.JobSupport$u0) self).setParentHandle(parent);
                case 4:
                    return;
            }
        }
    }

    /** Y()Z */
    public static int isCancelled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = (o0 instanceof api.X7.JobSupport$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$b.class);
                    i0 = ((api.X7.JobSupport$b) o0).g();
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

    /** Z()Z */
    public static int isCompleted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X7.JobSupport$u0) self).getState();
        i0 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** a0()Z */
    public static int isScopedCoroutine(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.X7.JobSupport$u0) self).u0(o0);
                    if (i0 < 0) { block = 0; continue; }
                case 3:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** c0(Lr6/d;)Ljava/lang/Object; */
    public static Object c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg1);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.X7.JobSupport$C0.$allocate();
                    ((api.X7.JobSupport$C0) o1).$init(o0);
                    o1 = ((api.X7.JobSupport$u0) self).T(o1);
                    api.X7.CancellableContinuation$o.a(o0, o1);
                    o0 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    api.t6.DebugProbes.c(arg1);
                case 2:
                    arg1 = api.s6.b.d();
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** d0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d0(Object self, Object cause) throws Throwable {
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
                    o2 = ((api.X7.JobSupport$u0) self).getState();
                    i3 = (o2 instanceof api.X7.JobSupport$b ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.X7.JobSupport$b.class);
                        i3 = ((api.X7.JobSupport$b) o3).i();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        cause = api.X7.JobSupport$v0.f();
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
                        o3 = bridge.Runtime.cast(o3, api.X7.JobSupport$b.class);
                        i3 = ((api.X7.JobSupport$b) o3).g();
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
                        o1 = ((api.X7.JobSupport$u0) self).G(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        cause = o2;
                        cause = bridge.Runtime.cast(cause, api.X7.JobSupport$b.class);
                        ((api.X7.JobSupport$b) cause).a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        cause = o2;
                        cause = bridge.Runtime.cast(cause, api.X7.JobSupport$b.class);
                        cause = ((api.X7.JobSupport$b) cause).e();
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
                    o2 = bridge.Runtime.cast(o2, api.X7.JobSupport$b.class);
                    cause = ((api.X7.JobSupport$b) o2).b();
                    ((api.X7.JobSupport$u0) self).j0(cause, o0);
                case 17:
                    cause = api.X7.JobSupport$v0.a();
                    return cause;
                case 18:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) cause;
                case 19:
                    i3 = (o2 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i3 == 0) { block = 29; continue; }
                case 20:
                    if (o1 != null) { block = 22; continue; }
                case 21:
                    o1 = ((api.X7.JobSupport$u0) self).G(cause);
                case 22:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.X7.JobSupport$i0.class);
                    i4 = ((api.X7.JobSupport$i0) o3).f();
                    if (i4 == 0) { block = 25; continue; }
                case 23:
                    i2 = ((api.X7.JobSupport$u0) self).B0(o3, o1);
                    if (i2 == 0) { block = 1; continue; }
                case 24:
                    cause = api.X7.JobSupport$v0.a();
                    return cause;
                case 25:
                    o3 = api.X7.CompletionState$w.$allocate();
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    ((api.X7.CompletionState$w) o3).$init(o1, i4, i5, o0);
                    o3 = ((api.X7.JobSupport$u0) self).C0(o2, o3);
                    o4 = api.X7.JobSupport$v0.a();
                    if (o3 == o4) { block = 28; continue; }
                case 26:
                    o2 = api.X7.JobSupport$v0.b();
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
                    cause = api.X7.JobSupport$v0.f();
                    return cause;
            }
        }
    }

    /** e0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e0(Object self, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    o0 = ((api.X7.JobSupport$u0) self).C0(o0, proposedUpdate);
                    o1 = api.X7.JobSupport$v0.a();
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.X7.JobSupport$v0.b();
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
                    proposedUpdate = ((api.X7.JobSupport$u0) self).getExceptionOrNull(proposedUpdate);
                    ((api.java.lang.IllegalStateException) o0).$init(o1, proposedUpdate);
                    throw (Throwable) o0;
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
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$i0.class);
                    i0 = ((api.X7.JobSupport$i0) o0).f();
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

    /** f0(Lkotlin/jvm/functions/Function1;Z)LX7/t0; */
    public static Object f0(Object self, Object handler, int onCancelling) throws Throwable {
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
                    onCancelling = (handler instanceof api.X7.JobSupport$p0 ? 1 : 0);
                    if (onCancelling == 0) { block = 3; continue; }
                case 2:
                    o0 = handler;
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$p0.class);
                case 3:
                    if (o0 != null) { block = 10; continue; }
                case 4:
                    o0 = api.X7.JobSupport$l0.$allocate();
                    ((api.X7.JobSupport$l0) o0).$init(handler);
                    block = 10; continue;
                case 5:
                    onCancelling = (handler instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (onCancelling == 0) { block = 7; continue; }
                case 6:
                    o0 = handler;
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$t0.class);
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.X7.JobSupport$m0.$allocate();
                    ((api.X7.JobSupport$m0) o0).$init(handler);
                case 10:
                    ((api.X7.JobSupport$t0) o0).v(self);
                    return o0;
            }
        }
    }

    /** fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object fold(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.X7.Job$a.b(self, arg1, arg2);
        return arg1;
    }

    /** g0()Ljava/util/concurrent/CancellationException; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.JobSupport$b.class);
                    o1 = ((api.X7.JobSupport$b) o1).e();
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.CompletionState$w.class);
                    o1 = ((api.X7.CompletionState$w) o1).a;
                    block = 6; continue;
                case 4:
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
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
                    o2 = api.X7.Exceptions$o0.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Parent job is ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o0 = ((api.X7.JobSupport$u0) self).w0(o0);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.X7.Exceptions$o0) o2).$init(o0, o1, self);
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

    /** get(Lr6/g$c;)Lr6/g$b; */
    public static Object get(Object self, Object arg1) throws Throwable {
        arg1 = api.X7.Job$a.c(self, arg1);
        return arg1;
    }

    /** getKey()Lr6/g$c; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.Job$n0.d;
        return o0;
    }

    /** getParent()LX7/n0; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getParentHandle();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.X7.Job$r) o0).getParent();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** h0()Ljava/lang/String; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.DebugStrings.getClassSimpleName(self);
        return o0;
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
                    cause = api.X7.Exceptions$o0.$allocate();
                    o0 = api.X7.JobSupport$u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.X7.Exceptions$o0) cause).$init(o0, o1, self);
                case 2:
                    ((api.X7.JobSupport$u0) self).y(cause);
                    return;
            }
        }
    }

    /** i0(Lc8/q;)LX7/s; */
    public static Object i0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.c8.LockFreeLinkedList$q) arg1).isRemoved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.c8.LockFreeLinkedList$q) arg1).getPrevNode();
                    block = 0; continue;
                case 2:
                    arg1 = ((api.c8.LockFreeLinkedList$q) arg1).getNextNode();
                    i0 = ((api.c8.LockFreeLinkedList$q) arg1).isRemoved();
                    if (i0 != 0) { block = 2; continue; }
                case 3:
                    i0 = (arg1 instanceof api.X7.JobSupport$s ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.JobSupport$s.class);
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.X7.JobSupport$y0 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j0(LX7/y0;Ljava/lang/Throwable;)V */
    public static void j0(Object self, Object list, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X7.JobSupport$u0) self).l0(cause);
                    o0 = ((api.c8.LockFreeLinkedList$q) list).getNext();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.c8.LockFreeLinkedList$q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, list);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.X7.JobSupport$p0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.X7.JobSupport$t0.class);
                case 4:
                    try {
                        ((api.X7.CompletionHandler$y) o2).t(cause);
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
                    api.m6.Exceptions$a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.X7.Exceptions$z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.X7.Exceptions$z) o1).$init(o2, o3);
                    o2 = api.m6.Unit.a;
                case 9:
                    o0 = ((api.c8.LockFreeLinkedList$q) o0).getNextNode();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.X7.JobSupport$u0) self).V(o1);
                case 12:
                    ((api.X7.JobSupport$u0) self).A(cause);
                    return;
            }
        }
    }

    /** k0(LX7/y0;Ljava/lang/Throwable;)V */
    public static void k0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.LockFreeLinkedList$q) arg1).getNext();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.c8.LockFreeLinkedList$q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.X7.JobSupport$t0.class);
                case 4:
                    try {
                        ((api.X7.CompletionHandler$y) o2).t(arg2);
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
                    api.m6.Exceptions$a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.X7.Exceptions$z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.X7.Exceptions$z) o1).$init(o2, o3);
                    o2 = api.m6.Unit.a;
                case 9:
                    o0 = ((api.c8.LockFreeLinkedList$q) o0).getNextNode();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.X7.JobSupport$u0) self).V(o1);
                case 12:
                    return;
            }
        }
    }

    /** l0(Ljava/lang/Throwable;)V */
    public static void l0(Object self, Object cause) throws Throwable {
        return;
    }

    /** m0(Ljava/lang/Object;)V */
    public static void m0(Object self, Object state) throws Throwable {
        return;
    }

    /** minusKey(Lr6/g$c;)Lr6/g; */
    public static Object minusKey(Object self, Object arg1) throws Throwable {
        arg1 = api.X7.Job$a.e(self, arg1);
        return arg1;
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        return;
    }

    /** o(LX7/B0;)V */
    public static void o(Object self, Object parentJob) throws Throwable {
        ((api.X7.JobSupport$u0) self).x(parentJob);
        return;
    }

    /** o0(LX7/t;)LX7/r; */
    public static Object o0(Object self, Object child) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o3 = api.X7.JobSupport$s.$allocate();
        ((api.X7.JobSupport$s) o3).$init(child);
        i4 = 2;
        i5 = 0;
        o5 = null;
        i1 = 1;
        i2 = 0;
        o2 = null;
        o0 = self;
        child = api.X7.Job$a.d(o0, i1, i2, o3, i4, o5);
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle";
        api.kotlin.jvm.internal.Intrinsics.d(child, o0);
        child = bridge.Runtime.cast(child, api.X7.Job$r.class);
        return child;
    }

    /** p0(LX7/W;)V */
    public static void p0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.JobSupport$y0.$allocate();
                    ((api.X7.JobSupport$y0) o0).$init();
                    i1 = ((api.X7.JobSupport$W) state).f();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.X7.JobSupport$h0.$allocate();
                    ((api.X7.JobSupport$h0) o1).$init(o0);
                    o0 = o1;
                case 3:
                    o1 = api.X7.JobSupport$u0.e;
                    api.androidx.concurrent.futures.a.a(o1, self, state, o0);
                    return;
            }
        }
    }

    /** plus(Lr6/g;)Lr6/g; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        arg1 = api.X7.Job$a.f(self, arg1);
        return arg1;
    }

    /** q0(LX7/t0;)V */
    public static void q0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X7.JobSupport$y0.$allocate();
        ((api.X7.JobSupport$y0) o0).$init();
        ((api.c8.LockFreeLinkedList$q) state).e(o0);
        o0 = ((api.c8.LockFreeLinkedList$q) state).getNextNode();
        o1 = api.X7.JobSupport$u0.e;
        api.androidx.concurrent.futures.a.a(o1, self, state, o0);
        return;
    }

    /** r0(LX7/t0;)V */
    public static void r0(Object self, Object node) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$t0 ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (o0 == node) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.X7.JobSupport$u0.e;
                    o2 = api.X7.JobSupport$v0.c();
                    i0 = api.androidx.concurrent.futures.a.a(o1, self, o0, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return;
                case 5:
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$i0.class);
                    o0 = ((api.X7.JobSupport$i0) o0).b();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.c8.LockFreeLinkedList$q) node).p();
                case 8:
                    return;
            }
        }
    }

    /** s(Ljava/lang/Object;LX7/y0;LX7/t0;)Z */
    public static int s(Object self, Object expect, Object list, Object node) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.LockFreeLinkedList$c.$allocate();
                    ((api.X7.LockFreeLinkedList$c) o0).$init(node, self, expect);
                case 1:
                    expect = ((api.c8.LockFreeLinkedList$q) list).getPrevNode();
                    iA1 = ((api.c8.LockFreeLinkedList$q) expect).s(node, list, o0);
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

    /** s0(Lr6/d;)Ljava/lang/Object; */
    public static Object s0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.JobSupport$u0) self).b0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.r6.Continuation$d) arg1).getContext();
                    api.X7.r0.f(arg1);
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 2:
                    arg1 = ((api.X7.JobSupport$u0) self).c0(arg1);
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.m6.Unit.a;
                    return arg1;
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
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i0 = ((api.X7.JobSupport$u0) self).u0(o0);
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
                    api.m6.Exceptions$a.a(rootCause, o1);
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** t0(LX7/r;)V */
    public static void setParentHandle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X7.JobSupport$u0.i;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.X7.JobSupport$u0) self).z0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = api.X7.DebugStrings.getHexAddress(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(ZZLkotlin/jvm/functions/Function1;)LX7/U; */
    public static Object u(Object self, int onCancelling, int invokeImmediately, Object handler) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JobSupport$u0) self).f0(handler, onCancelling);
                case 1:
                    o1 = ((api.X7.JobSupport$u0) self).getState();
                    i2 = (o1 instanceof api.X7.JobSupport$W ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X7.JobSupport$W.class);
                    i3 = ((api.X7.JobSupport$W) o2).f();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o2 = api.X7.JobSupport$u0.e;
                    i1 = api.androidx.concurrent.futures.a.a(o2, self, o1, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return o0;
                case 5:
                    ((api.X7.JobSupport$u0) self).p0(o2);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 32; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X7.JobSupport$i0.class);
                    o2 = ((api.X7.JobSupport$i0) o2).b();
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.X7.JobSupport$t0.class);
                    ((api.X7.JobSupport$u0) self).q0(o1);
                    block = 1; continue;
                case 9:
                    o4 = api.X7.Job$z0.e;
                    if (onCancelling == 0) { block = 26; continue; }
                case 10:
                    i5 = (o1 instanceof api.X7.JobSupport$b ? 1 : 0);
                    if (i5 == 0) { block = 26; continue; }
                case 11:
                    bridge.Runtime.lock(o1);
                case 12:
                    try {
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.X7.JobSupport$b.class);
                        o3 = ((api.X7.JobSupport$b) o3).e();
                        if (o3 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    try {
                        i5 = (handler instanceof api.X7.JobSupport$s ? 1 : 0);
                        if (i5 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 14:
                    try {
                        o5 = o1;
                        o5 = bridge.Runtime.cast(o5, api.X7.JobSupport$b.class);
                        i5 = ((api.X7.JobSupport$b) o5).h();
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
                        i4 = ((api.X7.JobSupport$u0) self).s(o1, o2, o0);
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
                        o5 = api.m6.Unit.a;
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
                    i1 = ((api.X7.JobSupport$u0) self).s(o1, o2, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 31:
                    return o0;
                case 32:
                    if (invokeImmediately == 0) { block = 39; continue; }
                case 33:
                    onCancelling = (o1 instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (onCancelling == 0) { block = 35; continue; }
                case 34:
                    o1 = bridge.Runtime.cast(o1, api.X7.CompletionState$w.class);
                    block = 36; continue;
                case 35:
                    o1 = o3;
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    o3 = ((api.X7.CompletionState$w) o1).a;
                case 38:
                    ((api.kotlin.jvm.functions.Function1) handler).invoke(o3);
                case 39:
                    oA1 = api.X7.Job$z0.e;
                    return oA1;
            }
        }
    }

    /** u0(Ljava/lang/Object;)I */
    public static int u0(Object self, Object state) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.X7.JobSupport$W ? 1 : 0);
                    i1 = 1;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = state;
                    o0 = bridge.Runtime.cast(o0, api.X7.JobSupport$W.class);
                    i0 = ((api.X7.JobSupport$W) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    o0 = api.X7.JobSupport$u0.e;
                    o3 = api.X7.JobSupport$v0.c();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, state, o3);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    ((api.X7.JobSupport$u0) self).n0();
                    return i1;
                case 6:
                    i0 = (state instanceof api.X7.JobSupport$h0 ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = api.X7.JobSupport$u0.e;
                    o3 = state;
                    o3 = bridge.Runtime.cast(o3, api.X7.JobSupport$h0.class);
                    o3 = ((api.X7.JobSupport$h0) o3).b();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, state, o3);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    ((api.X7.JobSupport$u0) self).n0();
                    return i1;
                case 10:
                    return i3;
            }
        }
    }

    /** v(Ljava/lang/Object;)V */
    public static void v(Object self, Object state) throws Throwable {
        return;
    }

    /** w(Ljava/lang/Throwable;)Z */
    public static int w(Object self, Object cause) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.X7.JobSupport$u0) self).x(cause);
        return iA1;
    }

    /** w0(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object w0(Object self, Object state) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.X7.JobSupport$b ? 1 : 0);
                    o1 = "Active";
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.X7.JobSupport$b.class);
                    i0 = ((api.X7.JobSupport$b) state).g();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = "Cancelling";
                    block = 12; continue;
                case 3:
                    iA1 = ((api.X7.JobSupport$b) state).h();
                    if (iA1 == 0) { block = 12; continue; }
                case 4:
                    o1 = "Completing";
                    block = 12; continue;
                case 5:
                    i0 = (state instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    state = bridge.Runtime.cast(state, api.X7.JobSupport$i0.class);
                    iA1 = ((api.X7.JobSupport$i0) state).f();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o1 = "New";
                    block = 12; continue;
                case 9:
                    iA1 = (state instanceof api.X7.CompletionState$w ? 1 : 0);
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

    /** x(Ljava/lang/Object;)Z */
    public static int x(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.JobSupport$v0.a();
                    i1 = ((api.X7.JobSupport$u0) self).getOnCancelComplete();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.JobSupport$u0) self).z(cause);
                    o1 = api.X7.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o1 = api.X7.JobSupport$v0.a();
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.X7.JobSupport$u0) self).d0(cause);
                case 5:
                    cause = api.X7.JobSupport$v0.a();
                    if (o0 != cause) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    cause = api.X7.JobSupport$v0.COMPLETING_WAITING_CHILDREN;
                    if (o0 != cause) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    cause = api.X7.JobSupport$v0.f();
                    if (o0 != cause) { block = 11; continue; }
                case 10:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 11:
                    ((api.X7.JobSupport$u0) self).v(o0);
                case 12:
                    return i2;
            }
        }
    }

    /** x0(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException; */
    public static Object x0(Object self, Object arg1, Object arg2) throws Throwable {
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
                    o0 = api.X7.Exceptions$o0.$allocate();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.X7.JobSupport$u0.q(self);
                case 6:
                    ((api.X7.Exceptions$o0) o0).$init(arg2, arg1, self);
                case 7:
                    return o0;
            }
        }
    }

    /** y(Ljava/lang/Throwable;)V */
    public static void y(Object self, Object cause) throws Throwable {
        ((api.X7.JobSupport$u0) self).x(cause);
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
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    i1 = (o0 instanceof api.X7.JobSupport$i0 ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = (o0 instanceof api.X7.JobSupport$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.JobSupport$b.class);
                    i1 = ((api.X7.JobSupport$b) o1).h();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = api.X7.CompletionState$w.$allocate();
                    o2 = ((api.X7.JobSupport$u0) self).G(cause);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    ((api.X7.CompletionState$w) o1).$init(o2, i5, i3, o4);
                    o0 = ((api.X7.JobSupport$u0) self).C0(o0, o1);
                    o1 = api.X7.JobSupport$v0.b();
                    if (o0 == o1) { block = 0; continue; }
                case 5:
                    return o0;
                case 6:
                    cause = api.X7.JobSupport$v0.a();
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
        o1 = ((api.X7.JobSupport$u0) self).h0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 123;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.X7.JobSupport$u0) self).getState();
        o1 = ((api.X7.JobSupport$u0) self).w0(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
