package lowered.P8;

/** P8.O */
public final class O {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object l;
    public volatile int _decision;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P8.O.class;
        o1 = "_decision";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.P8.O.l = o0;
        return;
    }

    /** <init>(Lj7/g;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.U8.B) self).$init(arg1, arg2);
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
                    o0 = api.P8.O.l;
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
                    o1 = api.P8.O.l;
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
                    o0 = api.P8.O.l;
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
                    o1 = api.P8.O.l;
                    i3 = 1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).compareAndSet(self, i2, i3);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    return i3;
            }
        }
    }

    /** F0(Ljava/lang/Object;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P8.O) self).K0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U8.B) self).k;
                    o0 = api.k7.b.c(o0);
                    o1 = ((api.U8.B) self).k;
                    arg1 = api.P8.A.a(arg1, o1);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    api.U8.k.c(o0, arg1, o2, i1, o2);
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
                    i0 = ((api.P8.O) self).L0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.k7.b.d();
                    return o0;
                case 2:
                    o0 = ((api.P8.u0) self).S();
                    o0 = api.P8.v0.h(o0);
                    i1 = (o0 instanceof api.P8.w ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.P8.w.class);
                    o0 = ((api.P8.w) o0).a;
                    throw (Throwable) o0;
            }
        }
    }

    /** u(Ljava/lang/Object;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.P8.O) self).F0(arg1);
        return;
    }
}
