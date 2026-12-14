package lowered.i6;

/** i6.d */
public final class d {
    public static int p;
    /** Ljava/lang/Object; */
    public static Object q;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object e;
    public int i;
    public long j;
    public int k;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object l;
    public int m;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object n;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "jctools.spsc.max.lookahead.step";
        i1 = 4096;
        o0 = api.java.lang.Integer.getInteger(o0, i1);
        i0 = ((api.java.lang.Integer) o0).intValue();
        api.i6.d.p = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.i6.d.q = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init();
        ((api.i6.d) self).e = o0;
        o0 = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        ((api.java.util.concurrent.atomic.AtomicLong) o0).$init();
        ((api.i6.d) self).o = o0;
        i0 = 8;
        arg1 = api.java.lang.Math.max(i0, arg1);
        arg1 = api.h6.d.a(arg1);
        i0 = arg1 + -1;
        o1 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        i2 = arg1 + 1;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o1).$init(i2);
        ((api.i6.d) self).l = o1;
        ((api.i6.d) self).k = i0;
        ((api.i6.d) self).a(arg1);
        ((api.i6.d) self).n = o1;
        ((api.i6.d) self).m = i0;
        arg1 = arg1 + -2;
        l0 = (long) arg1;
        ((api.i6.d) self).j = l0;
        l0 = 0L;
        ((api.i6.d) self).o(l0);
        return;
    }

    /** b(I)I */
    public static int b(int arg1) throws Throwable {
        return arg1;
    }

    /** c(JI)I */
    public static int c(long arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = (int) arg1;
        iA0 = iA0 & arg2;
        iA0 = api.i6.d.b(iA0);
        return iA0;
    }

    /** g(Ljava/util/concurrent/atomic/AtomicReferenceArray;I)Ljava/lang/Object; */
    public static Object g(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).get(arg2);
        return arg1;
    }

    /** m(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;)V */
    public static void m(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).lazySet(arg2, arg3);
        return;
    }

    /** a(I)V */
    public static void a(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = arg1 / 4;
        i0 = api.i6.d.p;
        arg1 = api.java.lang.Math.min(arg1, i0);
        ((api.i6.d) self).i = arg1;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i6.d) self).poll();
                    if (o0 != null) { block = 0; continue; }
                case 1:
                    i0 = ((api.i6.d) self).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.i6.d) self).o;
        l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
        return l0;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.i6.d) self).e;
        l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
        return l0;
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.i6.d) self).o;
        l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
        return l0;
    }

    /** h(Ljava/util/concurrent/atomic/AtomicReferenceArray;I)Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public static Object h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg2 = api.i6.d.b(arg2);
        o0 = api.i6.d.g(arg1, arg2);
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.atomic.AtomicReferenceArray.class);
        i1 = 0;
        o1 = null;
        api.i6.d.m(arg1, arg2, o1);
        return o0;
    }

    /** i()J */
    public static long i(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.i6.d) self).e;
        l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
        return l0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.i6.d) self).i();
                    l2 = ((api.i6.d) self).f();
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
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

    /** j(Ljava/util/concurrent/atomic/AtomicReferenceArray;JI)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.i6.d) self).n = arg1;
                    arg3 = api.i6.d.c(arg2, arg3);
                    o0 = api.i6.d.g(arg1, arg3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    api.i6.d.m(arg1, arg3, o1);
                    l1 = 1L;
                    arg2 = arg2 + l1;
                    ((api.i6.d) self).l(arg2);
                case 2:
                    return o0;
            }
        }
    }

    /** k(Ljava/util/concurrent/atomic/AtomicReferenceArray;JILjava/lang/Object;J)V */
    public static void k(Object self, Object arg1, long arg2, int arg3, Object arg4, long arg5) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        long l2 = 0L;
        i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).length();
        o1 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o1).$init(i0);
        ((api.i6.d) self).l = o1;
        arg5 = arg5 + arg2;
        l2 = 1L;
        arg5 = arg5 - l2;
        ((api.i6.d) self).j = arg5;
        api.i6.d.m(o1, arg3, arg4);
        ((api.i6.d) self).n(arg1, o1);
        arg4 = api.i6.d.q;
        api.i6.d.m(arg1, arg3, arg4);
        arg2 = arg2 + l2;
        ((api.i6.d) self).o(arg2);
        return;
    }

    /** l(J)V */
    public static void l(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.i6.d) self).o;
        ((api.java.util.concurrent.atomic.AtomicLong) o0).lazySet(arg1);
        return;
    }

    /** n(Ljava/util/concurrent/atomic/AtomicReferenceArray;Ljava/util/concurrent/atomic/AtomicReferenceArray;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).length();
        i0 = i0 + -1;
        i0 = api.i6.d.b(i0);
        api.i6.d.m(arg1, i0, arg2);
        return;
    }

    /** o(J)V */
    public static void o(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.i6.d) self).e;
        ((api.java.util.concurrent.atomic.AtomicLong) o0).lazySet(arg1);
        return;
    }

    /** offer(Ljava/lang/Object;)Z */
    public static int offer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o1 = ((api.i6.d) self).l;
                    l3 = ((api.i6.d) self).e();
                    i0 = ((api.i6.d) self).k;
                    i5 = api.i6.d.c(l3, i0);
                    l6 = ((api.i6.d) self).j;
                    i2 = Long.compare(l3, l6);
                    if (i2 >= 0) { block = 3; continue; }
                case 2:
                    o0 = self;
                    o2 = arg1;
                    iA1 = ((api.i6.d) o0).p(o1, o2, l3, i5);
                    return iA1;
                case 3:
                    i2 = ((api.i6.d) self).i;
                    l6 = (long) i2;
                    l6 = l6 + l3;
                    i2 = api.i6.d.c(l6, i0);
                    o2 = api.i6.d.g(o1, i2);
                    l8 = 1L;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    l6 = l6 - l8;
                    ((api.i6.d) self).j = l6;
                    o0 = self;
                    o2 = arg1;
                    iA1 = ((api.i6.d) o0).p(o1, o2, l3, i5);
                    return iA1;
                case 5:
                    l8 = l8 + l3;
                    i2 = api.i6.d.c(l8, i0);
                    o2 = api.i6.d.g(o1, i2);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = self;
                    o2 = arg1;
                    iA1 = ((api.i6.d) o0).p(o1, o2, l3, i5);
                    return iA1;
                case 7:
                    l6 = (long) i0;
                    o0 = self;
                    l2 = l3;
                    i4 = i5;
                    o5 = arg1;
                    ((api.i6.d) o0).k(o1, l2, i4, o5, l6);
                    iA1 = 1;
                    return iA1;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Null is not a valid element";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** p(Ljava/util/concurrent/atomic/AtomicReferenceArray;Ljava/lang/Object;JI)Z */
    public static int p(Object self, Object arg1, Object arg2, long arg3, int arg4) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L;
        api.i6.d.m(arg1, arg4, arg2);
        lA1 = 1L;
        arg3 = arg3 + lA1;
        ((api.i6.d) self).o(arg3);
        iA1 = 1;
        return iA1;
    }

    /** poll()Ljava/lang/Object; */
    public static Object poll(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i6.d) self).n;
                    l1 = ((api.i6.d) self).d();
                    i3 = ((api.i6.d) self).m;
                    i4 = api.i6.d.c(l1, i3);
                    o5 = api.i6.d.g(o0, i4);
                    o6 = api.i6.d.q;
                    if (o5 != o6) { block = 2; continue; }
                case 1:
                    i6 = 1;
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                case 3:
                    i7 = 0;
                    o7 = null;
                    if (o5 == null) { block = 6; continue; }
                case 4:
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    api.i6.d.m(o0, i4, o7);
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.i6.d) self).l(l1);
                    return o5;
                case 6:
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i4 = i3 + 1;
                    o0 = ((api.i6.d) self).h(o0, i4);
                    o0 = ((api.i6.d) self).j(o0, l1, i3);
                    return o0;
                case 8:
                    return o7;
            }
        }
    }
}
