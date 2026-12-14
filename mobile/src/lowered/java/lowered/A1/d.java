package lowered.A1;

/** A1.d */
public final class d {
    /** Lo4/b; */
    public Object a;
    /** Lh4/a; */
    public Object b;
    /** LX3/c; */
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

    /** <init>(Lo4/b;Lh4/a;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A1.d) self).a = arg1;
        ((api.A1.d) self).b = arg2;
        ((api.A1.d) self).c = arg3;
        return;
    }

    /** a(LA1/d;)LX3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A1.d) arg1).c;
        return arg1;
    }

    /** D(Ljava/util/Set;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterApps;
        o2 = api.A1.d$b.$allocate();
        ((api.A1.d$b) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** K1()Ljava/util/Set; */
    public static Object K1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterCompanies;
        o2 = ((api.A1.d) self).i;
        o3 = api.A1.d$c.$allocate();
        ((api.A1.d$c) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** L1()V */
    public static void L1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).b;
        o1 = api.C1.a.c;
        o2 = "DELETE FROM filtering_log";
        ((api.h4.a) o0).u0(o1, o2);
        return;
    }

    /** O2(Ljava/util/Set;)V */
    public static void O2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterEventTypes;
        o2 = api.A1.d$f.$allocate();
        ((api.A1.d$f) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** R0()Ljava/util/Set; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterResourceTypes;
        o2 = ((api.A1.d) self).g;
        o3 = api.A1.d$k.$allocate();
        ((api.A1.d$k) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** S2()Ljava/util/Set; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterEventTypes;
        o2 = ((api.A1.d) self).f;
        o3 = api.A1.d$e.$allocate();
        ((api.A1.d$e) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** T2()Ljava/util/Set; */
    public static Object T2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterRequestsOrigins;
        o2 = ((api.A1.d) self).e;
        o3 = api.A1.d$g.$allocate();
        ((api.A1.d$g) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** U0()Ljava/util/Set; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterApps;
        o2 = ((api.A1.d) self).h;
        o3 = api.A1.d$a.$allocate();
        ((api.A1.d$a) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** U2(Ljava/lang/Boolean;)V */
    public static void U2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.ShowUniqueUrlsOnly;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** V2(Ljava/util/List;)V */
    public static void V2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 500;
                    arg1 = api.f7.q.a0(arg1, i0);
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
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = ((api.A1.d) self).b;
                    o2 = api.C1.a.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DELETE FROM filtering_log WHERE id IN (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.h4.a) o1).u0(o2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** W2()Ljava/util/Set; */
    public static Object W2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterRequestsTypes;
        o2 = ((api.A1.d) self).d;
        o3 = api.A1.d$i.$allocate();
        ((api.A1.d$i) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** X2(II)Ljava/util/List; */
    public static Object X2(Object self, int arg1, int arg2) throws Throwable {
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
                    o0 = ((api.A1.d) self).b;
                    o1 = api.C1.a.c;
                    oA1 = ((api.h4.a) o0).A(o1, oA1);
                    oA1 = ((api.e4.e) oA1).a();
                    oA1 = bridge.Runtime.cast(oA1, api.h4.g.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.f7.q.m();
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
                        o1 = bridge.Runtime.cast(o1, api.h4.e.class);
                        o2 = "event";
                        o2 = ((api.h4.e) o1).d(o2);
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
                        o1 = ((api.h4.e) o1).a(o3);
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        l3 = ((api.java.lang.Long) o1).longValue();
                        o1 = api.B1.g.$allocate();
                        ((api.B1.g) o1).$init(o2);
                        ((api.B1.g) o1).c(l3);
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
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    i0 = 0;
                    o0 = null;
                    api.r7.a.a(oA1, o0);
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
                    api.r7.a.a(oA1, oA2);
                    throw (Throwable) o0;
            }
        }
    }

    /** Y2(Ljava/util/List;)V */
    public static void Y2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.C1.a.c;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.B1.g.class);
                    o3 = api.i4.d$c.$allocate();
                    l4 = ((api.B1.g) o2).b();
                    ((api.i4.d$c) o3).$init(l4);
                    o4 = "id";
                    o3 = api.e7.t.a(o4, o3);
                    o4 = api.i4.d$e.$allocate();
                    o2 = ((api.B1.g) o2).a();
                    ((api.i4.d$e) o4).$init(o2);
                    o2 = "event";
                    o2 = api.e7.t.a(o2, o4);
                    o2 = new api.e7.n[] {(api.e7.n) o3, (api.e7.n) o2};
                    o2 = api.f7.L.k(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.q.b1(o1);
                    o1 = api.k4.a.$allocate();
                    ((api.k4.a) o1).$init(o0, arg1);
                    arg1 = ((api.A1.d) self).b;
                    ((api.h4.a) arg1).N0(o1);
                    return;
            }
        }
    }

    /** Z2(Ljava/util/Set;)V */
    public static void Z2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterRequestsOrigins;
        o2 = api.A1.d$h.$allocate();
        ((api.A1.d$h) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** a3(Ljava/util/Set;)V */
    public static void a3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterRequestsTypes;
        o2 = api.A1.d$j.$allocate();
        ((api.A1.d$j) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** c2(Ljava/util/Set;)V */
    public static void c2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterCompanies;
        o2 = api.A1.d$d.$allocate();
        ((api.A1.d$d) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** e2(Ljava/util/Set;)V */
    public static void e2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.FilterResourceTypes;
        o2 = api.A1.d$l.$allocate();
        ((api.A1.d$l) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** z()Ljava/lang/Boolean; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.d) self).a;
        o1 = api.z1.p.ShowUniqueUrlsOnly;
        o2 = ((api.A1.d) self).j;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }
}
