package lowered.Z3;

/** Z3.a */
public final class a {
    /** Lb4/b; */
    public Object a;
    /** LZ3/j; */
    public Object b;
    /** LB6/a; */
    public Object c;
    /** LZ3/i; */
    public Object d;
    /** Landroid/os/Handler; */
    public Object e;
    /** Landroidx/lifecycle/LiveData; */
    public Object f;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object g;
    /** Landroidx/lifecycle/LiveData; */
    public Object h;
    /** Lc4/h; */
    public Object i;
    /** Lc4/h; */
    public Object j;
    /** LZ3/k; */
    public Object k;
    public long l;
    public int m;
    /** Ljava/util/List; */
    public Object n;
    /** Ljava/lang/Object; */
    public Object o;
    public boolean p;
    /** Ljava/util/List; */
    public Object q;
    /** Ljava/util/Set; */
    public Object r;
    public long s;
    public long t;
    public boolean u;
    public long v;

    /** <init>(La4/b;La4/c;Lb4/b;LZ3/j;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        long lA1 = 0L;
        arg2 = "dataSource";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg1 = "config";
        api.kotlin.jvm.internal.p.f(arg3, arg1);
        arg1 = "scheduler";
        api.kotlin.jvm.internal.p.f(arg4, arg1);
        arg1 = "timeProvider";
        api.kotlin.jvm.internal.p.f(arg5, arg1);
        ((api.java.lang.Object) self).$init();
        ((api.Z3.a) self).a = arg3;
        ((api.Z3.a) self).b = arg4;
        ((api.Z3.a) self).c = arg5;
        arg1 = api.Z3.i.$allocate();
        ((api.Z3.i) arg1).$init();
        ((api.Z3.a) self).d = arg1;
        arg2 = api.android.os.Handler.$allocate();
        arg4 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg2).$init(arg4);
        ((api.Z3.a) self).e = arg2;
        ((api.Z3.a) self).f = arg1;
        arg1 = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) arg1).$init();
        ((api.Z3.a) self).g = arg1;
        ((api.Z3.a) self).h = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.Z3.a) self).i = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.Z3.a) self).j = arg1;
        arg1 = api.Z3.k$b.a;
        ((api.Z3.a) self).k = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.Z3.a) self).n = arg1;
        arg1 = api.n6.q.m();
        ((api.Z3.a) self).q = arg1;
        arg1 = api.n6.V.d();
        ((api.Z3.a) self).r = arg1;
        lA1 = ((api.b4.b) arg3).a();
        ((api.Z3.a) self).s = lA1;
        return;
    }

    /** a(La4/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.Z3.a) self).k;
                    o1 = api.Z3.k$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.Z3.a) self).o = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.Z3.a) self).p = i0;
                    ((api.Z3.a) self).c();
                    ((api.Z3.a) self).b();
                    ((api.Z3.a) self).g(o1);
                    o0 = ((api.Z3.a) self).e();
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(arg1);
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.Z3.a) self).v;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.Z3.a) self).v = l0;
        o0 = ((api.Z3.a) self).b;
        ((api.Z3.j) o0).cancel();
        i0 = 0;
        o0 = null;
        ((api.Z3.a) self).u = i0;
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.a) self).u;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = ((api.Z3.a) self).f();
                    ((api.Z3.a) self).b();
                    ((api.Z3.a) self).s = l0;
                    return;
            }
        }
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z3.a) self).l;
                    l2 = 1L;
                    l0 = l0 + l2;
                    ((api.Z3.a) self).l = l0;
                    i2 = ((api.Z3.a) self).m;
                    i2 = i2 + 1;
                    ((api.Z3.a) self).m = i2;
                case 1:
                    try {
                        o2 = ((api.Z3.a) self).d;
                        o3 = api.b4.a.$allocate();
                        o4 = ((api.Z3.a) self).k;
                        i5 = 0;
                        o5 = null;
                        ((api.b4.a) o3).$init(o5, o4);
                        ((api.androidx.lifecycle.MutableLiveData) o2).setValue(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    i2 = ((api.Z3.a) self).m;
                    i2 = i2 + -1;
                    ((api.Z3.a) self).m = i2;
                    if (i2 != 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.Z3.a) self).d;
                    i2 = ((api.Z3.i) o2).b();
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.Z3.a) self).n;
                    o2 = api.n6.q.Z0(o2);
                    o3 = ((api.Z3.a) self).n;
                    ((api.java.util.List) o3).clear();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B6.a.class);
                    ((api.B6.a) o3).invoke();
                    block = 5; continue;
                case 7:
                    return l0;
                case 8:
                    o0 = caughtError;
                    i1 = ((api.Z3.a) self).m;
                    i1 = i1 + -1;
                    ((api.Z3.a) self).m = i1;
                    throw (Throwable) o0;
            }
        }
    }

    /** e()Lc4/h; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z3.a) self).i;
        return o0;
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.a) self).u;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.Z3.a) self).s;
                    o2 = ((api.Z3.a) self).c;
                    o2 = ((api.B6.a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    l4 = ((api.Z3.a) self).t;
                    l2 = l2 - l4;
                    l0 = l0 - l2;
                    l2 = 0L;
                    l0 = api.H6.l.d(l0, l2);
                    block = 3; continue;
                case 2:
                    l0 = ((api.Z3.a) self).s;
                case 3:
                    return l0;
            }
        }
    }

    /** g(LZ3/k;)J */
    public static long g(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        ((api.Z3.a) self).k = arg1;
        l0 = ((api.Z3.a) self).d();
        return l0;
    }
}
