package lowered.H;

/** H.h */
public final class h {
    /** LH/h$d; */
    public static Object p;
    /** LF2/a; */
    public static Object q;
    /** Lt1/B; */
    public Object c;
    /** Ls1/a; */
    public Object d;
    /** Lj0/a; */
    public Object e;
    /** LD/b; */
    public Object f;
    /** Lh/d; */
    public Object g;
    /** Lt3/a; */
    public Object h;
    /** Lp2/e; */
    public Object i;
    /** Lp2/M; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** LH/e; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    /** Lp2/K; */
    public Object n;
    /** LH/i; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.H.h$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H.h$d) o0).$init(o1);
        api.H.h.p = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.H.h.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.H.h.q = o0;
        return;
    }

    /** <init>(Lt1/B;Ls1/a;Lj0/a;LD/b;Lh/d;Lt3/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H.h) self).c = arg1;
        ((api.H.h) self).d = arg2;
        ((api.H.h) self).e = arg3;
        ((api.H.h) self).f = arg4;
        ((api.H.h) self).g = arg5;
        ((api.H.h) self).h = arg6;
        ((api.H.h) self).i = arg7;
        ((api.H.h) self).j = arg8;
        arg3 = api.H.h$f.e;
        arg3 = api.m6.h.a(arg3);
        ((api.H.h) self).k = arg3;
        arg3 = api.H.e.$allocate();
        ((api.H.e) arg3).$init(arg1, arg2);
        ((api.H.h) self).l = arg3;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.H.h) self).m = arg1;
        arg1 = "https-filtering-manager-permissions";
        arg1 = ((api.p2.M) arg8).b(arg1);
        ((api.H.h) self).n = arg1;
        o5 = api.H.h$a.$allocate();
        ((api.H.h$a) o5).$init(self);
        arg1 = api.H.d.class;
        o1 = api.kotlin.jvm.internal.G.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg7;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        arg6 = api.H.h$b.$allocate();
        ((api.H.h$b) arg6).$init(self);
        arg1 = api.h.d$e.class;
        arg2 = api.kotlin.jvm.internal.G.b(arg1);
        iA3 = 0;
        arg3 = null;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg7;
        ((api.p2.e) arg1).c(arg2, iA3, iA4, iA5, arg6);
        arg1 = api.H.h.q;
        arg2 = "HTTPS filtering manager is initialized";
        ((api.F2.a) arg1).info(arg2);
        return;
    }

    /** O0(LH/h;)LD/b; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.H.h) arg1).f;
        return arg1;
    }

    /** R1(LH/h;Lh/d$e;)V */
    public static void R1(Object arg1, Object arg2) throws Throwable {
        ((api.H.h) arg1).q2(arg2);
        return;
    }

    /** S1(LH/h;LH/d;)V */
    public static void S1(Object arg1, Object arg2) throws Throwable {
        ((api.H.h) arg1).r2(arg2);
        return;
    }

