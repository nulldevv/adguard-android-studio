package lowered.y8;

/** y8.d */
public final class d {
    /** Lz8/i; */
    public Object A;
    /** Lz8/j; */
    public Object B;
    /** Lz8/i; */
    public Object C;
    /** Lz8/j; */
    public Object D;
    /** Lw8/A$a; */
    public Object E;
    /** LK7/g; */
    public Object F;
    /** Ld8/c; */
    public Object m;
    /** Lf8/a; */
    public Object n;
    /** LJ7/b0; */
    public Object o;
    /** Li8/b; */
    public Object p;
    /** LJ7/E; */
    public Object q;
    /** LJ7/u; */
    public Object r;
    /** LJ7/f; */
    public Object s;
    /** Lw8/m; */
    public Object t;
    /** Lt8/i; */
    public Object u;
    /** Ly8/d$b; */
    public Object v;
    /** LJ7/Z; */
    public Object w;
    /** Ly8/d$c; */
    public Object x;
    /** LJ7/m; */
    public Object y;
    /** Lz8/j; */
    public Object z;

    /** <init>(Lw8/m;Ld8/c;Lf8/c;Lf8/a;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outerContext";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "classProto";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "metadataVersion";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "sourceElement";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o0 = ((api.w8.m) arg1).h();
                    i1 = ((api.d8.c) arg2).F0();
                    o1 = api.w8.y.a(arg3, i1);
                    o1 = ((api.i8.b) o1).j();
                    ((api.M7.a) self).$init(o0, o1);
                    ((api.y8.d) self).m = arg2;
                    ((api.y8.d) self).n = arg4;
                    ((api.y8.d) self).o = arg5;
                    i0 = ((api.d8.c) arg2).F0();
                    o0 = api.w8.y.a(arg3, i0);
                    ((api.y8.d) self).p = o0;
                    o0 = api.w8.B.a;
                    o1 = api.f8.b.e;
                    i2 = ((api.d8.c) arg2).E0();
                    o1 = ((api.f8.b$d) o1).d(i2);
                    o1 = bridge.Runtime.cast(o1, api.d8.k.class);
                    o1 = ((api.w8.B) o0).b(o1);
                    ((api.y8.d) self).q = o1;
                    o1 = api.f8.b.d;
                    i2 = ((api.d8.c) arg2).E0();
                    o1 = ((api.f8.b$d) o1).d(i2);
                    o1 = bridge.Runtime.cast(o1, api.d8.x.class);
                    o1 = api.w8.C.a(o0, o1);
                    ((api.y8.d) self).r = o1;
                    o1 = api.f8.b.f;
                    i2 = ((api.d8.c) arg2).E0();
                    o1 = ((api.f8.b$d) o1).d(i2);
                    o1 = bridge.Runtime.cast(o1, api.d8.c$c.class);
                    o0 = ((api.w8.B) o0).a(o1);
                    ((api.y8.d) self).s = o0;
                    o3 = ((api.d8.c) arg2).h1();
                    o1 = "getTypeParameterList(...)";
                    api.kotlin.jvm.internal.p.f(o3, o1);
                    o5 = api.f8.g.$allocate();
                    o1 = ((api.d8.c) arg2).i1();
                    o2 = "getTypeTable(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    ((api.f8.g) o5).$init(o1);
                    o1 = api.f8.h.b;
                    o2 = ((api.d8.c) arg2).k1();
                    o4 = "getVersionRequirementTable(...)";
                    api.kotlin.jvm.internal.p.f(o2, o4);
                    o6 = ((api.f8.h$a) o1).a(o2);
                    o1 = arg1;
                    o2 = self;
                    o4 = arg3;
                    o7 = arg4;
                    arg3 = ((api.w8.m) o1).a(o2, o3, o4, o5, o6, o7);
                    ((api.y8.d) self).t = arg3;
                    arg4 = api.J7.f.ENUM_CLASS;
                    if (o0 != arg4) { block = 7; continue; }
                case 1:
                    o1 = api.f8.b.m;
                    i2 = ((api.d8.c) arg2).E0();
                    o1 = ((api.f8.b$b) o1).f(i2);
                    o2 = "get(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.w8.m) arg3).c();
                    o1 = ((api.w8.k) o1).i();
                    o1 = ((api.w8.q) o1).a();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 6; continue;
                case 5:
                    i1 = 1;
                case 6:
                    o2 = api.t8.l.$allocate();
                    o3 = ((api.w8.m) arg3).h();
                    ((api.t8.l) o2).$init(o3, self, i1);
                    block = 8; continue;
                case 7:
                    o2 = api.t8.h$b.b;
                case 8:
                    ((api.y8.d) self).u = o2;
                    o1 = api.y8.d$b.$allocate();
                    ((api.y8.d$b) o1).$init(self);
                    ((api.y8.d) self).v = o1;
                    o1 = api.J7.Z.e;
                    o2 = ((api.w8.m) arg3).h();
                    o3 = ((api.w8.m) arg3).c();
                    o3 = ((api.w8.k) o3).n();
                    o3 = ((api.B8.l) o3).d();
                    o4 = api.y8.d$i.$allocate();
                    ((api.y8.d$i) o4).$init(self);
                    o1 = ((api.J7.Z$a) o1).a(self, o2, o3, o4);
                    ((api.y8.d) self).w = o1;
                    i1 = 0;
                    o1 = null;
                    if (o0 != arg4) { block = 10; continue; }
                case 9:
                    arg4 = api.y8.d$c.$allocate();
                    ((api.y8.d$c) arg4).$init(self);
                    block = 11; continue;
                case 10:
                    arg4 = o1;
                case 11:
                    ((api.y8.d) self).x = arg4;
                    arg1 = ((api.w8.m) arg1).e();
                    ((api.y8.d) self).y = arg1;
                    arg4 = ((api.w8.m) arg3).h();
                    o0 = api.y8.d$j.$allocate();
                    ((api.y8.d$j) o0).$init(self);
                    arg4 = ((api.z8.n) arg4).a(o0);
                    ((api.y8.d) self).z = arg4;
                    arg4 = ((api.w8.m) arg3).h();
                    o0 = api.y8.d$h.$allocate();
                    ((api.y8.d$h) o0).$init(self);
                    arg4 = ((api.z8.n) arg4).f(o0);
                    ((api.y8.d) self).A = arg4;
                    arg4 = ((api.w8.m) arg3).h();
                    o0 = api.y8.d$e.$allocate();
                    ((api.y8.d$e) o0).$init(self);
                    arg4 = ((api.z8.n) arg4).a(o0);
                    ((api.y8.d) self).B = arg4;
                    arg4 = ((api.w8.m) arg3).h();
                    o0 = api.y8.d$k.$allocate();
                    ((api.y8.d$k) o0).$init(self);
                    arg4 = ((api.z8.n) arg4).f(o0);
                    ((api.y8.d) self).C = arg4;
                    arg4 = ((api.w8.m) arg3).h();
                    o0 = api.y8.d$l.$allocate();
                    ((api.y8.d$l) o0).$init(self);
                    arg4 = ((api.z8.n) arg4).a(o0);
                    ((api.y8.d) self).D = arg4;
                    arg4 = api.w8.A$a.$allocate();
                    o4 = ((api.w8.m) arg3).g();
                    o5 = ((api.w8.m) arg3).j();
                    i0 = (arg1 instanceof api.y8.d ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.y8.d.class);
                    block = 14; continue;
                case 13:
                    arg1 = o1;
                case 14:
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    o1 = ((api.y8.d) arg1).E;
                case 16:
                    o7 = o1;
                    o2 = arg4;
                    o3 = arg2;
                    o6 = arg5;
                    ((api.w8.A$a) o2).$init(o3, o4, o5, o6, o7);
                    ((api.y8.d) self).E = arg4;
                    arg1 = api.f8.b.c;
                    iA2 = ((api.d8.c) arg2).E0();
                    arg1 = ((api.f8.b$b) arg1).f(iA2);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    arg1 = api.K7.g.a;
                    arg1 = ((api.K7.g$a) arg1).b();
                    block = 19; continue;
                case 18:
                    arg1 = api.y8.n.$allocate();
                    arg2 = ((api.w8.m) arg3).h();
                    arg3 = api.y8.d$d.$allocate();
                    ((api.y8.d$d) arg3).$init(self);
                    ((api.y8.n) arg1).$init(arg2, arg3);
                case 19:
                    ((api.y8.d) self).F = arg1;
                    return;
            }
        }
    }

    /** H0(Ly8/d;)LJ7/e; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).Q0();
        return arg1;
    }

    /** I0(Ly8/d;)Ljava/util/Collection; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).R0();
        return arg1;
    }

    /** J0(Ly8/d;)LJ7/d; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).S0();
        return arg1;
    }

    /** K0(Ly8/d;)Ljava/util/Collection; */
    public static Object K0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).U0();
        return arg1;
    }

    /** L0(Ly8/d;)LJ7/i0; */
    public static Object L0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).V0();
        return arg1;
    }

    /** M0(Ly8/d;)Li8/b; */
    public static Object M0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).p;
        return arg1;
    }

    /** N0(Ly8/d;)Ly8/d$c; */
    public static Object N0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).x;
        return arg1;
    }

    /** O0(Ly8/d;)Ly8/d$b; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.y8.d) arg1).v;
        return arg1;
    }

    /** P0(Ly8/d;Li8/f;)LA8/O; */
    public static Object P0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y8.d) arg1).c1(arg2);
        return arg1;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.b.l;
        o1 = ((api.y8.d) self).m;
        i1 = ((api.d8.c) o1).E0();
        o0 = ((api.f8.b$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** D0()Ljava/util/List; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).m;
                    o1 = ((api.y8.d) self).t;
                    o1 = ((api.w8.m) o1).j();
                    o0 = api.f8.f.b(o0, o1);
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
                    o2 = bridge.Runtime.cast(o2, api.d8.q.class);
                    o3 = ((api.y8.d) self).t;
                    o3 = ((api.w8.m) o3).i();
                    o2 = ((api.w8.E) o3).q(o2);
                    o3 = api.M7.F.$allocate();
                    o4 = ((api.M7.a) self).F0();
                    o5 = api.u8.b.$allocate();
                    i6 = 0;
                    o6 = null;
                    ((api.u8.b) o5).$init(self, o2, o6, o6);
                    o2 = api.K7.g.a;
                    o2 = ((api.K7.g$a) o2).b();
                    ((api.M7.F) o3).$init(o4, o5, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.b.h;
        o1 = ((api.y8.d) self).m;
        i1 = ((api.d8.c) o1).E0();
        o0 = ((api.f8.b$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f8.b.k;
                    o1 = ((api.y8.d) self).m;
                    i1 = ((api.d8.c) o1).E0();
                    o0 = ((api.f8.b$b) o0).f(i1);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.y8.d) self).n;
                    i1 = 4;
                    i2 = 2;
                    i3 = 1;
                    i0 = ((api.f8.a) o0).c(i3, i1, i2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    return i3;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.b.j;
        o1 = ((api.y8.d) self).m;
        i1 = ((api.d8.c) o1).E0();
        o0 = ((api.f8.b$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.b.g;
        o1 = ((api.y8.d) self).m;
        i1 = ((api.d8.c) o1).E0();
        o0 = ((api.f8.b$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** N()LJ7/d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).z;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.J7.d.class);
        return o0;
    }

    /** O()Lt8/h; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).a1();
        return o0;
    }

    /** Q()LJ7/e; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).B;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.J7.e.class);
        return o0;
    }

    /** Q0()LJ7/e; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).m;
                    i0 = ((api.d8.c) o0).l1();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.y8.d) self).t;
                    o0 = ((api.w8.m) o0).g();
                    o2 = ((api.y8.d) self).m;
                    i2 = ((api.d8.c) o2).r0();
                    o0 = api.w8.y.b(o0, i2);
                    o2 = ((api.y8.d) self).Y0();
                    o3 = api.R7.d.FROM_DESERIALIZATION;
                    o0 = ((api.y8.d$a) o2).e(o0, o3);
                    i2 = (o0 instanceof api.J7.e ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.J7.e.class);
                case 4:
                    return o1;
            }
        }
    }

    /** R0()Ljava/util/Collection; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.y8.d) self).T0();
        o1 = ((api.y8.d) self).N();
        o1 = api.f7.q.q(o1);
        o0 = api.f7.q.H0(o0, o1);
        o1 = ((api.y8.d) self).t;
        o1 = ((api.w8.m) o1).c();
        o1 = ((api.w8.k) o1).c();
        o1 = ((api.L7.a) o1).c(self);
        o0 = api.f7.q.H0(o0, o1);
        return o0;
    }

    /** S0()LJ7/d; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).s;
                    i0 = ((api.J7.f) o0).isSingleton();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.J7.b0.a;
                    o0 = api.m8.e.l(self, o0);
                    o1 = ((api.M7.a) self).r();
                    ((api.M7.p) o0).d1(o1);
                    return o0;
                case 2:
                    o0 = ((api.y8.d) self).m;
                    o0 = ((api.d8.c) o0).u0();
                    o1 = "getConstructorList(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.d8.d.class);
                    o5 = api.f8.b.n;
                    i4 = ((api.d8.d) o4).J();
                    o4 = ((api.f8.b$b) o5).f(i4);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    i4 = i4 ^ i3;
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.d8.d.class);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.y8.d) self).t;
                    o0 = ((api.w8.m) o0).f();
                    o2 = ((api.w8.x) o0).i(o1, i3);
                case 9:
                    return o2;
            }
        }
    }

    /** T0()Ljava/util/List; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).m;
                    o0 = ((api.d8.c) o0).u0();
                    o1 = "getConstructorList(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.d8.d.class);
                    o4 = api.f8.b.n;
                    i3 = ((api.d8.d) o3).J();
                    o3 = ((api.f8.b$b) o4).f(i3);
                    o4 = "get(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.d8.d.class);
                    o3 = ((api.y8.d) self).t;
                    o3 = ((api.w8.m) o3).f();
                    api.kotlin.jvm.internal.p.d(o2);
                    i4 = 0;
                    o4 = null;
                    o2 = ((api.w8.x) o3).i(o2, i4);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** U0()Ljava/util/Collection; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).q;
                    o1 = api.J7.E.SEALED;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = ((api.y8.d) self).m;
                    o0 = ((api.d8.c) o0).X0();
                    api.kotlin.jvm.internal.p.d(o0);
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    o3 = ((api.y8.d) self).t;
                    o3 = ((api.w8.m) o3).c();
                    o4 = ((api.y8.d) self).t;
                    o4 = ((api.w8.m) o4).g();
                    api.kotlin.jvm.internal.p.d(o2);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o2 = api.w8.y.a(o4, i2);
                    o2 = ((api.w8.k) o3).b(o2);
                    if (o2 == null) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 7:
                    return o1;
                case 8:
                    o0 = api.m8.a.a;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.m8.a) o0).a(self, i1);
                    return o0;
            }
        }
    }

    /** V0()LJ7/i0; */
    public static Object V0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y8.d) self).isInline();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.y8.d) self).I();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o0 = ((api.y8.d) self).m;
                    o2 = ((api.y8.d) self).t;
                    o2 = ((api.w8.m) o2).g();
                    o3 = ((api.y8.d) self).t;
                    o3 = ((api.w8.m) o3).j();
                    o4 = api.y8.d$f.$allocate();
                    o5 = ((api.y8.d) self).t;
                    o5 = ((api.w8.m) o5).i();
                    ((api.y8.d$f) o4).$init(o5);
                    o5 = api.y8.d$g.$allocate();
                    ((api.y8.d$g) o5).$init(self);
                    o0 = api.w8.G.a(o0, o2, o3, o4, o5);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = ((api.y8.d) self).n;
                    i2 = 5;
                    i3 = 1;
                    i0 = ((api.f8.a) o0).c(i3, i2, i3);
                    if (i0 != 0) { block = 11; continue; }
                case 6:
                    o0 = ((api.y8.d) self).N();
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.J7.a) o0).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = api.f7.q.l0(o0);
                    o0 = bridge.Runtime.cast(o0, api.J7.k0.class);
                    o0 = ((api.J7.J) o0).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.y8.d) self).c1(o0);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = api.J7.z.$allocate();
                    ((api.J7.z) o2).$init(o0, o1);
                    return o2;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Value class has no underlying property: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inline class has no primary constructor: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    return o1;
            }
        }
    }

    /** W0()Lw8/m; */
    public static Object W0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).t;
        return o0;
    }

    /** X0()Ld8/c; */
    public static Object X0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).m;
        return o0;
    }

    /** Y0()Ly8/d$a; */
    public static Object Y0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.y8.d) self).w;
        o1 = ((api.y8.d) self).t;
        o1 = ((api.w8.m) o1).c();
        o1 = ((api.w8.k) o1).n();
        o1 = ((api.B8.l) o1).d();
        o0 = ((api.J7.Z) o0).c(o1);
        o0 = bridge.Runtime.cast(o0, api.y8.d$a.class);
        return o0;
    }

    /** Z0()Lf8/a; */
    public static Object Z0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).n;
        return o0;
    }

    /** a1()Lt8/i; */
    public static Object a1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).u;
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).y;
        return o0;
    }

    /** b1()Lw8/A$a; */
    public static Object b1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).E;
        return o0;
    }

    /** c1(Li8/f;)LA8/O; */
    public static Object c1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.d) self).Y0();
                    o1 = api.R7.d.FROM_DESERIALIZATION;
                    arg1 = ((api.y8.d$a) o0).a(arg1, o1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.J7.V.class);
                    o4 = ((api.J7.a) o4).e0();
                    if (o4 != null) { block = 1; continue; }
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o2 = o0;
                    block = 8; continue;
                case 5:
                    i1 = 1;
                    o2 = o3;
                    block = 1; continue;
                case 6:
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.J7.V.class);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.J7.j0) o2).getType();
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.A8.O.class);
                    return o0;
            }
        }
    }

    /** d1(Li8/f;)Z */
    public static int d1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y8.d) self).Y0();
        o0 = ((api.y8.h) o0).q();
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).A;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).F;
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).o;
        return o0;
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).r;
        return o0;
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).v;
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.b.i;
        o1 = ((api.y8.d) self).m;
        i1 = ((api.d8.c) o1).E0();
        o0 = ((api.f8.b$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f8.b.k;
                    o1 = ((api.y8.d) self).m;
                    i1 = ((api.d8.c) o1).E0();
                    o0 = ((api.f8.b$b) o0).f(i1);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.y8.d) self).n;
                    i1 = 4;
                    i2 = 1;
                    i0 = ((api.f8.a) o0).e(i2, i1, i2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    return i2;
            }
        }
    }

    /** j()LJ7/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).s;
        return o0;
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).q;
        return o0;
    }

    /** m()Ljava/util/Collection; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).C;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).t;
        o0 = ((api.w8.m) o0).i();
        o0 = ((api.w8.E) o0).j();
        return o0;
    }

    /** t0()LJ7/i0; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.d) self).D;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.J7.i0.class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "deserialized ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.y8.d) self).J();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "expect ";
                    block = 3; continue;
                case 2:
                    o1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.M7.a) self).getName();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** u0(LB8/g;)Lt8/h; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y8.d) self).w;
        arg1 = ((api.J7.Z) o0).c(arg1);
        return arg1;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f8.b.f;
                    o1 = ((api.y8.d) self).m;
                    i1 = ((api.d8.c) o1).E0();
                    o0 = ((api.f8.b$d) o0).d(i1);
                    o1 = api.d8.c$c.COMPANION_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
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

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
