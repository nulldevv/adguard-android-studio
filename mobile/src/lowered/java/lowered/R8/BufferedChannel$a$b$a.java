package lowered.R8;

/** BufferedChannel.kt (R8.b$a) */
public final class BufferedChannel$a$b$a {
    /** Ljava/lang/Object; */
    public Object receiveResult;
    /** LP8/m; */
    public Object continuation;
    /** LR8/b; */
    public Object j;

    /** <init>(LR8/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.R8.BufferedChannel$a$b$a) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.R8.BufferedChannel$c.m();
        ((api.R8.BufferedChannel$a$b$a) self).receiveResult = arg1;
        return;
    }

    /** c(LR8/b$a;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.R8.BufferedChannel$a$b$a) arg1).h();
        return;
    }

    /** d(LR8/b$a;LP8/m;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.R8.BufferedChannel$a$b$a) arg1).continuation = arg2;
        return;
    }

    /** e(LR8/b$a;Ljava/lang/Object;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.R8.BufferedChannel$a$b$a) arg1).receiveResult = arg2;
        return;
    }

    /** a(Lj7/d;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i9 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o0 = api.R8.b.h();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(o6);
                    o0 = bridge.Runtime.cast(o0, api.R8.BufferedChannel$j.class);
                case 1:
                    i1 = ((api.R8.b) o6).isClosedForReceive();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.R8.BufferedChannel$a$b$a) self).g();
                    arg1 = api.l7.b.a(iA1);
                    block = 16; continue;
                case 3:
                    o1 = api.R8.b.j();
                    l10 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(o6);
                    i1 = api.R8.BufferedChannel$c.b;
                    l2 = (long) i1;
                    l2 = l10 / l2;
                    l4 = (long) i1;
                    l4 = l10 % l4;
                    i9 = (int) l4;
                    l4 = ((api.U8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l4, l2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = api.R8.b.d(o6, l2, o0);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o8 = o1;
                    block = 8; continue;
                case 7:
                    o8 = o0;
                case 8:
                    i5 = 0;
                    o5 = null;
                    o0 = o6;
                    o1 = o8;
                    i2 = i9;
                    l3 = l10;
                    o0 = api.R8.b.v(o0, o1, i2, l3, o5);
                    o1 = api.R8.BufferedChannel$c.r();
                    if (o0 == o1) { block = 17; continue; }
                case 9:
                    o1 = api.R8.BufferedChannel$c.h();
                    if (o0 != o1) { block = 13; continue; }
                case 10:
                    l0 = ((api.R8.b) o6).getSendersCounter();
                    i0 = Long.compare(l10, l0);
                    if (i0 >= 0) { block = 12; continue; }
                case 11:
                    ((api.U8.ConcurrentLinkedList$e) o8).b();
                case 12:
                    o0 = o8;
                    block = 1; continue;
                case 13:
                    o1 = api.R8.BufferedChannel$c.s();
                    if (o0 != o1) { block = 15; continue; }
                case 14:
                    o7 = self;
                    o12 = arg1;
                    arg1 = ((api.R8.BufferedChannel$a$b$a) o7).f(o8, i9, l10, o12);
                    return arg1;
                case 15:
                    ((api.U8.ConcurrentLinkedList$e) o8).b();
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = o0;
                    iA1 = 1;
                    arg1 = api.l7.b.a(iA1);
                case 16:
                    return arg1;
                case 17:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "unreachable";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LU8/C;I)V */
    public static void b(Object self, Object segment, int index) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).continuation;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.CancellableContinuationImpl$m) o0).b(segment, index);
                case 2:
                    return;
            }
        }
    }

    /** f(LR8/j;IJLj7/d;)Ljava/lang/Object; */
    public static Object f(Object self, Object arg1, int arg2, long arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA2 = null, oA3 = null, oA4 = null;
        int i2 = 0, i8 = 0, i9 = 0, iA4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, lA2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o0 = api.k7.b.c(arg4);
                    o7 = api.P8.CancellableContinuation$o.b(o0);
                case 1:
                    try {
                        api.R8.BufferedChannel$a$b$a.d(self, o7);
                        o0 = o6;
                        o1 = arg1;
                        i2 = arg2;
                        l3 = arg3;
                        o5 = self;
                        o0 = api.R8.b.v(o0, o1, i2, l3, o5);
                        o1 = api.R8.BufferedChannel$c.r();
                        if (o0 != o1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.R8.b.s(o6, self, arg1, arg2);
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA2 = api.R8.BufferedChannel$c.h();
                        i8 = 1;
                        i9 = 0;
                        o9 = null;
                        if (o0 != oA2) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        l0 = ((api.R8.b) o6).getSendersCounter();
                        arg2 = Long.compare(arg3, l0);
                        if (arg2 >= 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.U8.ConcurrentLinkedList$e) arg1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = api.R8.b.h();
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) arg1).get(o6);
                        arg1 = bridge.Runtime.cast(arg1, api.R8.BufferedChannel$j.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.R8.b) o6).isClosedForReceive();
                        if (arg2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        api.R8.BufferedChannel$a$b$a.c(self);
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        oA2 = api.R8.b.j();
                        lA2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA2).getAndIncrement(o6);
                        iA4 = api.R8.BufferedChannel$c.b;
                        l0 = (long) iA4;
                        l0 = lA2 / l0;
                        l2 = (long) iA4;
                        l2 = lA2 % l2;
                        iA4 = (int) l2;
                        l2 = ((api.U8.ConcurrentLinkedList$C) arg1).j;
                        i2 = Long.compare(l2, l0);
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o0 = api.R8.b.d(o6, l0, arg1);
                        if (o0 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        arg1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        o0 = o6;
                        o1 = arg1;
                        i2 = iA4;
                        l3 = lA2;
                        o5 = self;
                        o0 = api.R8.b.v(o0, o1, i2, l3, o5);
                        o1 = api.R8.BufferedChannel$c.r();
                        if (o0 != o1) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        api.R8.b.s(o6, self, arg1, iA4);
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        oA4 = api.R8.BufferedChannel$c.h();
                        if (o0 != oA4) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        l0 = ((api.R8.b) o6).getSendersCounter();
                        arg2 = Long.compare(lA2, l0);
                        if (arg2 >= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        ((api.U8.ConcurrentLinkedList$e) arg1).b();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        oA2 = api.R8.BufferedChannel$c.s();
                        if (o0 == oA2) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        ((api.U8.ConcurrentLinkedList$e) arg1).b();
                        api.R8.BufferedChannel$a$b$a.e(self, o0);
                        api.R8.BufferedChannel$a$b$a.d(self, o9);
                        arg1 = api.l7.b.a(i8);
                        oA2 = ((api.R8.b) o6).onUndeliveredElement;
                        if (oA2 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        oA3 = ((api.P8.CancellableContinuationImpl$m) o7).getContext();
                        o9 = api.U8.OnUndeliveredElement$x.a(oA2, o0, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    try {
                        ((api.P8.CancellableContinuationImpl$m) o7).h(arg1, o9);
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 23:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        oA2 = "unexpected";
                        oA2 = ((api.java.lang.Object) oA2).$toString();
                        ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 24:
                    try {
                        ((api.U8.ConcurrentLinkedList$e) arg1).b();
                        api.R8.BufferedChannel$a$b$a.e(self, o0);
                        api.R8.BufferedChannel$a$b$a.d(self, o9);
                        arg1 = api.l7.b.a(i8);
                        oA2 = ((api.R8.b) o6).onUndeliveredElement;
                        if (oA2 == null) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 25:
                    try {
                        oA3 = ((api.P8.CancellableContinuationImpl$m) o7).getContext();
                        o9 = api.U8.OnUndeliveredElement$x.a(oA2, o0, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 26:
                    block = 22; continue;
                case 27:
                    arg1 = ((api.P8.CancellableContinuationImpl$m) o7).w();
                    oA2 = api.k7.b.d();
                    if (arg1 != oA2) { block = 29; continue; }
                case 28:
                    api.l7.DebugProbes.c(arg4);
                case 29:
                    return arg1;
                case 30:
                    ((api.P8.CancellableContinuationImpl$m) o7).I();
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R8.BufferedChannel$c.z();
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = o0;
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o0 = ((api.R8.b) o0).getCloseCause();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = api.U8.StackTraceRecovery.a(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).continuation;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.R8.BufferedChannel$a$b$a) self).continuation = o1;
                    o1 = api.R8.BufferedChannel$c.z();
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = o1;
                    o1 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o1 = ((api.R8.b) o1).getCloseCause();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.e7.Result$o.e;
                    o1 = api.java.lang.Boolean.FALSE;
                    o1 = api.e7.Result$o.a(o1);
                    ((api.j7.Continuation$d) o0).resumeWith(o1);
                    block = 3; continue;
                case 2:
                    o2 = api.e7.Result$o.e;
                    o1 = api.e7.Result$p.a(o1);
                    o1 = api.e7.Result$o.a(o1);
                    ((api.j7.Continuation$d) o0).resumeWith(o1);
                case 3:
                    return;
            }
        }
    }

    /** i(Ljava/lang/Object;)Z */
    public static int i(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).continuation;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.R8.BufferedChannel$a$b$a) self).continuation = o1;
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = element;
                    o2 = api.java.lang.Boolean.TRUE;
                    o3 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o3 = ((api.R8.b) o3).onUndeliveredElement;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.P8.CancellableContinuationImpl$m) o0).getContext();
                    o1 = api.U8.OnUndeliveredElement$x.a(o3, element, o1);
                case 2:
                    iA1 = api.R8.BufferedChannel$c.u(o0, o2, o1);
                    return iA1;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).continuation;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.R8.BufferedChannel$a$b$a) self).continuation = o1;
                    o1 = api.R8.BufferedChannel$c.z();
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = o1;
                    o1 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o1 = ((api.R8.b) o1).getCloseCause();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.e7.Result$o.e;
                    o1 = api.java.lang.Boolean.FALSE;
                    o1 = api.e7.Result$o.a(o1);
                    ((api.j7.Continuation$d) o0).resumeWith(o1);
                    block = 3; continue;
                case 2:
                    o2 = api.e7.Result$o.e;
                    o1 = api.e7.Result$p.a(o1);
                    o1 = api.e7.Result$o.a(o1);
                    ((api.j7.Continuation$d) o0).resumeWith(o1);
                case 3:
                    return;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).receiveResult;
                    o1 = api.R8.BufferedChannel$c.m();
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.R8.BufferedChannel$c.m();
                    ((api.R8.BufferedChannel$a$b$a) self).receiveResult = o1;
                    o1 = api.R8.BufferedChannel$c.z();
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.R8.BufferedChannel$a$b$a) self).j;
                    o0 = api.R8.b.f(o0);
                    o0 = api.U8.StackTraceRecovery.a(o0);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "`hasNext()` has not been invoked";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
