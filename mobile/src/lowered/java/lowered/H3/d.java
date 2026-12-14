package lowered.H3;

/** H3.d */
public final class d {
    /** LH3/d$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LH3/f; */
    public Object a;
    /** LH3/g; */
    public Object b;
    /** Lu3/d; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H3.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H3.d$a) o0).$init(o1);
        api.H3.d.d = o0;
        o0 = api.C3.q.a;
        o1 = api.H3.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.H3.d.e = o0;
        return;
    }

    /** <init>(LH3/f;LH3/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "validator";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.u3.a.$allocate();
        o1 = "data-model-calculate-dns-servers-manager";
        arg3 = ((api.m3.N) arg3).b(o1);
        o1 = "dns-servers-manager";
        ((api.u3.a) o0).$init(o1, arg3);
        ((api.H3.d) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(LH3/f;LH3/g;Lu3/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.H3.d) self).a = arg1;
        ((api.H3.d) self).b = arg2;
        arg1 = api.H3.d$f.$allocate();
        ((api.H3.d$f) arg1).$init(self);
        arg1 = api.x3.i.b(arg3, arg1);
        ((api.H3.d) self).c = arg1;
        return;
    }

    /** a(LH3/d;LH3/d$c;)LH3/d$c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.H3.d) arg1).h(arg2);
        return arg1;
    }

    /** b(LH3/d;)LH3/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.H3.d) arg1).a;
        return arg1;
    }

    /** c(LH3/d;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.H3.d) arg1).n();
        return arg1;
    }

    /** d(LH3/d;Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.H3.d) arg1).t(arg2);
        return;
    }

    /** e(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = 1;
        arg1 = ((api.H3.d) self).f(arg1, arg2, i0, arg3);
        return arg1;
    }

    /** f(Ljava/lang/String;Ljava/util/List;ZLI3/c;)LI3/b; */
    public static Object f(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.H3.d) self).i(arg1, arg2, arg4);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg2 = ((api.H3.d) self).c;
                    arg4 = api.H3.d$d.$allocate();
                    ((api.H3.d$d) arg4).$init(arg1, self, arg3);
                    ((api.u3.d) arg2).a(arg4);
                    return arg1;
            }
        }
    }

    /** g(LI3/b;IZ)V */
    public static void g(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$e.$allocate();
        ((api.H3.d$e) o1).$init(arg2, arg1, self, arg3);
        ((api.u3.d) o0).a(o1);
        return;
    }

    /** h(LH3/d$c;)LH3/d$c; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.H3.d$c) arg1).a();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o8 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.H3.d) o0).a;
                    o1 = ((api.H3.f) o1).z3();
                    block = 3; continue;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.H3.d$c) arg1).f();
                    o1 = api.f7.q.q(o1);
                    o2 = ((api.H3.d$c) arg1).d();
                    o1 = api.f7.q.H0(o1, o2);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.H3.d) o0).a;
                    o1 = ((api.H3.f) o1).u3();
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.I3.a.class);
                    o3 = ((api.I3.a) o9).g();
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I3.e.class);
                    o5 = ((api.I3.b) o5).c();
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
                    o3 = api.I3.a.b(o9, o10, o11, o12, i13, o14, o15, i16, o17);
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
                    o6 = bridge.Runtime.cast(o6, api.I3.a.class);
                    i6 = ((api.I3.a) o6).d();
                    if (i6 != i4) { block = 16; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o3 = o5;
                case 20:
                    o1 = o3;
                    o1 = bridge.Runtime.cast(o1, api.I3.a.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 24; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.I3.a.class);
                    i7 = ((api.I3.a) o7).d();
                    if (i7 == i4) { block = 21; continue; }
                case 23:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 21; continue;
                case 24:
                    if (arg1 == null) { block = 28; continue; }
                case 25:
                    o2 = ((api.H3.d$c) arg1).b();
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o6 = o2;
                    block = 29; continue;
                case 28:
                    o2 = ((api.H3.d) self).n();
                    o2 = api.f7.q.b1(o2);
                    block = 27; continue;
                case 29:
                    if (arg1 == null) { block = 32; continue; }
                case 30:
                    o2 = ((api.H3.d$c) arg1).e();
                    if (o2 == null) { block = 32; continue; }
                case 31:
                    i2 = ((api.I3.b) o2).a();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 33; continue;
                case 32:
                    o2 = ((api.H3.d) o0).a;
                    o2 = ((api.H3.f) o2).y3();
                case 33:
                    if (arg1 == null) { block = 37; continue; }
                case 34:
                    o4 = ((api.H3.d$c) arg1).c();
                    if (o4 != null) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o7 = o4;
                    block = 38; continue;
                case 37:
                    o4 = ((api.H3.d) self).o();
                    block = 36; continue;
                case 38:
                    if (arg1 == null) { block = 42; continue; }
                case 39:
                    o4 = ((api.H3.d$c) arg1).e();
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
                    o10 = bridge.Runtime.cast(o10, api.I3.b.class);
                    i10 = ((api.I3.b) o10).a();
                    if (i10 != i2) { block = 44; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o9 = o5;
                case 48:
                    o9 = bridge.Runtime.cast(o9, api.I3.b.class);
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
                    o10 = bridge.Runtime.cast(o10, api.I3.a.class);
                    o10 = ((api.I3.a) o10).g();
                    api.f7.q.C(o4, o10);
                    block = 50; continue;
                case 52:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 53:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 56; continue; }
                case 54:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.I3.e.class);
                    i10 = ((api.I3.b) o10).a();
                    if (i10 != i2) { block = 53; continue; }
                case 55:
                    o5 = o9;
                case 56:
                    o9 = o5;
                    o9 = bridge.Runtime.cast(o9, api.I3.b.class);
                    block = 58; continue;
                case 57:
                    o9 = o5;
                case 58:
                    o10 = api.H3.d$c.$allocate();
                    o2 = o10;
                    o4 = o1;
                    o5 = o6;
                    o6 = o9;
                    ((api.H3.d$c) o2).$init(o3, o4, o5, o6, o7, o8);
                    return o10;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.N8.o.y(arg1);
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
                    arg3 = ((api.H3.d) self).m(arg2);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.H3.d.e;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to find available proto type for upstreams ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = " - type not supported in current configuration";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg1).debug(arg2);
                    return o1;
                case 6:
                    o0 = api.x5.l.a;
                    o1 = ((api.H3.d) self).n();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.b.class);
                    i3 = ((api.I3.b) o3).a();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 9:
                    i1 = 1000;
                    i0 = ((api.x5.l) o0).a(o2, i1);
                    o1 = api.I3.b.$allocate();
                    ((api.I3.b) o1).$init(arg2, arg1, i0, arg3);
                    return o1;
                case 10:
                    arg3 = api.H3.d.e;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to create DNS server with name ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " and upstreams ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg3).debug(arg1);
                    return o1;
            }
        }
    }

    /** j()LH3/d$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$g.$allocate();
        ((api.H3.d$g) o1).$init(self);
        o0 = ((api.u3.d) o0).d(o1);
        o0 = bridge.Runtime.cast(o0, api.H3.d$c.class);
        return o0;
    }

    /** k()LH3/d$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$h.$allocate();
        ((api.H3.d$h) o1).$init(self);
        o0 = ((api.u3.d) o0).c(o1);
        o0 = bridge.Runtime.cast(o0, api.H3.d$c.class);
        return o0;
    }

    /** l(LI3/a;LH3/d$c;)LI3/e; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "provider";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.H3.d$c) arg2).c();
                    i1 = ((api.I3.a) arg1).d();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.I3.c.class);
                    arg2 = ((api.H3.d$c) arg2).a();
                    arg1 = ((api.I3.a) arg1).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.e.class);
                    o3 = ((api.I3.b) o3).c();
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
                    o3 = bridge.Runtime.cast(o3, api.I3.e.class);
                    o3 = ((api.I3.b) o3).c();
                    if (o3 != o0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = arg1;
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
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
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).c();
                    o3 = api.I3.c.DoH;
                    if (o2 != o3) { block = 15; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = arg1;
                case 19:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 20:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).c();
                    o3 = api.I3.c.DoT;
                    if (o2 != o3) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o0 = arg1;
                case 25:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 26:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 27:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 30; continue; }
                case 28:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).c();
                    o3 = api.I3.c.DoQ;
                    if (o2 != o3) { block = 27; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = arg1;
                case 31:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 32:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 33:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).c();
                    o3 = api.I3.c.Encrypted;
                    if (o2 != o3) { block = 33; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o0 = arg1;
                case 37:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 38:
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 39:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 42; continue; }
                case 40:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    o2 = ((api.I3.b) o2).c();
                    o3 = api.I3.c.Regular;
                    if (o2 != o3) { block = 39; continue; }
                case 41:
                    arg1 = o0;
                case 42:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    arg1 = api.f7.q.n0(o1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                case 44:
                    return o2;
            }
        }
    }

    /** m(Ljava/util/List;)LI3/c; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "upstreams";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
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
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.I3.c.DoH;
                    block = 17; continue;
                case 4:
                    o3 = "h3://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.I3.c.DoH;
                    block = 17; continue;
                case 6:
                    o3 = "tls://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.I3.c.DoT;
                    block = 17; continue;
                case 8:
                    o3 = "sdns://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.I3.c.Encrypted;
                    block = 17; continue;
                case 10:
                    o3 = "quic://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.I3.c.DoQ;
                    block = 17; continue;
                case 12:
                    o3 = "udp://";
                    i3 = api.N8.o.I(o2, o3, i4);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o2 = api.I3.c.Regular;
                    block = 17; continue;
                case 14:
                    o3 = api.G5.e.n;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    i2 = api.G5.f.d(o3, o2, i4, i5, o0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.I3.c.Regular;
                    block = 17; continue;
                case 16:
                    o2 = o0;
                case 17:
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    if (o1 == o2) { block = 20; continue; }
                case 19:
                    arg1 = api.I3.c.Multitypes;
                    return arg1;
                case 20:
                    o1 = o2;
                    block = 1; continue;
                case 21:
                    return o1;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H3.d) self).a;
                    o0 = ((api.H3.f) o0).N1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H3.d$b.a;
                    o0 = ((api.H3.d$b) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** o()Ljava/util/Map; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H3.d) self).a;
                    o0 = ((api.H3.f) o0).w3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.H3.d$b.a;
                    o0 = ((api.H3.d$b) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$i.$allocate();
        ((api.H3.d$i) o1).$init(self, arg1);
        ((api.u3.d) o0).a(o1);
        return;
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "newServers";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$j.$allocate();
        ((api.H3.d$j) o1).$init(arg1, self);
        ((api.u3.d) o0).a(o1);
        return;
    }

    /** r(LI3/b;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$k.$allocate();
        ((api.H3.d$k) o1).$init(self, arg1);
        ((api.u3.d) o0).a(o1);
        return;
    }

    /** s(ILjava/lang/String;Ljava/util/List;)V */
    public static void s(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.H3.d) self).c;
        o1 = api.H3.d$l.$allocate();
        ((api.H3.d$l) o1).$init(self, arg1, arg2, arg3);
        ((api.u3.d) o0).a(o1);
        return;
    }

    /** t(Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H3.d) self).a;
        o1 = ((api.H3.d) self).n();
        o1 = api.f7.q.b1(o1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
        ((api.H3.f) o0).x3(o1);
        return;
    }
}
