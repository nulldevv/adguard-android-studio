package lowered.f7;

/** f7.g */
public final class g {
    /** Lf7/g$a; */
    public static Object e;
    /** Lf7/a; */
    public static Object f;
    /** Lf7/a; */
    public static Object g;
    /** Lf7/f; */
    public Object c;
    /** LI7/k0; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.f7.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f7.g$a) o0).$init(o1);
        api.f7.g.e = o0;
        o0 = api.I7.s0.COMMON;
        i6 = 5;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        i5 = 0;
        o5 = null;
        o2 = o0;
        o1 = api.f7.b.b(o2, i3, i4, o5, i6, o7);
        o2 = api.f7.c.FLEXIBLE_LOWER_BOUND;
        o1 = ((api.f7.a) o1).l(o2);
        api.f7.g.f = o1;
        o2 = o0;
        o0 = api.f7.b.b(o2, i3, i4, o5, i6, o7);
        o1 = api.f7.c.FLEXIBLE_UPPER_BOUND;
        o0 = ((api.f7.a) o0).l(o1);
        api.f7.g.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.f7.g) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(LI7/k0;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.I7.o0) self).$init();
                    o0 = api.f7.f.$allocate();
                    ((api.f7.f) o0).$init();
                    ((api.f7.g) self).c = o0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.I7.k0.$allocate();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    ((api.I7.k0) arg1).$init(o0, o2, i1, o2);
                case 2:
                    ((api.f7.g) self).d = arg1;
                    return;
            }
        }
    }

    /** <init>(LI7/k0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    ((api.f7.g) self).$init(arg1);
                    return;
            }
        }
    }

    /** i(Lf7/g;LI7/O;LR6/e;Lf7/a;)Lm6/n; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.f7.g) arg1).j(arg2, arg3, arg4);
        return arg1;
    }

    /** l(Lf7/g;LI7/G;Lf7/a;ILjava/lang/Object;)LI7/G; */
    public static Object l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.a.$allocate();
                    o1 = api.I7.s0.COMMON;
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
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
                    o0 = arg3;
                    ((api.f7.a) o0).$init(o1, o2, i3, i4, o5, o6, i7, o8);
                case 2:
                    arg1 = ((api.f7.g) arg1).k(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** e(LI7/G;)LI7/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.f7.g) self).m(arg1);
        return arg1;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j(LI7/O;LR6/e;Lf7/a;)Lm6/n; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o10 = arg3;
                    o3 = ((api.I7.G) arg1).J0();
                    o3 = ((api.I7.h0) o3).getParameters();
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.m6.t.a(o1, o2);
                    return o1;
                case 2:
                    i3 = api.O6.h.c0(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.I7.G) arg1).H0();
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.java.util.List) o2).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.I7.l0.class);
                    o3 = api.I7.n0.$allocate();
                    o4 = ((api.I7.l0) o2).a();
                    o2 = ((api.I7.l0) o2).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.p.e(o2, o5);
                    o2 = ((api.f7.g) o0).k(o2, o10);
                    ((api.I7.n0) o3).$init(o4, o2);
                    o7 = api.n6.q.e(o3);
                    o5 = ((api.I7.G) arg1).I0();
                    o6 = ((api.I7.G) arg1).J0();
                    i8 = ((api.I7.G) arg1).K0();
                    i10 = 16;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o1 = api.I7.H.j(o5, o6, o7, i8, o9, i10, o11);
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.m6.t.a(o1, o2);
                    return o1;
                case 4:
                    i3 = api.I7.I.a(arg1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.K7.j.ERROR_RAW_TYPE;
                    o1 = ((api.I7.G) arg1).J0();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o1 = api.K7.k.d(o2, o1);
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.m6.t.a(o1, o2);
                    return o1;
                case 6:
                    o11 = ((api.R6.e) o2).D(o0);
                    o3 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.p.e(o11, o3);
                    o12 = ((api.I7.G) arg1).I0();
                    o13 = ((api.R6.h) arg2).h();
                    o3 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.p.e(o13, o3);
                    o3 = ((api.R6.h) arg2).h();
                    o3 = ((api.I7.h0) o3).getParameters();
                    o4 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o14 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o3, i4);
                    ((api.java.util.ArrayList) o14).$init(i4);
                    o15 = ((api.java.lang.Iterable) o3).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o15).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o15).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.R6.g0.class);
                    o3 = ((api.f7.g) o0).c;
                    api.kotlin.jvm.internal.p.c(o4);
                    o6 = ((api.f7.g) o0).d;
                    i8 = 8;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o5 = arg3;
                    o3 = api.I7.x.b(o3, o4, o5, o6, o7, i8, o9);
                    ((api.java.util.Collection) o14).add(o3);
                    block = 7; continue;
                case 9:
                    i5 = ((api.I7.G) arg1).K0();
                    o7 = api.f7.g$b.$allocate();
                    ((api.f7.g$b) o7).$init(o2, o0, o1, o10);
                    o2 = o12;
                    o3 = o13;
                    o4 = o14;
                    o6 = o11;
                    o1 = api.I7.H.l(o2, o3, o4, i5, o6, o7);
                    o2 = api.java.lang.Boolean.TRUE;
                    o1 = api.m6.t.a(o1, o2);
                    return o1;
            }
        }
    }

    /** k(LI7/G;Lf7/a;)LI7/G; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.G) arg1).J0();
                    o0 = ((api.I7.h0) o0).q();
                    i1 = (o0 instanceof api.R6.g0 ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.f7.g) self).d;
                    o0 = bridge.Runtime.cast(o0, api.R6.g0.class);
                    i1 = 1;
                    o1 = ((api.f7.a) arg2).j(i1);
                    arg1 = ((api.I7.k0) arg1).c(o0, o1);
                    arg1 = ((api.f7.g) self).k(arg1, arg2);
                    block = 9; continue;
                case 2:
                    iA2 = (o0 instanceof api.R6.e ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 3:
                    arg2 = api.I7.D.d(arg1);
                    arg2 = ((api.I7.G) arg2).J0();
                    arg2 = ((api.I7.h0) arg2).q();
                    i1 = (arg2 instanceof api.R6.e ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = api.I7.D.c(arg1);
                    o0 = bridge.Runtime.cast(o0, api.R6.e.class);
                    o2 = api.f7.g.f;
                    o0 = ((api.f7.g) self).j(o1, o0, o2);
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.I7.O.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    arg1 = api.I7.D.d(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.R6.e.class);
                    o2 = api.f7.g.g;
                    arg1 = ((api.f7.g) self).j(arg1, arg2, o2);
                    arg2 = ((api.m6.n) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.I7.O.class);
                    arg1 = ((api.m6.n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.I7.H.d(o1, arg2);
                    block = 9; continue;
                case 8:
                    arg1 = api.f7.h.$allocate();
                    ((api.f7.h) arg1).$init(o1, arg2);
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "For some reason declaration for upper bound is not a class but \"";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "\" while for lower it\'s \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    iA2 = 34;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unexpected declaration kind: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LI7/G;)LI7/n0; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.I7.n0.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 2;
        arg1 = api.f7.g.l(self, arg1, o1, i2, o1);
        ((api.I7.n0) o0).$init(arg1);
        return o0;
    }
}
