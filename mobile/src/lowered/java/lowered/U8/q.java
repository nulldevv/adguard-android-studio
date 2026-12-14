package lowered.U8;

/** U8.q */
public final class q {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object i;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object j;
    /** Ljava/lang/Object; */
    public volatile Object _next;
    /** Ljava/lang/Object; */
    public volatile Object _prev;
    /** Ljava/lang/Object; */
    public volatile Object _removedRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "_next";
        o1 = api.U8.q.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.U8.q.e = o0;
        o0 = "_prev";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.U8.q.i = o0;
        o0 = "_removedRef";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.U8.q.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.U8.q) self)._next = self;
        ((api.U8.q) self)._prev = self;
        return;
    }

    /** a(LU8/q;LU8/q;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.U8.q) arg1).i(arg2);
        return;
    }

    /** c()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.U8.q.e;
        return o0;
    }

    /** e(LU8/q;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.i;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(arg1, self);
                    o0 = api.U8.q.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(arg1, self);
                case 1:
                    o0 = ((api.U8.q) self).j();
                    if (o0 == self) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    o0 = api.U8.q.e;
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, self, arg1);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    ((api.U8.q) arg1).i(self);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g(LU8/y;)LU8/q; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.U8.q.class);
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                case 1:
                    o3 = o1;
                case 2:
                    o4 = api.U8.q.e;
                    o5 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o4).get(o2);
                    if (o5 != self) { block = 8; continue; }
                case 3:
                    if (o0 != o2) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o1 = api.U8.q.i;
                    i0 = api.androidx.concurrent.futures.a.a(o1, self, o0, o2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 0; continue;
                case 7:
                    return o2;
                case 8:
                    i6 = ((api.U8.q) self).o();
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    if (o5 != arg1) { block = 12; continue; }
                case 11:
                    return o2;
                case 12:
                    i6 = (o5 instanceof api.U8.y ? 1 : 0);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o5 = bridge.Runtime.cast(o5, api.U8.y.class);
                    ((api.U8.y) o5).a(o2);
                    block = 0; continue;
                case 14:
                    i6 = (o5 instanceof api.U8.z ? 1 : 0);
                    if (i6 == 0) { block = 20; continue; }
                case 15:
                    if (o3 == null) { block = 19; continue; }
                case 16:
                    o5 = bridge.Runtime.cast(o5, api.U8.z.class);
                    o5 = ((api.U8.z) o5).a;
                    i2 = api.androidx.concurrent.futures.a.a(o4, o3, o2, o5);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 0; continue;
                case 18:
                    o2 = o3;
                    block = 1; continue;
                case 19:
                    o4 = api.U8.q.i;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o4).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.U8.q.class);
                    block = 2; continue;
                case 20:
                    o3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.p.e(o5, o3);
                    o3 = o5;
                    o3 = bridge.Runtime.cast(o3, api.U8.q.class);
                    o7 = o3;
                    o3 = o2;
                    o2 = o7;
                    block = 2; continue;
            }
        }
    }

    /** h(LU8/q;)LU8/q; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U8.q) arg1).o();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.U8.q.i;
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.U8.q.class);
                    block = 0; continue;
            }
        }
    }

    /** i(LU8/q;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.i;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.U8.q.class);
                    o2 = ((api.U8.q) self).j();
                    if (o2 == arg1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o2 = api.U8.q.i;
                    i1 = api.androidx.concurrent.futures.a.a(o2, arg1, o1, self);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    i0 = ((api.U8.q) self).o();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.U8.q) arg1).g(o0);
                case 6:
                    return;
            }
        }
    }

    /** j()Ljava/lang/Object; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.e;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.U8.y ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.U8.y.class);
                    ((api.U8.y) o1).a(self);
                    block = 1; continue;
            }
        }
    }

    /** l()LU8/q; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U8.q) self).j();
        o0 = api.U8.p.b(o0);
        return o0;
    }

    /** m()LU8/q; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.U8.q) self).g(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.U8.q.i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.U8.q.class);
                    o0 = ((api.U8.q) self).h(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U8.q) self).j();
        i0 = (o0 instanceof api.U8.z ? 1 : 0);
        return i0;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.q) self).q();
                    if (o0 != null) { block = 2; continue; }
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

    /** q()LU8/q; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.q) self).j();
                    i1 = (o0 instanceof api.U8.z ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.U8.z.class);
                    o0 = ((api.U8.z) o0).a;
                    return o0;
                case 2:
                    if (o0 != self) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.U8.q.class);
                    return o0;
                case 4:
                    o1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.U8.q.class);
                    o2 = ((api.U8.q) o1).r();
                    o3 = api.U8.q.e;
                    i0 = api.androidx.concurrent.futures.a.a(o3, self, o0, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.U8.q) o1).g(o0);
                    return o0;
            }
        }
    }

    /** r()LU8/z; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.j;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.U8.z.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.U8.z.$allocate();
                    ((api.U8.z) o1).$init(self);
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(self, o1);
                case 2:
                    return o1;
            }
        }
    }

    /** s(LU8/q;LU8/q;LU8/q$a;)I */
    public static int s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.q.i;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(arg1, self);
                    o0 = api.U8.q.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(arg1, arg2);
                    ((api.U8.q$a) arg3).c = arg2;
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, arg2, arg3);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.U8.b) arg3).a(self);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 2;
                case 5:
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
        o1 = api.U8.q$b.$allocate();
        ((api.U8.q$b) o1).$init(self);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = api.P8.K.b(self);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
