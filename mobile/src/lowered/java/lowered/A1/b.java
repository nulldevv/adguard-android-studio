package lowered.A1;

/** A1.b */
public final class b {
    /** LA1/b$a; */
    public static Object e;
    /** Ll4/c; */
    public Object a;
    public String b;
    /** Ljava/util/concurrent/locks/ReentrantReadWriteLock; */
    public Object c;
    /** Le7/g; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A1.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A1.b$a) o0).$init(o1);
        api.A1.b.e = o0;
        return;
    }

    /** <init>(Ll4/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A1.b) self).a = arg1;
        arg1 = "battery.dat";
        ((api.A1.b) self).b = arg1;
        arg1 = api.java.util.concurrent.locks.ReentrantReadWriteLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantReadWriteLock) arg1).$init();
        ((api.A1.b) self).c = arg1;
        arg1 = api.A1.b$e.$allocate();
        ((api.A1.b$e) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.A1.b) self).d = arg1;
        return;
    }

    /** d(LA1/b;)Ll4/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.A1.b) arg1).a;
        return arg1;
    }

    /** e(LA1/b;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.A1.b) arg1).b;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A1.b) self).c;
                    o0 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).readLock();
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o0).lock();
                case 1:
                    try {
                        o1 = api.A1.b$d.e;
                        o1 = ((api.A1.b) self).f(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o0).unlock();
                    return o1;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.b) self).a;
        o1 = ((api.A1.b) self).g();
        o2 = "";
        ((api.l4.c) o0).j(o1, o2);
        return;
    }

    /** c(ILp/c;)V */
    public static void c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statistics";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.A1.b) self).c;
                    o1 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).readLock();
                    i2 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).getWriteHoldCount();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).getReadHoldCount();
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    i4 = i3;
                case 4:
                    if (i4 >= i2) { block = 6; continue; }
                case 5:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).unlock();
                    i4 = i4 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).lock();
                case 7:
                    try {
                        l4 = api.java.lang.System.currentTimeMillis();
                        i6 = 0x36ee80;
                        arg1 = arg1 * i6;
                        l6 = (long) arg1;
                        l4 = l4 - l6;
                        oA1 = api.A1.b$c.$allocate();
                        ((api.A1.b$c) oA1).$init(l4);
                        oA1 = ((api.A1.b) self).f(oA1);
                        if (oA1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA1 = api.f7.q.m();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o4 = api.f7.q.b1(oA1);
                        ((api.java.util.List) o4).add(arg2);
                        oA1 = ((api.A1.b) self).a;
                        arg2 = ((api.A1.b) self).g();
                        o5 = "\n";
                        o10 = api.A1.b$b.e;
                        i11 = 30;
                        i12 = 0;
                        o12 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i9 = 0;
                        o9 = null;
                        o4 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                        ((api.l4.c) oA1).j(arg2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    if (i3 >= i2) { block = 13; continue; }
                case 12:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).lock();
                    i3 = i3 + 1;
                    block = 11; continue;
                case 13:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).unlock();
                    return;
                case 14:
                    if (i3 >= i2) { block = 16; continue; }
                case 15:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock) o1).lock();
                    i3 = i3 + 1;
                    block = 14; continue;
                case 16:
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock) o0).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A1.b) self).a;
                    o1 = ((api.A1.b) self).g();
                    o0 = ((api.l4.c) o0).t(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.p.c.h;
                    o3 = ((api.p.c$a) o4).a(o3);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o3);
                    o3 = bridge.Runtime.cast(o3, api.p.c.class);
                    block = 6; continue;
                case 5:
                    o3 = o1;
                case 6:
                    if (o3 == null) { block = 2; continue; }
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 8:
                    o1 = o2;
                case 9:
                    return o1;
            }
        }
    }

    /** g()Ll4/e; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A1.b) self).d;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.e.class);
        return o0;
    }
}
