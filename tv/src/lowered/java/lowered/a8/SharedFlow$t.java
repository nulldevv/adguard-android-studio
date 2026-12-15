package lowered.a8;

/** SharedFlow.kt (a8.t) */
public final class SharedFlow$t {
    public int replay;
    public int bufferCapacity;
    /** LZ7/a; */
    public Object onBufferOverflow;
    /** [Ljava/lang/Object; */
    public Object[] buffer;
    public long replayIndex;
    public long minCollectorIndex;
    public int bufferSize;
    public int queueSize;

    /** <init>(IILZ7/a;)V */
    public static void initialize(Object self, int replay, int bufferCapacity, Object onBufferOverflow) throws Throwable {
        ((api.b8.AbstractSharedFlow$a) self).$init();
        ((api.a8.SharedFlow$t) self).replay = replay;
        ((api.a8.SharedFlow$t) self).bufferCapacity = bufferCapacity;
        ((api.a8.SharedFlow$t) self).onBufferOverflow = onBufferOverflow;
        return;
    }

    /** C(La8/t;Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.a8.SharedFlow$t) arg1).a(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 2:
                    arg1 = ((api.a8.SharedFlow$t) arg1).D(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** k(La8/t;La8/t$a;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.a8.SharedFlow$t) arg1).v(arg2);
        return;
    }

    /** l(La8/t;Ljava/lang/Object;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.a8.SharedFlow$t) arg1).E(arg2);
        return;
    }

    /** m(La8/t;[Lr6/d;)[Lr6/d; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.a8.SharedFlow$t) arg1).F(arg2);
        return arg1;
    }

    /** n(La8/t;)I */
    public static int n(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.a8.SharedFlow$t) arg1).bufferCapacity;
        return iA0;
    }

    /** o(La8/t;)J */
    public static long o(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.a8.SharedFlow$t) arg1).getHead();
        return l0;
    }

    /** p(La8/t;)I */
    public static int p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.a8.SharedFlow$t) arg1).queueSize;
        return iA0;
    }

    /** q(La8/t;)I */
    public static int q(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.a8.SharedFlow$t) arg1).getTotalSize();
        return iA0;
    }

    /** r(La8/t;I)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        ((api.a8.SharedFlow$t) arg1).queueSize = arg2;
        return;
    }

    /** s(La8/t;Ljava/lang/Object;)Z */
    public static int s(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.a8.SharedFlow$t) arg1).O(arg2);
        return iA0;
    }

    /** t(La8/t;La8/v;)J */
    public static long t(Object arg1, Object arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = ((api.a8.SharedFlow$t) arg1).Q(arg2);
        return lA0;
    }

    /** x(La8/t;La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object x(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.a8.SharedFlow$c ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.a8.SharedFlow$c.class);
                    i1 = ((api.a8.SharedFlow$c) o0).n;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.a8.SharedFlow$c) o0).n = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.a8.SharedFlow$c.$allocate();
                    ((api.a8.SharedFlow$c) o0).$init(arg1, arg3);
                case 4:
                    arg3 = ((api.a8.SharedFlow$c) o0).l;
                    o1 = api.s6.b.d();
                    i2 = ((api.a8.SharedFlow$c) o0).n;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                    if (i2 == 0) { block = 19; continue; }
                case 5:
                    if (i2 == i5) { block = 15; continue; }
                case 6:
                    if (i2 == i4) { block = 13; continue; }
                case 7:
                    if (i2 != i3) { block = 12; continue; }
                case 8:
                    arg1 = ((api.a8.SharedFlow$c) o0).k;
                    arg1 = bridge.Runtime.cast(arg1, api.X7.Job$n0.class);
                    arg2 = ((api.a8.SharedFlow$c) o0).j;
                    arg2 = bridge.Runtime.cast(arg2, api.a8.SharedFlow$v.class);
                    o2 = ((api.a8.SharedFlow$c) o0).i;
                    o2 = bridge.Runtime.cast(o2, api.a8.FlowCollector.class);
                    o5 = ((api.a8.SharedFlow$c) o0).e;
                    o5 = bridge.Runtime.cast(o5, api.a8.SharedFlow$t.class);
                case 9:
                    try {
                        api.m6.Result$p.b(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 14; continue;
                case 11:
                    arg1 = caughtError;
                    block = 36; continue;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = ((api.a8.SharedFlow$c) o0).k;
                    arg1 = bridge.Runtime.cast(arg1, api.X7.Job$n0.class);
                    arg2 = ((api.a8.SharedFlow$c) o0).j;
                    arg2 = bridge.Runtime.cast(arg2, api.a8.SharedFlow$v.class);
                    o2 = ((api.a8.SharedFlow$c) o0).i;
                    o2 = bridge.Runtime.cast(o2, api.a8.FlowCollector.class);
                    o5 = ((api.a8.SharedFlow$c) o0).e;
                    o5 = bridge.Runtime.cast(o5, api.a8.SharedFlow$t.class);
                    block = 9; continue;
                case 14:
                    arg3 = o2;
                    o2 = arg1;
                    arg1 = o5;
                    block = 27; continue;
                case 15:
                    arg1 = ((api.a8.SharedFlow$c) o0).j;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.a8.SharedFlow$v.class);
                    arg1 = ((api.a8.SharedFlow$c) o0).i;
                    arg1 = bridge.Runtime.cast(arg1, api.a8.FlowCollector.class);
                    o2 = ((api.a8.SharedFlow$c) o0).e;
                    o2 = bridge.Runtime.cast(o2, api.a8.SharedFlow$t.class);
                case 16:
                    try {
                        api.m6.Result$p.b(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    arg3 = arg1;
                    arg1 = o2;
                    block = 26; continue;
                case 18:
                    arg1 = caughtError;
                    o5 = o2;
                    block = 36; continue;
                case 19:
                    api.m6.Result$p.b(arg3);
                    arg3 = ((api.b8.AbstractSharedFlow$a) arg1).e();
                    arg3 = bridge.Runtime.cast(arg3, api.a8.SharedFlow$v.class);
                case 20:
                    try {
                        i2 = (arg2 instanceof api.a8.Share$A ? 1 : 0);
                        if (i2 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 21:
                    try {
                        o2 = arg2;
                        o2 = bridge.Runtime.cast(o2, api.a8.Share$A.class);
                        ((api.a8.SharedFlow$c) o0).e = arg1;
                        ((api.a8.SharedFlow$c) o0).i = arg2;
                        ((api.a8.SharedFlow$c) o0).j = arg3;
                        ((api.a8.SharedFlow$c) o0).n = i5;
                        o2 = ((api.a8.Share$A) o2).b(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    if (o2 != o1) { block = 25; continue; }
                case 23:
                    return o1;
                case 24:
                    arg2 = caughtError;
                    o5 = arg1;
                    arg1 = arg2;
                    arg2 = arg3;
                    block = 36; continue;
                case 25:
                    o7 = arg3;
                    arg3 = arg2;
                    arg2 = o7;
                case 26:
                    try {
                        o2 = ((api.r6.Continuation$d) o0).getContext();
                        o5 = api.X7.Job$n0.d;
                        o2 = ((api.r6.CoroutineContext) o2).get(o5);
                        o2 = bridge.Runtime.cast(o2, api.X7.Job$n0.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 27:
                    try {
                        o5 = ((api.a8.SharedFlow$t) arg1).R(arg2);
                        o6 = api.a8.SharedFlow$u.a;
                        if (o5 != o6) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 28:
                    try {
                        ((api.a8.SharedFlow$c) o0).e = arg1;
                        ((api.a8.SharedFlow$c) o0).i = arg3;
                        ((api.a8.SharedFlow$c) o0).j = arg2;
                        ((api.a8.SharedFlow$c) o0).k = o2;
                        ((api.a8.SharedFlow$c) o0).n = i4;
                        o5 = ((api.a8.SharedFlow$t) arg1).u(arg2, o0);
                        if (o5 != o1) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        arg3 = caughtError;
                        o5 = arg1;
                        arg1 = arg3;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 31:
                    try {
                        if (o2 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 32:
                    try {
                        api.X7.r0.e(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 33:
                    try {
                        ((api.a8.SharedFlow$c) o0).e = arg1;
                        ((api.a8.SharedFlow$c) o0).i = arg3;
                        ((api.a8.SharedFlow$c) o0).j = arg2;
                        ((api.a8.SharedFlow$c) o0).k = o2;
                        ((api.a8.SharedFlow$c) o0).n = i3;
                        o5 = ((api.a8.FlowCollector) arg3).emit(o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 34:
                    if (o5 != o1) { block = 27; continue; }
                case 35:
                    return o1;
                case 36:
                    ((api.b8.AbstractSharedFlow$a) o5).h(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(I)[La8/v; */
    public static Object A(Object self, int size) throws Throwable {
        Object oA1 = null;
        oA1 = new api.a8.SharedFlow$v[size];
        return oA1;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.SharedFlow$t) self).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    l1 = ((api.a8.SharedFlow$t) self).getHead();
                    i3 = 0;
                    o3 = null;
                    api.a8.SharedFlow$u.d(o0, l1, o3);
                    i0 = ((api.a8.SharedFlow$t) self).bufferSize;
                    i0 = i0 + -1;
                    ((api.a8.SharedFlow$t) self).bufferSize = i0;
                    l0 = ((api.a8.SharedFlow$t) self).getHead();
                    l2 = 1L;
                    l0 = l0 + l2;
                    l2 = ((api.a8.SharedFlow$t) self).replayIndex;
                    i2 = Long.compare(l2, l0);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    ((api.a8.SharedFlow$t) self).replayIndex = l0;
                case 2:
                    l2 = ((api.a8.SharedFlow$t) self).minCollectorIndex;
                    i2 = Long.compare(l2, l0);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    ((api.a8.SharedFlow$t) self).y(l0);
                case 4:
                    return;
            }
        }
    }

    /** D(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o0 = api.s6.b.c(arg2);
                    i7 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o6).$init(o0, i7);
                    ((api.X7.CancellableContinuationImpl$m) o6).z();
                    o8 = api.b8.AbstractSharedFlow$b.a;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = api.a8.SharedFlow$t.s(self, arg1);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.m6.Result$o.e;
                        arg1 = api.m6.Unit.a;
                        arg1 = api.m6.Result$o.a(arg1);
                        ((api.r6.Continuation$d) o6).resumeWith(arg1);
                        arg1 = api.a8.SharedFlow$t.m(self, o8);
                        i0 = 0;
                        o0 = null;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o9 = api.a8.SharedFlow$a.$allocate();
                        l0 = api.a8.SharedFlow$t.o(self);
                        i2 = api.a8.SharedFlow$t.q(self);
                        l2 = (long) i2;
                        l2 = l2 + l0;
                        o0 = o9;
                        o1 = self;
                        o4 = arg1;
                        o5 = o6;
                        ((api.a8.SharedFlow$a) o0).$init(o1, l2, o4, o5);
                        api.a8.SharedFlow$t.l(self, o9);
                        iA1 = api.a8.SharedFlow$t.p(self);
                        iA1 = iA1 + i7;
                        api.a8.SharedFlow$t.r(self, iA1);
                        iA1 = api.a8.SharedFlow$t.n(self);
                        if (iA1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o8 = api.a8.SharedFlow$t.m(self, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    arg1 = o8;
                    o0 = o9;
                case 7:
                    bridge.Runtime.unlock(self);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    api.X7.CancellableContinuation$o.a(o6, o0);
                case 9:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 10:
                    if (i1 >= i0) { block = 14; continue; }
                case 11:
                    o2 = ((Object[]) arg1)[i1];
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o3 = api.m6.Result$o.e;
                    o3 = api.m6.Unit.a;
                    o3 = api.m6.Result$o.a(o3);
                    ((api.r6.Continuation$d) o2).resumeWith(o3);
                case 13:
                    i1 = i1 + i7;
                    block = 10; continue;
                case 14:
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o6).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    api.t6.DebugProbes.c(arg2);
                case 16:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 18; continue; }
                case 17:
                    return arg1;
                case 18:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 19:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E(Ljava/lang/Object;)V */
    public static void E(Object self, Object item) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.a8.SharedFlow$t) self).getTotalSize();
                    o1 = ((api.a8.SharedFlow$t) self).buffer;
                    i2 = 2;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.a8.SharedFlow$t) self).N(o1, i3, i2);
                    block = 4; continue;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i3) { block = 4; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i3 = i3 * i2;
                    o1 = ((api.a8.SharedFlow$t) self).N(o1, i0, i3);
                case 4:
                    l2 = ((api.a8.SharedFlow$t) self).getHead();
                    l4 = (long) i0;
                    l2 = l2 + l4;
                    api.a8.SharedFlow$u.d(o1, l2, item);
                    return;
            }
        }
    }

    /** F([Lr6/d;)[Lr6/d; */
    public static Object F(Object self, Object resumesIn) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(resumesIn);
                    i1 = api.b8.AbstractSharedFlow$a.c(self);
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o1 = api.b8.AbstractSharedFlow$a.d(self);
                    if (o1 == null) { block = 12; continue; }
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 12; continue; }
                case 4:
                    o4 = ((Object[]) o1)[i3];
                    if (o4 == null) { block = 11; continue; }
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.a8.SharedFlow$v.class);
                    o5 = ((api.a8.SharedFlow$v) o4).b;
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    l6 = ((api.a8.SharedFlow$t) self).Q(o4);
                    l8 = 0L;
                    i6 = Long.compare(l6, l8);
                    if (i6 < 0) { block = 11; continue; }
                case 8:
                    i6 = java.lang.reflect.Array.getLength(resumesIn);
                    if (i0 < i6) { block = 10; continue; }
                case 9:
                    i6 = java.lang.reflect.Array.getLength(resumesIn);
                    i7 = 2;
                    i6 = i6 * i7;
                    i6 = api.java.lang.Math.max(i7, i6);
                    resumesIn = api.java.util.Arrays.copyOf$2(resumesIn, i6);
                    o6 = "copyOf(this, newSize)";
                    api.kotlin.jvm.internal.Intrinsics.e(resumesIn, o6);
                case 10:
                    o6 = resumesIn;
                    o6 = bridge.Runtime.cast(o6, api.r6.Continuation$d[].class);
                    i7 = i0 + 1;
                    ((Object[]) o6)[i0] = o5;
                    i0 = 0;
                    o0 = null;
                    ((api.a8.SharedFlow$v) o4).b = o0;
                    i0 = i7;
                case 11:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 12:
                    resumesIn = bridge.Runtime.cast(resumesIn, api.r6.Continuation$d[].class);
                    return resumesIn;
            }
        }
    }

    /** G()J */
    public static long getBufferEndIndex(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.a8.SharedFlow$t) self).getHead();
        i2 = ((api.a8.SharedFlow$t) self).bufferSize;
        l2 = (long) i2;
        l0 = l0 + l2;
        return l0;
    }

    /** H()J */
    public static long getHead(Object self) throws Throwable {
        long l0 = 0L, l2 = 0L;
        l0 = ((api.a8.SharedFlow$t) self).minCollectorIndex;
        l2 = ((api.a8.SharedFlow$t) self).replayIndex;
        l0 = api.java.lang.Math.min(l0, l2);
        return l0;
    }

    /** I()Ljava/lang/Object; */
    public static Object getLastReplayedLocked(Object self) throws Throwable {
        Object o0 = null;
        int i3 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = ((api.a8.SharedFlow$t) self).buffer;
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        l1 = ((api.a8.SharedFlow$t) self).replayIndex;
        i3 = ((api.a8.SharedFlow$t) self).getReplaySize();
        l3 = (long) i3;
        l1 = l1 + l3;
        l3 = 1L;
        l1 = l1 - l3;
        o0 = api.a8.SharedFlow$u.c(o0, l1);
        return o0;
    }

    /** J(J)Ljava/lang/Object; */
    public static Object J(Object self, long index) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.SharedFlow$t) self).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    oA1 = api.a8.SharedFlow$u.c(o0, index);
                    iA2 = (oA1 instanceof api.a8.SharedFlow$a ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = bridge.Runtime.cast(oA1, api.a8.SharedFlow$a.class);
                    oA1 = ((api.a8.SharedFlow$a) oA1).j;
                case 2:
                    return oA1;
            }
        }
    }

    /** K()J */
    public static long getQueueEndIndex(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.a8.SharedFlow$t) self).getHead();
        i2 = ((api.a8.SharedFlow$t) self).bufferSize;
        l2 = (long) i2;
        l0 = l0 + l2;
        i2 = ((api.a8.SharedFlow$t) self).queueSize;
        l2 = (long) i2;
        l0 = l0 + l2;
        return l0;
    }

    /** L()I */
    public static int getReplaySize(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.a8.SharedFlow$t) self).getHead();
        i2 = ((api.a8.SharedFlow$t) self).bufferSize;
        l2 = (long) i2;
        l0 = l0 + l2;
        l2 = ((api.a8.SharedFlow$t) self).replayIndex;
        l0 = l0 - l2;
        i0 = (int) l0;
        return i0;
    }

    /** M()I */
    public static int getTotalSize(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.a8.SharedFlow$t) self).bufferSize;
        i1 = ((api.a8.SharedFlow$t) self).queueSize;
        i0 = i0 + i1;
        return i0;
    }

    /** N([Ljava/lang/Object;II)[Ljava/lang/Object; */
    public static Object N(Object self, Object curBuffer, int curSize, int newSize) throws Throwable {
        Object o2 = null, o5 = null, oA2 = null, oA3 = null;
        int i2 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (newSize <= 0) { block = 7; continue; }
                case 1:
                    oA3 = new api.java.lang.Object[newSize];
                    ((api.a8.SharedFlow$t) self).buffer = oA3;
                    if (curBuffer != null) { block = 3; continue; }
                case 2:
                    return oA3;
                case 3:
                    l0 = ((api.a8.SharedFlow$t) self).getHead();
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= curSize) { block = 6; continue; }
                case 5:
                    l3 = (long) i2;
                    l3 = l3 + l0;
                    o5 = api.a8.SharedFlow$u.c(curBuffer, l3);
                    api.a8.SharedFlow$u.d(oA3, l3, o5);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return oA3;
                case 7:
                    curBuffer = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Buffer size overflow";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) curBuffer).$init(oA2);
                    throw (Throwable) curBuffer;
            }
        }
    }

    /** O(Ljava/lang/Object;)Z */
    public static int O(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b8.AbstractSharedFlow$a) self).getNCollectors();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.a8.SharedFlow$t) self).P(value);
                    return iA1;
                case 2:
                    i0 = ((api.a8.SharedFlow$t) self).bufferSize;
                    i1 = ((api.a8.SharedFlow$t) self).bufferCapacity;
                    i2 = 1;
                    if (i0 < i1) { block = 9; continue; }
                case 3:
                    l0 = ((api.a8.SharedFlow$t) self).minCollectorIndex;
                    l3 = ((api.a8.SharedFlow$t) self).replayIndex;
                    i0 = Long.compare(l0, l3);
                    if (i0 > 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.a8.SharedFlow$t) self).onBufferOverflow;
                    o1 = api.a8.SharedFlow$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i2) { block = 8; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    return i2;
                case 8:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 9:
                    ((api.a8.SharedFlow$t) self).E(value);
                    iA1 = ((api.a8.SharedFlow$t) self).bufferSize;
                    iA1 = iA1 + i2;
                    ((api.a8.SharedFlow$t) self).bufferSize = iA1;
                    i0 = ((api.a8.SharedFlow$t) self).bufferCapacity;
                    if (iA1 <= i0) { block = 11; continue; }
                case 10:
                    ((api.a8.SharedFlow$t) self).B();
                case 11:
                    iA1 = ((api.a8.SharedFlow$t) self).getReplaySize();
                    i0 = ((api.a8.SharedFlow$t) self).replay;
                    if (iA1 <= i0) { block = 13; continue; }
                case 12:
                    l0 = ((api.a8.SharedFlow$t) self).replayIndex;
                    l3 = 1L;
                    l6 = l0 + l3;
                    l8 = ((api.a8.SharedFlow$t) self).minCollectorIndex;
                    l10 = ((api.a8.SharedFlow$t) self).getBufferEndIndex();
                    l12 = ((api.a8.SharedFlow$t) self).getQueueEndIndex();
                    o5 = self;
                    ((api.a8.SharedFlow$t) o5).S(l6, l8, l10, l12);
                case 13:
                    return i2;
            }
        }
    }

    /** P(Ljava/lang/Object;)Z */
    public static int P(Object self, Object value) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.a8.SharedFlow$t) self).replay;
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.a8.SharedFlow$t) self).E(value);
                    iA1 = ((api.a8.SharedFlow$t) self).bufferSize;
                    iA1 = iA1 + i1;
                    ((api.a8.SharedFlow$t) self).bufferSize = iA1;
                    i0 = ((api.a8.SharedFlow$t) self).replay;
                    if (iA1 <= i0) { block = 4; continue; }
                case 3:
                    ((api.a8.SharedFlow$t) self).B();
                case 4:
                    l2 = ((api.a8.SharedFlow$t) self).getHead();
                    iA1 = ((api.a8.SharedFlow$t) self).bufferSize;
                    l4 = (long) iA1;
                    l2 = l2 + l4;
                    ((api.a8.SharedFlow$t) self).minCollectorIndex = l2;
                    return i1;
            }
        }
    }

    /** Q(La8/v;)J */
    public static long Q(Object self, Object slot) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.a8.SharedFlow$v) slot).a;
                    l2 = ((api.a8.SharedFlow$t) self).getBufferEndIndex();
                    iA1 = Long.compare(l0, l2);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    iA1 = ((api.a8.SharedFlow$t) self).bufferCapacity;
                    l2 = -1L;
                    if (iA1 <= 0) { block = 4; continue; }
                case 3:
                    return l2;
                case 4:
                    l4 = ((api.a8.SharedFlow$t) self).getHead();
                    iA1 = Long.compare(l0, l4);
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    return l2;
                case 6:
                    iA1 = ((api.a8.SharedFlow$t) self).queueSize;
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return l2;
                case 8:
                    return l0;
            }
        }
    }

    /** R(La8/v;)Ljava/lang/Object; */
    public static Object R(Object self, Object slot) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b8.AbstractSharedFlow$b.a;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l1 = ((api.a8.SharedFlow$t) self).Q(slot);
                        l3 = 0L;
                        i3 = Long.compare(l1, l3);
                        if (i3 >= 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        slot = api.a8.SharedFlow$u.a;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        slot = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        l3 = ((api.a8.SharedFlow$v) slot).a;
                        o0 = ((api.a8.SharedFlow$t) self).J(l1);
                        l5 = 1L;
                        l1 = l1 + l5;
                        ((api.a8.SharedFlow$v) slot).a = l1;
                        slot = ((api.a8.SharedFlow$t) self).T(l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o7 = o0;
                    o0 = slot;
                    slot = o7;
                case 6:
                    bridge.Runtime.unlock(self);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= i1) { block = 11; continue; }
                case 8:
                    o3 = ((Object[]) o0)[i2];
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o4 = api.m6.Result$o.e;
                    o4 = api.m6.Unit.a;
                    o4 = api.m6.Result$o.a(o4);
                    ((api.r6.Continuation$d) o3).resumeWith(o4);
                case 10:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 11:
                    return slot;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) slot;
            }
        }
    }

    /** S(JJJJ)V */
    public static void S(Object self, long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) throws Throwable {
        Object o4 = null, o5 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.Math.min(newMinCollectorIndex, newReplayIndex);
                    l2 = ((api.a8.SharedFlow$t) self).getHead();
                case 1:
                    i4 = Long.compare(l2, l0);
                    if (i4 >= 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.a8.SharedFlow$t) self).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = 0;
                    o5 = null;
                    api.a8.SharedFlow$u.d(o4, l2, o5);
                    l4 = 1L;
                    l2 = l2 + l4;
                    block = 1; continue;
                case 3:
                    ((api.a8.SharedFlow$t) self).replayIndex = newReplayIndex;
                    ((api.a8.SharedFlow$t) self).minCollectorIndex = newMinCollectorIndex;
                    newReplayIndex = newBufferEndIndex - l0;
                    iA1 = (int) newReplayIndex;
                    ((api.a8.SharedFlow$t) self).bufferSize = iA1;
                    newQueueEndIndex = newQueueEndIndex - newBufferEndIndex;
                    iA1 = (int) newQueueEndIndex;
                    ((api.a8.SharedFlow$t) self).queueSize = iA1;
                    return;
            }
        }
    }

    /** T(J)[Lr6/d; */
    public static Object T(Object self, long oldIndex) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    l0 = ((api.a8.SharedFlow$t) o9).minCollectorIndex;
                    i0 = Long.compare(oldIndex, l0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.b8.AbstractSharedFlow$b.a;
                    return o0;
                case 2:
                    l0 = ((api.a8.SharedFlow$t) self).getHead();
                    i2 = ((api.a8.SharedFlow$t) o9).bufferSize;
                    l2 = (long) i2;
                    l2 = l2 + l0;
                    i4 = ((api.a8.SharedFlow$t) o9).bufferCapacity;
                    l5 = 1L;
                    if (i4 != 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.a8.SharedFlow$t) o9).queueSize;
                    if (i4 <= 0) { block = 5; continue; }
                case 4:
                    l2 = l2 + l5;
                case 5:
                    i4 = api.b8.AbstractSharedFlow$a.c(self);
                    if (i4 == 0) { block = 14; continue; }
                case 6:
                    o4 = api.b8.AbstractSharedFlow$a.d(self);
                    if (o4 == null) { block = 14; continue; }
                case 7:
                    i7 = java.lang.reflect.Array.getLength(o4);
                    i8 = 0;
                    o8 = null;
                case 8:
                    if (i8 >= i7) { block = 14; continue; }
                case 9:
                    o11 = ((Object[]) o4)[i8];
                    if (o11 == null) { block = 13; continue; }
                case 10:
                    o11 = bridge.Runtime.cast(o11, api.a8.SharedFlow$v.class);
                    l11 = ((api.a8.SharedFlow$v) o11).a;
                    l13 = 0L;
                    i13 = Long.compare(l11, l13);
                    if (i13 < 0) { block = 13; continue; }
                case 11:
                    i13 = Long.compare(l11, l2);
                    if (i13 >= 0) { block = 13; continue; }
                case 12:
                    l2 = l11;
                case 13:
                    i8 = i8 + 1;
                    block = 8; continue;
                case 14:
                    l7 = ((api.a8.SharedFlow$t) o9).minCollectorIndex;
                    i4 = Long.compare(l2, l7);
                    if (i4 > 0) { block = 16; continue; }
                case 15:
                    o0 = api.b8.AbstractSharedFlow$b.a;
                    return o0;
                case 16:
                    l7 = ((api.a8.SharedFlow$t) self).getBufferEndIndex();
                    i4 = ((api.b8.AbstractSharedFlow$a) self).getNCollectors();
                    if (i4 <= 0) { block = 18; continue; }
                case 17:
                    l11 = l7 - l2;
                    i4 = (int) l11;
                    i11 = ((api.a8.SharedFlow$t) o9).queueSize;
                    i12 = ((api.a8.SharedFlow$t) o9).bufferCapacity;
                    i12 = i12 - i4;
                    i4 = api.java.lang.Math.min(i11, i12);
                    block = 19; continue;
                case 18:
                    i4 = ((api.a8.SharedFlow$t) o9).queueSize;
                case 19:
                    o11 = api.b8.AbstractSharedFlow$b.a;
                    i12 = ((api.a8.SharedFlow$t) o9).queueSize;
                    l12 = (long) i12;
                    l12 = l12 + l7;
                    if (i4 <= 0) { block = 29; continue; }
                case 20:
                    o11 = new api.r6.Continuation$d[i4];
                    o14 = ((api.a8.SharedFlow$t) o9).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o14);
                    l5 = l7;
                    i15 = 0;
                    o15 = null;
                case 21:
                    i16 = Long.compare(l7, l12);
                    if (i16 >= 0) { block = 28; continue; }
                case 22:
                    o10 = api.a8.SharedFlow$u.c(o14, l7);
                    l17 = l2;
                    o2 = api.a8.SharedFlow$u.a;
                    if (o10 == o2) { block = 26; continue; }
                case 23:
                    o3 = "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter";
                    api.kotlin.jvm.internal.Intrinsics.d(o10, o3);
                    o10 = bridge.Runtime.cast(o10, api.a8.SharedFlow$a.class);
                    i3 = i15 + 1;
                    l19 = l12;
                    o12 = ((api.a8.SharedFlow$a) o10).k;
                    ((Object[]) o11)[i15] = o12;
                    api.a8.SharedFlow$u.d(o14, l7, o2);
                    o2 = ((api.a8.SharedFlow$a) o10).j;
                    api.a8.SharedFlow$u.d(o14, l5, o2);
                    l12 = 1L;
                    l5 = l5 + l12;
                    if (i3 >= i4) { block = 25; continue; }
                case 24:
                    i15 = i3;
                    block = 27; continue;
                case 25:
                    l7 = l5;
                    block = 30; continue;
                case 26:
                    l19 = l12;
                    l12 = 1L;
                case 27:
                    l7 = l7 + l12;
                    l2 = l17;
                    l12 = l19;
                    block = 21; continue;
                case 28:
                    l17 = l2;
                    l19 = l12;
                    block = 25; continue;
                case 29:
                    l17 = l2;
                    l19 = l12;
                case 30:
                    l0 = l7 - l0;
                    i0 = (int) l0;
                    i1 = ((api.b8.AbstractSharedFlow$a) self).getNCollectors();
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    l3 = l7;
                    block = 33; continue;
                case 32:
                    l3 = l17;
                case 33:
                    l1 = ((api.a8.SharedFlow$t) o9).replayIndex;
                    i5 = ((api.a8.SharedFlow$t) o9).replay;
                    i0 = api.java.lang.Math.min(i5, i0);
                    l5 = (long) i0;
                    l5 = l7 - l5;
                    l0 = api.java.lang.Math.max(l1, l5);
                    i2 = ((api.a8.SharedFlow$t) o9).bufferCapacity;
                    if (i2 != 0) { block = 37; continue; }
                case 34:
                    i2 = Long.compare(l0, l19);
                    if (i2 >= 0) { block = 37; continue; }
                case 35:
                    o2 = ((api.a8.SharedFlow$t) o9).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o2 = api.a8.SharedFlow$u.c(o2, l0);
                    o5 = api.a8.SharedFlow$u.a;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o5);
                    if (i2 == 0) { block = 37; continue; }
                case 36:
                    l5 = 1L;
                    l7 = l7 + l5;
                    l0 = l0 + l5;
                case 37:
                    l1 = l0;
                    l5 = l7;
                    o0 = self;
                    l7 = l19;
                    ((api.a8.SharedFlow$t) o0).S(l1, l3, l5, l7);
                    ((api.a8.SharedFlow$t) self).w();
                    i0 = java.lang.reflect.Array.getLength(o11);
                    i1 = 1;
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    i10 = i1;
                    block = 40; continue;
                case 39:
                    i10 = 0;
                    o10 = null;
                case 40:
                    i0 = i10 ^ 1;
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    o11 = ((api.a8.SharedFlow$t) o9).F(o11);
                case 42:
                    return o11;
            }
        }
    }

    /** U()J */
    public static long U(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.a8.SharedFlow$t) self).replayIndex;
                    l2 = ((api.a8.SharedFlow$t) self).minCollectorIndex;
                    i2 = Long.compare(l0, l2);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    ((api.a8.SharedFlow$t) self).minCollectorIndex = l0;
                case 2:
                    return l0;
            }
        }
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object value) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = api.b8.AbstractSharedFlow$b.a;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        iA1 = ((api.a8.SharedFlow$t) self).O(value);
                        i2 = 0;
                        o2 = null;
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.a8.SharedFlow$t) self).F(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA1 = i0;
                    block = 6; continue;
                case 4:
                    value = caughtError;
                    block = 12; continue;
                case 5:
                    iA1 = i2;
                case 6:
                    bridge.Runtime.unlock(self);
                    i3 = java.lang.reflect.Array.getLength(o1);
                case 7:
                    if (i2 >= i3) { block = 11; continue; }
                case 8:
                    o4 = ((Object[]) o1)[i2];
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o5 = api.m6.Result$o.e;
                    o5 = api.m6.Unit.a;
                    o5 = api.m6.Result$o.a(o5);
                    ((api.r6.Continuation$d) o4).resumeWith(o5);
                case 10:
                    i2 = i2 + i0;
                    block = 7; continue;
                case 11:
                    return iA1;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) value;
            }
        }
    }

    /** b(Lr6/g;ILZ7/a;)La8/e; */
    public static Object b(Object self, Object context, int capacity, Object onBufferOverflow) throws Throwable {
        context = api.a8.SharedFlow$u.e(self, context, capacity, onBufferOverflow);
        return context;
    }

    /** collect(La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.a8.SharedFlow$t.x(self, arg1, arg2);
        return arg1;
    }

    /** emit(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.a8.SharedFlow$t.C(self, arg1, arg2);
        return arg1;
    }

    /** f()Lb8/c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a8.SharedFlow$t) self).z();
        return o0;
    }

    /** g(I)[Lb8/c; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.a8.SharedFlow$t) self).A(arg1);
        return oA1;
    }

    /** u(La8/v;Lr6/d;)Ljava/lang/Object; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg2);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l1 = api.a8.SharedFlow$t.t(self, arg1);
                        l3 = 0L;
                        i1 = Long.compare(l1, l3);
                        if (i1 >= 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.a8.SharedFlow$v) arg1).b = o0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.m6.Result$o.e;
                        arg1 = api.m6.Unit.a;
                        arg1 = api.m6.Result$o.a(arg1);
                        ((api.r6.Continuation$d) o0).resumeWith(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    api.t6.DebugProbes.c(arg2);
                case 8:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(La8/t$a;)V */
    public static void v(Object self, Object emitter) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.a8.SharedFlow$a) emitter).i;
                        l2 = ((api.a8.SharedFlow$t) self).getHead();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.a8.SharedFlow$t) self).buffer;
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                        l1 = ((api.a8.SharedFlow$a) emitter).i;
                        o1 = api.a8.SharedFlow$u.c(o0, l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (o1 == emitter) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        l1 = ((api.a8.SharedFlow$a) emitter).i;
                        emitter = api.a8.SharedFlow$u.a;
                        api.a8.SharedFlow$u.d(o0, l1, emitter);
                        ((api.a8.SharedFlow$t) self).w();
                        emitter = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    emitter = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) emitter;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.a8.SharedFlow$t) self).bufferCapacity;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.a8.SharedFlow$t) self).queueSize;
                    i1 = 1;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.a8.SharedFlow$t) self).buffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 4:
                    i1 = ((api.a8.SharedFlow$t) self).queueSize;
                    if (i1 <= 0) { block = 7; continue; }
                case 5:
                    l1 = ((api.a8.SharedFlow$t) self).getHead();
                    i3 = ((api.a8.SharedFlow$t) self).getTotalSize();
                    l3 = (long) i3;
                    l1 = l1 + l3;
                    l3 = 1L;
                    l1 = l1 - l3;
                    o1 = api.a8.SharedFlow$u.c(o0, l1);
                    o2 = api.a8.SharedFlow$u.a;
                    if (o1 != o2) { block = 7; continue; }
                case 6:
                    i1 = ((api.a8.SharedFlow$t) self).queueSize;
                    i1 = i1 + -1;
                    ((api.a8.SharedFlow$t) self).queueSize = i1;
                    l1 = ((api.a8.SharedFlow$t) self).getHead();
                    i3 = ((api.a8.SharedFlow$t) self).getTotalSize();
                    l3 = (long) i3;
                    l1 = l1 + l3;
                    i3 = 0;
                    o3 = null;
                    api.a8.SharedFlow$u.d(o0, l1, o3);
                    block = 4; continue;
                case 7:
                    return;
            }
        }
    }

    /** y(J)V */
    public static void y(Object self, long newHead) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.b8.AbstractSharedFlow$a.c(self);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = api.b8.AbstractSharedFlow$a.d(self);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    if (o3 == null) { block = 8; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.a8.SharedFlow$v.class);
                    l4 = ((api.a8.SharedFlow$v) o3).a;
                    l6 = 0L;
                    i6 = Long.compare(l4, l6);
                    if (i6 < 0) { block = 8; continue; }
                case 6:
                    i4 = Long.compare(l4, newHead);
                    if (i4 >= 0) { block = 8; continue; }
                case 7:
                    ((api.a8.SharedFlow$v) o3).a = newHead;
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    ((api.a8.SharedFlow$t) self).minCollectorIndex = newHead;
                    return;
            }
        }
    }

    /** z()La8/v; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.a8.SharedFlow$v.$allocate();
        ((api.a8.SharedFlow$v) o0).$init();
        return o0;
    }
}
