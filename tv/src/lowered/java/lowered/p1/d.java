package lowered.p1;

/** p1.d */
public final class d {
    /** Lr3/b; */
    public Object a;
    /** Lk3/a; */
    public Object b;
    /** La3/c; */
    public Object c;
    /** Ljava/util/Set; */
    public Object d;
    /** Ljava/util/Set; */
    public Object e;
    /** Ljava/util/Set; */
    public Object f;
    /** Ljava/util/Set; */
    public Object g;
    /** Ljava/util/Set; */
    public Object h;
    /** Ljava/util/Set; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;

    /** <init>(Lr3/b;Lk3/a;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p1.d) self).a = arg1;
        ((api.p1.d) self).b = arg2;
        ((api.p1.d) self).c = arg3;
        return;
    }

    /** m(Lp1/d;)La3/c; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.p1.d) arg1).c;
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p1.d) self).b;
        o1 = api.r1.a.c;
        o2 = "DELETE FROM filtering_log";
        ((api.k3.a) o0).K0(o1, o2);
        return;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.ShowUniqueUrlsOnly;
        o2 = ((api.p1.d) self).j;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** c(Ljava/util/Set;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterApps;
        o2 = api.p1.d$b.$allocate();
        ((api.p1.d$b) o2).$init(self);
        ((api.r3.b) o0).s(o1, arg1, o2);
        return;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterRequestsOrigins;
        o2 = ((api.p1.d) self).e;
        o3 = api.p1.d$e.$allocate();
        ((api.p1.d$e) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterResourceTypes;
        o2 = ((api.p1.d) self).g;
        o3 = api.p1.d$g.$allocate();
        ((api.p1.d$g) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterApps;
        o2 = ((api.p1.d) self).h;
        o3 = api.p1.d$a.$allocate();
        ((api.p1.d$a) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterCompanies;
        o2 = ((api.p1.d) self).i;
        o3 = api.p1.d$c.$allocate();
        ((api.p1.d$c) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** h(Ljava/util/List;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 500;
                    arg1 = api.n6.q.a0(arg1, i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = ((api.p1.d) self).b;
                    o2 = api.r1.a.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DELETE FROM filtering_log WHERE id IN (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.k3.a) o1).K0(o2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** i()Ljava/util/Set; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterRequestsTypes;
        o2 = ((api.p1.d) self).d;
        o3 = api.p1.d$f.$allocate();
        ((api.p1.d$f) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** j(II)Ljava/util/List; */
    public static Object j(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT * FROM filtering_log LIMIT ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " OFFSET ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    o0 = ((api.p1.d) self).b;
                    o1 = api.r1.a.c;
                    oA1 = ((api.k3.a) o0).R(o1, oA1);
                    oA1 = ((api.h3.e) oA1).a();
                    oA1 = bridge.Runtime.cast(oA1, api.k3.g.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.n6.q.m();
                    return oA1;
                case 2:
                    try {
                        o0 = ((api.java.lang.Iterable) oA1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.k3.e.class);
                        o2 = "event";
                        o2 = ((api.k3.e) o1).d(o2);
                        if (o2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o3 = "id";
                        o1 = ((api.k3.e) o1).a(o3);
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        l3 = ((api.java.lang.Long) o1).longValue();
                        o1 = api.q1.g.$allocate();
                        ((api.q1.g) o1).$init(o2);
                        ((api.q1.g) o1).c(l3);
                        ((api.java.util.List) oA2).add(o1);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        oA2 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    i0 = 0;
                    o0 = null;
                    api.z6.a.a(oA1, o0);
                    return oA2;
                case 11:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o0 = caughtError;
                    api.z6.a.a(oA1, oA2);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/util/List;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.r1.a.c;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.q1.g.class);
                    o3 = api.l3.d$c.$allocate();
                    l4 = ((api.q1.g) o2).b();
                    ((api.l3.d$c) o3).$init(l4);
                    o4 = "id";
                    o3 = api.m6.t.a(o4, o3);
                    o4 = api.l3.d$e.$allocate();
                    o2 = ((api.q1.g) o2).a();
                    ((api.l3.d$e) o4).$init(o2);
                    o2 = "event";
                    o2 = api.m6.t.a(o2, o4);
                    o2 = new api.m6.n[] {(api.m6.n) o3, (api.m6.n) o2};
                    o2 = api.n6.L.k(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.q.b1(o1);
                    o1 = api.n3.a.$allocate();
                    ((api.n3.a) o1).$init(o0, arg1);
                    arg1 = ((api.p1.d) self).b;
                    ((api.k3.a) arg1).l0(o1);
                    return;
            }
        }
    }

    /** l()Ljava/util/Set; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.p1.d) self).a;
        o1 = api.o1.p.FilterEventTypes;
        o2 = ((api.p1.d) self).f;
        o3 = api.p1.d$d.$allocate();
        ((api.p1.d$d) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }
}
