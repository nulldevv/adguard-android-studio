package lowered.P8;

/** CancellableContinuationImpl.kt (P8.m) */
public final class CancellableContinuationImpl$m {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object m;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object n;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object o;
    public volatile int _decisionAndIndex;
    /** Ljava/lang/Object; */
    public volatile Object _parentHandle;
    /** Ljava/lang/Object; */
    public volatile Object _state;
    /** Lj7/d; */
    public Object delegate;
    /** Lj7/g; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "_decisionAndIndex";
        o1 = api.P8.CancellableContinuationImpl$m.class;
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o1, o0);
        api.P8.CancellableContinuationImpl$m.m = o0;
        o0 = "_state";
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.P8.CancellableContinuationImpl$m.n = o0;
        o0 = "_parentHandle";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.P8.CancellableContinuationImpl$m.o = o0;
        return;
    }

    /** <init>(Lj7/d;I)V */
    public static void initialize(Object self, Object delegate, int resumeMode) throws Throwable {
        int iA1 = 0;
        ((api.P8.DispatchedTask$P) self).$init(resumeMode);
        ((api.P8.CancellableContinuationImpl$m) self).delegate = delegate;
        delegate = ((api.j7.Continuation$d) delegate).getContext();
        ((api.P8.CancellableContinuationImpl$m) self).context = delegate;
        iA1 = 0x1fffffff;
        ((api.P8.CancellableContinuationImpl$m) self)._decisionAndIndex = iA1;
        delegate = api.P8.CancellableContinuationImpl$d.e;
        ((api.P8.CancellableContinuationImpl$m) self)._state = delegate;
        return;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.DispatchedTask$P) self).resumeMode;
                    i0 = api.P8.DispatchedTask$Q.isReusableMode(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.U8.DispatchedContinuation$j.class);
                    i0 = ((api.U8.DispatchedContinuation$j) o0).q();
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

    /** L(LP8/m;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void L(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != null) { block = 4; continue; }
                case 1:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 3; continue; }
                case 2:
                    iA3 = 0;
                    arg4 = null;
                case 3:
                    ((api.P8.CancellableContinuationImpl$m) arg1).K(arg2, arg3, arg4);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: resumeImpl";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A()LP8/U; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                    o1 = api.P8.Job$n0.d;
                    o0 = ((api.j7.CoroutineContext) o0).get(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.P8.Job$n0.class);
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o4 = api.P8.JobSupport$q.$allocate();
                    ((api.P8.JobSupport$q) o4).$init(self);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o1 = api.P8.Job$a.d(o1, i2, i3, o4, i5, o6);
                    o2 = api.P8.CancellableContinuationImpl$m.o;
                    api.androidx.concurrent.futures.a.a(o2, self, o0, o1);
                    return o1;
            }
        }
    }

    /** B(Ljava/lang/Object;)V */
    public static void B(Object self, Object handler) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = handler;
                    o2 = api.P8.CancellableContinuationImpl$m.n;
                case 1:
                    o11 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o2).get(o0);
                    i3 = (o11 instanceof api.P8.CancellableContinuationImpl$d ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = api.P8.CancellableContinuationImpl$m.n;
                    i3 = api.androidx.concurrent.futures.a.a(o3, o0, o11, o1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    return;
                case 4:
                    i3 = (o11 instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i3 = (o11 instanceof api.U8.ConcurrentLinkedList$C ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.P8.CancellableContinuationImpl$m) o0).F(o1, o11);
                    block = 1; continue;
                case 8:
                    i3 = (o11 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i3 == 0) { block = 21; continue; }
                case 9:
                    o2 = o11;
                    o2 = bridge.Runtime.cast(o2, api.P8.CompletionState$w.class);
                    i3 = ((api.P8.CompletionState$w) o2).b();
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    ((api.P8.CancellableContinuationImpl$m) o0).F(o1, o11);
                case 11:
                    i3 = (o11 instanceof api.P8.CompletionState$p ? 1 : 0);
                    if (i3 == 0) { block = 20; continue; }
                case 12:
                    i3 = (o11 instanceof api.P8.CompletionState$w ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o2 = o4;
                case 15:
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    o4 = ((api.P8.CompletionState$w) o2).a;
                case 17:
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.P8.CancellableContinuationImpl$j.class);
                    ((api.P8.CancellableContinuationImpl$m) o0).m(o1, o4);
                    block = 20; continue;
                case 19:
                    o2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.U8.ConcurrentLinkedList$C.class);
                    ((api.P8.CancellableContinuationImpl$m) o0).p(o1, o4);
                case 20:
                    return;
                case 21:
                    i3 = (o11 instanceof api.P8.CancellableContinuationImpl$v ? 1 : 0);
                    o4 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler";
                    if (i3 == 0) { block = 30; continue; }
                case 22:
                    o12 = o11;
                    o12 = bridge.Runtime.cast(o12, api.P8.CancellableContinuationImpl$v.class);
                    o3 = ((api.P8.CancellableContinuationImpl$v) o12).cancelHandler;
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    ((api.P8.CancellableContinuationImpl$m) o0).F(o1, o11);
                case 24:
                    i3 = (o1 instanceof api.U8.ConcurrentLinkedList$C ? 1 : 0);
                    if (i3 == 0) { block = 26; continue; }
                case 25:
                    return;
                case 26:
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    o14 = o1;
                    o14 = bridge.Runtime.cast(o14, api.P8.CancellableContinuationImpl$j.class);
                    i3 = ((api.P8.CancellableContinuationImpl$v) o12).getCancelled();
                    if (i3 == 0) { block = 28; continue; }
                case 27:
                    o1 = ((api.P8.CancellableContinuationImpl$v) o12).cancelCause;
                    ((api.P8.CancellableContinuationImpl$m) o0).m(o14, o1);
                    return;
                case 28:
                    i18 = 29;
                    i19 = 0;
                    o19 = null;
                    i13 = 0;
                    o13 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o3 = api.P8.CancellableContinuationImpl$v.b(o12, o13, o14, o15, o16, o17, i18, o19);
                    o4 = api.P8.CancellableContinuationImpl$m.n;
                    i3 = api.androidx.concurrent.futures.a.a(o4, o0, o11, o3);
                    if (i3 == 0) { block = 1; continue; }
                case 29:
                    return;
                case 30:
                    i3 = (o1 instanceof api.U8.ConcurrentLinkedList$C ? 1 : 0);
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    return;
                case 32:
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.P8.CancellableContinuationImpl$j.class);
                    o12 = api.P8.CancellableContinuationImpl$v.$allocate();
                    i9 = 28;
                    i10 = 0;
                    o10 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o3 = o12;
                    o4 = o11;
                    ((api.P8.CancellableContinuationImpl$v) o3).$init(o4, o5, o6, o7, o8, i9, o10);
                    o3 = api.P8.CancellableContinuationImpl$m.n;
                    i3 = api.androidx.concurrent.futures.a.a(o3, o0, o11, o12);
                    if (i3 == 0) { block = 1; continue; }
                case 33:
                    return;
            }
        }
    }

    /** C()Z */
    public static int isCompleted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P8.CancellableContinuationImpl$m) self).getState();
        i0 = (o0 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** E(Lkotlin/jvm/functions/Function1;)LP8/j; */
    public static Object E(Object self, Object handler) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (handler instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    handler = bridge.Runtime.cast(handler, api.P8.CancellableContinuationImpl$j.class);
                    block = 3; continue;
                case 2:
                    o0 = api.P8.CancellableContinuationImpl$k0.$allocate();
                    ((api.P8.CancellableContinuationImpl$k0) o0).$init(handler);
                    handler = o0;
                case 3:
                    return handler;
            }
        }
    }

    /** F(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void F(Object self, Object handler, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "It\'s prohibited to register multiple handlers, tried to register ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(handler);
        handler = ", already has ";
        ((api.java.lang.StringBuilder) o1).append(handler);
        ((api.java.lang.StringBuilder) o1).append$2(state);
        handler = ((api.java.lang.StringBuilder) o1).$toString();
        handler = ((api.java.lang.Object) handler).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(handler);
        throw (Throwable) o0;
    }

    /** G()Ljava/lang/String; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = "CancellableContinuation";
        return o0;
    }

    /** H(Ljava/lang/Throwable;)V */
    public static void H(Object self, Object cause) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.CancellableContinuationImpl$m) self).q(cause);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.P8.CancellableContinuationImpl$m) self).j(cause);
                    ((api.P8.CancellableContinuationImpl$m) self).s();
                    return;
            }
        }
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
                    i1 = (o0 instanceof api.U8.DispatchedContinuation$j ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.U8.DispatchedContinuation$j.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.U8.DispatchedContinuation$j) o0).t(self);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.P8.CancellableContinuationImpl$m) self).r();
                    ((api.P8.CancellableContinuationImpl$m) self).j(o0);
                case 7:
                    return;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.n;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$v ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.P8.CancellableContinuationImpl$v.class);
                    o1 = ((api.P8.CancellableContinuationImpl$v) o1).idempotentResume;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.P8.CancellableContinuationImpl$m) self).r();
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 3:
                    o1 = api.P8.CancellableContinuationImpl$m.m;
                    i2 = 0x1fffffff;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).set(self, i2);
                    o1 = api.P8.CancellableContinuationImpl$d.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** K(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)V */
    public static void K(Object self, Object proposedUpdate, int resumeMode, Object onCancellation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.n;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.P8.CancellableContinuationImpl$A0.class);
                    i8 = 0;
                    o8 = null;
                    o3 = self;
                    o5 = proposedUpdate;
                    i6 = resumeMode;
                    o7 = onCancellation;
                    o2 = ((api.P8.CancellableContinuationImpl$m) o3).M(o4, o5, i6, o7, o8);
                    o3 = api.P8.CancellableContinuationImpl$m.n;
                    i1 = api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    ((api.P8.CancellableContinuationImpl$m) self).s();
                    ((api.P8.CancellableContinuationImpl$m) self).t(resumeMode);
                    return;
                case 4:
                    resumeMode = (o1 instanceof api.P8.CompletionState$p ? 1 : 0);
                    if (resumeMode == 0) { block = 9; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.P8.CompletionState$p.class);
                    resumeMode = ((api.P8.CompletionState$p) o1).c();
                    if (resumeMode == 0) { block = 9; continue; }
                case 6:
                    if (onCancellation == null) { block = 8; continue; }
                case 7:
                    proposedUpdate = ((api.P8.CompletionState$w) o1).a;
                    ((api.P8.CancellableContinuationImpl$m) self).n(onCancellation, proposedUpdate);
                case 8:
                    return;
                case 9:
                    ((api.P8.CancellableContinuationImpl$m) self).l(proposedUpdate);
                    proposedUpdate = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) proposedUpdate).$init();
                    throw (Throwable) proposedUpdate;
            }
        }
    }

    /** M(LP8/A0;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object M(Object self, Object state, Object proposedUpdate, int resumeMode, Object onCancellation, Object idempotent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA3 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (proposedUpdate instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 13; continue;
                case 2:
                    resumeMode = api.P8.DispatchedTask$Q.isCancellableMode(resumeMode);
                    if (resumeMode != 0) { block = 5; continue; }
                case 3:
                    if (idempotent != null) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    if (onCancellation != null) { block = 8; continue; }
                case 6:
                    resumeMode = (state instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (resumeMode != 0) { block = 8; continue; }
                case 7:
                    if (idempotent == null) { block = 13; continue; }
                case 8:
                    oA3 = api.P8.CancellableContinuationImpl$v.$allocate();
                    i0 = (state instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    state = bridge.Runtime.cast(state, api.P8.CancellableContinuationImpl$j.class);
                case 10:
                    o2 = state;
                    block = 12; continue;
                case 11:
                    iA1 = 0;
                    state = null;
                    block = 10; continue;
                case 12:
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = oA3;
                    o1 = proposedUpdate;
                    o3 = onCancellation;
                    o4 = idempotent;
                    ((api.P8.CancellableContinuationImpl$v) o0).$init(o1, o2, o3, o4, o5, i6, o7);
                    proposedUpdate = oA3;
                case 13:
                    return proposedUpdate;
            }
        }
    }

    /** N()Z */
    public static int N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.m;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = i1 >> 29;
                    i3 = 1;
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Already resumed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o2 = api.P8.CancellableContinuationImpl$m.m;
                    i4 = 0x1fffffff;
                    i4 = i4 & i1;
                    i5 = 0x40000000;
                    i5 = i5 + i4;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).compareAndSet(self, i1, i5);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    return i3;
            }
        }
    }

    /** O(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LU8/F; */
    public static Object O(Object self, Object proposedUpdate, Object idempotent, Object onCancellation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.n;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.P8.CancellableContinuationImpl$A0.class);
                    i6 = ((api.P8.DispatchedTask$P) self).resumeMode;
                    o3 = self;
                    o5 = proposedUpdate;
                    o7 = onCancellation;
                    o8 = idempotent;
                    o2 = ((api.P8.CancellableContinuationImpl$m) o3).M(o4, o5, i6, o7, o8);
                    o3 = api.P8.CancellableContinuationImpl$m.n;
                    i1 = api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    ((api.P8.CancellableContinuationImpl$m) self).s();
                    proposedUpdate = api.P8.CancellableContinuationImpl$n.a;
                    return proposedUpdate;
                case 4:
                    iA1 = (o1 instanceof api.P8.CancellableContinuationImpl$v ? 1 : 0);
                    iA3 = 0;
                    onCancellation = null;
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    if (idempotent == null) { block = 8; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.P8.CancellableContinuationImpl$v.class);
                    proposedUpdate = ((api.P8.CancellableContinuationImpl$v) o1).idempotentResume;
                    if (proposedUpdate != idempotent) { block = 8; continue; }
                case 7:
                    onCancellation = api.P8.CancellableContinuationImpl$n.a;
                case 8:
                    return onCancellation;
            }
        }
    }

    /** P()Z */
    public static int P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.m;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = i1 >> 29;
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (i2 != i0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Already suspended";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o2 = api.P8.CancellableContinuationImpl$m.m;
                    i3 = 0x1fffffff;
                    i3 = i3 & i1;
                    i4 = 0x20000000;
                    i4 = i4 + i3;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).compareAndSet(self, i1, i4);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** a(Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object takenState, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.P8.CancellableContinuationImpl$m.n;
                case 1:
                    o10 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(o0);
                    i2 = (o10 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
                    if (i2 != 0) { block = 11; continue; }
                case 2:
                    i2 = (o10 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = (o10 instanceof api.P8.CancellableContinuationImpl$v ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = o10;
                    o2 = bridge.Runtime.cast(o2, api.P8.CancellableContinuationImpl$v.class);
                    i3 = ((api.P8.CancellableContinuationImpl$v) o2).getCancelled();
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    i17 = 15;
                    i18 = 0;
                    o18 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o11 = o2;
                    o16 = cause;
                    o3 = api.P8.CancellableContinuationImpl$v.b(o11, o12, o13, o14, o15, o16, i17, o18);
                    o4 = api.P8.CancellableContinuationImpl$m.n;
                    i3 = api.androidx.concurrent.futures.a.a(o4, o0, o10, o3);
                    o11 = cause;
                    if (i3 == 0) { block = 1; continue; }
                case 7:
                    ((api.P8.CancellableContinuationImpl$v) o2).d(o0, o11);
                    return;
                case 8:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Must be called at most once";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 9:
                    o11 = cause;
                    o12 = api.P8.CancellableContinuationImpl$m.n;
                    o13 = api.P8.CancellableContinuationImpl$v.$allocate();
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = o13;
                    o3 = o10;
                    o7 = cause;
                    ((api.P8.CancellableContinuationImpl$v) o2).$init(o3, o4, o5, o6, o7, i8, o9);
                    i2 = api.androidx.concurrent.futures.a.a(o12, o0, o10, o13);
                    if (i2 == 0) { block = 1; continue; }
                case 10:
                    return;
                case 11:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Not completed";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** b(LU8/C;I)V */
    public static void b(Object self, Object segment, int index) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.m;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = 0x1fffffff;
                    i3 = i1 & i2;
                    if (i3 != i2) { block = 4; continue; }
                case 2:
                    i2 = i1 >> 29;
                    i2 = i2 << 29;
                    i2 = i2 + index;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    ((api.P8.CancellableContinuationImpl$m) self).B(segment);
                    return;
                case 4:
                    segment = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "invokeOnCancellation should be called at most once";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) segment).$init(oA2);
                    throw (Throwable) segment;
            }
        }
    }

    /** c()Lj7/d; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
        return o0;
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object handler) throws Throwable {
        handler = ((api.P8.CancellableContinuationImpl$m) self).E(handler);
        ((api.P8.CancellableContinuationImpl$m) self).B(handler);
        return;
    }

    /** e(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object e(Object self, Object value, Object idempotent, Object onCancellation) throws Throwable {
        value = ((api.P8.CancellableContinuationImpl$m) self).O(value, idempotent, onCancellation);
        return value;
    }

    /** f(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object f(Object self, Object state) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    state = ((api.P8.DispatchedTask$P) self).$parent$f(state);
                    if (state == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    state = null;
                case 3:
                    return state;
            }
        }
    }

    /** g(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object g(Object self, Object state) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.P8.CancellableContinuationImpl$v ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.P8.CancellableContinuationImpl$v.class);
                    state = ((api.P8.CancellableContinuationImpl$v) state).result;
                case 2:
                    return state;
            }
        }
    }

    /** getCallerFrame()Ll7/e; */
    public static Object getCallerFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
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
        o0 = ((api.P8.CancellableContinuationImpl$m) self).context;
        return o0;
    }

    /** h(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object value, Object onCancellation) throws Throwable {
        int i0 = 0;
        i0 = ((api.P8.DispatchedTask$P) self).resumeMode;
        ((api.P8.CancellableContinuationImpl$m) self).K(value, i0, onCancellation);
        return;
    }

    /** j(Ljava/lang/Throwable;)Z */
    public static int j(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.n;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    o2 = api.P8.CompletionState$p.$allocate();
                    i4 = (o1 instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    i5 = 1;
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    i4 = (o1 instanceof api.U8.ConcurrentLinkedList$C ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i3 = i5;
                case 6:
                    ((api.P8.CompletionState$p) o2).$init(self, cause, i3);
                    o3 = api.P8.CancellableContinuationImpl$m.n;
                    i2 = api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.P8.CancellableContinuationImpl$A0.class);
                    i2 = (o0 instanceof api.P8.CancellableContinuationImpl$j ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.P8.CancellableContinuationImpl$j.class);
                    ((api.P8.CancellableContinuationImpl$m) self).m(o1, cause);
                    block = 11; continue;
                case 9:
                    i0 = (o0 instanceof api.U8.ConcurrentLinkedList$C ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.U8.ConcurrentLinkedList$C.class);
                    ((api.P8.CancellableContinuationImpl$m) self).p(o1, cause);
                case 11:
                    ((api.P8.CancellableContinuationImpl$m) self).s();
                    iA1 = ((api.P8.DispatchedTask$P) self).resumeMode;
                    ((api.P8.CancellableContinuationImpl$m) self).t(iA1);
                    return i5;
            }
        }
    }

    /** k()Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P8.CancellableContinuationImpl$m) self).getState();
        return o0;
    }

    /** l(Ljava/lang/Object;)Ljava/lang/Void; */
    public static Object l(Object self, Object proposedUpdate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Already resumed, but proposed with update ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(proposedUpdate);
        proposedUpdate = ((api.java.lang.StringBuilder) o1).$toString();
        proposedUpdate = ((api.java.lang.Object) proposedUpdate).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(proposedUpdate);
        throw (Throwable) o0;
    }

    /** m(LP8/j;Ljava/lang/Throwable;)V */
    public static void m(Object self, Object arg1, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.P8.CompletionHandler$k) arg1).d(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    cause = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                    o0 = api.P8.Exceptions$z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in invokeOnCancellation handler for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.P8.Exceptions$z) o0).$init(o1, arg1);
                    api.P8.CoroutineExceptionHandler$F.a(cause, o0);
                case 3:
                    return;
            }
        }
    }

    /** n(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;)V */
    public static void n(Object self, Object arg1, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(cause);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    cause = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                    o0 = api.P8.Exceptions$z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in resume onCancellation handler for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.P8.Exceptions$z) o0).$init(o1, arg1);
                    api.P8.CoroutineExceptionHandler$F.a(cause, o0);
                case 3:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Object;)V */
    public static void o(Object self, Object token) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.P8.DispatchedTask$P) self).resumeMode;
        ((api.P8.CancellableContinuationImpl$m) self).t(iA1);
        return;
    }

    /** p(LU8/C;Ljava/lang/Throwable;)V */
    public static void p(Object self, Object segment, Object cause) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.m;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i1 = 0x1fffffff;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    try {
                        o1 = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                        ((api.U8.ConcurrentLinkedList$C) segment).o(i0, cause, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    segment = caughtError;
                    cause = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                    o0 = api.P8.Exceptions$z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in invokeOnCancellation handler for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.P8.Exceptions$z) o0).$init(o1, segment);
                    api.P8.CoroutineExceptionHandler$F.a(cause, o0);
                case 4:
                    return;
                case 5:
                    segment = api.java.lang.IllegalStateException.$allocate();
                    cause = "The index for Segment.onCancellation(..) is broken";
                    cause = ((api.java.lang.Object) cause).$toString();
                    ((api.java.lang.IllegalStateException) segment).$init(cause);
                    throw (Throwable) segment;
            }
        }
    }

    /** q(Ljava/lang/Throwable;)Z */
    public static int q(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.CancellableContinuationImpl$m) self).D();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    cause = null;
                    return iA1;
                case 2:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.U8.DispatchedContinuation$j.class);
                    iA1 = ((api.U8.DispatchedContinuation$j) o0).r(cause);
                    return iA1;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).getParentHandle();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.P8.Job$U) o0).dispose();
                    o0 = api.P8.CancellableContinuationImpl$m.o;
                    o1 = api.P8.Job$z0.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
                    return;
            }
        }
    }

    /** resumeWith(Ljava/lang/Object;)V */
    public static void resumeWith(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o1 = api.P8.CompletionState$A.b(arg1, self);
        i2 = ((api.P8.DispatchedTask$P) self).resumeMode;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        api.P8.CancellableContinuationImpl$m.L(o0, o1, i2, o3, i4, o5);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.CancellableContinuationImpl$m) self).D();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.P8.CancellableContinuationImpl$m) self).r();
                case 2:
                    return;
            }
        }
    }

    /** t(I)V */
    public static void t(Object self, int mode) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.CancellableContinuationImpl$m) self).N();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.P8.DispatchedTask$Q.a(self, mode);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.P8.CancellableContinuationImpl$m) self).G();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 40;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.P8.CancellableContinuationImpl$m) self).delegate;
        o1 = api.P8.DebugStrings.c(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "){";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.CancellableContinuationImpl$m) self).getStateDebugRepresentation();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "}@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.P8.DebugStrings.getHexAddress(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(LP8/n0;)Ljava/lang/Throwable; */
    public static Object u(Object self, Object parent) throws Throwable {
        parent = ((api.P8.Job$n0) parent).D();
        return parent;
    }

    /** v()LP8/U; */
    public static Object getParentHandle(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.CancellableContinuationImpl$m.o;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.P8.Job$U.class);
        return o0;
    }

    /** w()Ljava/lang/Object; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.CancellableContinuationImpl$m) self).D();
                    i1 = ((api.P8.CancellableContinuationImpl$m) self).P();
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.P8.CancellableContinuationImpl$m) self).getParentHandle();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    ((api.P8.CancellableContinuationImpl$m) self).A();
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.P8.CancellableContinuationImpl$m) self).I();
                case 5:
                    o0 = api.k7.b.d();
                    return o0;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.P8.CancellableContinuationImpl$m) self).I();
                case 8:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).getState();
                    i1 = (o0 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i1 != 0) { block = 15; continue; }
                case 9:
                    i1 = ((api.P8.DispatchedTask$P) self).resumeMode;
                    i1 = api.P8.DispatchedTask$Q.isCancellableMode(i1);
                    if (i1 == 0) { block = 14; continue; }
                case 10:
                    o1 = ((api.P8.CancellableContinuationImpl$m) self).getContext();
                    o2 = api.P8.Job$n0.d;
                    o1 = ((api.j7.CoroutineContext) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.P8.Job$n0.class);
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    i2 = ((api.P8.Job$n0) o1).isActive();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = ((api.P8.Job$n0) o1).D();
                    ((api.P8.CancellableContinuationImpl$m) self).a(o0, o1);
                    throw (Throwable) o1;
                case 14:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).g(o0);
                    return o0;
                case 15:
                    o0 = bridge.Runtime.cast(o0, api.P8.CompletionState$w.class);
                    o0 = ((api.P8.CompletionState$w) o0).a;
                    throw (Throwable) o0;
            }
        }
    }

    /** x()Ljava/lang/Object; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.CancellableContinuationImpl$m.n;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        return o0;
    }

    /** y()Ljava/lang/String; */
    public static Object getStateDebugRepresentation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).getState();
                    i1 = (o0 instanceof api.P8.CancellableContinuationImpl$A0 ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Active";
                    block = 5; continue;
                case 2:
                    i0 = (o0 instanceof api.P8.CompletionState$p ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "Cancelled";
                    block = 5; continue;
                case 4:
                    o0 = "Completed";
                case 5:
                    return o0;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.CancellableContinuationImpl$m) self).A();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.P8.CancellableContinuationImpl$m) self).isCompleted();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.P8.Job$U) o0).dispose();
                    o0 = api.P8.CancellableContinuationImpl$m.o;
                    o1 = api.P8.Job$z0.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
                case 4:
                    return;
            }
        }
    }
}
