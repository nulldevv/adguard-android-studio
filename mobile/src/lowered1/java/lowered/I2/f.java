package lowered.I2;

/** I2.f */
public final class f {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object e;
    /** Ly/c; */
    public Object f;
    /** Lm3/e; */
    public Object g;
    /** Lm3/N; */
    public Object h;
    /** LT2/c; */
    public Object i;

    /** <init>(Lcom/adguard/android/management/filtering/a;Ly/c;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "add-filter-rule";
        ((api.M5.b) self).$init(arg4, o0, arg5);
        ((api.I2.f) self).e = arg1;
        ((api.I2.f) self).f = arg2;
        ((api.I2.f) self).g = arg3;
        ((api.I2.f) self).h = arg5;
        return;
    }

    /** m(LI2/f;LI2/f$a;)LI2/f$a; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M5.b) arg1).c(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.I2.f$a.class);
        return arg1;
    }

    /** n(LI2/f;Ljava/lang/String;)LI2/f$b; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.f) arg1).v(arg2);
        return arg1;
    }

    /** o(LI2/f;)Lm3/e; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I2.f) arg1).g;
        return arg1;
    }

    /** p(LI2/f;)Ly/c; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.I2.f) arg1).f;
        return arg1;
    }

    /** q(LI2/f;)LT2/c; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I2.f) arg1).i;
        return arg1;
    }

    /** r(LI2/f;)Lcom/adguard/android/management/filtering/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.I2.f) arg1).e;
        return arg1;
    }

    /** s(LI2/f;)LY4/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).f();
        return arg1;
    }

    /** t(LI2/f;)Lf5/a; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).g();
        return arg1;
    }

    /** u(LI2/f;Ljava/lang/String;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.I2.f) arg1).D(arg2);
        return;
    }

    /** A(LT2/j;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "template";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.f$h.$allocate();
        ((api.I2.f$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.f$i.$allocate();
        ((api.I2.f$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.f$j.$allocate();
        ((api.I2.f$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.b) self).f();
                    o0 = ((api.Y4.a) o0).b();
                    o0 = ((api.m3.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.f$a.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.f$a) o0).f();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.C5.a) o0).b(arg1);
                case 3:
                    return;
            }
        }
    }

    /** E(Ljava/lang/String;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.f$k.$allocate();
        ((api.I2.f$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.f) self).k();
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.f$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.I2.f$a.class);
        ((api.I2.f) self).l(arg1, arg2);
        return;
    }

    /** k()LI2/f$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o10 = api.I2.f$a.$allocate();
        i8 = 127;
        i9 = 0;
        o9 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = o10;
        ((api.I2.f$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return o10;
    }

    /** l(LI2/f$a;LI2/f$a;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.I2.f) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.I2.f) self).w();
                case 2:
                    o0 = ((api.I2.f) self).i;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.I2.f$a) arg1).h();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.T2.c) o0).getTemplates();
                    o1 = api.f7.q.n0(o1);
                    o1 = bridge.Runtime.cast(o1, api.T2.j.class);
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.I2.f$a) arg1).c();
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = ((api.T2.c) o0).O0();
                    o2 = api.f7.q.d1(o2);
                case 10:
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    o3 = ((api.I2.f$a) arg1).f();
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    o3 = ((api.C5.a) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 16; continue; }
                case 13:
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o3 = ((api.T2.c) o0).U();
                    o3 = api.f7.V.l(o2, o3);
                    o3 = ((api.T2.j) o1).b(o3);
                    block = 16; continue;
                case 15:
                    o3 = "";
                case 16:
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.I2.f$a) arg1).d();
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    arg1 = ((api.I2.f) self).v(o3);
                case 19:
                    o4 = ((api.T2.c) o0).Z();
                    ((api.I2.f$a) arg2).n(o4);
                    o4 = api.C5.a.$allocate();
                    ((api.C5.a) o4).$init(o3);
                    ((api.I2.f$a) arg2).m(o4);
                    ((api.I2.f$a) arg2).o(o1);
                    ((api.I2.f$a) arg2).j(o2);
                    o0 = ((api.T2.c) o0).getTemplates();
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i5 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 20:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 21:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.T2.j.class);
                    o6 = api.I2.f$d.$allocate();
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    o7 = ((api.T2.j) o1).a();
                    block = 24; continue;
                case 23:
                    i7 = 0;
                    o7 = null;
                case 24:
                    o8 = ((api.T2.j) o5).a();
                    i7 = api.kotlin.jvm.internal.p.b(o7, o8);
                    ((api.I2.f$d) o6).$init(o5, i7);
                    ((api.java.util.Collection) o3).add(o6);
                    block = 20; continue;
                case 25:
                    ((api.I2.f$a) arg2).p(o3);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 26:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.T2.i.class);
                    o3 = api.I2.f$c.$allocate();
                    i4 = ((api.T2.i) o2).a();
                    ((api.I2.f$c) o3).$init(o2, i4);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 26; continue;
                case 28:
                    ((api.I2.f$a) arg2).l(o0);
                    ((api.I2.f$a) arg2).k(arg1);
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M5.c) self).$parent$onCleared();
                    o0 = ((api.I2.f) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.Closeable) o0).close();
                case 2:
                    return;
            }
        }
    }

    /** v(Ljava/lang/String;)LI2/f$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.N8.o.c1(arg1);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I2.f$b.Empty;
                    block = 7; continue;
                case 2:
                    i0 = ((api.I2.f) self).x(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.f$b.Duplicate;
                    block = 7; continue;
                case 4:
                    iA1 = ((api.I2.f) self).y(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.I2.f$b.InvalidSyntax;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.f) self).g;
                    o1 = ((api.I2.f) self).h;
                    o1 = ((api.m3.N) o1).getBackground();
                    o2 = api.l2.X.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    i3 = 1;
                    o4 = new api.kotlin.reflect.KClass[i3];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o4)[i3] = o2;
                    o9 = api.I2.f$f.$allocate();
                    ((api.I2.f$f) o9).$init(self);
                    i10 = 240;
                    i11 = 0;
                    o11 = null;
                    l2 = 1000L;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = api.m3.h.b(o0, o1, l2, o4, o5, i6, i7, o8, o9, i10, o11);
                    o0 = bridge.Runtime.cast(o0, api.l2.X.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.l2.X) o0).a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.I2.f) self).i = o0;
                case 3:
                    return;
            }
        }
    }

    /** x(Ljava/lang/String;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.f) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T2.c) o0).J0();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = -1;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 6; continue;
                case 5:
                    o2 = api.I2.f$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                case 6:
                    if (i0 == i1) { block = 12; continue; }
                case 7:
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 8:
                    i1 = 2;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o0 = ((api.I2.f) self).f;
                    o0 = ((api.y.c) o0).a();
                    iA1 = ((api.java.util.List) o0).contains(arg1);
                    block = 13; continue;
                case 10:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    o0 = ((api.I2.f) self).e;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).a();
                    iA1 = ((api.java.util.List) o0).contains(arg1);
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    return iA1;
            }
        }
    }

    /** y(Ljava/lang/String;)Z */
    public static int y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.f) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T2.c) o0).J0();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = -1;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 6; continue;
                case 5:
                    o2 = api.I2.f$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                case 6:
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 8:
                    i3 = 2;
                    if (i0 != i3) { block = 11; continue; }
                case 9:
                    iA1 = api.com.adguard.dnslibs.proxy.DnsProxy.isValidRule(arg1);
                    if (iA1 != 0) { block = 14; continue; }
                case 10:
                    i2 = i1;
                    block = 14; continue;
                case 11:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 12:
                    iA1 = api.com.adguard.corelibs.proxy.ProxyUtils.isRuleValid(arg1);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    block = 10; continue;
                case 14:
                    return i2;
            }
        }
    }

    /** z(LT2/i;Z)V */
    public static void z(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "modifier";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.I2.f$g.$allocate();
        ((api.I2.f$g) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
