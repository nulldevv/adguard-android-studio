package lowered.g8;

/** Mutex.kt (g8.b) */
public final class b {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object i;
    /** LB6/o; */
    public Object onSelectCancellationUnlockConstructor;
    /** Ljava/lang/Object; */
    public volatile Object owner;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "owner";
        o2 = api.g8.b.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.g8.b.i = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int locked) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.g8.Semaphore$d) self).$init(i0, locked);
                    if (locked == 0) { block = 2; continue; }
                case 1:
                    locked = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    oA1 = api.g8.Mutex$c.c();
                case 3:
                    ((api.g8.b) self).owner = oA1;
                    oA1 = api.g8.Mutex$b.$allocate();
                    ((api.g8.Mutex$b) oA1).$init(self);
                    ((api.g8.b) self).onSelectCancellationUnlockConstructor = oA1;
                    return;
            }
        }
    }

    /** l()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object l() throws Throwable {
        Object o0 = null;
        o0 = api.g8.b.i;
        return o0;
    }

    /** o(Lg8/b;Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object o(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.b) arg1).q(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 2:
                    arg1 = ((api.g8.b) arg1).p(arg2, arg3);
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

    /** a(Ljava/lang/Object;)V */
    public static void a(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.b) self).isLocked();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = api.g8.b.i;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.g8.Mutex$c.c();
                    if (o1 == o2) { block = 0; continue; }
                case 2:
                    if (o1 == owner) { block = 6; continue; }
                case 3:
                    if (owner != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "This mutex is locked by ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ", but ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(owner);
                    owner = " is expected";
                    ((api.java.lang.StringBuilder) o0).append(owner);
                    owner = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    owner = ((api.java.lang.Object) owner).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(owner);
                    throw (Throwable) o0;
                case 6:
                    o2 = api.g8.Mutex$c.c();
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 7:
                    ((api.g8.Semaphore$d) self).h();
                    return;
                case 8:
                    owner = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This mutex is not locked";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) owner).$init(o0);
                    throw (Throwable) owner;
            }
        }
    }

    /** b(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.g8.b.o(self, arg1, arg2);
        return arg1;
    }

    /** m(Ljava/lang/Object;)Z */
    public static int m(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.b) self).isLocked();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.g8.b.i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.g8.Mutex$c.c();
                    if (o0 == o2) { block = 0; continue; }
                case 3:
                    if (o0 != owner) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** n()Z */
    public static int isLocked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.Semaphore$d) self).getAvailablePermits();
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

    /** p(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.c(arg2);
                    o0 = api.X7.CancellableContinuation$o.b(o0);
                case 1:
                    try {
                        o1 = api.g8.Mutex$a.$allocate();
                        ((api.g8.Mutex$a) o1).$init(self, o0, arg1);
                        ((api.g8.Semaphore$d) self).c(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    api.t6.DebugProbes.c(arg2);
                case 4:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 7:
                    arg1 = caughtError;
                    ((api.X7.CancellableContinuationImpl$m) o0).I();
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(Ljava/lang/Object;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.b) self).r(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "unexpected";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "This mutex is already locked by the specified owner: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** r(Ljava/lang/Object;)I */
    public static int r(Object self, Object owner) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.Semaphore$d) self).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.g8.b.i;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, owner);
                    iA1 = 0;
                    owner = null;
                    return iA1;
                case 2:
                    if (owner == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.g8.b) self).m(owner);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 2;
                    return iA1;
                case 5:
                    i0 = ((api.g8.b) self).isLocked();
                    if (i0 == 0) { block = 0; continue; }
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Mutex@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.X7.DebugStrings.getHexAddress(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "[isLocked=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.g8.b) self).isLocked();
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ",owner=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.g8.b.i;
        o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
