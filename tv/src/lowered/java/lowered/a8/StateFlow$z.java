package lowered.a8;

/** StateFlow.kt (a8.z) */
public final class StateFlow$z {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object a;
    /** Ljava/lang/Object; */
    public volatile Object _state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "_state";
        o2 = api.a8.StateFlow$z.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.a8.StateFlow$z.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.b8.AbstractSharedFlow$c) self).$init();
        return;
    }

    /** c()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.a8.StateFlow$z.a;
        return o0;
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.a8.StateFlow$x.class);
        iA1 = ((api.a8.StateFlow$z) self).d(arg1);
        return iA1;
    }

    /** b(Ljava/lang/Object;)[Lr6/d; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.a8.StateFlow$x.class);
        arg1 = ((api.a8.StateFlow$z) self).f(arg1);
        return arg1;
    }

    /** d(La8/x;)Z */
    public static int d(Object self, Object flow) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    flow = api.a8.StateFlow$z.a;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) flow).get(self);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    flow = null;
                    return iA1;
                case 2:
                    o0 = api.a8.StateFlow$y.b();
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) flow).set(self, o0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** e(Lr6/d;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg1);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = api.a8.StateFlow$z.c();
                    o2 = api.a8.StateFlow$y.b();
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o2, o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.m6.Result$o.e;
                    o1 = api.m6.Unit.a;
                    o1 = api.m6.Result$o.a(o1);
                    ((api.r6.Continuation$d) o0).resumeWith(o1);
                case 2:
                    o0 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    api.t6.DebugProbes.c(arg1);
                case 4:
                    arg1 = api.s6.b.d();
                    if (o0 != arg1) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** f(La8/x;)[Lr6/d; */
    public static Object f(Object self, Object flow) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        flow = api.a8.StateFlow$z.a;
        i0 = 0;
        o0 = null;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) flow).set(self, o0);
        flow = api.b8.AbstractSharedFlow$b.a;
        return flow;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a8.StateFlow$z.a;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o2 = api.a8.StateFlow$y.c();
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o2 = api.a8.StateFlow$y.b();
                    if (o1 != o2) { block = 8; continue; }
                case 6:
                    o2 = api.a8.StateFlow$z.a;
                    o3 = api.a8.StateFlow$y.c();
                    i1 = api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    if (i1 == 0) { block = 1; continue; }
                case 7:
                    return;
                case 8:
                    o2 = api.a8.StateFlow$z.a;
                    o3 = api.a8.StateFlow$y.b();
                    i2 = api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.X7.CancellableContinuationImpl$m.class);
                    o0 = api.m6.Result$o.e;
                    o0 = api.m6.Unit.a;
                    o0 = api.m6.Result$o.a(o0);
                    ((api.r6.Continuation$d) o1).resumeWith(o0);
                    return;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a8.StateFlow$z.a;
                    o1 = api.a8.StateFlow$y.b();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).getAndSet(self, o1);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = api.a8.StateFlow$y.c();
                    if (o0 != o1) { block = 2; continue; }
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
}
