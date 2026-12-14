package lowered.f8;

/** f8.a */
public final class a {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object m;
    /** Lr6/g; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    public int k;
    /** Ljava/lang/Object; */
    public Object l;
    /** Ljava/lang/Object; */
    public volatile Object state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "state";
        o2 = api.f8.a.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.f8.a.m = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.f8.a) self).g(arg1, arg2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.f8.a) self).l = arg1;
        return;
    }

    /** c(Ljava/lang/Throwable;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.f8.a.m;
                case 1:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) arg1).get(self);
                    o1 = api.f8.c.e();
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.f8.c.d();
                    i0 = api.androidx.concurrent.futures.a.a(arg1, self, o0, o1);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    arg1 = ((api.f8.a) self).i;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.f8.a$a.class);
                    ((api.f8.a$a) o0).b();
                    block = 7; continue;
                case 9:
                    arg1 = api.f8.c.c();
                    ((api.f8.a) self).l = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.f8.a) self).i = arg1;
                    return;
            }
        }
    }

    /** d(Lc8/C;I)V */
    public static void d(Object self, Object arg1, int arg2) throws Throwable {
        ((api.f8.a) self).j = arg1;
        ((api.f8.a) self).k = arg2;
        return;
    }

    /** e(Ljava/lang/Object;)Lf8/a$a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f8.a) self).i;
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
                    o3 = bridge.Runtime.cast(o3, api.f8.a$a.class);
                    o3 = ((api.f8.a$a) o3).a;
                    if (o3 != arg1) { block = 3; continue; }
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.f8.a$a.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Clause with object ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not found";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/Object;)Lf8/d; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.f8.a) self).g(arg1, arg2);
        arg1 = api.f8.c.b(iA1);
        return arg1;
    }

    /** g(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f8.a.m;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = (o1 instanceof api.X7.l ? 1 : 0);
                    i3 = 2;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    o2 = ((api.f8.a) self).e(arg1);
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    o4 = ((api.f8.a$a) o2).a(self, arg2);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.X7.l.class);
                    ((api.f8.a) self).l = arg2;
                    iA1 = api.f8.c.g(o1, o4);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.f8.a) self).l = arg1;
                    return i3;
                case 7:
                    o2 = api.f8.c.e();
                    i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = (o1 instanceof api.f8.a$a ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    iA1 = 3;
                    return iA1;
                case 11:
                    o2 = api.f8.c.d();
                    i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    return i3;
                case 13:
                    o2 = api.f8.c.f();
                    i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    i3 = 1;
                    if (i2 == 0) { block = 16; continue; }
                case 14:
                    o2 = api.n6.q.e(arg1);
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
                    o2 = api.n6.q.I0(o2, arg1);
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 18:
                    return i3;
                case 19:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unexpected state: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getContext()Lr6/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f8.a) self).e;
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
        ((api.f8.a) self).c(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
