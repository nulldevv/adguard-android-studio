package lowered.X1;

/** X1.b */
public final class b {
    /** LW0/d; */
    public Object a;
    /** Ld1/c; */
    public Object b;
    /** LN0/g; */
    public Object c;
    /** LE0/a; */
    public Object d;
    /** Lp2/e; */
    public Object e;
    /** Lc4/h; */
    public Object f;
    /** Lc4/h; */
    public Object g;
    /** Lp2/K; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(LW0/d;Ld1/c;LN0/g;LE0/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.X1.b) self).a = arg1;
        ((api.X1.b) self).b = arg2;
        ((api.X1.b) self).c = arg3;
        ((api.X1.b) self).d = arg4;
        ((api.X1.b) self).e = arg5;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.X1.b) self).f = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.X1.b) self).g = arg1;
        arg1 = "tv-license_or_trial_expired-view-model";
        arg1 = ((api.p2.M) arg6).b(arg1);
        ((api.X1.b) self).h = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.X1.b) self).i = arg1;
        o5 = api.X1.b$a.$allocate();
        ((api.X1.b$a) o5).$init(self);
        arg2 = api.H0.c.class;
        o1 = api.kotlin.jvm.internal.G.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = arg5;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LX1/b;)LX1/b$b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.X1.b) arg1).f();
        return arg1;
    }

    /** b(LX1/b;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.X1.b) arg1).d;
        return arg1;
    }

    /** c(LX1/b;)LN0/g; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.X1.b) arg1).c;
        return arg1;
    }

    /** d(LX1/b;)Ld1/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.X1.b) arg1).b;
        return arg1;
    }

    /** e(LX1/b;LH0/c;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.X1.b) arg1).j(arg2);
        return;
    }

    /** f()LX1/b$b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = api.X1.b$b.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l1 = 0L;
                    l3 = 0L;
                    o0 = o9;
                    ((api.X1.b$b) o0).$init(l1, l3, l5, l7);
                    o0 = ((api.X1.b) self).a;
                    o1 = api.com.adguard.android.storage.DatePeriod.AllTime;
                    o1 = api.g.c.a(o1);
                    o0 = ((api.W0.d) o0).x(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.b1.a.class);
                    l2 = ((api.X1.b$b) o9).c();
                    l4 = ((api.b1.a) o1).e();
                    l2 = l2 + l4;
                    ((api.X1.b$b) o9).g(l2);
                    l2 = ((api.X1.b$b) o9).d();
                    l4 = ((api.b1.a) o1).b();
                    l6 = ((api.b1.a) o1).d();
                    l4 = l4 + l6;
                    l6 = ((api.b1.a) o1).c();
                    l4 = l4 + l6;
                    l2 = l2 + l4;
                    ((api.X1.b$b) o9).h(l2);
                    l2 = ((api.X1.b$b) o9).a();
                    l4 = ((api.b1.a) o1).b();
                    l2 = l2 + l4;
                    ((api.X1.b$b) o9).e(l2);
                    l2 = ((api.X1.b$b) o9).b();
                    l4 = ((api.b1.a) o1).d();
                    l2 = l2 + l4;
                    ((api.X1.b$b) o9).f(l2);
                    block = 1; continue;
                case 3:
                    return o9;
            }
        }
    }

    /** g()Lc4/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X1.b) self).g;
        return o0;
    }

    /** h()Lc4/h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X1.b) self).f;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X1.b) self).h;
        o1 = api.X1.b$c.$allocate();
        ((api.X1.b$c) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** j(LH0/c;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.X1.b) self).g;
        iA1 = ((api.H0.c) arg1).a();
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(arg1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X1.b) self).h;
        o1 = api.X1.b$d.$allocate();
        ((api.X1.b$d) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.X1.b) self).e;
        o1 = ((api.X1.b) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
