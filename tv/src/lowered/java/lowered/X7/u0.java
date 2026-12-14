package lowered.X7;

/** X7.u0 */
public final class u0 {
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
        o1 = api.X7.u0.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.u0.e = o0;
        o0 = "_parentHandle";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.u0.i = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.X7.v0.c();
                    block = 3; continue;
                case 2:
                    oA1 = api.X7.v0.d();
                case 3:
                    ((api.X7.u0) self)._state = oA1;
                    return;
            }
        }
    }

    /** q(LX7/u0;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.X7.u0) arg1).C();
        return arg1;
    }

    /** r(LX7/u0;LX7/u0$b;LX7/s;Ljava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.X7.u0) arg1).F(arg2, arg3, arg4);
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
                    arg1 = ((api.X7.u0) arg1).x0(arg2, arg3);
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
    public static int A(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.u0) self).a0();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    o2 = ((api.X7.u0) self).Q();
                    if (o2 == null) { block = 10; continue; }
                case 3:
                    o3 = api.X7.z0.e;
                    if (o2 != o3) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA1 = ((api.X7.r) o2).d(arg1);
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
    public static int A0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.u0.e;
                    o1 = api.X7.v0.g(arg2);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, arg1, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.X7.u0) self).l0(o0);
                    ((api.X7.u0) self).m0(arg2);
                    ((api.X7.u0) self).E(arg1, arg2);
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
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.u0$b ? 1 : 0);
                    o2 = "Job is still new or active: ";
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X7.u0$b.class);
                    o0 = ((api.X7.u0$b) o0).e();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.X7.K.a(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " is cancelling";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.X7.u0) self).x0(o0, o1);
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
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 6:
                    i1 = (o0 instanceof api.X7.w ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.X7.w.class);
                    o0 = ((api.X7.w) o0).a;
                    i1 = 1;
                    o0 = api.X7.u0.y0(self, o0, o2, i1, o2);
                    block = 9; continue;
                case 8:
                    o0 = api.X7.o0.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = api.X7.K.a(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = " has completed normally";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X7.o0) o0).$init(o1, o2, self);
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
    public static int B0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).P(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.X7.u0$b.$allocate();
                    ((api.X7.u0$b) o2).$init(o0, i1, arg2);
                    o3 = api.X7.u0.e;
                    iA1 = api.androidx.concurrent.futures.a.a(o3, self, arg1, o2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    ((api.X7.u0) self).j0(o0, arg2);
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
    public static Object C0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.i0 ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.v0.a();
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.X7.W ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = (arg1 instanceof api.X7.t0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = (arg1 instanceof api.X7.s ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = (arg2 instanceof api.X7.w ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.i0.class);
                    iA1 = ((api.X7.u0) self).A0(arg1, arg2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return arg2;
                case 8:
                    arg1 = api.X7.v0.b();
                    return arg1;
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.i0.class);
                    arg1 = ((api.X7.u0) self).D0(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** D(Ljava/lang/Throwable;)Z */
    public static int D(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = ((api.X7.u0) self).x(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.X7.u0) self).M();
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
    public static Object D0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).P(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.v0.b();
                    return arg1;
                case 2:
                    i1 = (arg1 instanceof api.X7.u0$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.X7.u0$b.class);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.X7.u0$b.$allocate();
                    ((api.X7.u0$b) o1).$init(o0, i3, o2);
                case 7:
                    o3 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o3).$init();
                    bridge.Runtime.lock(o1);
                case 8:
                    try {
                        i4 = ((api.X7.u0$b) o1).h();
                        if (i4 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        arg1 = api.X7.v0.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o1);
                    return arg1;
                case 11:
                    arg1 = caughtError;
                    block = 31; continue;
                case 12:
                    i4 = 1;
                case 13:
                    try {
                        ((api.X7.u0$b) o1).k(i4);
                        if (o1 == arg1) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o5 = api.X7.u0.e;
                        i5 = api.androidx.concurrent.futures.a.a(o5, self, arg1, o1);
                        if (i5 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        arg1 = api.X7.v0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o1);
                    return arg1;
                case 17:
                    try {
                        i5 = ((api.X7.u0$b) o1).g();
                        i6 = (arg2 instanceof api.X7.w ? 1 : 0);
                        if (i6 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        o6 = arg2;
                        o6 = bridge.Runtime.cast(o6, api.X7.w.class);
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
                        o6 = ((api.X7.w) o6).a;
                        ((api.X7.u0$b) o1).a(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.X7.u0$b) o1).e();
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
                        ((api.kotlin.jvm.internal.F) o3).e = o2;
                        o3 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    bridge.Runtime.unlock(o1);
                    if (o2 == null) { block = 27; continue; }
                case 26:
                    ((api.X7.u0) self).j0(o0, o2);
                case 27:
                    arg1 = ((api.X7.u0) self).I(arg1);
                    if (arg1 == null) { block = 30; continue; }
                case 28:
                    iA1 = ((api.X7.u0) self).E0(o1, arg1, arg2);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = api.X7.v0.b;
                    return arg1;
                case 30:
                    arg1 = ((api.X7.u0) self).H(o1, arg2);
                    return arg1;
                case 31:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E(LX7/i0;Ljava/lang/Object;)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).Q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.X7.U) o0).dispose();
                    o0 = api.X7.z0.e;
                    ((api.X7.u0) self).t0(o0);
                case 2:
                    i0 = (arg2 instanceof api.X7.w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.X7.w.class);
                    block = 5; continue;
                case 4:
                    arg2 = o1;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.X7.w) arg2).a;
                case 7:
                    iA2 = (arg1 instanceof api.X7.t0 ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    try {
                        arg2 = arg1;
                        arg2 = bridge.Runtime.cast(arg2, api.X7.t0.class);
                        ((api.X7.y) arg2).t(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 13; continue;
                case 10:
                    arg2 = caughtError;
                    o0 = api.X7.z.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " for ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.X7.z) o0).$init(arg1, arg2);
                    ((api.X7.u0) self).V(o0);
                    block = 13; continue;
                case 11:
                    arg1 = ((api.X7.i0) arg1).b();
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    ((api.X7.u0) self).k0(arg1, o1);
                case 13:
                    return;
            }
        }
    }

    /** E0(LX7/u0$b;LX7/s;Ljava/lang/Object;)Z */
    public static int E0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.s) arg2).l;
                    o3 = api.X7.u0$a.$allocate();
                    ((api.X7.u0$a) o3).$init(self, arg1, arg2, arg3);
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.X7.n0$a.d(o0, i1, i2, o3, i4, o5);
                    o1 = api.X7.z0.e;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg2 = ((api.X7.u0) self).i0(arg2);
                    if (arg2 != null) { block = 0; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** F(LX7/u0$b;LX7/s;Ljava/lang/Object;)V */
    public static void F(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.X7.u0) self).i0(arg2);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    iA2 = ((api.X7.u0) self).E0(arg1, arg2, arg3);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = ((api.X7.u0) self).H(arg1, arg3);
                    ((api.X7.u0) self).v(arg1);
                    return;
            }
        }
    }

    /** G(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Throwable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    arg1 = api.X7.o0.$allocate();
                    o0 = api.X7.u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.X7.o0) arg1).$init(o0, o1, self);
                    block = 6; continue;
                case 5:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.ParentJob";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.X7.B0.class);
                    arg1 = ((api.X7.B0) arg1).g0();
                case 6:
                    return arg1;
            }
        }
    }

    /** H(LX7/u0$b;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object H(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.X7.w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.X7.w.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.X7.w) o0).a;
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    bridge.Runtime.lock(arg1);
                case 7:
                    try {
                        i2 = ((api.X7.u0$b) arg1).g();
                        o3 = ((api.X7.u0$b) arg1).j(o0);
                        o4 = ((api.X7.u0) self).L(arg1, o3);
                        if (o4 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.X7.u0) self).t(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = caughtError;
                    block = 23; continue;
                case 11:
                    bridge.Runtime.unlock(arg1);
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    if (o4 != o0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg2 = api.X7.w.$allocate();
                    i0 = 0;
                    o0 = null;
                    i3 = 2;
                    ((api.X7.w) arg2).$init(o4, i0, i3, o1);
                case 16:
                    if (o4 == null) { block = 20; continue; }
                case 17:
                    i0 = ((api.X7.u0) self).A(o4);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    i0 = ((api.X7.u0) self).U(o4);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally";
                    api.kotlin.jvm.internal.p.d(arg2, o0);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.X7.w.class);
                    ((api.X7.w) o0).b();
                case 20:
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    ((api.X7.u0) self).l0(o4);
                case 22:
                    ((api.X7.u0) self).m0(arg2);
                    o0 = api.X7.u0.e;
                    o1 = api.X7.v0.g(arg2);
                    api.androidx.concurrent.futures.a.a(o0, self, arg1, o1);
                    ((api.X7.u0) self).E(arg1, arg2);
                    return arg2;
                case 23:
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** I(LX7/i0;)LX7/s; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.s ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.X7.s.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.X7.i0) arg1).b();
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.X7.u0) self).i0(arg1);
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    return o1;
            }
        }
    }

    /** K(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.w.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.X7.w) arg1).a;
                case 5:
                    return o1;
            }
        }
    }

    /** L(LX7/u0$b;Ljava/util/List;)Ljava/lang/Throwable; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.X7.u0$b) arg1).g();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.X7.o0.$allocate();
                    arg2 = api.X7.u0.q(self);
                    ((api.X7.o0) arg1).$init(arg2, o1, self);
                    return arg1;
                case 3:
                    return o1;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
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
                    arg1 = null;
                    arg1 = ((api.java.util.List) arg2).get(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    return arg1;
            }
        }
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** P(LX7/i0;)LX7/y0; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.i0) arg1).b();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = (arg1 instanceof api.X7.W ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.X7.y0.$allocate();
                    ((api.X7.y0) o0).$init();
                    block = 6; continue;
                case 3:
                    i0 = (arg1 instanceof api.X7.t0 ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.t0.class);
                    ((api.X7.u0) self).q0(arg1);
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "State should have list: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    return o0;
            }
        }
    }

    /** Q()LX7/r; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.u0.i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.X7.r.class);
        return o0;
    }

    /** R()Ljava/lang/Object; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.u0.e;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.c8.y ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.c8.y.class);
                    ((api.c8.y) o1).a(self);
                    block = 1; continue;
            }
        }
    }

    /** T(Lkotlin/jvm/functions/Function1;)LX7/U; */
    public static Object T(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        arg1 = ((api.X7.u0) self).u(i0, i1, arg1);
        return arg1;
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
    public static void X(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.z0.e;
                    ((api.X7.u0) self).t0(arg1);
                    return;
                case 2:
                    ((api.X7.n0) arg1).start();
                    arg1 = ((api.X7.n0) arg1).o0(self);
                    ((api.X7.u0) self).t0(arg1);
                    i0 = ((api.X7.u0) self).Z();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.X7.U) arg1).dispose();
                    arg1 = api.X7.z0.e;
                    ((api.X7.u0) self).t0(arg1);
                case 4:
                    return;
            }
        }
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.w ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = (o0 instanceof api.X7.u0$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.X7.u0$b.class);
                    i0 = ((api.X7.u0$b) o0).g();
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
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X7.u0) self).R();
        i0 = (o0 instanceof api.X7.i0 ? 1 : 0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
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
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.X7.u0) self).u0(o0);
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
                    o0 = api.X7.m.$allocate();
                    o1 = api.s6.b.c(arg1);
                    i2 = 1;
                    ((api.X7.m) o0).$init(o1, i2);
                    ((api.X7.m) o0).z();
                    o1 = api.X7.C0.$allocate();
                    ((api.X7.C0) o1).$init(o0);
                    o1 = ((api.X7.u0) self).T(o1);
                    api.X7.o.a(o0, o1);
                    o0 = ((api.X7.m) o0).w();
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    api.t6.h.c(arg1);
                case 2:
                    arg1 = api.s6.b.d();
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.m6.E.a;
                    return arg1;
            }
        }
    }

    /** d0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d0(Object self, Object arg1) throws Throwable {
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
                    o2 = ((api.X7.u0) self).R();
                    i3 = (o2 instanceof api.X7.u0$b ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.X7.u0$b.class);
                        i3 = ((api.X7.u0$b) o3).i();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.X7.v0.f();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o2);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.X7.u0$b.class);
                        i3 = ((api.X7.u0$b) o3).g();
                        if (arg1 != null) { block = 9; continue; }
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
                        o1 = ((api.X7.u0) self).G(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        arg1 = o2;
                        arg1 = bridge.Runtime.cast(arg1, api.X7.u0$b.class);
                        ((api.X7.u0$b) arg1).a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        arg1 = o2;
                        arg1 = bridge.Runtime.cast(arg1, api.X7.u0$b.class);
                        arg1 = ((api.X7.u0$b) arg1).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    i1 = i3 ^ 1;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o0 = arg1;
                case 15:
                    bridge.Runtime.unlock(o2);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.X7.u0$b.class);
                    arg1 = ((api.X7.u0$b) o2).b();
                    ((api.X7.u0) self).j0(arg1, o0);
                case 17:
                    arg1 = api.X7.v0.a();
                    return arg1;
                case 18:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) arg1;
                case 19:
                    i3 = (o2 instanceof api.X7.i0 ? 1 : 0);
                    if (i3 == 0) { block = 29; continue; }
                case 20:
                    if (o1 != null) { block = 22; continue; }
                case 21:
                    o1 = ((api.X7.u0) self).G(arg1);
                case 22:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.X7.i0.class);
                    i4 = ((api.X7.i0) o3).f();
                    if (i4 == 0) { block = 25; continue; }
                case 23:
                    i2 = ((api.X7.u0) self).B0(o3, o1);
                    if (i2 == 0) { block = 1; continue; }
                case 24:
                    arg1 = api.X7.v0.a();
                    return arg1;
                case 25:
                    o3 = api.X7.w.$allocate();
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    ((api.X7.w) o3).$init(o1, i4, i5, o0);
                    o3 = ((api.X7.u0) self).C0(o2, o3);
                    o4 = api.X7.v0.a();
                    if (o3 == o4) { block = 28; continue; }
                case 26:
                    o2 = api.X7.v0.b();
                    if (o3 == o2) { block = 1; continue; }
                case 27:
                    return o3;
                case 28:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot happen in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 29:
                    arg1 = api.X7.v0.f();
                    return arg1;
            }
        }
    }

    /** e0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).R();
                    o0 = ((api.X7.u0) self).C0(o0, arg1);
                    o1 = api.X7.v0.a();
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.X7.v0.b();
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
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.X7.u0) self).K(arg1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X7.i0.class);
                    i0 = ((api.X7.i0) o0).f();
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
    public static Object f0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    arg2 = (arg1 instanceof api.X7.p0 ? 1 : 0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.X7.p0.class);
                case 3:
                    if (o0 != null) { block = 10; continue; }
                case 4:
                    o0 = api.X7.l0.$allocate();
                    ((api.X7.l0) o0).$init(arg1);
                    block = 10; continue;
                case 5:
                    arg2 = (arg1 instanceof api.X7.t0 ? 1 : 0);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.X7.t0.class);
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.X7.m0.$allocate();
                    ((api.X7.m0) o0).$init(arg1);
                case 10:
                    ((api.X7.t0) o0).v(self);
                    return o0;
            }
        }
    }

    /** fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object fold(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.X7.n0$a.b(self, arg1, arg2);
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
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.u0$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.u0$b.class);
                    o1 = ((api.X7.u0$b) o1).e();
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.X7.w ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.w.class);
                    o1 = ((api.X7.w) o1).a;
                    block = 6; continue;
                case 4:
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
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
                    o2 = api.X7.o0.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Parent job is ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o0 = ((api.X7.u0) self).w0(o0);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.X7.o0) o2).$init(o0, o1, self);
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
        arg1 = api.X7.n0$a.c(self, arg1);
        return arg1;
    }

    /** getKey()Lr6/g$c; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.n0.d;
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
                    o0 = ((api.X7.u0) self).Q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.X7.r) o0).getParent();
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
        o0 = api.X7.K.a(self);
        return o0;
    }

    /** i(Ljava/util/concurrent/CancellationException;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.X7.o0.$allocate();
                    o0 = api.X7.u0.q(self);
                    i1 = 0;
                    o1 = null;
                    ((api.X7.o0) arg1).$init(o0, o1, self);
                case 2:
                    ((api.X7.u0) self).y(arg1);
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
                    i0 = ((api.c8.q) arg1).o();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.c8.q) arg1).n();
                    block = 0; continue;
                case 2:
                    arg1 = ((api.c8.q) arg1).l();
                    i0 = ((api.c8.q) arg1).o();
                    if (i0 != 0) { block = 2; continue; }
                case 3:
                    i0 = (arg1 instanceof api.X7.s ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.s.class);
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.X7.y0 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j0(LX7/y0;Ljava/lang/Throwable;)V */
    public static void j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X7.u0) self).l0(arg2);
                    o0 = ((api.c8.q) arg1).k();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.c8.q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.X7.p0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.X7.t0.class);
                case 4:
                    try {
                        ((api.X7.y) o2).t(arg2);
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
                    api.m6.a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.X7.z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.X7.z) o1).$init(o2, o3);
                    o2 = api.m6.E.a;
                case 9:
                    o0 = ((api.c8.q) o0).l();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.X7.u0) self).V(o1);
                case 12:
                    ((api.X7.u0) self).A(arg2);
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
                    o0 = ((api.c8.q) arg1).k();
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.c8.q.class);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (i2 != 0) { block = 10; continue; }
                case 2:
                    i2 = (o0 instanceof api.X7.t0 ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.X7.t0.class);
                case 4:
                    try {
                        ((api.X7.y) o2).t(arg2);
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
                    api.m6.a.a(o1, o3);
                    block = 9; continue;
                case 8:
                    o1 = api.X7.z.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Exception in completion handler ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " for ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(self);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.X7.z) o1).$init(o2, o3);
                    o2 = api.m6.E.a;
                case 9:
                    o0 = ((api.c8.q) o0).l();
                    block = 1; continue;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.X7.u0) self).V(o1);
                case 12:
                    return;
            }
        }
    }

    /** l0(Ljava/lang/Throwable;)V */
    public static void l0(Object self, Object arg1) throws Throwable {
        return;
    }

    /** m0(Ljava/lang/Object;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        return;
    }

    /** minusKey(Lr6/g$c;)Lr6/g; */
    public static Object minusKey(Object self, Object arg1) throws Throwable {
        arg1 = api.X7.n0$a.e(self, arg1);
        return arg1;
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        return;
    }

    /** o(LX7/B0;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.X7.u0) self).x(arg1);
        return;
    }

    /** o0(LX7/t;)LX7/r; */
    public static Object o0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o3 = api.X7.s.$allocate();
        ((api.X7.s) o3).$init(arg1);
        i4 = 2;
        i5 = 0;
        o5 = null;
        i1 = 1;
        i2 = 0;
        o2 = null;
        o0 = self;
        arg1 = api.X7.n0$a.d(o0, i1, i2, o3, i4, o5);
        o0 = "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle";
        api.kotlin.jvm.internal.p.d(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.X7.r.class);
        return arg1;
    }

    /** p0(LX7/W;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.y0.$allocate();
                    ((api.X7.y0) o0).$init();
                    i1 = ((api.X7.W) arg1).f();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.X7.h0.$allocate();
                    ((api.X7.h0) o1).$init(o0);
                    o0 = o1;
                case 3:
                    o1 = api.X7.u0.e;
                    api.androidx.concurrent.futures.a.a(o1, self, arg1, o0);
                    return;
            }
        }
    }

    /** plus(Lr6/g;)Lr6/g; */
    public static Object plus(Object self, Object arg1) throws Throwable {
        arg1 = api.X7.n0$a.f(self, arg1);
        return arg1;
    }

    /** q0(LX7/t0;)V */
    public static void q0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.X7.y0.$allocate();
        ((api.X7.y0) o0).$init();
        ((api.c8.q) arg1).e(o0);
        o0 = ((api.c8.q) arg1).l();
        o1 = api.X7.u0.e;
        api.androidx.concurrent.futures.a.a(o1, self, arg1, o0);
        return;
    }

    /** r0(LX7/t0;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.t0 ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.X7.u0.e;
                    o2 = api.X7.v0.c();
                    i0 = api.androidx.concurrent.futures.a.a(o1, self, o0, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return;
                case 5:
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.X7.i0.class);
                    o0 = ((api.X7.i0) o0).b();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.c8.q) arg1).p();
                case 8:
                    return;
            }
        }
    }

    /** s(Ljava/lang/Object;LX7/y0;LX7/t0;)Z */
    public static int s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.u0$c.$allocate();
                    ((api.X7.u0$c) o0).$init(arg3, self, arg1);
                case 1:
                    arg1 = ((api.c8.q) arg2).n();
                    iA1 = ((api.c8.q) arg1).s(arg3, arg2, o0);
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
                    i0 = ((api.X7.u0) self).b0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.r6.d) arg1).getContext();
                    api.X7.r0.f(arg1);
                    arg1 = api.m6.E.a;
                    return arg1;
                case 2:
                    arg1 = ((api.X7.u0) self).c0(arg1);
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.m6.E.a;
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
                    o0 = ((api.X7.u0) self).R();
                    i0 = ((api.X7.u0) self).u0(o0);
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
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.List) arg2).size();
                    o1 = api.java.util.IdentityHashMap.$allocate();
                    ((api.java.util.IdentityHashMap) o1).$init(i0);
                    o0 = api.java.util.Collections.newSetFromMap(o1);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Throwable.class);
                    if (o1 == arg1) { block = 3; continue; }
                case 5:
                    if (o1 == arg1) { block = 3; continue; }
                case 6:
                    i2 = (o1 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 7:
                    i2 = ((api.java.util.Set) o0).add(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 8:
                    api.m6.a.a(arg1, o1);
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** t0(LX7/r;)V */
    public static void t0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X7.u0.i;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.X7.u0) self).z0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = api.X7.K.b(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(ZZLkotlin/jvm/functions/Function1;)LX7/U; */
    public static Object u(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).f0(arg3, arg1);
                case 1:
                    o1 = ((api.X7.u0) self).R();
                    i2 = (o1 instanceof api.X7.W ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X7.W.class);
                    i3 = ((api.X7.W) o2).f();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o2 = api.X7.u0.e;
                    i1 = api.androidx.concurrent.futures.a.a(o2, self, o1, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return o0;
                case 5:
                    ((api.X7.u0) self).p0(o2);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.X7.i0 ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 32; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.X7.i0.class);
                    o2 = ((api.X7.i0) o2).b();
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode";
                    api.kotlin.jvm.internal.p.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.X7.t0.class);
                    ((api.X7.u0) self).q0(o1);
                    block = 1; continue;
                case 9:
                    o4 = api.X7.z0.e;
                    if (arg1 == 0) { block = 26; continue; }
                case 10:
                    i5 = (o1 instanceof api.X7.u0$b ? 1 : 0);
                    if (i5 == 0) { block = 26; continue; }
                case 11:
                    bridge.Runtime.lock(o1);
                case 12:
                    try {
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.X7.u0$b.class);
                        o3 = ((api.X7.u0$b) o3).e();
                        if (o3 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    try {
                        i5 = (arg3 instanceof api.X7.s ? 1 : 0);
                        if (i5 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 14:
                    try {
                        o5 = o1;
                        o5 = bridge.Runtime.cast(o5, api.X7.u0$b.class);
                        i5 = ((api.X7.u0$b) o5).h();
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
                        i4 = ((api.X7.u0) self).s(o1, o2, o0);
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
                        o5 = api.m6.E.a;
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
                    if (arg2 == 0) { block = 29; continue; }
                case 28:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(o3);
                case 29:
                    return o4;
                case 30:
                    i1 = ((api.X7.u0) self).s(o1, o2, o0);
                    if (i1 == 0) { block = 1; continue; }
                case 31:
                    return o0;
                case 32:
                    if (arg2 == 0) { block = 39; continue; }
                case 33:
                    arg1 = (o1 instanceof api.X7.w ? 1 : 0);
                    if (arg1 == 0) { block = 35; continue; }
                case 34:
                    o1 = bridge.Runtime.cast(o1, api.X7.w.class);
                    block = 36; continue;
                case 35:
                    o1 = o3;
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    o3 = ((api.X7.w) o1).a;
                case 38:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(o3);
                case 39:
                    oA1 = api.X7.z0.e;
                    return oA1;
            }
        }
    }

    /** u0(Ljava/lang/Object;)I */
    public static int u0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.W ? 1 : 0);
                    i1 = 1;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.X7.W.class);
                    i0 = ((api.X7.W) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    o0 = api.X7.u0.e;
                    o3 = api.X7.v0.c();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, arg1, o3);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    ((api.X7.u0) self).n0();
                    return i1;
                case 6:
                    i0 = (arg1 instanceof api.X7.h0 ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = api.X7.u0.e;
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.X7.h0.class);
                    o3 = ((api.X7.h0) o3).b();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, arg1, o3);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    ((api.X7.u0) self).n0();
                    return i1;
                case 10:
                    return i3;
            }
        }
    }

    /** v(Ljava/lang/Object;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        return;
    }

    /** w(Ljava/lang/Throwable;)Z */
    public static int w(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.X7.u0) self).x(arg1);
        return iA1;
    }

    /** w0(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object w0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.u0$b ? 1 : 0);
                    o1 = "Active";
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.u0$b.class);
                    i0 = ((api.X7.u0$b) arg1).g();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = "Cancelling";
                    block = 12; continue;
                case 3:
                    iA1 = ((api.X7.u0$b) arg1).h();
                    if (iA1 == 0) { block = 12; continue; }
                case 4:
                    o1 = "Completing";
                    block = 12; continue;
                case 5:
                    i0 = (arg1 instanceof api.X7.i0 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.i0.class);
                    iA1 = ((api.X7.i0) arg1).f();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o1 = "New";
                    block = 12; continue;
                case 9:
                    iA1 = (arg1 instanceof api.X7.w ? 1 : 0);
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
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.v0.a();
                    i1 = ((api.X7.u0) self).O();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.u0) self).z(arg1);
                    o1 = api.X7.v0.b;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o1 = api.X7.v0.a();
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.X7.u0) self).d0(arg1);
                case 5:
                    arg1 = api.X7.v0.a();
                    if (o0 != arg1) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = api.X7.v0.b;
                    if (o0 != arg1) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    arg1 = api.X7.v0.f();
                    if (o0 != arg1) { block = 11; continue; }
                case 10:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 11:
                    ((api.X7.u0) self).v(o0);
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
                    o0 = api.X7.o0.$allocate();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.X7.u0.q(self);
                case 6:
                    ((api.X7.o0) o0).$init(arg2, arg1, self);
                case 7:
                    return o0;
            }
        }
    }

    /** y(Ljava/lang/Throwable;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.X7.u0) self).x(arg1);
        return;
    }

    /** z(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.u0) self).R();
                    i1 = (o0 instanceof api.X7.i0 ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = (o0 instanceof api.X7.u0$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.u0$b.class);
                    i1 = ((api.X7.u0$b) o1).h();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = api.X7.w.$allocate();
                    o2 = ((api.X7.u0) self).G(arg1);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    ((api.X7.w) o1).$init(o2, i5, i3, o4);
                    o0 = ((api.X7.u0) self).C0(o0, o1);
                    o1 = api.X7.v0.b();
                    if (o0 == o1) { block = 0; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.X7.v0.a();
                    return arg1;
            }
        }
    }

    /** z0()Ljava/lang/String; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.X7.u0) self).h0();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 123;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.X7.u0) self).R();
        o1 = ((api.X7.u0) self).w0(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
