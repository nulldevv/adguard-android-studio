package lowered.q1;

/** q1.f */
public final class f {
    /** Lq1/f$b; */
    public static Object m;
    /** LF2/n; */
    public static Object n;
    /** Lk3/a; */
    public Object e;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/util/Set; */
    public Object j;
    /** Lp2/M; */
    public Object k;
    /** Lp2/j; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q1.f$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q1.f$b) o0).$init(o1);
        api.q1.f.m = o0;
        o0 = api.F2.q.a;
        o1 = api.q1.f.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.q1.f.n = o0;
        return;
    }

    /** <init>(Lk3/a;Ljava/util/Map;Ljava/util/Set;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "adapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "domainsToCompanies";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "publicSuffixes";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q1.f) self).e = arg1;
        ((api.q1.f) self).i = arg2;
        ((api.q1.f) self).j = arg3;
        ((api.q1.f) self).k = arg4;
        arg1 = api.p2.j.$allocate();
        iA2 = 1;
        ((api.p2.j) arg1).$init(iA2);
        ((api.q1.f) self).l = arg1;
        arg1 = ((api.p2.M) arg4).getBackground();
        arg2 = api.q1.f$a.$allocate();
        ((api.q1.f$a) arg2).$init(self);
        ((api.p2.O) arg1).a(arg2);
        return;
    }

    /** B(Lq1/f;)V */
    public static void B(Object arg1) throws Throwable {
        ((api.q1.f) arg1).W();
        return;
    }

    /** D0([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object D0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    i1 = 0;
                    o1 = null;
                    o2 = api.A2.a.b(arg1, i1);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    o4 = api.A2.a.b(arg1, i0);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    iA0 = 46;
                    o5 = new char[i0];
                    ((char[]) o5)[i1] = (char) iA0;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o8 = api.V7.o.C0(o4, o5, i6, i7, i8, o9);
                    o3 = new char[i0];
                    ((char[]) o3)[i1] = (char) iA0;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.V7.o.C0(o2, o3, i4, i5, i6, o7);
                    i0 = ((api.java.util.List) arg1).size();
                    o0 = api.n6.q.V0(o8, i0);
                    iA0 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    l0 = 1L;
                    block = 7; continue;
                case 6:
                    l0 = 0L;
                case 7:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
            }
        }
    }

    /** J(Lq1/f;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.q1.f) arg1).P0();
        return;
    }

    /** L0([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object L0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    i1 = 0;
                    o1 = null;
                    o2 = api.A2.a.b(arg1, i1);
                    i8 = 0;
                    o8 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o8;
                case 2:
                    o9 = api.A2.a.b(arg1, i0);
                    if (o9 != null) { block = 4; continue; }
                case 3:
                    return o8;
                case 4:
                    iA0 = 46;
                    o10 = new char[i0];
                    ((char[]) o10)[i1] = (char) iA0;
                    i13 = 6;
                    i14 = 0;
                    o14 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o9 = api.V7.o.C0(o9, o10, i11, i12, i13, o14);
                    o3 = new char[i0];
                    ((char[]) o3)[i1] = (char) iA0;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.V7.o.C0(o2, o3, i4, i5, i6, o7);
                    i0 = ((api.java.util.List) o9).size();
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 > i1) { block = 6; continue; }
                case 5:
                    return o8;
                case 6:
                    i0 = ((api.java.util.List) arg1).size();
                    o0 = api.n6.q.V0(o9, i0);
                    iA0 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    l0 = 1L;
                    block = 9; continue;
                case 8:
                    l0 = 0L;
                case 9:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
            }
        }
    }

    /** N(Lq1/f;)Lk3/a; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.q1.f) arg1).e;
        return arg1;
    }

    /** N0(Lq1/f;Ljava/util/Calendar;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L, l5 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    o0 = api.A2.a.a(arg3, i0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    l3 = ((api.java.lang.Long) o0).longValue();
                    i0 = 1;
                    arg3 = api.A2.a.a(arg3, i0);
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    l5 = ((api.java.lang.Long) arg3).longValue();
                    api.kotlin.jvm.internal.p.c(arg2);
                    o2 = arg1;
                    o7 = arg2;
                    lA0 = ((api.q1.f) o2).W0(l3, l5, o7);
                    arg1 = api.java.lang.Long.valueOf(lA0);
                    return arg1;
                case 3:
                    return o1;
            }
        }
    }

    /** S()LF2/n; */
    public static Object S() throws Throwable {
        Object o0 = null;
        o0 = api.q1.f.n;
        return o0;
    }

