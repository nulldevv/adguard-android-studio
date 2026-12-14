package lowered.I2;

/** I2.g */
public final class g {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** LK/a; */
    public Object c;
    /** LD1/h; */
    public Object d;
    /** Lc1/n; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    /** LC5/b; */
    public Object g;
    /** Lm3/L; */
    public Object h;
    /** LW2/c; */
    public Object i;

    /** <init>(Lcom/adguard/android/management/filtering/a;LK/a;LD1/h;Lc1/n;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA5 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.M5.a) self).$init(arg5);
        ((api.I2.g) self).b = arg1;
        ((api.I2.g) self).c = arg2;
        ((api.I2.g) self).d = arg3;
        ((api.I2.g) self).e = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.g) self).f = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA5 = 1;
        ((api.C5.b) arg1).$init(arg2, iA5, arg2);
        ((api.I2.g) self).g = arg1;
        arg1 = "allow-list-view-model";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.I2.g) self).h = arg1;
        arg1 = api.W2.c.$allocate();
        arg2 = ((api.D1.h) arg3).I();
        arg3 = ((api.c1.n) arg4).G();
        ((api.W2.c) arg1).$init(arg2, arg3);
        ((api.I2.g) self).i = arg1;
        return;
    }

    /** c(LI2/g;Ljava/lang/String;)Le7/n; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.g) arg1).i(arg2);
        return arg1;
    }

    /** d(LI2/g;)LW2/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.g) arg1).i;
        return arg1;
    }

    /** e(LI2/g;)Lcom/adguard/android/management/filtering/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.g) arg1).b;
        return arg1;
    }

    /** f(LI2/g;)LK/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.g) arg1).c;
        return arg1;
    }

    /** g(LI2/g;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.I2.g) arg1).s();
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.I2.g) self).b;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).j();
        o1 = api.I2.g$b.$allocate();
        o2 = api.X4.b.j(i0);
        ((api.I2.g$b) o1).$init(i0, o2);
        o0 = ((api.I2.g) self).g;
        ((api.C5.b) o0).e(o1);
        o0 = ((api.I2.g) self).f;
        o1 = ((api.I2.g) self).g;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** h(Ljava/lang/String;)Lm3/s; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$c.$allocate();
        ((api.I2.g$c) o1).$init(arg1, self);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** i(Ljava/lang/String;)Le7/n; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = api.N8.o.l1(arg1);
                    i3 = 46;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i2 = ((api.java.lang.Character) o2).charValue();
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    arg1 = api.N8.o.i1(arg1, i1);
                case 4:
                    o4 = arg1;
                    o5 = new char[i1];
                    ((char[]) o5)[i0] = (char) i3;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    arg1 = api.N8.o.C0(o4, o5, i6, i7, i8, o9);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) arg1).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 5:
                    i2 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) arg1).listIterator(i2);
                case 6:
                    i2 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.java.util.ListIterator) arg1).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.f7.q.n0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 6; continue;
                case 9:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 6; continue;
                case 10:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.I2.g) self).e;
                    o1 = ((api.c1.n) o1).G();
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.t1.c.class);
                    if (o1 == null) { block = 11; continue; }
                case 13:
                    arg1 = api.e7.t.a(o0, o1);
                    return arg1;
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$d.$allocate();
        ((api.I2.g$d) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$e.$allocate();
        ((api.I2.g$e) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;Z)Lm3/s; */
    public static Object l(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldDomain";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$f.$allocate();
        ((api.I2.g$f) o1).$init(arg2, arg1, self, arg3);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$g.$allocate();
        ((api.I2.g$g) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.I2.g) self).b;
        o0 = ((api.com.adguard.android.management.filtering.a) o0).D8();
        i1 = 2;
        i2 = 0;
        o2 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        o0 = api.x3.e.e(o0, o3, i4, i1, o2);
        return o0;
    }

    /** o()Lg5/l; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.g) self).f;
        return o0;
    }

    /** p()Ljava/util/List; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.I2.g) self).b;
        o0 = ((api.com.adguard.android.management.filtering.a) o0).x3();
        i1 = 2;
        i2 = 0;
        o2 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        o0 = api.x3.e.e(o0, o3, i4, i1, o2);
        return o0;
    }

    /** q(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$h.$allocate();
        ((api.I2.g$h) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$i.$allocate();
        ((api.I2.g$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "payload";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$j.$allocate();
        ((api.I2.g$j) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(ILjava/lang/String;Z)V */
    public static void u(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$k.$allocate();
        ((api.I2.g$k) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$l.$allocate();
        ((api.I2.g$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w(Ljava/lang/String;Z)V */
    public static void w(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.g) self).h;
        o1 = api.I2.g$m.$allocate();
        ((api.I2.g$m) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
