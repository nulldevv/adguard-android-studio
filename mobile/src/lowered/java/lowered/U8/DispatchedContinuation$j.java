package lowered.U8;

/** DispatchedContinuation.kt (U8.j) */
public final class DispatchedContinuation$j {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object o;
    /** Ljava/lang/Object; */
    public volatile Object _reusableCancellableContinuation;
    /** LP8/D; */
    public Object dispatcher;
    /** Lj7/d; */
    public Object continuation;
    /** Ljava/lang/Object; */
    public Object _state;
    /** Ljava/lang/Object; */
    public Object countOrElement;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "_reusableCancellableContinuation";
        o2 = api.U8.DispatchedContinuation$j.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.U8.DispatchedContinuation$j.o = o0;
        return;
    }

    /** <init>(LP8/D;Lj7/d;)V */
    public static void initialize(Object self, Object dispatcher, Object continuation) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.P8.DispatchedTask$P) self).$init(i0);
        ((api.U8.DispatchedContinuation$j) self).dispatcher = dispatcher;
        ((api.U8.DispatchedContinuation$j) self).continuation = continuation;
        dispatcher = api.U8.DispatchedContinuation$k.a();
        ((api.U8.DispatchedContinuation$j) self)._state = dispatcher;
        dispatcher = ((api.U8.DispatchedContinuation$j) self).getContext();
        dispatcher = api.U8.ThreadContext$J.b(dispatcher);
        ((api.U8.DispatchedContinuation$j) self).countOrElement = dispatcher;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object takenState, Object cause) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (takenState instanceof api.P8.CompletionState$x ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    takenState = bridge.Runtime.cast(takenState, api.P8.CompletionState$x.class);
                    takenState = ((api.P8.CompletionState$x) takenState).onCancellation;
                    ((api.kotlin.jvm.functions.Function1) takenState).invoke(cause);
                case 2:
                    return;
            }
        }
    }

    /** c()Lj7/d; */
    public static Object getDelegate(Object self) throws Throwable {
        return self;
    }

    /** getCallerFrame()Ll7/e; */
    public static Object getCallerFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.DispatchedContinuation$j) self).continuation;
                    i1 = (o0 instanceof api.l7.CoroutineStackFrame ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.l7.CoroutineStackFrame.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getContext()Lj7/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U8.DispatchedContinuation$j) self).continuation;
        o0 = ((api.j7.Continuation$d) o0).getContext();
        return o0;
    }

    /** k()Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U8.DispatchedContinuation$j) self)._state;
        o1 = api.U8.DispatchedContinuation$k.a();
        ((api.U8.DispatchedContinuation$j) self)._state = o1;
        return o0;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    if (o1 == o2) { block = 1; continue; }
                case 2:
                    return;
            }
        }
    }

    /** m()LP8/m; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o0 = api.U8.DispatchedContinuation$j.o;
                    o1 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$m ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = api.U8.DispatchedContinuation$j.o;
                    o3 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    i2 = api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.P8.CancellableContinuationImpl$m.class);
                    return o1;
                case 6:
                    o2 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    if (o1 == o2) { block = 1; continue; }
                case 7:
                    i2 = (o1 instanceof api.java.lang.Throwable ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Inconsistent state ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n(Lj7/g;Ljava/lang/Object;)V */
    public static void n(Object self, Object context, Object value) throws Throwable {
        int iA2 = 0;
        ((api.U8.DispatchedContinuation$j) self)._state = value;
        iA2 = 1;
        ((api.P8.DispatchedTask$P) self).resumeMode = iA2;
        value = ((api.U8.DispatchedContinuation$j) self).dispatcher;
        ((api.P8.CoroutineDispatcher) value).dispatchYield(context, self);
        return;
    }

    /** p()LP8/m; */
    public static Object getReusableCancellableContinuation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i1 = (o0 instanceof api.P8.CancellableContinuationImpl$m ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.P8.CancellableContinuationImpl$m.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** r(Ljava/lang/Throwable;)Z */
    public static int r(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    i4 = 1;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o1 = api.U8.DispatchedContinuation$j.o;
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o2, cause);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    return i4;
                case 4:
                    i2 = (o1 instanceof api.java.lang.Throwable ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i4;
                case 6:
                    o2 = api.U8.DispatchedContinuation$j.o;
                    i3 = 0;
                    o3 = null;
                    i1 = api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    if (i1 == 0) { block = 1; continue; }
                case 7:
                    iA1 = 0;
                    cause = null;
                    return iA1;
            }
        }
    }

    /** resumeWith(Ljava/lang/Object;)V */
    public static void resumeWith(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.DispatchedContinuation$j) self).continuation;
                    o0 = ((api.j7.Continuation$d) o0).getContext();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = api.P8.CompletionState$A.d(arg1, o1, i2, o1);
                    o4 = ((api.U8.DispatchedContinuation$j) self).dispatcher;
                    i4 = ((api.P8.CoroutineDispatcher) o4).isDispatchNeeded(o0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    ((api.U8.DispatchedContinuation$j) self)._state = o3;
                    ((api.P8.DispatchedTask$P) self).resumeMode = i5;
                    arg1 = ((api.U8.DispatchedContinuation$j) self).dispatcher;
                    ((api.P8.CoroutineDispatcher) arg1).dispatch(o0, self);
                    block = 16; continue;
                case 2:
                    o0 = api.P8.EventLoop$I0.a;
                    o0 = ((api.P8.EventLoop$I0) o0).b();
                    i4 = ((api.P8.EventLoop$X) o0).T0();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    ((api.U8.DispatchedContinuation$j) self)._state = o3;
                    ((api.P8.DispatchedTask$P) self).resumeMode = i5;
                    ((api.P8.EventLoop$X) o0).P0(self);
                    block = 16; continue;
                case 4:
                    ((api.P8.EventLoop$X) o0).R0(i2);
                case 5:
                    try {
                        o3 = ((api.U8.DispatchedContinuation$j) self).getContext();
                        o4 = ((api.U8.DispatchedContinuation$j) self).countOrElement;
                        o4 = api.U8.ThreadContext$J.c(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.U8.DispatchedContinuation$j) self).continuation;
                        ((api.j7.Continuation$d) o5).resumeWith(arg1);
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        api.U8.ThreadContext$J.a(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        iA1 = ((api.P8.EventLoop$X) o0).W0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    if (iA1 != 0) { block = 8; continue; }
                case 10:
                    ((api.P8.EventLoop$X) o0).N(i2);
                    block = 16; continue;
                case 11:
                    arg1 = caughtError;
                    block = 14; continue;
                case 12:
                    arg1 = caughtError;
                case 13:
                    try {
                        api.U8.ThreadContext$J.a(o3, o4);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        ((api.P8.DispatchedTask$P) self).i(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    block = 10; continue;
                case 16:
                    return;
                case 17:
                    arg1 = caughtError;
                    ((api.P8.EventLoop$X) o0).N(i2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.U8.DispatchedContinuation$j) self).l();
                    o0 = ((api.U8.DispatchedContinuation$j) self).getReusableCancellableContinuation();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.CancellableContinuationImpl$m) o0).r();
                case 2:
                    return;
            }
        }
    }

    /** t(LP8/l;)Ljava/lang/Throwable; */
    public static Object t(Object self, Object continuation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.DispatchedContinuation$j.o;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.U8.DispatchedContinuation$k.REUSABLE_CLAIMED;
                    i3 = 0;
                    o3 = null;
                    if (o1 != o2) { block = 4; continue; }
                case 2:
                    o1 = api.U8.DispatchedContinuation$j.o;
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o2, continuation);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    return o3;
                case 4:
                    iA1 = (o1 instanceof api.java.lang.Throwable ? 1 : 0);
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    continuation = api.U8.DispatchedContinuation$j.o;
                    iA1 = api.androidx.concurrent.futures.a.a(continuation, self, o1, o3);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Throwable.class);
                    return o1;
                case 7:
                    continuation = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) continuation).$init(o0);
                    throw (Throwable) continuation;
                case 8:
                    continuation = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Inconsistent state ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) continuation).$init(o0);
                    throw (Throwable) continuation;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "DispatchedContinuation[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U8.DispatchedContinuation$j) self).dispatcher;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U8.DispatchedContinuation$j) self).continuation;
        o1 = api.P8.DebugStrings.c(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