    /** T(Lq1/f;)Lp2/j; */
    public static Object T(Object arg1) throws Throwable {
        arg1 = ((api.q1.f) arg1).l;
        return arg1;
    }

    /** f([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = api.q1.f.L0(arg1);
        return arg1;
    }

    /** i(Lq1/f;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = api.q1.f.v0(arg1, arg2);
        return arg1;
    }

    /** m(Lq1/f;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = api.q1.f.o0(arg1, arg2);
        return arg1;
    }

    /** o(Lq1/f;Ljava/util/Calendar;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object o(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.q1.f.N0(arg1, arg2, arg3);
        return arg1;
    }

    /** o0(Lq1/f;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object o0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    arg2 = api.A2.a.b(arg2, i0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.q1.f) arg1).i;
                    arg1 = ((api.q1.f) arg1).U0(arg2, o1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    return arg1;
            }
        }
    }

    /** u([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = api.q1.f.D0(arg1);
        return arg1;
    }

    /** v0(Lq1/f;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object v0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    arg2 = api.A2.a.b(arg2, i0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.q1.f) arg1).S0(arg2);
                    return arg1;
            }
        }
    }

    /** A0()V */
    public static void A0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        o0 = ((api.q1.f) self).e;
        o1 = api.m3.a.StringUtf8;
        o1 = new api.m3.a[] {(api.m3.a) o1, (api.m3.a) o1};
        o2 = api.n6.q.p(o1);
        o3 = api.m3.a.Long;
        o5 = api.q1.e.$allocate();
        ((api.q1.e) o5).$init();
        o1 = "IS_SUBDOMAIN_OR_DOMAIN";
        i4 = 1;
        ((api.k3.a) o0).f0(o1, o2, o3, i4, o5);
        return;
    }

    /** F0(Ljava/lang/String;)Z */
    public static int F0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$h.$allocate();
        ((api.q1.f$h) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** G0(Lk3/d;)Z */
    public static int G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$g.$allocate();
        ((api.q1.f$g) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** H0()V */
    public static void H0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        o0 = ((api.q1.f) self).e;
        o1 = api.m3.a.StringUtf8;
        o1 = new api.m3.a[] {(api.m3.a) o1, (api.m3.a) o1};
        o2 = api.n6.q.p(o1);
        o3 = api.m3.a.Long;
        o5 = api.q1.a.$allocate();
        ((api.q1.a) o5).$init();
        o1 = "IS_SUBDOMAIN";
        i4 = 1;
        ((api.k3.a) o0).f0(o1, o2, o3, i4, o5);
        return;
    }

    /** K0(Lk3/d;Ljava/lang/String;)Z */
    public static int K0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.q1.f$f.$allocate();
        ((api.q1.f$f) o0).$init(self, arg1, arg2);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** M0()V */
    public static void M0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o0 = api.java.util.TimeZone.getDefault();
        o0 = api.java.util.Calendar.getInstance$2(o0);
        o1 = ((api.q1.f) self).e;
        o4 = api.m3.a.Long;
        o2 = new api.m3.a[] {(api.m3.a) o4, (api.m3.a) o4};
        o3 = api.n6.q.p(o2);
        o6 = api.q1.b.$allocate();
        ((api.q1.b) o6).$init(self, o0);
        o2 = "TRUNCATE_TIME";
        i5 = 1;
        ((api.k3.a) o1).f0(o2, o3, o4, i5, o6);
        return;
    }

    /** O0(LB6/a;)Ljava/lang/Object; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.q1.f) self).l;
        ((api.p2.j) o0).a();
        arg1 = ((api.B6.a) arg1).invoke();
        return arg1;
    }

    /** P0()V */
    public static void P0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new api.k3.d[i0];
                    o1 = api.r1.c.c;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.r1.a.c;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o1;
                    o0 = api.n6.q.p(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.k3.d.class);
                    o2 = ((api.q1.f) self).e;
                    o2 = ((api.k3.a) o2).t(o1);
                    o2 = ((api.h3.e) o2).a();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.q1.f) self).e;
                    ((api.k3.a) o2).r0(o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** Q0(JLjava/util/Calendar;)J */
    public static long Q0(Object self, long arg1, Object arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0, iA2 = 0;
        ((api.java.util.Calendar) arg2).setTimeInMillis(arg1);
        iA1 = 5;
        iA2 = 1;
        ((api.java.util.Calendar) arg2).set(iA1, iA2);
        iA1 = 11;
        iA2 = 0;
        oA2 = null;
        ((api.java.util.Calendar) arg2).set(iA1, iA2);
        iA1 = 12;
        ((api.java.util.Calendar) arg2).set(iA1, iA2);
        iA1 = 13;
        ((api.java.util.Calendar) arg2).set(iA1, iA2);
        iA1 = 14;
        ((api.java.util.Calendar) arg2).set(iA1, iA2);
        arg1 = ((api.java.util.Calendar) arg2).getTimeInMillis();
        return arg1;
    }

    /** R(Lk3/d;Ljava/lang/String;)Lh3/e; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.q1.f$j.$allocate();
        ((api.q1.f$j) o0).$init(self, arg1, arg2);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.h3.e.class);
        return arg1;
    }

    /** R0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = "domain";
                    api.kotlin.jvm.internal.p.f(arg1, o2);
                    o3 = ((api.q1.f) self).T0(arg1);
                    i2 = api.V7.o.y(o3);
                    i4 = 0;
                    o4 = null;
                    if (i2 != 0) { block = 11; continue; }
                case 1:
                    o2 = api.C4.e.n;
                    i5 = 2;
                    i2 = api.C4.f.d(o2, arg1, i0, i5, o4);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o4 = new char[i1];
                    i2 = 46;
                    ((char[]) o4)[i0] = (char) i2;
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = api.V7.o.C0(o3, o4, i5, i6, i7, o8);
                    i3 = ((api.java.util.List) o2).size();
                case 4:
                    if (i0 >= i3) { block = 10; continue; }
                case 5:
                    o4 = api.n6.q.d0(o2, i0);
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = ".";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o4 = api.n6.q.v0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    o5 = ((api.q1.f) self).j;
                    i4 = ((api.java.util.Set) o5).contains(o4);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    i0 = i0 - i1;
                    o3 = api.n6.q.d0(o2, i0);
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ".";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg1 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                case 8:
                    return arg1;
                case 9:
                    i0 = i0 + i1;
                    block = 4; continue;
                case 10:
                    return arg1;
                case 11:
                    return o4;
            }
        }
    }

    /** S0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object S0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.q1.f) self).V0(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k1.c) o0).c();
                    return arg1;
                case 2:
                    arg1 = ((api.q1.f) self).T0(arg1);
                    o0 = arg1;
                case 3:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 13; continue; }
                case 4:
                    o1 = ((api.q1.f) self).j;
                    i1 = ((api.java.util.Set) o1).contains(o0);
                    i2 = 46;
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    i3 = i1;
                case 6:
                    i4 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 >= i4) { block = 10; continue; }
                case 7:
                    i4 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    if (i4 != i2) { block = 9; continue; }
                case 8:
                    i3 = i3 + 1;
                case 9:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 10:
                    i1 = 2;
                    if (i3 < i1) { block = 13; continue; }
                case 11:
                    return o0;
                case 12:
                    o1 = "";
                    o0 = api.V7.o.N0(o0, i2, o1);
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 != 0) { block = 3; continue; }
                case 13:
                    arg1 = ((api.q1.f) self).R0(arg1);
                    return arg1;
            }
        }
    }

    /** T0(Ljava/lang/String;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        o0 = api.java.util.Locale.ROOT;
        arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
        o0 = "toLowerCase(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = api.V7.o.c1(arg1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        i0 = 46;
        i1 = 1;
        o2 = new char[i1];
        i3 = 0;
        o3 = null;
        ((char[]) o2)[i3] = (char) i0;
        arg1 = api.V7.o.g1(arg1, o2);
        o1 = new char[i1];
        ((char[]) o1)[i3] = (char) i0;
        arg1 = api.V7.o.e1(arg1, o1);
        return arg1;
    }

    /** U0(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String; */
    public static Object U0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q1.f) self).T0(arg1);
                case 1:
                    i1 = 0;
                    o1 = null;
                    o2 = ".";
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.P(o0, o2, i1, i3, o4);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Map) arg2).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.k1.c.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.V7.o.Q0(o0, o2, o4, i3, o4);
                    block = 1; continue;
                case 5:
                    arg1 = ((api.q1.f) self).R0(arg1);
                    return arg1;
            }
        }
    }

    /** V0(Ljava/lang/String;)Lk1/c; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.q1.f) self).T0(arg1);
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.q1.f) self).i;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.k1.c.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i2 = 46;
                    i3 = 2;
                    i0 = api.V7.o.O(arg1, i2, i0, i3, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.V7.o.P0(arg1, i2, o1, i3, o1);
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        ((api.q1.f) self).s0();
        ((api.q1.f) self).g0();
        ((api.q1.f) self).H0();
        ((api.q1.f) self).A0();
        ((api.q1.f) self).M0();
        return;
    }

    /** W0(JJLjava/util/Calendar;)J */
    public static long W0(Object self, long arg1, long arg2, Object arg3) throws Throwable {
        int i0 = 0, i4 = 0, iA3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 - arg1;
                    i0 = 24;
                    l0 = (long) i0;
                    l2 = 3600000L;
                    l0 = l0 * l2;
                    arg2 = arg2 / l0;
                    l4 = 0L;
                    i4 = Long.compare(arg2, l4);
                    if (i4 >= 0) { block = 2; continue; }
                case 1:
                    block = 10; continue;
                case 2:
                    l4 = 1L;
                    i4 = Long.compare(arg2, l4);
                    if (i4 >= 0) { block = 5; continue; }
                case 3:
                    arg2 = arg1 % l2;
                case 4:
                    arg1 = arg1 - arg2;
                    block = 10; continue;
                case 5:
                    l4 = 8L;
                    i4 = Long.compare(arg2, l4);
                    if (i4 >= 0) { block = 7; continue; }
                case 6:
                    iA3 = 6;
                    arg2 = (long) iA3;
                    arg2 = arg2 * l2;
                    arg2 = arg1 % arg2;
                    block = 4; continue;
                case 7:
                    l2 = 30L;
                    iA3 = Long.compare(arg2, l2);
                    if (iA3 >= 0) { block = 9; continue; }
                case 8:
                    arg2 = arg1 % l0;
                    block = 4; continue;
                case 9:
                    arg1 = ((api.q1.f) self).Q0(arg1, arg3);
                case 10:
                    return arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.q1.f$d.$allocate();
        ((api.q1.f$d) o0).$init(self);
        ((api.q1.f) self).O0(o0);
        return;
    }

    /** f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z */
    public static int f0(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "parameterTypes";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "function";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = api.q1.f$i.$allocate();
        o1 = o0;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        o7 = arg5;
        ((api.q1.f$i) o1).$init(o2, o3, o4, o5, i6, o7);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** g0()V */
    public static void g0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        o0 = ((api.q1.f) self).e;
        o3 = api.m3.a.StringUtf8;
        o2 = api.n6.q.e(o3);
        o5 = api.q1.c.$allocate();
        ((api.q1.c) o5).$init(self);
        o1 = "GET_COMPANY_DOMAIN";
        i4 = 1;
        ((api.k3.a) o0).f0(o1, o2, o3, i4, o5);
        return;
    }

    /** l0(Ln3/a;)Z */
    public static int l0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$l.$allocate();
        ((api.q1.f$l) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** r0(Lk3/d;)Z */
    public static int r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$e.$allocate();
        ((api.q1.f$e) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        o0 = ((api.q1.f) self).e;
        o3 = api.m3.a.StringUtf8;
        o2 = api.n6.q.e(o3);
        o5 = api.q1.d.$allocate();
        ((api.q1.d) o5).$init(self);
        o1 = "GET_COMPANY_ID";
        i4 = 1;
        ((api.k3.a) o0).f0(o1, o2, o3, i4, o5);
        return;
    }

    /** t(Lk3/d;)Lh3/e; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$k.$allocate();
        ((api.q1.f$k) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.h3.e.class);
        return arg1;
    }

    /** y0(Ljava/util/List;)Z */
    public static int y0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "statements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.q1.f$c.$allocate();
        ((api.q1.f$c) o0).$init(self, arg1);
        arg1 = ((api.q1.f) self).O0(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }
}
