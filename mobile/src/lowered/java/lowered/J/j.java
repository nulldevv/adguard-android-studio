package lowered.J;

/** J.j */
public final class j {
    /** LJ/j$d; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    /** LE1/B; */
    public Object c;
    /** LD1/a; */
    public Object d;
    /** Lo0/a; */
    public Object e;
    /** LF/b; */
    public Object f;
    /** Lh/d; */
    public Object g;
    /** Lq4/a; */
    public Object h;
    /** Lm3/e; */
    public Object i;
    /** Lm3/N; */
    public Object j;
    /** Le7/g; */
    public Object k;
    /** LJ/e; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;
    /** Lm3/L; */
    public Object n;
    /** LJ/l; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.J.j$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J.j$d) o0).$init(o1);
        api.J.j.p = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.J.j.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.J.j.q = o0;
        return;
    }

    /** <init>(LE1/B;LD1/a;Lo0/a;LF/b;Lh/d;Lq4/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J.j) self).c = arg1;
        ((api.J.j) self).d = arg2;
        ((api.J.j) self).e = arg3;
        ((api.J.j) self).f = arg4;
        ((api.J.j) self).g = arg5;
        ((api.J.j) self).h = arg6;
        ((api.J.j) self).i = arg7;
        ((api.J.j) self).j = arg8;
        arg3 = api.J.j$i.e;
        arg3 = api.e7.h.b(arg3);
        ((api.J.j) self).k = arg3;
        arg3 = api.J.e.$allocate();
        ((api.J.e) arg3).$init(arg1, arg2);
        ((api.J.j) self).l = arg3;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.J.j) self).m = arg1;
        arg1 = "https-filtering-manager-permissions";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.J.j) self).n = arg1;
        o5 = api.J.j$a.$allocate();
        ((api.J.j$a) o5).$init(self);
        arg1 = api.J.d.class;
        o1 = api.kotlin.jvm.internal.H.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg7;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        arg6 = api.J.j$b.$allocate();
        ((api.J.j$b) arg6).$init(self);
        arg1 = api.h.d$e.class;
        arg2 = api.kotlin.jvm.internal.H.b(arg1);
        iA3 = 0;
        arg3 = null;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg7;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        arg1 = api.J.j.q;
        arg2 = "HTTPS filtering manager is initialized";
        ((api.C3.a) arg1).info(arg2);
        return;
    }

    /** D(LJ/j;)Lm3/e; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.J.j) arg1).i;
        return arg1;
    }

    /** Gb(Lh/d$e;)V */
    public static void Gb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$p.$allocate();
        ((api.J.j$p) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** K1()LC3/a; */
    public static Object K1() throws Throwable {
        Object o0 = null;
        o0 = api.J.j.q;
        return o0;
    }

    /** O2(LJ/j;LJ/d;)V */
    public static void O2(Object arg1, Object arg2) throws Throwable {
        ((api.J.j) arg1).Hb(arg2);
        return;
    }

    /** R0(LJ/j;LJ/q;)LJ/a; */
    public static Object R0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J.j) arg1).xb(arg2);
        return arg1;
    }

    /** S2(LJ/j;Lkotlin/jvm/functions/Function1;)V */
    public static void S2(Object arg1, Object arg2) throws Throwable {
        ((api.J.j) arg1).Xb(arg2);
        return;
    }

    /** U0(LJ/j;)Lq4/a; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.J.j) arg1).h;
        return arg1;
    }

    /** c2(LJ/j;)LF/b; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.J.j) arg1).f;
        return arg1;
    }

    /** e2(LJ/j;Lh/d$e;)V */
    public static void e2(Object arg1, Object arg2) throws Throwable {
        ((api.J.j) arg1).Gb(arg2);
        return;
    }

    /** z(LJ/j;)Lh/d; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.J.j) arg1).g;
        return arg1;
    }

    /** A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void A1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).A1(arg1);
        return;
    }

    /** A5(LY/a;)V */
    public static void A5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Y.a) arg1).r();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.J.j) self).c;
                    o1 = ((api.E1.B) o1).W3();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.J.j) self).c;
                    ((api.E1.B) o1).Z3(o0);
                case 3:
                    o0 = ((api.Y.a) arg1).o();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).F();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.J.j) self).K4(i0);
                case 6:
                    o0 = ((api.Y.a) arg1).s();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.J.j) self).v1();
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    ((api.J.j) self).A1(o0);
                case 9:
                    o0 = ((api.Y.a) arg1).e();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).T9();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.J.j) self).Kb(i0);
                case 12:
                    o0 = ((api.Y.a) arg1).g();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).wb();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.J.j) self).Mb(i0);
                case 15:
                    o0 = ((api.Y.a) arg1).c();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.J.j) self).eb();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    ((api.J.j) self).Ib(o0);
                case 18:
                    o0 = ((api.Y.a) arg1).f();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.J.j) self).a8();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.J.j) self).Lb(o0);
                case 21:
                    o0 = ((api.Y.a) arg1).h();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.J.j) self).w2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.J.j) self).Nb(o0);
                case 24:
                    o0 = ((api.Y.a) arg1).j();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.J.j) self).Bb();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.J.j) self).Pb(o0);
                case 27:
                    o0 = ((api.Y.a) arg1).d();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.J.j) self).E();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.J.j) self).Jb(o0);
                case 30:
                    o0 = ((api.Y.a) arg1).i();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.J.j) self).Ab();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.J.j) self).Ob(o0);
                case 33:
                    o0 = ((api.Y.a) arg1).k();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.J.j) self).Cb();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    ((api.J.j) self).Qb(o0);
                case 36:
                    o0 = ((api.Y.a) arg1).m();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    o1 = ((api.J.j) self).Db();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 39; continue; }
                case 38:
                    ((api.J.j) self).Rb(o0);
                case 39:
                    o0 = ((api.Y.a) arg1).n();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    o1 = ((api.J.j) self).Eb();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    ((api.J.j) self).Sb(o0);
                case 42:
                    o0 = ((api.Y.a) arg1).l();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).M1();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.J.j) self).Na(i0);
                case 45:
                    o0 = ((api.Y.a) arg1).q();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).o2();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.J.j) self).x6(i0);
                case 48:
                    o0 = ((api.Y.a) arg1).t();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.j) self).D3();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.J.j) self).t9(i0);
                case 51:
                    o0 = ((api.J.j) self).n;
                    o1 = api.J.j$h.$allocate();
                    ((api.J.j$h) o1).$init(arg1, self);
                    arg1 = api.m3.Q.a(o0, o1);
                    ((api.m3.s) arg1).c();
                    return;
            }
        }
    }

    /** Ab()Ljava/util/List; */
    public static Object Ab(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).N3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).g();
                case 2:
                    return o0;
            }
        }
    }

    /** B4()LJ/l; */
    public static Object B4(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.J.l.$allocate();
        i1 = ((api.J.j) self).Fb();
        o2 = ((api.J.j) self).l;
        o2 = ((api.J.e) o2).o();
        ((api.J.l) o0).$init(i1, o2);
        ((api.J.j) self).Ub(o0);
        return o0;
    }

    /** B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object B6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "getFilterHttpsTraffic";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$z.$allocate();
        ((api.J.j$z) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** B8(Ljava/lang/String;)LD1/g; */
    public static Object B8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J.j) self).f;
        o1 = api.F.b$e.HttpsFiltering;
        arg1 = ((api.F.b) o0).m(o1, arg1);
        return arg1;
    }

    /** Bb()Ljava/util/List; */
    public static Object Bb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).Q3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** C1()Ljava/util/Map; */
    public static Object C1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$q.$allocate();
        ((api.J.j$q) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** C7()LY/a; */
    public static Object C7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i15 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.J.j) o0).c;
                    o3 = ((api.E1.B) o1).W3();
                    i1 = ((api.J.j) self).F();
                    o4 = api.java.lang.Boolean.valueOf(i1);
                    o5 = ((api.J.j) self).v1();
                    i1 = ((api.J.j) self).T9();
                    o6 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.j) self).wb();
                    o7 = api.java.lang.Boolean.valueOf(i1);
                    o8 = ((api.J.j) self).eb();
                    o9 = ((api.J.j) self).a8();
                    o10 = ((api.J.j) self).w2();
                    o11 = ((api.J.j) self).Bb();
                    o12 = ((api.J.j) self).E();
                    o13 = ((api.J.j) self).Ab();
                    o14 = ((api.J.j) self).Cb();
                    o15 = ((api.J.j) self).Db();
                    o16 = ((api.J.j) self).Eb();
                    i1 = ((api.J.j) self).M1();
                    o17 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.j) self).o2();
                    o18 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.j) self).D3();
                    o19 = api.java.lang.Boolean.valueOf(i1);
                    o1 = ((api.J.j) self).C1();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i20 = ((api.java.util.Iterator) o1).hasNext();
                    if (i20 == 0) { block = 6; continue; }
                case 2:
                    o20 = ((api.java.util.Iterator) o1).next();
                    o20 = bridge.Runtime.cast(o20, api.F.a.class);
                    o0 = ((api.z1.m) o20).d();
                    o21 = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    o22 = o15;
                    i15 = 10;
                    i15 = api.f7.q.x(o0, i15);
                    ((api.java.util.ArrayList) o1).$init(i15);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o0).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o0).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o23 = o0;
                    o0 = ((api.z1.m) o20).b();
                    o0 = api.e7.t.a(o15, o0);
                    ((api.java.util.Collection) o1).add(o0);
                    o0 = o23;
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o2, o1);
                    o0 = self;
                    o1 = o21;
                    o15 = o22;
                    block = 1; continue;
                case 6:
                    o22 = o15;
                    o20 = api.f7.L.s(o2);
                    o0 = api.Y.a.$allocate();
                    o2 = o0;
                    ((api.Y.a) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    return o0;
            }
        }
    }

    /** Cb()Ljava/util/List; */
    public static Object Cb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).X3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).i();
                case 2:
                    return o0;
            }
        }
    }

    /** D3()Z */
    public static int D3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).D3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** Db()Ljava/util/List; */
    public static Object Db(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).L3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** E()Ljava/util/List; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).E();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** E8(Landroid/net/Uri;LJ/q;)V */
    public static void E8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.J.j) self).j;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.J.j$o.$allocate();
        ((api.J.j$o) o1).$init(self, arg2, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Eb()Ljava/util/List; */
    public static Object Eb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).f4();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** F()Z */
    public static int F(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** Fb()Z */
    public static int Fb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).W3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** G1()LJ/i$d; */
    public static Object G1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J.i$d.$allocate();
        o1 = ((api.J.j) self).B4();
        ((api.J.i$d) o0).$init(o1);
        return o0;
    }

    /** H4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int H4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 5; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 != i2) { block = 4; continue; }
                case 2:
                    arg1 = ((api.J.j) self).Cb();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 != 0) { block = 8; continue; }
                case 3:
                    i0 = i1;
                    block = 8; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.J.j) self).Ab();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 6:
                    arg1 = ((api.J.j) self).Bb();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** Hb(LJ/d;)V */
    public static void Hb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        arg1 = api.J.j.q;
        o0 = "HTTPS CA state may changed, let\'s reset the cache";
        ((api.C3.a) arg1).debug(o0);
        arg1 = ((api.J.j) self).l;
        ((api.J.e) arg1).F();
        arg1 = api.J.l.$allocate();
        i0 = ((api.J.j) self).Fb();
        o1 = ((api.J.j) self).l;
        o1 = ((api.J.e) o1).o();
        ((api.J.l) arg1).$init(i0, o1);
        ((api.J.j) self).Ub(arg1);
        return;
    }

    /** Ib(Ljava/util/List;)V */
    public static void Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).c4(arg1);
        return;
    }

    /** J4()LJ/f; */
    public static Object J4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).l;
        o0 = ((api.J.e) o0).h();
        return o0;
    }

    /** J7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V */
    public static void J7(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.J.j) self).eb();
                    i0 = ((api.java.util.List) o0).contains(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.J.j$f.$allocate();
                    ((api.J.j$f) arg1).$init(arg2);
                    ((api.J.j) self).Xb(arg1);
                    return;
                case 3:
                    o0 = api.J.j$g.$allocate();
                    ((api.J.j$g) o0).$init(arg3, arg2);
                    arg2 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 7; continue; }
                case 4:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    ((api.J.j) self).Wb(o0);
                    block = 8; continue;
                case 7:
                    ((api.J.j) self).Vb(o0);
                case 8:
                    return;
            }
        }
    }

    /** Jb(Ljava/util/List;)V */
    public static void Jb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).a4(arg1);
        return;
    }

    /** K4(Z)V */
    public static void K4(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).G3(oA1);
        return;
    }

    /** K5(LJ/q;)Ljava/lang/String; */
    public static Object K5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.J.j) self).yb(arg1);
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "ddMM_HHmmss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.java.text.DateFormat) o0).format(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "_";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append(o0);
        arg1 = ".crt";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        return arg1;
    }

    /** Kb(Z)V */
    public static void Kb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).K3(oA1);
        return;
    }

    /** Lb(Ljava/util/List;)V */
    public static void Lb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).U3(arg1);
        return;
    }

    /** M1()Z */
    public static int M1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).M1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).j();
                case 3:
                    return i0;
            }
        }
    }

    /** Mb(Z)V */
    public static void Mb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).S3(oA1);
        return;
    }

    /** N6()Ljava/util/List; */
    public static Object N6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).eb();
                    o1 = ((api.J.j) self).E();
                    o0 = api.f7.q.H0(o0, o1);
                    o1 = ((api.J.j) self).Ab();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = ((api.J.j) self).Bb();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = ((api.J.j) self).w2();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    o2 = ((api.J.j) self).s6(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** Na(Z)V */
    public static void Na(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).F3(oA1);
        return;
    }

    /** Nb(Ljava/util/List;)V */
    public static void Nb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).I3(arg1);
        return;
    }

    /** Ob(Ljava/util/List;)V */
    public static void Ob(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).h4(arg1);
        return;
    }

    /** Pb(Ljava/util/List;)V */
    public static void Pb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).e4(arg1);
        return;
    }

    /** Qb(Ljava/util/List;)V */
    public static void Qb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).P3(arg1);
        return;
    }

    /** R2()LJ/i$e; */
    public static Object R2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.J.j) self).B4();
                    o0 = ((api.J.j) self).v1();
                    o1 = api.J.j$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.J.j) self).o7();
                case 3:
                    o3 = o0;
                    block = 6; continue;
                case 4:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.J.j) self).N6();
                    block = 3; continue;
                case 6:
                    o10 = api.J.i$e.$allocate();
                    o1 = ((api.J.j) self).v1();
                    i4 = ((api.J.j) self).F();
                    i5 = ((api.J.j) self).M1();
                    i6 = ((api.J.j) self).D3();
                    o0 = ((api.J.j) self).fa();
                    i7 = ((api.J.j$c) o0).k();
                    o0 = ((api.J.j) self).fa();
                    i8 = ((api.J.j$c) o0).l();
                    i9 = ((api.J.j) self).o2();
                    o0 = o10;
                    ((api.J.i$e) o0).$init(o1, o2, o3, i4, i5, i6, i7, i8, i9);
                    o0 = ((api.J.i$e) o10).h();
                    i1 = ((api.J.l) o0).e();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.J.l) o0).f();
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

    /** R7(Z)V */
    public static void R7(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.J.j.q;
                        o1 = ((api.J.j) self).c;
                        o1 = ((api.E1.B) o1).W3();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Request \'enable/disable HTTPS filtering\' received, the current state is ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o1);
                        o1 = ", the new one is ";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.a) o0).info(o1);
                        i0 = ((api.J.j) self).Fb();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        ((api.J.j) self).Tb(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Rb(Ljava/util/List;)V */
    public static void Rb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).J3(arg1);
        return;
    }

    /** S8()Ljava/util/List; */
    public static Object S8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).f;
                    o0 = ((api.F.b) o0).n();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.g.class);
                    o2 = ((api.D1.g) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** Sb(Ljava/util/List;)V */
    public static void Sb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).c;
        ((api.E1.B) o0).O3(arg1);
        return;
    }

    /** T4()V */
    public static void T4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).G3(o1);
        return;
    }

    /** T6(ILkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object T6(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "getFilterHttpsTraffic";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$y.$allocate();
        ((api.J.j$y) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** T9()Z */
    public static int T9(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).T3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** Tb(Z)V */
    public static void Tb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).Z3(oA1);
        return;
    }

    /** Ua(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int Ua(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.j) self).Eb();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.j) self).Db();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                case 5:
                    return iA1;
            }
        }
    }

    /** Ub(LJ/l;)V */
    public static void Ub(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.J.j) self).o;
                        i1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.J.j.q;
                        o2 = ((api.J.j) self).o;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "HTTPS Filtering state changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o1).info(o2);
                        ((api.J.j) self).o = arg1;
                        arg1 = ((api.J.j) self).i;
                        o1 = api.J.m.a;
                        o2 = api.J.m.class;
                        o2 = api.kotlin.jvm.internal.H.b(o2);
                        ((api.m3.e) arg1).a(o2, o1);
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
                        arg1 = api.e7.E.a;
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

    /** V7(LJ/q;)Landroid/content/Intent; */
    public static Object V7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "certificateType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.J.j) self).xb(arg1);
                    arg1 = ((api.J.j) self).zb(arg1);
                    o1 = api.J.j.q;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'create an intent to install CA ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " to the system\' received";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.a) o1).info(o2);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.J.a) o0).a();
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.android.security.KeyChain.createInstallIntent();
                        o3 = "name";
                        ((api.android.content.Intent) o1).putExtra$2(o3, arg1);
                        o3 = "CERT";
                        ((api.android.content.Intent) o1).putExtra$3(o3, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o3 = "Can\'t create an intent to install CA ";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        o3 = " to the system: can\'t get the certificate or it is null";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.a) o1).warn(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return o2;
                case 7:
                    o1 = api.J.j.q;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error while creating an \'install CA to System\' intent for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o1).error(arg1, o0);
                    o1 = o2;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.J.j) self).l;
                    ((api.J.e) arg1).F();
                    o2 = o1;
                case 10:
                    return o2;
            }
        }
    }

    /** Vb(Lkotlin/jvm/functions/Function1;)V */
    public static void Vb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).E();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Jb(o0);
        return;
    }

    /** W7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void W7(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.J.j$A.$allocate();
                    ((api.J.j$A) o0).$init(arg3, arg2);
                    arg2 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.J.j) self).ac(o0);
                    block = 5; continue;
                case 4:
                    ((api.J.j) self).Yb(o0);
                    ((api.J.j) self).Zb(o0);
                case 5:
                    return;
            }
        }
    }

    /** Wb(Lkotlin/jvm/functions/Function1;)V */
    public static void Wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).a8();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Lb(o0);
        return;
    }

    /** Xa()V */
    public static void Xa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).F3(o1);
        return;
    }

    /** Xb(Lkotlin/jvm/functions/Function1;)V */
    public static void Xb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).w2();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Nb(o0);
        return;
    }

    /** Y6()V */
    public static void Y6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).A1(o1);
        return;
    }

    /** Yb(Lkotlin/jvm/functions/Function1;)V */
    public static void Yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).Ab();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Ob(o0);
        return;
    }

    /** Zb(Lkotlin/jvm/functions/Function1;)V */
    public static void Zb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).Bb();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Pb(o0);
        return;
    }

    /** a4()Ljava/util/List; */
    public static Object a4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).f;
        o0 = ((api.F.b) o0).o();
        return o0;
    }

    /** a8()Ljava/util/List; */
    public static Object a8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).b4();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.x5.b.a;
                    o1 = "/preset/https/ssl_block_list.txt";
                    i2 = 1;
                    o0 = ((api.x5.b) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).d();
                case 3:
                    return o0;
            }
        }
    }

    /** aa(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int aa(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.j) self).a8();
                    i0 = ((api.java.util.List) arg1).contains(arg2);
                    block = 9; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.j) self).E();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 != 0) { block = 9; continue; }
                case 5:
                    arg1 = ((api.J.j) self).eb();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.J.j) self).w2();
                    iA1 = ((api.java.util.List) arg1).contains(arg2);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** ac(Lkotlin/jvm/functions/Function1;)V */
    public static void ac(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).Cb();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.j) self).Qb(o0);
        return;
    }

    /** b6(LJ/k;)V */
    public static void b6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "httpsFilteringSettingsFromLink";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.J.k) arg1).a();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).W3();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.j) self).c;
                    ((api.E1.B) o0).Z3(arg1);
                case 3:
                    return;
            }
        }
    }

    /** bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V */
    public static void bc(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.J.j) self).Eb();
                    arg1 = api.f7.q.b1(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.J.j) self).Sb(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.J.j) self).Db();
                    arg1 = api.f7.q.b1(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.J.j) self).Rb(arg1);
                case 5:
                    return;
            }
        }
    }

    /** c8(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I */
    public static int c8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o0).$init();
                    i1 = -1;
                    ((api.kotlin.jvm.internal.E) o0).e = i1;
                    o1 = api.J.j$e.a;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = api.J.j$t.$allocate();
                    ((api.J.j$t) o1).$init(o0, arg2);
                    ((api.J.j) self).Wb(o1);
                    o1 = api.J.j$u.$allocate();
                    ((api.J.j$u) o1).$init(arg2);
                    ((api.J.j) self).ac(o1);
                    block = 5; continue;
                case 4:
                    o1 = api.J.j$r.$allocate();
                    ((api.J.j$r) o1).$init(o0, arg2, self);
                    ((api.J.j) self).Vb(o1);
                    o1 = api.J.j$s.$allocate();
                    ((api.J.j$s) o1).$init(arg2);
                    ((api.J.j) self).Yb(o1);
                case 5:
                    o1 = api.J.j$v.$allocate();
                    ((api.J.j$v) o1).$init(arg2);
                    ((api.J.j) self).bc(arg1, o1);
                    iA1 = ((api.kotlin.jvm.internal.E) o0).e;
                    return iA1;
            }
        }
    }

    /** eb()Ljava/util/List; */
    public static Object eb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).Y3();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.x5.b.a;
                    o1 = "/preset/https/ssl_allow_list.txt";
                    i2 = 1;
                    o0 = ((api.x5.b) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** fa()LJ/j$c; */
    public static Object fa(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J.j$c.class);
        return o0;
    }

    /** i7()Lm3/s; */
    public static Object i7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$x.$allocate();
        ((api.J.j$x) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** j8()V */
    public static void j8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).Z3(o1);
        return;
    }

    /** k9(LJ/q;)LJ/g; */
    public static Object k9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J.j) self).l;
        o0 = ((api.J.e) o0).C(arg1);
        o1 = api.J.j.q;
        arg1 = ((api.java.lang.Enum) arg1).name();
        o2 = ((api.J.g) o0).a();
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "HTTPS CA ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(arg1);
        arg1 = " remove result: ";
        ((api.java.lang.StringBuilder) o3).append(arg1);
        ((api.java.lang.StringBuilder) o3).append(o2);
        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.C3.a) o1).debug(arg1);
        return o0;
    }

    /** m4()LJ/h; */
    public static Object m4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.J.h.$allocate();
        o1 = ((api.J.j) self).B4();
        o2 = ((api.J.j) self).C1();
        o3 = ((api.J.j) self).a4();
        o4 = ((api.J.j) self).e;
        ((api.J.h) o0).$init(o1, o2, o3, o4);
        return o0;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Y.a.class);
        ((api.J.j) self).A5(arg1);
        return;
    }

    /** o2()Z */
    public static int o2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).o2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** o7()Ljava/util/List; */
    public static Object o7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).a8();
                    o1 = ((api.J.j) self).Cb();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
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
                    o2 = ((api.J.j) self).s6(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** p8(I)Lm3/s; */
    public static Object p8(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.J.j) self).n;
        o1 = api.J.j$w.$allocate();
        ((api.J.j$w) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** p9()V */
    public static void p9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).g4(o1);
        return;
    }

    /** s6(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object s6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\"";
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    oA2 = ((api.J.j) self).Db();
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
                    arg2 = api.N8.o.P(arg1, o2, i3, arg2, o1);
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
                    arg1 = api.N8.o.G(o1, o2, o3, i4, i5, o6);
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 6:
                    oA2 = ((api.J.j) self).Eb();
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

    /** s7()V */
    public static void s7(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).l;
        ((api.J.e) o0).e();
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).C7();
        return o0;
    }

    /** t4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void t4(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.J.j$B.$allocate();
        ((api.J.j$B) o0).$init(arg3, arg2);
        ((api.J.j) self).bc(arg1, o0);
        return;
    }

    /** t9(Z)V */
    public static void t9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).d4(oA1);
        return;
    }

    /** ta()V */
    public static void ta(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.j) self).l;
        ((api.J.e) o0).f();
        return;
    }

    /** u4()V */
    public static void u4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.j) self).c;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).d4(o1);
        return;
    }

    /** u7(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void u7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.J.j$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).P3(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).O3(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).U3(o1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).e4(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).h4(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).a4(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).J3(o1);
                    arg1 = ((api.J.j) self).c;
                    ((api.E1.B) arg1).I3(o1);
                case 5:
                    return;
            }
        }
    }

    /** v1()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object v1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).v1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).r();
                case 2:
                    return o0;
            }
        }
    }

    /** w2()Ljava/util/List; */
    public static Object w2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).w2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.j) self).fa();
                    o0 = ((api.J.j$c) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** w4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V */
    public static void w4(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "oldRule";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "newRule";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o0).$init();
                    i1 = -1;
                    ((api.kotlin.jvm.internal.E) o0).e = i1;
                    o1 = api.J.j$e.a;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = api.J.j$m.$allocate();
                    ((api.J.j$m) o1).$init(o0, arg2, arg3);
                    ((api.J.j) self).Wb(o1);
                    block = 5; continue;
                case 4:
                    o1 = api.J.j$j.$allocate();
                    ((api.J.j$j) o1).$init(o0, arg2, self, arg3);
                    ((api.J.j) self).Vb(o1);
                    o0 = api.J.j$k.$allocate();
                    ((api.J.j$k) o0).$init(self, arg2);
                    ((api.J.j) self).Xb(o0);
                    o0 = api.J.j$l.$allocate();
                    ((api.J.j$l) o0).$init(self, arg2, arg3);
                    ((api.J.j) self).Vb(o0);
                case 5:
                    o0 = api.J.j$n.$allocate();
                    ((api.J.j$n) o0).$init(arg2, arg4, arg3);
                    ((api.J.j) self).bc(arg1, o0);
                    return;
            }
        }
    }

    /** wb()Z */
    public static int wb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.j) self).c;
                    o0 = ((api.E1.B) o0).V3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.j) self).fa();
                    i0 = ((api.J.j$c) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** x6(Z)V */
    public static void x6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.j) self).c;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.B) o0).g4(oA1);
        return;
    }

    /** xb(LJ/q;)LJ/a; */
    public static Object xb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.j$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.j) self).l;
                    arg1 = ((api.J.e) arg1).q();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.j) self).l;
                    arg1 = ((api.J.e) arg1).v();
                case 5:
                    return arg1;
            }
        }
    }

    /** y7(Ljava/lang/String;)Z */
    public static int y7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.J.j) self).f;
        iA1 = ((api.F.b) o0).t(arg1);
        return iA1;
    }

    /** yb(LJ/q;)Ljava/lang/String; */
    public static Object yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.j$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.j) self).d;
                    arg1 = ((api.D1.a) arg1).u();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.j) self).d;
                    arg1 = ((api.D1.a) arg1).s();
                case 5:
                    return arg1;
            }
        }
    }

    /** zb(LJ/q;)Ljava/lang/String; */
    public static Object zb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.j$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.j) self).d;
                    arg1 = ((api.D1.a) arg1).j();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.j) self).d;
                    arg1 = ((api.D1.a) arg1).n();
                case 5:
                    return arg1;
            }
        }
    }
}
