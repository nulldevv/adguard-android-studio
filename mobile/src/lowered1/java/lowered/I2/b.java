package lowered.I2;

/** I2.b */
public final class b {
    /** LI2/b$c; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** LD1/h; */
    public Object b;
    /** La1/a; */
    public Object c;
    /** LK0/a; */
    public Object d;
    /** Lm3/e; */
    public Object e;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** Lm3/L; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;
    public boolean j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.b$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.b$c) o0).$init(o1);
        api.I2.b.k = o0;
        o0 = api.C3.q.a;
        o1 = api.I2.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I2.b.l = o0;
        return;
    }

    /** <init>(LD1/h;La1/a;LK0/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.M5.a) self).$init(arg5);
        ((api.I2.b) self).b = arg1;
        ((api.I2.b) self).c = arg2;
        ((api.I2.b) self).d = arg3;
        ((api.I2.b) self).e = arg4;
        arg1 = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) arg1).$init();
        ((api.I2.b) self).f = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.b) self).g = arg1;
        arg1 = "about-license";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.I2.b) self).h = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.b) self).i = arg1;
        o5 = api.I2.b$a.$allocate();
        ((api.I2.b$a) o5).$init(self);
        arg2 = api.N0.l.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg4;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.I2.b$b.$allocate();
        ((api.I2.b$b) o5).$init(self);
        arg2 = api.K0.a$c.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 1;
        i3 = 1;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.I2.b.l;
        return o0;
    }

    /** d(LI2/b;)LD1/h; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.b) arg1).b;
        return arg1;
    }

    /** e(LI2/b;)LK0/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.b) arg1).d;
        return arg1;
    }

    /** f(LI2/b;LN0/k;)LI2/b$d; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.b) arg1).n(arg2);
        return arg1;
    }

    /** g(LI2/b;LN0/f;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.b) arg1).p(arg2);
        return arg1;
    }

    /** h(LI2/b;LK0/a$c;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.I2.b) arg1).q(arg2);
        return;
    }

    /** i(LI2/b;LN0/l;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.b) arg1).r(arg2);
        return;
    }

    /** j(Ljava/lang/String;)LN0/f; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.b) self).h;
        o1 = api.I2.b$e.$allocate();
        ((api.I2.b$e) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.N0.f.class);
        return arg1;
    }

    /** k(Lw2/b;)LN0/c; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.b) self).h;
        o1 = api.I2.b$f.$allocate();
        ((api.I2.b$f) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.N0.c.class);
        return arg1;
    }

    /** l()Landroidx/lifecycle/MutableLiveData; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.b) self).f;
        return o0;
    }

    /** m()Lg5/l; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.b) self).g;
        return o0;
    }

    /** n(LN0/k;)LI2/b$d; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i1 = 0, i4 = 0, i5 = 0, i7 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.g.k.a(arg1);
                    o3 = ((api.I2.b) o0).b;
                    o4 = ((api.I2.b) o0).c;
                    o4 = ((api.a1.a) o4).I4();
                    o5 = ((api.I2.b) o0).c;
                    i5 = ((api.a1.a) o5).P3();
                    o9 = ((api.D1.h) o3).F(o2, o4, i5);
                    o2 = ((api.I2.b) o0).b;
                    o2 = ((api.D1.h) o2).d();
                    o3 = ((api.I2.b) o0).b;
                    o4 = ((api.I2.b) o0).c;
                    o4 = ((api.a1.a) o4).I4();
                    o5 = "license";
                    o10 = ((api.D1.h) o3).r(o4, o5);
                    o3 = ((api.I2.b) o0).b;
                    o4 = ((api.I2.b) o0).c;
                    o4 = ((api.a1.a) o4).I4();
                    o11 = ((api.D1.h) o3).M(o4, o5);
                    o3 = ((api.I2.b) o0).b;
                    o12 = ((api.D1.h) o3).C();
                    o3 = ((api.I2.b) o0).b;
                    o13 = ((api.D1.h) o3).f();
                    o3 = api.I2.b$g.$allocate();
                    ((api.I2.b$g) o3).$init(o0);
                    o4 = api.I2.b$h.$allocate();
                    ((api.I2.b$h) o4).$init(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i5 = (o1 instanceof api.N0.k$t ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.I2.b$d$e.a;
                    block = 42; continue;
                case 4:
                    i5 = (o1 instanceof api.N0.k$d ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i5 = (o1 instanceof api.N0.k$a ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i5 = (o1 instanceof api.N0.k$k ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 9:
                    o3 = api.I2.b$d$d$g.$allocate();
                    i4 = (o1 instanceof api.N0.k$k ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.N0.k$k.class);
                    block = 12; continue;
                case 11:
                    o1 = o5;
                case 12:
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.N0.k$k) o1).a();
                    block = 15; continue;
                case 14:
                    o1 = o5;
                case 15:
                    o6 = o3;
                    o7 = o9;
                    o8 = o2;
                    o9 = o11;
                    o11 = o12;
                    o12 = o13;
                    o13 = o1;
                    ((api.I2.b$d$d$g) o6).$init(o7, o8, o9, o10, o11, o12, o13);
                case 16:
                    o1 = o3;
                    block = 42; continue;
                case 17:
                    i5 = (o1 instanceof api.N0.k$f ? 1 : 0);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.I2.b$d$d$l.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$f.class);
                    o8 = ((api.N0.k$f) o1).a();
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i7 = 0;
                    o7 = null;
                    i14 = 0;
                    o14 = null;
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.b$d$d$l) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 19:
                    i5 = (o1 instanceof api.N0.k$s ? 1 : 0);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o3 = api.I2.b$d$d$l.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$s.class);
                    o7 = ((api.N0.k$s) o1).c();
                    o8 = ((api.N0.k$s) o1).a();
                    o14 = ((api.N0.k$s) o1).d();
                    i4 = ((api.N0.k$s) o1).b();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.k$s) o1).e();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.b$d$d$l) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 21:
                    i5 = (o1 instanceof api.N0.k$j ? 1 : 0);
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o3 = api.I2.b$d$d$f.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$j.class);
                    o7 = ((api.N0.k$j) o1).c();
                    o8 = ((api.N0.k$j) o1).a();
                    o14 = ((api.N0.k$j) o1).d();
                    i4 = ((api.N0.k$j) o1).b();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.k$j) o1).e();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.b$d$d$f) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 23:
                    i5 = (o1 instanceof api.N0.k$c ? 1 : 0);
                    if (i5 == 0) { block = 25; continue; }
                case 24:
                    o3 = api.I2.b$d$d$b.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$c.class);
                    o7 = ((api.N0.k$c) o1).c();
                    o8 = ((api.N0.k$c) o1).a();
                    o14 = ((api.N0.k$c) o1).d();
                    i4 = ((api.N0.k$c) o1).b();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.k$c) o1).e();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.b$d$d$b) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 25:
                    i5 = (o1 instanceof api.N0.k$b ? 1 : 0);
                    if (i5 == 0) { block = 27; continue; }
                case 26:
                    o3 = api.I2.b$d$d$a.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$b.class);
                    o11 = ((api.N0.k$b) o1).f();
                    o12 = ((api.N0.k$b) o1).c();
                    i13 = ((api.N0.k$b) o1).a();
                    i14 = ((api.N0.k$b) o1).e();
                    o5 = ((api.N0.k$b) o1).c();
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o5);
                    o16 = o4;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o17 = ((api.N0.k$b) o1).b();
                    o18 = ((api.N0.k$b) o1).d();
                    o10 = o3;
                    o15 = o2;
                    ((api.I2.b$d$d$a) o10).$init(o11, o12, i13, i14, o15, o16, o17, o18);
                    block = 16; continue;
                case 27:
                    i5 = (o1 instanceof api.N0.k$o ? 1 : 0);
                    if (i5 == 0) { block = 29; continue; }
                case 28:
                    o1 = bridge.Runtime.cast(o1, api.N0.k$o.class);
                    o11 = ((api.N0.k$o) o1).g();
                    o12 = ((api.N0.k$o) o1).b();
                    i13 = ((api.N0.k$o) o1).a();
                    i14 = ((api.N0.k$o) o1).e();
                    o15 = ((api.N0.k$o) o1).c();
                    o5 = ((api.N0.k$o) o1).c();
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o5);
                    o18 = o4;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o4 = ((api.N0.k$o) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o19 = ((api.N0.k$o) o1).d();
                    o1 = api.I2.b$d$d$j.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.b$d$d$j) o10).$init(o11, o12, i13, i14, o15, o16, o17, o18, o19);
                    block = 42; continue;
                case 29:
                    i5 = (o1 instanceof api.N0.k$n ? 1 : 0);
                    if (i5 == 0) { block = 36; continue; }
                case 30:
                    o1 = bridge.Runtime.cast(o1, api.N0.k$n.class);
                    o15 = ((api.N0.k$n) o1).f();
                    o11 = ((api.N0.k$n) o1).b();
                    i12 = ((api.N0.k$n) o1).a();
                    i13 = ((api.N0.k$n) o1).e();
                    o14 = ((api.N0.k$n) o1).c();
                    o5 = ((api.N0.k$n) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o3 = ((api.N0.k$n) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o3);
                    o18 = o3;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o19 = ((api.N0.k$n) o1).d();
                    o3 = ((api.N0.k$n) o1).f();
                    o4 = api.N0.k$m.Family;
                    if (o3 != o4) { block = 34; continue; }
                case 31:
                    o1 = ((api.N0.k$n) o1).b();
                    o3 = api.N0.k$l$a.e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 == 0) { block = 34; continue; }
                case 32:
                    i1 = 1;
                case 33:
                    i20 = i1;
                    block = 35; continue;
                case 34:
                    i1 = 0;
                    o1 = null;
                    block = 33; continue;
                case 35:
                    o1 = api.I2.b$d$d$i.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.b$d$d$i) o10).$init(o11, i12, i13, o14, o15, o16, o17, o18, o19, i20);
                    block = 42; continue;
                case 36:
                    i5 = (o1 instanceof api.N0.k$e ? 1 : 0);
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    o3 = api.I2.b$d$d$c.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.k$e.class);
                    o1 = ((api.N0.k$e) o1).a();
                    ((api.I2.b$d$d$c) o3).$init(o1, o2);
                    block = 16; continue;
                case 38:
                    i5 = (o1 instanceof api.N0.k$p ? 1 : 0);
                    if (i5 == 0) { block = 40; continue; }
                case 39:
                    o1 = bridge.Runtime.cast(o1, api.N0.k$p.class);
                    o14 = ((api.N0.k$p) o1).g();
                    i11 = ((api.N0.k$p) o1).a();
                    i12 = ((api.N0.k$p) o1).e();
                    o13 = ((api.N0.k$p) o1).c();
                    o15 = ((api.N0.k$p) o1).f();
                    o5 = ((api.N0.k$p) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o3 = ((api.N0.k$p) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o3);
                    o18 = o3;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o19 = ((api.N0.k$p) o1).b();
                    o20 = ((api.N0.k$p) o1).d();
                    o1 = api.I2.b$d$d$k.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.b$d$d$k) o10).$init(i11, i12, o13, o14, o15, o16, o17, o18, o19, o20);
                    block = 42; continue;
                case 40:
                    i5 = (o1 instanceof api.N0.k$i ? 1 : 0);
                    if (i5 == 0) { block = 43; continue; }
                case 41:
                    o1 = bridge.Runtime.cast(o1, api.N0.k$i.class);
                    o14 = ((api.N0.k$i) o1).f();
                    i11 = ((api.N0.k$i) o1).a();
                    i12 = ((api.N0.k$i) o1).e();
                    o13 = ((api.N0.k$i) o1).c();
                    o5 = ((api.N0.k$i) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o18 = ((api.N0.k$i) o1).b();
                    o19 = ((api.N0.k$i) o1).d();
                    o1 = ((api.N0.k$i) o1).c();
                    o1 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o1);
                    o17 = o1;
                    o17 = bridge.Runtime.cast(o17, api.java.lang.String.class);
                    o1 = api.I2.b$d$d$e.$allocate();
                    o10 = o1;
                    o16 = o2;
                    ((api.I2.b$d$d$e) o10).$init(i11, i12, o13, o14, o15, o16, o17, o18, o19);
                case 42:
                    return o1;
                case 43:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** o(LN0/k;LN0/k;)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = api.M0.a.d(arg1);
                    i2 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = api.M0.a.c(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.M0.a.c(arg1);
                    if (i3 != 0) { block = 10; continue; }
                case 7:
                    iA1 = api.M0.a.d(arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 8:
                    iA1 = api.M0.a.c(arg2);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = i2;
                    block = 11; continue;
                case 10:
                    iA1 = i1;
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i1 = i2;
                case 14:
                    return i1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.b) self).e;
        o1 = ((api.I2.b) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(LN0/f;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.f$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "activation success";
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.N0.f$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "license blocked";
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.N0.f$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "license expired";
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.N0.f$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = "no available licenses";
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.N0.f$c ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = "license maxed out";
                    block = 12; continue;
                case 10:
                    iA1 = (arg1 instanceof api.N0.f$f ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = "unknown error occurred";
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(LK0/a$c;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.b) self).e;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = api.kotlin.jvm.internal.H.b(arg1);
        ((api.m3.e) o0).d(arg1);
        arg1 = ((api.I2.b) self).f;
        o0 = api.I2.b$d$b.a;
        ((api.androidx.lifecycle.MutableLiveData) arg1).setValue(o0);
        return;
    }

    /** r(LN0/l;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.b) self).f;
                    o1 = ((api.N0.l) arg1).a();
                    o1 = ((api.I2.b) self).n(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.N0.l) arg1).b();
                    arg1 = ((api.N0.l) arg1).a();
                    iA1 = ((api.I2.b) self).o(o0, arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I2.b) self).g;
                    o0 = api.e7.E.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                case 2:
                    return;
            }
        }
    }

    /** s(Z)V */
    public static void s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.b) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.I2.b) self).j = arg1;
                    oA1 = ((api.I2.b) self).f;
                    o0 = api.I2.b$d$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).setValue(o0);
                    return;
                case 2:
                    o0 = ((api.I2.b) self).f;
                    o1 = api.I2.b$d$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
                    o0 = ((api.I2.b) self).h;
                    o1 = api.I2.b$i.$allocate();
                    ((api.I2.b$i) o1).$init(self, arg1);
                    ((api.m3.P) o0).d(o1);
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.b) self).h;
        o1 = api.I2.b$j.$allocate();
        ((api.I2.b$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.I2.b) self).j = i0;
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.I2.b) self).j = i0;
        return;
    }
}
