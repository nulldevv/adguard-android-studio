package lowered.P8;

/** Builders.common.kt (P8.O) */
public final class Builders$O {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object l;
    public volatile int _decision;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P8.Builders$O.class;
        o1 = "_decision";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.P8.Builders$O.l = o0;
        return;
    }

    /** <init>(Lj7/g;Lj7/d;)V */
    public static void initialize(Object self, Object context, Object uCont) throws Throwable {
        ((api.U8.Scopes$B) self).$init(context, uCont);
        return;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.Builders$O.l;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Already resumed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o1 = api.P8.Builders$O.l;
                    i4 = 2;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).compareAndSet(self, i2, i4);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    return i3;
            }
        }
    }

    /** L0()Z */
    public static int L0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.Builders$O.l;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Already suspended";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o1 = api.P8.Builders$O.l;
                    i3 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).compareAndSet(self, i2, i3);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    return i3;
            }
        }
    }

    /** F0(Ljava/lang/Object;)V */
    public static void F0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.Builders$O) self).K0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U8.Scopes$B) self).k;
                    o0 = api.k7.b.c(o0);
                    o1 = ((api.U8.Scopes$B) self).k;
                    state = api.P8.CompletionState$A.a(state, o1);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    api.U8.DispatchedContinuation$k.c(o0, state, o2, i1, o2);
                    return;
            }
        }
    }

    /** J0()Ljava/lang/Object; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.Builders$O) self).L0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.k7.b.d();
                    return o0;
                case 2:
                    o0 = ((api.P8.JobSupport$u0) self).getState();
                    o0 = api.P8.JobSupport$v0.h(o0);
                    i1 = (o0 instanceof api.P8.CompletionState$w ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.P8.CompletionState$w.class);
                    o0 = ((api.P8.CompletionState$w) o0).a;
                    throw (Throwable) o0;
            }
        }
    }

    /** u(Ljava/lang/Object;)V */
    public static void u(Object self, Object state) throws Throwable {
        ((api.P8.Builders$O) self).F0(state);
        return;
    }
}
