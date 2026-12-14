package lowered.W8;

/** W8.a$c */
public final class a$c {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object p;
    /** LW8/n; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    public volatile int indexInArray;
    /** LW8/a$d; */
    public Object j;
    public long k;
    public long l;
    public int m;
    public boolean n;
    /** Ljava/lang/Object; */
    public volatile Object nextParkedWorker;
    /** LW8/a; */
    public Object o;
    public volatile int workerCtl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W8.a$c.class;
        o1 = "workerCtl";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.W8.a$c.p = o0;
        return;
    }

    /** <init>(LW8/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W8.a$c) self).o = arg1;
        ((api.java.lang.Thread) self).$init();
        iA1 = 1;
        ((api.java.lang.Thread) self).setDaemon(iA1);
        arg1 = api.W8.n.$allocate();
        ((api.W8.n) arg1).$init();
        ((api.W8.a$c) self).e = arg1;
        arg1 = api.kotlin.jvm.internal.G.$allocate();
        ((api.kotlin.jvm.internal.G) arg1).$init();
        ((api.W8.a$c) self).i = arg1;
        arg1 = api.W8.a$d.DORMANT;
        ((api.W8.a$c) self).j = arg1;
        arg1 = api.W8.a.s;
        ((api.W8.a$c) self).nextParkedWorker = arg1;
        arg1 = api.x7.c.e;
        iA1 = ((api.x7.c$a) arg1).c();
        ((api.W8.a$c) self).m = iA1;
        return;
    }

    /** <init>(LW8/a;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.W8.a$c) self).$init(arg1);
        ((api.W8.a$c) self).q(arg2);
        return;
    }

    /** a(LW8/a$c;)LW8/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.W8.a$c) arg1).o;
        return arg1;
    }

    /** j()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object j() throws Throwable {
        Object o0 = null;
        o0 = api.W8.a$c.p;
        return o0;
    }

    /** b(I)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.W8.a$c) self).o;
                    o0 = api.W8.a.f();
                    l1 = -2097152L;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).addAndGet(oA1, l1);
                    oA1 = ((api.W8.a$c) self).j;
                    o0 = api.W8.a$d.TERMINATED;
                    if (oA1 == o0) { block = 4; continue; }
                case 3:
                    oA1 = api.W8.a$d.DORMANT;
                    ((api.W8.a$c) self).j = oA1;
                case 4:
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.W8.a$d.BLOCKING;
                    arg1 = ((api.W8.a$c) self).u(oA1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.W8.a$c) self).o;
                    ((api.W8.a) oA1).x0();
                case 4:
                    return;
            }
        }
    }

    /** d(LW8/h;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.W8.h) arg1).i;
        i0 = ((api.W8.i) o0).b();
        ((api.W8.a$c) self).k(i0);
        ((api.W8.a$c) self).c(i0);
        o1 = ((api.W8.a$c) self).o;
        ((api.W8.a) o1).l0(arg1);
        ((api.W8.a$c) self).b(i0);
        return;
    }

    /** e(Z)LW8/h; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 12; continue; }
                case 1:
                    oA1 = ((api.W8.a$c) self).o;
                    arg1 = ((api.W8.a) oA1).e;
                    arg1 = arg1 * 2;
                    arg1 = ((api.W8.a$c) self).m(arg1);
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.W8.a$c) self).o();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.W8.a$c) self).e;
                    o0 = ((api.W8.n) o0).g();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    if (arg1 != 0) { block = 14; continue; }
                case 10:
                    oA1 = ((api.W8.a$c) self).o();
                    if (oA1 == null) { block = 14; continue; }
                case 11:
                    return oA1;
                case 12:
                    oA1 = ((api.W8.a$c) self).o();
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    return oA1;
                case 14:
                    arg1 = 3;
                    oA1 = ((api.W8.a$c) self).v(arg1);
                    return oA1;
            }
        }
    }

    /** f()LW8/h; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.a$c) self).e;
                    o0 = ((api.W8.n) o0).h();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W8.a$c) self).o;
                    o0 = ((api.W8.a) o0).m;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.h.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    o0 = ((api.W8.a$c) self).v(i0);
                case 3:
                    return o0;
            }
        }
    }

    /** g(Z)LW8/h; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.a$c) self).s();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.W8.a$c) self).e(arg1);
                    return oA1;
                case 2:
                    oA1 = ((api.W8.a$c) self).f();
                    return oA1;
            }
        }
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.W8.a$c) self).indexInArray;
        return i0;
    }

    /** i()Ljava/lang/Object; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W8.a$c) self).nextParkedWorker;
        return o0;
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    ((api.W8.a$c) self).k = l0;
                    oA1 = ((api.W8.a$c) self).j;
                    o0 = api.W8.a$d.PARKING;
                    if (oA1 != o0) { block = 2; continue; }
                case 1:
                    oA1 = api.W8.a$d.BLOCKING;
                    ((api.W8.a$c) self).j = oA1;
                case 2:
                    return;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.a$c) self).nextParkedWorker;
                    o1 = api.W8.a.s;
                    if (o0 == o1) { block = 2; continue; }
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

    /** m(I)I */
    public static int m(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.a$c) self).m;
                    i1 = i0 << 13;
                    i0 = i0 ^ i1;
                    i1 = i0 >> 17;
                    i0 = i0 ^ i1;
                    i1 = i0 << 5;
                    i0 = i0 ^ i1;
                    ((api.W8.a$c) self).m = i0;
                    i1 = arg1 + -1;
                    i2 = i1 & arg1;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = i0 & i1;
                    return arg1;
                case 2:
                    i1 = 0x7fffffff;
                    i0 = i0 & i1;
                    i0 = i0 % arg1;
                    return i0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.W8.a$c) self).k;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = api.java.lang.System.nanoTime();
                    o4 = ((api.W8.a$c) self).o;
                    l4 = ((api.W8.a) o4).j;
                    l0 = l0 + l4;
                    ((api.W8.a$c) self).k = l0;
                case 2:
                    o0 = ((api.W8.a$c) self).o;
                    l0 = ((api.W8.a) o0).j;
                    api.java.util.concurrent.locks.LockSupport.parkNanos(l0);
                    l0 = api.java.lang.System.nanoTime();
                    l4 = ((api.W8.a$c) self).k;
                    l0 = l0 - l4;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    ((api.W8.a$c) self).k = l2;
                    ((api.W8.a$c) self).w();
                case 4:
                    return;
            }
        }
    }

    /** o()LW8/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i0 = ((api.W8.a$c) self).m(i0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.W8.a$c) self).o;
                    o0 = ((api.W8.a) o0).l;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.h.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.W8.a$c) self).o;
                    o0 = ((api.W8.a) o0).m;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.h.class);
                    return o0;
                case 4:
                    o0 = ((api.W8.a$c) self).o;
                    o0 = ((api.W8.a) o0).m;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.h.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = ((api.W8.a$c) self).o;
                    o0 = ((api.W8.a) o0).l;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.h.class);
                    return o0;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = i0;
                case 2:
                    o2 = ((api.W8.a$c) self).o;
                    i2 = ((api.W8.a) o2).isTerminated();
                    if (i2 != 0) { block = 11; continue; }
                case 3:
                    o2 = ((api.W8.a$c) self).j;
                    o3 = api.W8.a$d.TERMINATED;
                    if (o2 == o3) { block = 11; continue; }
                case 4:
                    i2 = ((api.W8.a$c) self).n;
                    o2 = ((api.W8.a$c) self).g(i2);
                    l3 = 0L;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.W8.a$c) self).l = l3;
                    ((api.W8.a$c) self).d(o2);
                    block = 1; continue;
                case 6:
                    ((api.W8.a$c) self).n = i0;
                    l5 = ((api.W8.a$c) self).l;
                    i2 = Long.compare(l5, l3);
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                    block = 2; continue;
                case 9:
                    o1 = api.W8.a$d.PARKING;
                    ((api.W8.a$c) self).u(o1);
                    api.java.lang.Thread.interrupted();
                    l1 = ((api.W8.a$c) self).l;
                    api.java.util.concurrent.locks.LockSupport.parkNanos(l1);
                    ((api.W8.a$c) self).l = l3;
                    block = 1; continue;
                case 10:
                    ((api.W8.a$c) self).t();
                    block = 2; continue;
                case 11:
                    o0 = api.W8.a$d.TERMINATED;
                    ((api.W8.a$c) self).u(o0);
                    return;
            }
        }
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.W8.a$c) self).o;
                    o1 = ((api.W8.a) o1).k;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "-worker-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "TERMINATED";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.String.valueOf(arg1);
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.Thread) self).setName(o0);
                    ((api.W8.a$c) self).indexInArray = arg1;
                    return;
            }
        }
    }

    /** r(Ljava/lang/Object;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.W8.a$c) self).nextParkedWorker = arg1;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        ((api.W8.a$c) self).p();
        return;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.a$c) self).j;
                    o1 = api.W8.a$d.CPU_ACQUIRED;
                    i2 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = ((api.W8.a$c) self).o;
                    o1 = api.W8.a.f();
                case 3:
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(o0);
                    l3 = 9223367638808264704L;
                    l3 = l3 & l5;
                    i7 = 42;
                    l3 = l3 >> i7;
                    i3 = (int) l3;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    block = 7; continue;
                case 5:
                    l3 = 4398046511104L;
                    l7 = l5 - l3;
                    o3 = api.W8.a.f();
                    o4 = o0;
                    i3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).compareAndSet(o4, l5, l7);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o0 = api.W8.a$d.CPU_ACQUIRED;
                    ((api.W8.a$c) self).j = o0;
                case 7:
                    return i2;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.a$c) self).l();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.W8.a$c) self).o;
                    ((api.W8.a) o0).X(self);
                    return;
                case 2:
                    o0 = api.W8.a$c.p;
                    i1 = -1;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).set(self, i1);
                case 3:
                    i0 = ((api.W8.a$c) self).l();
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = api.W8.a$c.p;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    if (i0 != i1) { block = 9; continue; }
                case 5:
                    o0 = ((api.W8.a$c) self).o;
                    i0 = ((api.W8.a) o0).isTerminated();
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.W8.a$c) self).j;
                    o2 = api.W8.a$d.TERMINATED;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = api.W8.a$d.PARKING;
                    ((api.W8.a$c) self).u(o0);
                    api.java.lang.Thread.interrupted();
                    ((api.W8.a$c) self).n();
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** u(LW8/a$d;)Z */
    public static int u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.a$c) self).j;
                    o1 = api.W8.a$d.CPU_ACQUIRED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.W8.a$c) self).o;
                    o3 = api.W8.a.f();
                    l4 = 4398046511104L;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).addAndGet(o2, l4);
                case 5:
                    if (o0 == arg1) { block = 7; continue; }
                case 6:
                    ((api.W8.a$c) self).j = arg1;
                case 7:
                    return i1;
            }
        }
    }

    /** v(I)LW8/h; */
    public static Object v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i10 = 0, i12 = 0, i14 = 0, i15 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.W8.a$c) o0).o;
                    o2 = api.W8.a.f();
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(o1);
                    l3 = 2097151L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i2 = ((api.W8.a$c) o0).m(i1);
                    o4 = ((api.W8.a$c) o0).o;
                    l5 = 9223372036854775807L;
                    i7 = 0;
                    o7 = null;
                    l8 = l5;
                case 3:
                    l10 = 0L;
                    if (i7 >= i1) { block = 14; continue; }
                case 4:
                    i12 = 1;
                    i2 = i2 + i12;
                    if (i2 <= i1) { block = 6; continue; }
                case 5:
                    i2 = i12;
                case 6:
                    o12 = ((api.W8.a) o4).n;
                    o12 = ((api.U8.A) o12).b(i2);
                    o12 = bridge.Runtime.cast(o12, api.W8.a$c.class);
                    if (o12 == null) { block = 12; continue; }
                case 7:
                    if (o12 == o0) { block = 12; continue; }
                case 8:
                    o12 = ((api.W8.a$c) o12).e;
                    o13 = ((api.W8.a$c) o0).i;
                    i14 = arg1;
                    l12 = ((api.W8.n) o12).n(i14, o13);
                    l15 = -1L;
                    i15 = Long.compare(l12, l15);
                    if (i15 != 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.W8.a$c) o0).i;
                    o2 = ((api.kotlin.jvm.internal.G) o1).e;
                    o2 = bridge.Runtime.cast(o2, api.W8.h.class);
                    ((api.kotlin.jvm.internal.G) o1).e = o3;
                    return o2;
                case 10:
                    i10 = Long.compare(l12, l10);
                    if (i10 <= 0) { block = 13; continue; }
                case 11:
                    l8 = api.java.lang.Math.min(l8, l12);
                    block = 13; continue;
                case 12:
                    i14 = arg1;
                case 13:
                    i7 = i7 + 1;
                    block = 3; continue;
                case 14:
                    i1 = Long.compare(l8, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    l8 = l10;
                case 17:
                    ((api.W8.a$c) o0).l = l8;
                    return o3;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.a$c) self).o;
                    o1 = ((api.W8.a) o0).n;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        i2 = ((api.W8.a) o0).isTerminated();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o1);
                    return;
                case 4:
                    try {
                        o2 = api.W8.a.f();
                        l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(o0);
                        l4 = 2097151L;
                        l2 = l2 & l4;
                        i2 = (int) l2;
                        i3 = ((api.W8.a) o0).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o1);
                    return;
                case 7:
                    try {
                        o2 = api.W8.a$c.p;
                        i3 = -1;
                        i6 = 1;
                        i2 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).compareAndSet(self, i3, i6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    bridge.Runtime.unlock(o1);
                    return;
                case 10:
                    try {
                        i2 = ((api.W8.a$c) self).indexInArray;
                        i3 = 0;
                        o3 = null;
                        ((api.W8.a$c) self).q(i3);
                        ((api.W8.a) o0).f0(self, i2, i3);
                        o3 = api.W8.a.f();
                        l6 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).getAndDecrement(o0);
                        l3 = l6 & l4;
                        i3 = (int) l3;
                        if (i3 == i2) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.W8.a) o0).n;
                        o4 = ((api.U8.A) o4).b(i3);
                        api.kotlin.jvm.internal.p.d(o4);
                        o4 = bridge.Runtime.cast(o4, api.W8.a$c.class);
                        o5 = ((api.W8.a) o0).n;
                        ((api.U8.A) o5).c(i2, o4);
                        ((api.W8.a$c) o4).q(i2);
                        ((api.W8.a) o0).f0(o4, i3, i2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.W8.a) o0).n;
                        i2 = 0;
                        o2 = null;
                        ((api.U8.A) o0).c(i3, o2);
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o1);
                    o0 = api.W8.a$d.TERMINATED;
                    ((api.W8.a$c) self).j = o0;
                    return;
                case 15:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
