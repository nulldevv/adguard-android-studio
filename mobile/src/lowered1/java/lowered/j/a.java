package lowered.j;

/** j.a */
public final class a {
    /** Lj/a$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Ly/c; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** LK0/a; */
    public Object c;
    /** Lx/a; */
    public Object d;
    /** LX3/c; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j.a$a) o0).$init(o1);
        api.j.a.f = o0;
        o0 = api.C3.q.a;
        o1 = api.j.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.j.a.g = o0;
        return;
    }

    /** <init>(Ly/c;Lcom/adguard/android/management/filtering/a;LK0/a;Lx/a;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j.a) self).a = arg1;
        ((api.j.a) self).b = arg2;
        ((api.j.a) self).c = arg3;
        ((api.j.a) self).d = arg4;
        ((api.j.a) self).e = arg5;
        return;
    }

    /** a(Lj/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataToApply";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.j.b) arg1).a();
                    o0 = ((api.x.c) o0).c();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.j.b) arg1).c();
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.D.g) o0).n(o1);
                case 2:
                    o0 = ((api.j.a) self).a;
                    o1 = ((api.j.b) arg1).b();
                    ((api.y.c) o0).J9(o1);
                    o0 = ((api.j.a) self).b;
                    o1 = ((api.j.b) arg1).c();
                    ((api.com.adguard.android.management.filtering.a) o0).j6(o1);
                    o0 = ((api.j.a) self).c;
                    o1 = ((api.j.b) arg1).d();
                    ((api.K0.a) o0).z6(o1);
                    o0 = ((api.j.a) self).d;
                    arg1 = ((api.j.b) arg1).a();
                    ((api.x.a) o0).h(arg1);
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)Lj/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "json";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.j.a) self).c(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j.a.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to convert json ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " to RawData";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).info(arg1);
                    return o1;
                case 2:
                    arg1 = api.j.b.$allocate();
                    ((api.j.b) arg1).$init();
                    ((api.j.a) self).h(arg1, o0);
                    ((api.j.a) self).j(arg1, o0);
                    ((api.j.a) self).i(arg1, o0);
                    ((api.j.a) self).e(arg1, o0);
                    o0 = ((api.j.a) self).d;
                    i0 = ((api.x.a) o0).a();
                    o2 = ((api.j.b) arg1).a();
                    o2 = ((api.x.c) o2).c();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.j.b) arg1).c();
                    ((api.D.g) o0).n(o1);
                case 5:
                    i0 = ((api.j.a) self).q(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = o1;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.j.a.g;
                    o0 = "There are no settings to be applied";
                    ((api.C3.n) arg1).info(o0);
                    block = 11; continue;
                case 10:
                    o1 = arg1;
                case 11:
                    return o1;
            }
        }
    }

    /** c(Ljava/lang/String;)Lk/b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.a) self).e;
                    o1 = api.k.a.i;
                    arg1 = ((api.X3.c) o0).b(arg1, o1);
                    i0 = (arg1 instanceof api.k.b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.k.b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** d(LD/g;Lk/b;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).c();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l.a.class);
                    o4 = ((api.j.a) self).b;
                    o5 = ((api.l.a) o2).b();
                    o4 = ((api.com.adguard.android.management.filtering.a) o4).g7(o5);
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.l.a) o2).a();
                    ((api.D.a) o4).i(o2);
                    o3 = o4;
                case 7:
                    if (o3 == null) { block = 4; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 4; continue;
                case 9:
                    o0 = api.x3.g.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.k.b) arg2).m();
                    ((api.D.g) arg1).p(arg2);
                    o3 = o0;
                case 11:
                    ((api.D.g) arg1).o(o3);
                case 12:
                    return;
            }
        }
    }

    /** e(Lj/b;Lk/b;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.j.b) arg1).a();
        o1 = ((api.k.b) arg2).g();
        ((api.x.c) o0).i(o1);
        o0 = ((api.j.b) arg1).a();
        o1 = ((api.k.b) arg2).d();
        ((api.x.c) o0).f(o1);
        o0 = ((api.j.b) arg1).a();
        o1 = ((api.k.b) arg2).f();
        ((api.x.c) o0).h(o1);
        o0 = ((api.j.b) arg1).a();
        o1 = ((api.k.b) arg2).e();
        ((api.x.c) o0).g(o1);
        arg1 = ((api.j.b) arg1).a();
        arg2 = ((api.k.b) arg2).s();
        ((api.x.c) arg1).j(arg2);
        return;
    }

    /** f(Ly/f;Lk/b;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).i();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l.b.class);
                    o4 = ((api.j.a) self).a;
                    o5 = ((api.l.b) o2).b();
                    o4 = ((api.y.c) o4).ib(o5);
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.l.b) o2).a();
                    ((api.y.b) o4).f(o2);
                    o3 = o4;
                case 7:
                    if (o3 == null) { block = 4; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 4; continue;
                case 9:
                    o0 = api.x3.g.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.k.b) arg2).n();
                    ((api.y.f) arg1).h(arg2);
                    o3 = o0;
                case 11:
                    ((api.y.f) arg1).f(o3);
                case 12:
                    return;
            }
        }
    }

    /** g(Ly/f;Ljava/lang/Integer;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.j.a) self).a;
                    o0 = ((api.y.c) o0).e4();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.I3.a) o0).g();
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.e.class);
                    i3 = ((api.I3.b) o3).a();
                    i4 = ((api.java.lang.Integer) arg2).intValue();
                    if (i3 != i4) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    arg2 = api.C5.b.$allocate();
                    ((api.C5.b) arg2).$init(o1);
                    ((api.y.f) arg1).g(arg2);
                    return;
                case 11:
                    o0 = ((api.j.a) self).a;
                    o0 = ((api.y.c) o0).u3();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.a.class);
                    o3 = ((api.I3.a) o3).g();
                    api.f7.q.C(o2, o3);
                    block = 12; continue;
                case 14:
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.e.class);
                    i3 = ((api.I3.b) o3).a();
                    i4 = ((api.java.lang.Integer) arg2).intValue();
                    if (i3 != i4) { block = 15; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o2 = o1;
                case 19:
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o1 = api.C5.b.$allocate();
                    ((api.C5.b) o1).$init(o2);
                    block = 22; continue;
                case 21:
                    o0 = api.j.a.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to find server with id ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).info(arg2);
                case 22:
                    ((api.y.f) arg1).g(o1);
                    return;
            }
        }
    }

    /** h(Lj/b;Lk/b;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.j.b) arg1).b();
        ((api.j.a) self).n(o0, arg2);
        o0 = ((api.j.b) arg1).b();
        ((api.j.a) self).f(o0, arg2);
        arg1 = ((api.j.b) arg1).b();
        arg2 = ((api.k.b) arg2).j();
        ((api.j.a) self).g(arg1, arg2);
        return;
    }

    /** i(Lj/b;Lk/b;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.b) arg1).c();
                    o1 = ((api.k.b) arg2).a();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.x3.g.b(o1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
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
                    o1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    ((api.D.g) o0).l(o1);
                    o0 = ((api.j.b) arg1).c();
                    o1 = ((api.k.b) arg2).b();
                    ((api.D.g) o0).n(o1);
                    o0 = ((api.j.b) arg1).c();
                    o1 = ((api.k.b) arg2).h();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.x3.g.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                case 6:
                    ((api.D.g) o0).m(o2);
                    o0 = ((api.j.b) arg1).c();
                    o1 = ((api.k.b) arg2).t();
                    ((api.j.a) self).l(o0, o1);
                    o0 = ((api.j.b) arg1).c();
                    ((api.j.a) self).k(o0, arg2);
                    o0 = ((api.j.b) arg1).c();
                    ((api.j.a) self).d(o0, arg2);
                    arg1 = ((api.j.b) arg1).c();
                    ((api.j.a) self).m(arg1, arg2);
                    return;
            }
        }
    }

    /** j(Lj/b;Lk/b;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.j.b) arg1).d();
                    arg2 = ((api.k.b) arg2).l();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.x3.v.e(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.K0.c) arg1).b(arg2);
                    return;
            }
        }
    }

    /** k(LD/g;Lk/b;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).r();
                    if (o0 == null) { block = 23; continue; }
                case 1:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 23; continue;
                case 3:
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l.c.class);
                    i3 = ((api.l.c) o1).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i1 = ((api.l.c) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = api.e7.t.a(o3, o1);
                    o3 = ((api.e7.n) o1).c();
                    o1 = ((api.e7.n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 4; continue;
                case 6:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.com.adguard.android.model.filter.FilterGroup.getEntries();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.model.filter.FilterGroup.class);
                    o6 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o5 == o6) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 7; continue;
                case 10:
                    o1 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.filter.FilterGroup.class);
                    o4 = ((api.j.a) self).b;
                    o3 = ((api.com.adguard.android.management.filtering.a) o4).X5(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 19; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.d.class);
                    i6 = ((api.p1.d) o5).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o2).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o5 = api.e7.t.a(o5, o6);
                    block = 17; continue;
                case 16:
                    i5 = 0;
                    o5 = null;
                case 17:
                    if (o5 == null) { block = 13; continue; }
                case 18:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 13; continue;
                case 19:
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 20:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 21:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                    o5 = ((api.e7.n) o4).c();
                    o4 = ((api.e7.n) o4).d();
                    ((api.java.util.Map) o0).put(o5, o4);
                    block = 20; continue;
                case 22:
                    ((api.D.g) arg1).s(o0);
                    arg2 = ((api.k.b) arg2).p();
                    ((api.D.g) arg1).q(arg2);
                case 23:
                    return;
            }
        }
    }

    /** l(LD/g;Ljava/lang/Integer;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.g) arg1).t(arg2);
                    arg2 = api.C5.b.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    ((api.C5.b) arg2).$init(o0);
                    ((api.D.g) arg1).u(arg2);
                    block = 18; continue;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = 1;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.g) arg1).t(arg2);
                    arg2 = api.C5.b.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    ((api.C5.b) arg2).$init(o0);
                    ((api.D.g) arg1).u(arg2);
                    block = 18; continue;
                case 8:
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = 2;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.g) arg1).t(arg2);
                    arg2 = api.C5.b.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
                    ((api.C5.b) arg2).$init(o0);
                    ((api.D.g) arg1).u(arg2);
                    block = 18; continue;
                case 12:
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = -1;
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    arg2 = api.java.lang.Boolean.FALSE;
                    ((api.D.g) arg1).t(arg2);
                    arg2 = api.C5.b.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.C5.b) arg2).$init(o0);
                    ((api.D.g) arg1).u(arg2);
                    block = 18; continue;
                case 16:
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    arg2 = api.j.a.g;
                    arg1 = ((api.D.g) arg1).j();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown stealth mode level ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).info(arg1);
                case 18:
                    return;
            }
        }
    }

    /** m(LD/g;Lk/b;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).u();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.D.g) arg1).v(o0);
                    arg2 = ((api.k.b) arg2).q();
                    ((api.D.g) arg1).r(arg2);
                case 3:
                    return;
            }
        }
    }

    /** n(Ly/f;Lk/b;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).k();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.y.f) arg1).j(o0);
                    arg2 = ((api.k.b) arg2).o();
                    ((api.y.f) arg1).i(arg2);
                case 3:
                    return;
            }
        }
    }

    /** o(LD/g;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D.g) arg1).h();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.D.g) arg1).d();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 4:
                    o0 = ((api.D.g) arg1).j();
                    if (o0 != null) { block = 13; continue; }
                case 5:
                    o0 = ((api.D.g) arg1).b();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 7:
                    o0 = ((api.D.g) arg1).a();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.D.g) arg1).c();
                    if (o0 != null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.D.g) arg1).k();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = 1;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                case 14:
                    return iA1;
            }
        }
    }

    /** p(LK0/c;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K0.c) arg1).a();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = api.N8.o.y(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** q(Lj/b;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.b) arg1).b();
                    i0 = ((api.j.a) self).s(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.j.b) arg1).c();
                    i0 = ((api.j.a) self).o(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.j.b) arg1).d();
                    i0 = ((api.j.a) self).p(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.j.b) arg1).a();
                    iA1 = ((api.j.a) self).r(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** r(Lx/c;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x.c) arg1).d();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.x.c) arg1).a();
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    o0 = ((api.x.c) arg1).c();
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.x.c) arg1).b();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.x.c) arg1).e();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** s(Ly/f;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.f) arg1).b();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.y.f) arg1).a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.y.f) arg1).e();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }
}
