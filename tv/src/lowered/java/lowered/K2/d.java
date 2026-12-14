package lowered.K2;

/** K2.d */
public final class d {
    /** LK2/d$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** LK2/f; */
    public Object a;
    /** LK2/g; */
    public Object b;
    /** Lx2/d; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.d$a) o0).$init(o1);
        api.K2.d.d = o0;
        o0 = api.F2.q.a;
        o1 = api.K2.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.K2.d.e = o0;
        return;
    }

    /** <init>(LK2/f;LK2/g;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "validator";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.x2.a.$allocate();
        o1 = "data-model-calculate-dns-servers-manager";
        arg3 = ((api.p2.M) arg3).b(o1);
        o1 = "dns-servers-manager";
        ((api.x2.a) o0).$init(o1, arg3);
        ((api.K2.d) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(LK2/f;LK2/g;Lx2/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.K2.d) self).a = arg1;
        ((api.K2.d) self).b = arg2;
        arg1 = api.K2.d$e.$allocate();
        ((api.K2.d$e) arg1).$init(self);
        arg1 = api.A2.i.a(arg3, arg1);
        ((api.K2.d) self).c = arg1;
        return;
    }

    /** a(LK2/d;LK2/d$c;)LK2/d$c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K2.d) arg1).g(arg2);
        return arg1;
    }

    /** b(LK2/d;)LK2/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.K2.d) arg1).a;
        return arg1;
    }

    /** c(LK2/d;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.K2.d) arg1).l();
        return arg1;
    }

    /** d(LK2/d;Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.K2.d) arg1).q(arg2);
        return;
    }

    /** e(Ljava/lang/String;Ljava/util/List;LL2/c;)LL2/b; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 1;
        arg1 = ((api.K2.d) self).f(arg1, arg2, i0, arg3);
        return arg1;
    }

    /** f(Ljava/lang/String;Ljava/util/List;ZLL2/c;)LL2/b; */
    public static Object f(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.K2.d) self).h(arg1, arg2, arg4);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg2 = ((api.K2.d) self).c;
                    arg4 = api.K2.d$d.$allocate();
                    ((api.K2.d$d) arg4).$init(arg1, self, arg3);
                    ((api.x2.d) arg2).a(arg4);
                    return arg1;
            }
        }
    }

    /** g(LK2/d$c;)LK2/d$c; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.K2.d$c) arg1).a();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o8 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.K2.d) o0).a;
                    o1 = ((api.K2.f) o1).u0();
                    block = 3; continue;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.K2.d$c) arg1).f();
                    o1 = api.n6.q.q(o1);
                    o2 = ((api.K2.d$c) arg1).d();
                    o1 = api.n6.q.H0(o1, o2);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.K2.d) o0).a;
                    o1 = ((api.K2.f) o1).p0();
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.L2.a.class);
                    o3 = ((api.L2.a) o9).f();
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.L2.e.class);
                    o5 = ((api.L2.b) o5).c();
                    i5 = ((api.java.util.Set) o8).contains(o5);
                    if (i5 == 0) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o12).add(o4);
                    block = 11; continue;
                case 14:
                    i16 = 59;
                    i17 = 0;
                    o17 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o3 = api.L2.a.b(o9, o10, o11, o12, i13, o14, o15, i16, o17);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 15:
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 16:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 10000;
                    i5 = 0;
                    o5 = null;
                    if (i3 == 0) { block = 19; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.L2.a.class);
                    i6 = ((api.L2.a) o6).c();
                    if (i6 != i4) { block = 16; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o3 = o5;
                case 20:
                    o1 = o3;
                    o1 = bridge.Runtime.cast(o1, api.L2.a.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 24; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.L2.a.class);
                    i7 = ((api.L2.a) o7).c();
                    if (i7 == i4) { block = 21; continue; }
                case 23:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 21; continue;
                case 24:
                    if (arg1 == null) { block = 28; continue; }
                case 25:
                    o2 = ((api.K2.d$c) arg1).b();
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o6 = o2;
                    block = 29; continue;
                case 28:
                    o2 = ((api.K2.d) self).l();
                    o2 = api.n6.q.b1(o2);
                    block = 27; continue;
                case 29:
                    if (arg1 == null) { block = 32; continue; }
                case 30:
                    o2 = ((api.K2.d$c) arg1).e();
                    if (o2 == null) { block = 32; continue; }
                case 31:
                    i2 = ((api.L2.b) o2).a();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 33; continue;
                case 32:
                    o2 = ((api.K2.d) o0).a;
                    o2 = ((api.K2.f) o2).t0();
                case 33:
                    if (arg1 == null) { block = 37; continue; }
                case 34:
                    o4 = ((api.K2.d$c) arg1).c();
                    if (o4 != null) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o7 = o4;
                    block = 38; continue;
                case 37:
                    o4 = ((api.K2.d) self).m();
                    block = 36; continue;
                case 38:
                    if (arg1 == null) { block = 42; continue; }
                case 39:
                    o4 = ((api.K2.d$c) arg1).e();
                    if (o4 != null) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    o9 = o4;
                    block = 58; continue;
                case 42:
                    if (o2 == null) { block = 57; continue; }
                case 43:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o4 = ((api.java.lang.Iterable) o6).iterator();
                case 44:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 47; continue; }
                case 45:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.L2.b.class);
                    i10 = ((api.L2.b) o10).a();
                    if (i10 != i2) { block = 44; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o9 = o5;
                case 48:
                    o9 = bridge.Runtime.cast(o9, api.L2.b.class);
                    if (o9 != null) { block = 58; continue; }
                case 49:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o9 = ((api.java.lang.Iterable) o3).iterator();
                case 50:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 52; continue; }
                case 51:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.L2.a.class);
                    o10 = ((api.L2.a) o10).f();
                    api.n6.q.C(o4, o10);
                    block = 50; continue;
                case 52:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 53:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 56; continue; }
                case 54:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.L2.e.class);
                    i10 = ((api.L2.b) o10).a();
                    if (i10 != i2) { block = 53; continue; }
                case 55:
                    o5 = o9;
                case 56:
                    o9 = o5;
                    o9 = bridge.Runtime.cast(o9, api.L2.b.class);
                    block = 58; continue;
                case 57:
                    o9 = o5;
                case 58:
                    o10 = api.K2.d$c.$allocate();
                    o2 = o10;
                    o4 = o1;
                    o5 = o6;
                    o6 = o9;
                    ((api.K2.d$c) o2).$init(o3, o4, o5, o6, o7, o8);
                    return o10;
            }
        }
    }

    /** h(Ljava/lang/String;Ljava/util/List;LL2/c;)LL2/b; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.V7.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    if (arg3 != null) { block = 6; continue; }
                case 4:
                    arg3 = ((api.K2.d) self).k(arg2);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.K2.d.e;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to find available proto type for upstreams ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = " - type not supported in current configuration";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) arg1).debug(arg2);
                    return o1;
                case 6:
                    o0 = api.t4.l.a;
                    o1 = ((api.K2.d) self).l();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.L2.b.class);
                    i3 = ((api.L2.b) o3).a();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 9:
                    i1 = 1000;
                    i0 = ((api.t4.l) o0).a(o2, i1);
                    o1 = api.L2.b.$allocate();
                    ((api.L2.b) o1).$init(arg2, arg1, i0, arg3);
                    return o1;
                case 10:
                    arg3 = api.K2.d.e;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to create DNS server with name ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " and upstreams ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg3).debug(arg1);
                    return o1;
            }
        }
    }

    /** i()LK2/d$c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$f.$allocate();
        ((api.K2.d$f) o1).$init(self);
        o0 = ((api.x2.d) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.K2.d$c.class);
        return o0;
    }

    /** j(LL2/a;LK2/d$c;)LL2/e; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "provider";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.K2.d$c) arg2).c();
                    i1 = ((api.L2.a) arg1).c();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.L2.c.class);
                    arg2 = ((api.K2.d$c) arg2).a();
                    arg1 = ((api.L2.a) arg1).f();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L2.e.class);
                    o3 = ((api.L2.b) o3).c();
                    i3 = ((api.java.util.Set) arg2).contains(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    if (o0 == null) { block = 14; continue; }
                case 5:
                    iA2 = ((api.java.util.Set) arg2).contains(o0);
                    if (iA2 == 0) { block = 12; continue; }
                case 6:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L2.e.class);
                    o3 = ((api.L2.b) o3).c();
                    if (o3 != o0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = arg1;
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    block = 13; continue;
                case 12:
                    o2 = arg1;
                case 13:
                    if (o2 != null) { block = 44; continue; }
                case 14:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    o2 = ((api.L2.b) o2).c();
                    o3 = api.L2.c.DoH;
                    if (o2 != o3) { block = 15; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = arg1;
                case 19:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 20:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    o2 = ((api.L2.b) o2).c();
                    o3 = api.L2.c.DoT;
                    if (o2 != o3) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o0 = arg1;
                case 25:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 26:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 27:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 30; continue; }
                case 28:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    o2 = ((api.L2.b) o2).c();
                    o3 = api.L2.c.DoQ;
                    if (o2 != o3) { block = 27; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = arg1;
                case 31:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 32:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    o2 = ((api.L2.b) o2).c();
                    o3 = api.L2.c.Encrypted;
                    if (o2 != o3) { block = 33; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o0 = arg1;
                case 37:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 38:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 39:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 42; continue; }
                case 40:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    o2 = ((api.L2.b) o2).c();
                    o3 = api.L2.c.Regular;
                    if (o2 != o3) { block = 39; continue; }
                case 41:
                    arg1 = o0;
                case 42:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    arg1 = api.n6.q.o0(o1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.L2.e.class);
                case 44:
                    return o2;
            }
        }
    }

    /** k(Ljava/util/List;)LL2/c; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "https://";
                    i4 = 1;
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.L2.c.DoH;
                    block = 17; continue;
                case 4:
                    o3 = "h3://";
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.L2.c.DoH;
                    block = 17; continue;
                case 6:
                    o3 = "tls://";
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.L2.c.DoT;
                    block = 17; continue;
                case 8:
                    o3 = "sdns://";
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.L2.c.Encrypted;
                    block = 17; continue;
                case 10:
                    o3 = "quic://";
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.L2.c.DoQ;
                    block = 17; continue;
                case 12:
                    o3 = "udp://";
                    i3 = api.V7.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o2 = api.L2.c.Regular;
                    block = 17; continue;
                case 14:
                    o3 = api.C4.e.n;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    i2 = api.C4.f.d(o3, o2, i4, i5, o0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.L2.c.Regular;
                    block = 17; continue;
                case 16:
                    o2 = o0;
                case 17:
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    if (o1 == o2) { block = 20; continue; }
                case 19:
                    arg1 = api.L2.c.Multitypes;
                    return arg1;
                case 20:
                    o1 = o2;
                    block = 1; continue;
                case 21:
                    return o1;
            }
        }
    }

    /** l()Ljava/util/List; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.d) self).a;
                    o0 = ((api.K2.f) o0).L();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.K2.d$b.a;
                    o0 = ((api.K2.d$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** m()Ljava/util/Map; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.d) self).a;
                    o0 = ((api.K2.f) o0).r0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.K2.d$b.a;
                    o0 = ((api.K2.d$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$g.$allocate();
        ((api.K2.d$g) o1).$init(self, arg1);
        ((api.x2.d) o0).a(o1);
        return;
    }

    /** o(LL2/b;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$h.$allocate();
        ((api.K2.d$h) o1).$init(self, arg1);
        ((api.x2.d) o0).a(o1);
        return;
    }

    /** p(ILjava/lang/String;Ljava/util/List;)V */
    public static void p(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.K2.d) self).c;
        o1 = api.K2.d$i.$allocate();
        ((api.K2.d$i) o1).$init(self, arg1, arg2, arg3);
        ((api.x2.d) o0).a(o1);
        return;
    }

    /** q(Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).a;
        o1 = ((api.K2.d) self).l();
        o1 = api.n6.q.b1(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
        ((api.K2.f) o0).s0(o1);
        return;
    }
}
