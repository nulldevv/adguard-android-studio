package lowered.w8;

/** w8.E */
public final class E {
    /** Lw8/m; */
    public Object a;
    /** Lw8/E; */
    public Object b;
    public String c;
    public String d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object f;
    /** Ljava/util/Map; */
    public Object g;

    /** <init>(Lw8/m;Lw8/E;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "typeParameterProtos";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "debugName";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "containerPresentableName";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.w8.E) self).a = arg1;
                    ((api.w8.E) self).b = arg2;
                    ((api.w8.E) self).c = arg4;
                    ((api.w8.E) self).d = arg5;
                    arg2 = ((api.w8.m) arg1).h();
                    arg4 = api.w8.E$a.$allocate();
                    ((api.w8.E$a) arg4).$init(self);
                    arg2 = ((api.z8.n) arg2).i(arg4);
                    ((api.w8.E) self).e = arg2;
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.w8.E$c.$allocate();
                    ((api.w8.E$c) arg2).$init(self);
                    arg1 = ((api.z8.n) arg1).i(arg2);
                    ((api.w8.E) self).f = arg1;
                    iA1 = ((api.java.util.List) arg3).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.L.h();
                    block = 5; continue;
                case 2:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init();
                    arg2 = ((api.java.util.List) arg3).iterator();
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    iA4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    iA4 = iA3 + 1;
                    arg5 = ((api.java.util.Iterator) arg2).next();
                    arg5 = bridge.Runtime.cast(arg5, api.d8.s.class);
                    i0 = ((api.d8.s) arg5).M();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = api.y8.m.$allocate();
                    o2 = ((api.w8.E) self).a;
                    ((api.y8.m) o1).$init(o2, arg5, iA3);
                    ((api.java.util.Map) arg1).put(o0, o1);
                    iA3 = iA4;
                    block = 3; continue;
                case 5:
                    ((api.w8.E) self).g = arg1;
                    return;
            }
        }
    }

    /** a(Lw8/E;I)LJ7/h; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.w8.E) arg1).d(arg2);
        return arg1;
    }

    /** b(Lw8/E;I)LJ7/h; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.w8.E) arg1).f(arg2);
        return arg1;
    }

    /** c(Lw8/E;)Lw8/m; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.w8.E) arg1).a;
        return arg1;
    }

    /** m(Ld8/q;Lw8/E;)Ljava/util/List; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.q) arg1).V();
                    o1 = "getArgumentList(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.w8.E) arg2).a;
                    o1 = ((api.w8.m) o1).j();
                    arg1 = api.f8.f.j(arg1, o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.w8.E.m(arg1, arg2);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    arg1 = api.f7.q.H0(o0, arg1);
                    return arg1;
            }
        }
    }

    /** n(Lw8/E;Ld8/q;ZILjava/lang/Object;)LA8/O; */
    public static Object n(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                case 2:
                    arg1 = ((api.w8.E) arg1).l(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** t(Lw8/E;Ld8/q;I)LJ7/e; */
    public static Object t(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.E) arg1).a;
                    o0 = ((api.w8.m) o0).g();
                    oA2 = api.w8.y.a(o0, arg3);
                    o0 = api.w8.E$e.$allocate();
                    ((api.w8.E$e) o0).$init(arg1);
                    arg2 = api.M8.k.h(arg2, o0);
                    o0 = api.w8.E$f.e;
                    arg2 = api.M8.k.y(arg2, o0);
                    arg2 = api.M8.k.G(arg2);
                    o0 = api.w8.E$d.e;
                    o0 = api.M8.k.h(oA2, o0);
                    i0 = api.M8.k.m(o0);
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.List) arg2).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.w8.E) arg1).a;
                    arg1 = ((api.w8.m) arg1).c();
                    arg1 = ((api.w8.k) arg1).r();
                    arg1 = ((api.J7.K) arg1).d(oA2, arg2);
                    return arg1;
            }
        }
    }

    /** d(I)LJ7/h; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).g();
                    oA1 = api.w8.y.a(o0, arg1);
                    i0 = ((api.i8.b) oA1).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).c();
                    oA1 = ((api.w8.k) o0).b(oA1);
                    return oA1;
                case 2:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).c();
                    o0 = ((api.w8.k) o0).q();
                    oA1 = api.J7.x.b(o0, oA1);
                    return oA1;
            }
        }
    }

    /** e(I)LA8/O; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).g();
                    oA1 = api.w8.y.a(o0, arg1);
                    arg1 = ((api.i8.b) oA1).k();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.w8.E) self).a;
                    oA1 = ((api.w8.m) oA1).c();
                    oA1 = ((api.w8.k) oA1).o();
                    oA1 = ((api.w8.w) oA1).a();
                    return oA1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** f(I)LJ7/h; */
    public static Object f(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).g();
                    oA1 = api.w8.y.a(o0, arg1);
                    i0 = ((api.i8.b) oA1).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).c();
                    o0 = ((api.w8.k) o0).q();
                    oA1 = api.J7.x.d(o0, oA1);
                    return oA1;
            }
        }
    }

    /** g(LA8/G;LA8/G;)LA8/O; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F8.a.i(arg1);
                    o1 = ((api.A8.G) arg1).getAnnotations();
                    o2 = api.G7.g.k(arg1);
                    o3 = api.G7.g.e(arg1);
                    o4 = api.G7.g.m(arg1);
                    i5 = 1;
                    o4 = api.f7.q.e0(o4, i5);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.A8.l0.class);
                    o6 = ((api.A8.l0) o6).getType();
                    ((api.java.util.Collection) o5).add(o6);
                    block = 1; continue;
                case 3:
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    o4 = o5;
                    o5 = o6;
                    o6 = arg2;
                    arg2 = api.G7.g.b(o0, o1, o2, o3, o4, o5, o6, i7);
                    iA1 = ((api.A8.G) arg1).K0();
                    arg1 = ((api.A8.O) arg2).Q0(iA1);
                    return arg1;
            }
        }
    }

    /** h(LA8/d0;LA8/h0;Ljava/util/List;Z)LA8/O; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.h0) arg2).getParameters();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.java.util.List) arg3).size();
                    i0 = i0 - i1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i0 = i0 - i2;
                    if (i0 < 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.A8.h0) arg2).o();
                    o0 = ((api.G7.h) o1).X(i0);
                    o2 = ((api.J7.h) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.p.f(o2, o0);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o3 = arg3;
                    i4 = arg4;
                    o1 = api.A8.H.j(o1, o2, o3, i4, o5, i6, o7);
                    block = 6; continue;
                case 5:
                    o1 = ((api.w8.E) self).i(arg1, arg2, arg3, arg4);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.C8.k.a;
                    oA4 = api.C8.j.INCONSISTENT_SUSPEND_FUNCTION;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.String[i0];
                    o1 = ((api.C8.k) arg1).f(oA4, arg3, arg2, o0);
                case 8:
                    return o1;
            }
        }
    }

    /** i(LA8/d0;LA8/h0;Ljava/util/List;Z)LA8/O; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i5 = 16;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = arg4;
                    arg1 = api.A8.H.j(o0, o1, o2, i3, o4, i5, o6);
                    iA2 = api.G7.g.q(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.w8.E) self).p(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.E) self).g;
        o0 = ((api.java.util.Map) o0).values();
        o0 = api.f7.q.Z0(o0);
        return o0;
    }

    /** k(I)LJ7/g0; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.E) self).g;
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.J7.g0.class);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.w8.E) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.w8.E) o0).k(arg1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** l(Ld8/q;Z)LA8/O; */
    public static Object l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "proto";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    i2 = ((api.d8.q) arg1).m0();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.d8.q) arg1).W();
                    o2 = ((api.w8.E) o0).e(i2);
                    block = 5; continue;
                case 2:
                    i2 = ((api.d8.q) arg1).u0();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.d8.q) arg1).h0();
                    o2 = ((api.w8.E) o0).e(i2);
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    o4 = ((api.w8.E) self).s(arg1);
                    o2 = ((api.A8.h0) o4).r();
                    i2 = api.C8.k.m(o2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.C8.k.a;
                    o2 = api.C8.j.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                    o3 = ((api.java.lang.Object) o4).$toString();
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o1 = ((api.C8.k) o1).c(o2, o4, o3);
                    return o1;
                case 9:
                    o2 = api.y8.a.$allocate();
                    o3 = ((api.w8.E) o0).a;
                    o3 = ((api.w8.m) o3).h();
                    o5 = api.w8.E$b.$allocate();
                    ((api.w8.E$b) o5).$init(o0, o1);
                    ((api.y8.a) o2).$init(o3, o5);
                    o3 = ((api.w8.E) o0).a;
                    o3 = ((api.w8.m) o3).c();
                    o3 = ((api.w8.k) o3).v();
                    o5 = ((api.w8.E) o0).a;
                    o5 = ((api.w8.m) o5).e();
                    o3 = ((api.w8.E) o0).o(o3, o2, o4, o5);
                    o5 = api.w8.E.m(o1, o0);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.f7.q.x(o5, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                    i10 = 0;
                    o10 = null;
                    i7 = i10;
                case 10:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) o5).next();
                    i9 = i7 + 1;
                    if (i7 >= 0) { block = 13; continue; }
                case 12:
                    api.f7.q.w();
                case 13:
                    o8 = bridge.Runtime.cast(o8, api.d8.q$b.class);
                    o11 = ((api.A8.h0) o4).getParameters();
                    o12 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.f(o11, o12);
                    o7 = api.f7.q.o0(o11, i7);
                    o7 = bridge.Runtime.cast(o7, api.J7.g0.class);
                    o7 = ((api.w8.E) o0).r(o7, o8);
                    ((api.java.util.Collection) o6).add(o7);
                    i7 = i9;
                    block = 10; continue;
                case 14:
                    o5 = api.f7.q.Z0(o6);
                    o6 = ((api.A8.h0) o4).r();
                    if (arg2 == 0) { block = 22; continue; }
                case 15:
                    i7 = (o6 instanceof api.J7.f0 ? 1 : 0);
                    if (i7 == 0) { block = 22; continue; }
                case 16:
                    o6 = bridge.Runtime.cast(o6, api.J7.f0.class);
                    o3 = api.A8.H.b(o6, o5);
                    o5 = ((api.w8.E) o0).a;
                    o5 = ((api.w8.m) o5).c();
                    o5 = ((api.w8.k) o5).v();
                    o6 = api.K7.g.a;
                    o7 = ((api.A8.G) o3).getAnnotations();
                    o2 = api.f7.q.F0(o2, o7);
                    o2 = ((api.K7.g$a) o6).a(o2);
                    o6 = ((api.w8.E) o0).a;
                    o6 = ((api.w8.m) o6).e();
                    o2 = ((api.w8.E) o0).o(o5, o2, o4, o6);
                    i4 = api.A8.I.b(o3);
                    if (i4 != 0) { block = 20; continue; }
                case 17:
                    i4 = ((api.d8.q) arg1).e0();
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i4 = i10;
                    block = 21; continue;
                case 20:
                    i4 = 1;
                case 21:
                    o3 = ((api.A8.O) o3).Q0(i4);
                    o2 = ((api.A8.O) o3).R0(o2);
                    block = 28; continue;
                case 22:
                    o2 = api.f8.b.a;
                    i6 = ((api.d8.q) arg1).a0();
                    o2 = ((api.f8.b$b) o2).f(i6);
                    o11 = "get(...)";
                    api.kotlin.jvm.internal.p.f(o2, o11);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    i2 = ((api.d8.q) arg1).e0();
                    o2 = ((api.w8.E) o0).h(o3, o4, o5, i2);
                    block = 28; continue;
                case 24:
                    i6 = ((api.d8.q) arg1).e0();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = api.A8.H.j(o3, o4, o5, i6, o7, i8, o9);
                    o3 = api.f8.b.b;
                    i4 = ((api.d8.q) arg1).a0();
                    o3 = ((api.f8.b$b) o3).f(i4);
                    api.kotlin.jvm.internal.p.f(o3, o11);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 28; continue; }
                case 25:
                    o12 = api.A8.p.k;
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i14 = 1;
                    i15 = 0;
                    o15 = null;
                    o13 = o2;
                    o3 = api.A8.p$a.c(o12, o13, i14, i15, i16, o17);
                    if (o3 == null) { block = 27; continue; }
                case 26:
                    o2 = o3;
                    block = 28; continue;
                case 27:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "null DefinitelyNotNullType for \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    i2 = 39;
                    ((api.java.lang.StringBuilder) o3).append$3(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 28:
                    o3 = ((api.w8.E) o0).a;
                    o3 = ((api.w8.m) o3).j();
                    o1 = api.f8.f.a(o1, o3);
                    if (o1 == null) { block = 32; continue; }
                case 29:
                    o1 = ((api.w8.E) o0).l(o1, i10);
                    o1 = api.A8.T.j(o2, o1);
                    if (o1 != null) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    o2 = o1;
                case 32:
                    return o2;
            }
        }
    }

    /** o(Ljava/util/List;LK7/g;LA8/h0;LJ7/m;)LA8/d0; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.c0.class);
                    o1 = ((api.A8.c0) o1).a(arg2, arg3, arg4);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.q.z(o0);
                    arg2 = api.A8.d0.i;
                    arg1 = ((api.A8.d0$a) arg2).h(arg1);
                    return arg1;
            }
        }
    }

    /** p(LA8/G;)LA8/O; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.g.m(arg1);
                    o0 = api.f7.q.y0(o0);
                    o0 = bridge.Runtime.cast(o0, api.A8.l0.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 19; continue; }
                case 1:
                    o0 = ((api.A8.l0) o0).getType();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    o2 = ((api.A8.G) o0).J0();
                    o2 = ((api.A8.h0) o2).r();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.q8.c.l(o2);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o3 = ((api.A8.G) o0).H0();
                    i3 = ((api.java.util.List) o3).size();
                    i4 = 1;
                    if (i3 != i4) { block = 18; continue; }
                case 7:
                    o3 = api.G7.k.t;
                    i3 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    o3 = api.w8.F.a();
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    o0 = ((api.A8.G) o0).H0();
                    o0 = api.f7.q.M0(o0);
                    o0 = bridge.Runtime.cast(o0, api.A8.l0.class);
                    o0 = ((api.A8.l0) o0).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    o2 = ((api.w8.E) self).a;
                    o2 = ((api.w8.m) o2).e();
                    i3 = (o2 instanceof api.J7.a ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.J7.a.class);
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o1 = api.q8.c.h(o2);
                case 15:
                    o2 = api.w8.D.a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.w8.E) self).g(arg1, o0);
                    return arg1;
                case 17:
                    arg1 = ((api.w8.E) self).g(arg1, o0);
                    return arg1;
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.O.class);
                    return arg1;
                case 19:
                    return o1;
            }
        }
    }

    /** q(Ld8/q;)LA8/G; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.d8.q) arg1).o0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).g();
                    i1 = ((api.d8.q) arg1).b0();
                    o0 = ((api.f8.c) o0).getString(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = api.w8.E.n(self, arg1, i1, i2, o3);
                    o5 = ((api.w8.E) self).a;
                    o5 = ((api.w8.m) o5).j();
                    o5 = api.f8.f.f(arg1, o5);
                    api.kotlin.jvm.internal.p.d(o5);
                    o1 = api.w8.E.n(self, o5, i1, i2, o3);
                    o2 = ((api.w8.E) self).a;
                    o2 = ((api.w8.m) o2).c();
                    o2 = ((api.w8.k) o2).m();
                    arg1 = ((api.w8.s) o2).a(arg1, o0, o4, o1);
                    return arg1;
                case 2:
                    i0 = 1;
                    arg1 = ((api.w8.E) self).l(arg1, i0);
                    return arg1;
            }
        }
    }

    /** r(LJ7/g0;Ld8/q$b;)LA8/l0; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.q$b) arg2).x();
                    o1 = api.d8.q$b$c.STAR;
                    if (o0 != o1) { block = 5; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.A8.U.$allocate();
                    arg2 = ((api.w8.E) self).a;
                    arg2 = ((api.w8.m) arg2).c();
                    arg2 = ((api.w8.k) arg2).q();
                    arg2 = ((api.J7.H) arg2).o();
                    ((api.A8.U) arg1).$init(arg2);
                    block = 4; continue;
                case 3:
                    arg2 = api.A8.V.$allocate();
                    ((api.A8.V) arg2).$init(arg1);
                    arg1 = arg2;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.w8.B.a;
                    o0 = ((api.d8.q$b) arg2).x();
                    o1 = "getProjection(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    arg1 = ((api.w8.B) arg1).c(o0);
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).j();
                    o0 = api.f8.f.p(arg2, o0);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.A8.n0.$allocate();
                    o0 = api.C8.j.NO_RECORDED_TYPE;
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    arg2 = api.C8.k.d(o0, arg2);
                    ((api.A8.n0) arg1).$init(arg2);
                    return arg1;
                case 7:
                    arg2 = api.A8.n0.$allocate();
                    o0 = ((api.w8.E) self).q(o0);
                    ((api.A8.n0) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }

    /** s(Ld8/q;)LA8/h0; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.q) arg1).m0();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.w8.E) self).e;
                    i1 = ((api.d8.q) arg1).W();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.J7.h.class);
                    if (o0 != null) { block = 17; continue; }
                case 2:
                    i0 = ((api.d8.q) arg1).W();
                    o0 = api.w8.E.t(self, arg1, i0);
                    block = 17; continue;
                case 3:
                    i0 = ((api.d8.q) arg1).v0();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.d8.q) arg1).i0();
                    o0 = ((api.w8.E) self).k(i0);
                    if (o0 != null) { block = 17; continue; }
                case 5:
                    o0 = api.C8.k.a;
                    o1 = api.C8.j.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER;
                    iA1 = ((api.d8.q) arg1).i0();
                    arg1 = api.java.lang.String.valueOf(iA1);
                    o2 = ((api.w8.E) self).d;
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) o2};
                    arg1 = ((api.C8.k) o0).e(o1, arg1);
                    return arg1;
                case 6:
                    i0 = ((api.d8.q) arg1).w0();
                    if (i0 == 0) { block = 14; continue; }
                case 7:
                    o0 = ((api.w8.E) self).a;
                    o0 = ((api.w8.m) o0).g();
                    iA1 = ((api.d8.q) arg1).j0();
                    arg1 = ((api.f8.c) o0).getString(iA1);
                    o0 = ((api.w8.E) self).j();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.J7.g0.class);
                    o2 = ((api.J7.J) o2).getName();
                    o2 = ((api.i8.f) o2).d();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.J7.g0.class);
                    if (o0 != null) { block = 17; continue; }
                case 13:
                    o0 = api.C8.k.a;
                    o1 = api.C8.j.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME;
                    o2 = ((api.w8.E) self).a;
                    o2 = ((api.w8.m) o2).e();
                    o2 = ((api.java.lang.Object) o2).$toString();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) o2};
                    arg1 = ((api.C8.k) o0).e(o1, arg1);
                    return arg1;
                case 14:
                    i0 = ((api.d8.q) arg1).u0();
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.w8.E) self).f;
                    i1 = ((api.d8.q) arg1).h0();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.J7.h.class);
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    i0 = ((api.d8.q) arg1).h0();
                    o0 = api.w8.E.t(self, arg1, i0);
                case 17:
                    arg1 = ((api.J7.h) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
                case 18:
                    arg1 = api.C8.k.a;
                    o0 = api.C8.j.UNKNOWN_TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.String[i1];
                    arg1 = ((api.C8.k) arg1).e(o0, o1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.w8.E) self).c;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.w8.E) self).b;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ". Child of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.w8.E) self).b;
                    o2 = ((api.w8.E) o2).c;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