    /** q2(Lh/d$e;)V */
    public static void q2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.h) self).n;
        o1 = api.H.h$g.$allocate();
        ((api.H.h$g) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** z0(LH/h;)Lp2/e; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.H.h) arg1).i;
        return arg1;
    }

    /** I()LH/g$b; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.H.g$b.$allocate();
        o1 = ((api.H.h) self).s2();
        ((api.H.g$b) o0).$init(o1);
        return o0;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.h) self).W1();
        return o0;
    }

    /** T1(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object T1(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\"";
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    oA2 = ((api.H.h) self).i2();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg2 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "$app=";
                    i3 = 0;
                    o3 = null;
                    arg2 = api.V7.o.P(arg1, o2, i3, arg2, o1);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 5:
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o2 = "$app";
                    o3 = "\"$app";
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.V7.o.G(o1, o2, o3, i4, i5, o6);
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 6:
                    oA2 = ((api.H.h) self).j2();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 8:
                    return arg1;
            }
        }
    }

    /** U1()Ljava/util/List; */
    public static Object U1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).X1();
                    o1 = ((api.H.h) self).Y1();
                    o0 = api.n6.q.H0(o0, o1);
                    o1 = ((api.H.h) self).e2();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = ((api.H.h) self).f2();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = ((api.H.h) self).d2();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    o2 = ((api.H.h) self).T1(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** V1()Ljava/util/List; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).b2();
                    o1 = ((api.H.h) self).g2();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.H.h) self).T1(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** W1()LU/a; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i15 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.H.h) o0).c;
                    o3 = ((api.t1.B) o1).n();
                    i1 = ((api.H.h) self).l2();
                    o4 = api.java.lang.Boolean.valueOf(i1);
                    o5 = ((api.H.h) self).o2();
                    i1 = ((api.H.h) self).Z1();
                    o6 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.h) self).c2();
                    o7 = api.java.lang.Boolean.valueOf(i1);
                    o8 = ((api.H.h) self).X1();
                    o9 = ((api.H.h) self).b2();
                    o10 = ((api.H.h) self).d2();
                    o11 = ((api.H.h) self).f2();
                    o12 = ((api.H.h) self).Y1();
                    o13 = ((api.H.h) self).e2();
                    o14 = ((api.H.h) self).g2();
                    o15 = ((api.H.h) self).i2();
                    o16 = ((api.H.h) self).j2();
                    i1 = ((api.H.h) self).h2();
                    o17 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.h) self).m2();
                    o18 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.h) self).p2();
                    o19 = api.java.lang.Boolean.valueOf(i1);
                    o1 = ((api.H.h) self).h1();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i20 = ((api.java.util.Iterator) o1).hasNext();
                    if (i20 == 0) { block = 6; continue; }
                case 2:
                    o20 = ((api.java.util.Iterator) o1).next();
                    o20 = bridge.Runtime.cast(o20, api.D.a.class);
                    o0 = ((api.o1.m) o20).d();
                    o21 = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    o22 = o15;
                    i15 = 10;
                    i15 = api.n6.q.x(o0, i15);
                    ((api.java.util.ArrayList) o1).$init(i15);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o0).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o0).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o23 = o0;
                    o0 = ((api.o1.m) o20).b();
                    o0 = api.m6.t.a(o15, o0);
                    ((api.java.util.Collection) o1).add(o0);
                    o0 = o23;
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o2, o1);
                    o0 = self;
                    o1 = o21;
                    o15 = o22;
                    block = 1; continue;
                case 6:
                    o22 = o15;
                    o20 = api.n6.L.s(o2);
                    o0 = api.U.a.$allocate();
                    o2 = o0;
                    ((api.U.a) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    return o0;
            }
        }
    }

    /** X1()Ljava/util/List; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).p();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.t4.b.a;
                    o1 = "/preset/https/ssl_allow_list.txt";
                    i2 = 1;
                    o0 = ((api.t4.b) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** Y1()Ljava/util/List; */
    public static Object Y1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** Z1()Z */
    public static int Z1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** a2()LH/h$c; */
    public static Object a2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.h) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.H.h$c.class);
        return o0;
    }

    /** b2()Ljava/util/List; */
    public static Object b2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).r();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.t4.b.a;
                    o1 = "/preset/https/ssl_block_list.txt";
                    i2 = 1;
                    o0 = ((api.t4.b) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).d();
                case 3:
                    return o0;
            }
        }
    }

    /** c2()Z */
    public static int c2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** d2()Ljava/util/List; */
    public static Object d2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).s();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** e0()LH/g$c; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.H.h) self).s2();
                    o0 = ((api.H.h) self).o2();
                    o1 = api.H.h$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.H.h) self).V1();
                case 3:
                    o3 = o0;
                    block = 6; continue;
                case 4:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.H.h) self).U1();
                    block = 3; continue;
                case 6:
                    o10 = api.H.g$c.$allocate();
                    o1 = ((api.H.h) self).o2();
                    i4 = ((api.H.h) self).l2();
                    i5 = ((api.H.h) self).h2();
                    i6 = ((api.H.h) self).p2();
                    o0 = ((api.H.h) self).a2();
                    i7 = ((api.H.h$c) o0).k();
                    o0 = ((api.H.h) self).a2();
                    i8 = ((api.H.h$c) o0).l();
                    i9 = ((api.H.h) self).m2();
                    o0 = o10;
                    ((api.H.g$c) o0).$init(o1, o2, o3, i4, i5, i6, i7, i8, i9);
                    o0 = ((api.H.g$c) o10).h();
                    i1 = ((api.H.i) o0).c();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.H.i) o0).d();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i10 = 0;
                    o10 = null;
                case 10:
                    return o10;
            }
        }
    }

    /** e2()Ljava/util/List; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).g();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).g();
                case 2:
                    return o0;
            }
        }
    }

    /** f2()Ljava/util/List; */
    public static Object f2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).h();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** g2()Ljava/util/List; */
    public static Object g2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).o();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).i();
                case 2:
                    return o0;
            }
        }
    }

    /** h1()Ljava/util/Map; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.h) self).n;
        o1 = api.H.h$h.$allocate();
        ((api.H.h$h) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        o0 = ((api.p2.r) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** h2()Z */
    public static int h2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).m();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).j();
                case 3:
                    return i0;
            }
        }
    }

    /** i2()Ljava/util/List; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** j2()Ljava/util/List; */
    public static Object j2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).t();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** k2()Ljava/util/List; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.h) self).f;
        o0 = ((api.D.b) o0).l();
        return o0;
    }

    /** l2()Z */
    public static int l2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** m2()Z */
    public static int m2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** n2()Z */
    public static int n2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).n();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** o2()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object o2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.h) self).a2();
                    o0 = ((api.H.h$c) o0).r();
                case 2:
                    return o0;
            }
        }
    }

    /** p2()Z */
    public static int p2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).c;
                    o0 = ((api.t1.B) o0).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.h) self).a2();
                    i0 = ((api.H.h$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** r2(LH/d;)V */
    public static void r2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        arg1 = api.H.h.q;
        o0 = "HTTPS CA state may changed, let\'s reset the cache";
        ((api.F2.a) arg1).debug(o0);
        arg1 = ((api.H.h) self).l;
        ((api.H.e) arg1).o();
        arg1 = api.H.i.$allocate();
        i0 = ((api.H.h) self).n2();
        o1 = ((api.H.h) self).l;
        o1 = ((api.H.e) o1).i();
        ((api.H.i) arg1).$init(i0, o1);
        ((api.H.h) self).t2(arg1);
        return;
    }

    /** s2()LH/i; */
    public static Object s2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.H.i.$allocate();
        i1 = ((api.H.h) self).n2();
        o2 = ((api.H.h) self).l;
        o2 = ((api.H.e) o2).i();
        ((api.H.i) o0).$init(i1, o2);
        ((api.H.h) self).t2(o0);
        return o0;
    }

    /** t2(LH/i;)V */
    public static void t2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.h) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.h) self).o;
                        i1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.H.h.q;
                        o2 = ((api.H.h) self).o;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "HTTPS Filtering state changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.a) o1).info(o2);
                        ((api.H.h) self).o = arg1;
                        arg1 = ((api.H.h) self).i;
                        o1 = api.H.j.a;
                        o2 = api.H.j.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        ((api.p2.e) arg1).b(o2, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** x0()LH/f; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.H.f.$allocate();
        o1 = ((api.H.h) self).s2();
        o2 = ((api.H.h) self).h1();
        o3 = ((api.H.h) self).k2();
        o4 = ((api.H.h) self).e;
        ((api.H.f) o0).$init(o1, o2, o3, o4);
        return o0;
    }
}
