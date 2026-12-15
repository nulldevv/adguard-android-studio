package lowered.f8;

/** Select.kt (f8.a) */
public final class Select$a {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object m;
    /** Lr6/g; */
    public Object context;
    /** Ljava/util/List; */
    public Object clauses;
    /** Ljava/lang/Object; */
    public Object disposableHandleOrSegment;
    public int indexInSegment;
    /** Ljava/lang/Object; */
    public Object internalResult;
    /** Ljava/lang/Object; */
    public volatile Object state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "state";
        o2 = api.f8.Select$a.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.f8.Select$a.m = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object self, Object clauseObject, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.f8.Select$a) self).g(clauseObject, arg2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    clauseObject = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object internalResult) throws Throwable {
        ((api.f8.Select$a) self).internalResult = internalResult;
        return;
    }

    /** c(Ljava/lang/Throwable;)V */
    public static void c(Object self, Object cause) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    cause = api.f8.Select$a.m;
                case 1:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) cause).get(self);
                    o1 = api.f8.Select$c.e();
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.f8.Select$c.d();
                    i0 = api.androidx.concurrent.futures.a.a(cause, self, o0, o1);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    cause = ((api.f8.Select$a) self).clauses;
                    if (cause != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    cause = ((api.java.lang.Iterable) cause).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) cause).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) cause).next();
                    o0 = bridge.Runtime.cast(o0, api.f8.Select$a$a$a.class);
                    ((api.f8.Select$a$a$a) o0).b();
                    block = 7; continue;
                case 9:
                    cause = api.f8.Select$c.c();
                    ((api.f8.Select$a) self).internalResult = cause;
                    iA1 = 0;
                    cause = null;
                    ((api.f8.Select$a) self).clauses = cause;
                    return;
            }
        }
    }

    /** d(Lc8/C;I)V */
    public static void d(Object self, Object segment, int index) throws Throwable {
        ((api.f8.Select$a) self).disposableHandleOrSegment = segment;
        ((api.f8.Select$a) self).indexInSegment = index;
        return;
    }

    /** e(Ljava/lang/Object;)Lf8/a$a; */
    public static Object e(Object self, Object clauseObject) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f8.Select$a) self).clauses;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.f8.Select$a$a$a.class);
                    o3 = ((api.f8.Select$a$a$a) o3).clauseObject;
                    if (o3 != clauseObject) { block = 3; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.f8.Select$a$a$a.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Clause with object ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(clauseObject);
                    clauseObject = " is not found";
                    ((api.java.lang.StringBuilder) o1).append(clauseObject);
                    clauseObject = ((api.java.lang.StringBuilder) o1).$toString();
                    clauseObject = ((api.java.lang.Object) clauseObject).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(clauseObject);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/Object;)Lf8/d; */
    public static Object f(Object self, Object clauseObject, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f8.Select$a) self).g(clauseObject, arg2);
        clauseObject = api.f8.Select$c.b(iA1);
        return clauseObject;
    }

    /** g(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int g(Object self, Object clauseObject, Object internalResult) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f8.Select$a.m;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    i3 = 2;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    o2 = ((api.f8.Select$a) self).e(clauseObject);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    o4 = ((api.f8.Select$a$a$a) o2).a(self, internalResult);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.X7.CancellableContinuation$l.class);
                    ((api.f8.Select$a) self).internalResult = internalResult;
                    iA1 = api.f8.Select$c.g(o1, o4);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    clauseObject = null;
                    return iA1;
                case 6:
                    iA1 = 0;
                    clauseObject = null;
                    ((api.f8.Select$a) self).internalResult = clauseObject;
                    return i3;
                case 7:
                    o2 = api.f8.Select$c.e();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = (o1 instanceof api.f8.Select$a$a$a ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    iA1 = 3;
                    return iA1;
                case 11:
                    o2 = api.f8.Select$c.d();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    return i3;
                case 13:
                    o2 = api.f8.Select$c.f();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    i3 = 1;
                    if (i2 == 0) { block = 16; continue; }
                case 14:
                    o2 = api.n6.q.e(clauseObject);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 15:
                    return i3;
                case 16:
                    i2 = (o1 instanceof api.java.util.List ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                    o2 = api.n6.q.I0(o2, clauseObject);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 18:
                    return i3;
                case 19:
                    clauseObject = api.java.lang.IllegalStateException.$allocate();
                    internalResult = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) internalResult).$init();
                    o0 = "Unexpected state: ";
                    ((api.java.lang.StringBuilder) internalResult).append(o0);
                    ((api.java.lang.StringBuilder) internalResult).append$2(o1);
                    internalResult = ((api.java.lang.StringBuilder) internalResult).$toString();
                    internalResult = ((api.java.lang.Object) internalResult).$toString();
                    ((api.java.lang.IllegalStateException) clauseObject).$init(internalResult);
                    throw (Throwable) clauseObject;
            }
        }
    }

    /** getContext()Lr6/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f8.Select$a) self).context;
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
        ((api.f8.Select$a) self).c(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
