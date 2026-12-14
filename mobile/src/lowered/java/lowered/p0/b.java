package lowered.p0;

/** p0.b */
public final class b {
    /** Lp0/b$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** LE1/F; */
    public Object c;
    /** LF5/f; */
    public Object d;
    /** LD1/h; */
    public Object e;
    /** LQ3/a; */
    public Object f;
    /** LX3/c; */
    public Object g;
    /** LD1/f; */
    public Object h;
    /** LD1/d; */
    public Object i;
    /** Le7/g; */
    public Object j;
    /** Le7/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p0.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p0.b$a) o0).$init(o1);
        api.p0.b.l = o0;
        o0 = api.C3.q.a;
        o1 = api.p0.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.p0.b.m = o0;
        return;
    }

    /** <init>(LE1/F;LF5/f;LD1/h;LQ3/a;LX3/c;LD1/f;LD1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "presetFilterLocalizationsSource";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "presetDnsFilterLocalizationsSource";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p0.b) self).c = arg1;
        ((api.p0.b) self).d = arg2;
        ((api.p0.b) self).e = arg3;
        ((api.p0.b) self).f = arg4;
        ((api.p0.b) self).g = arg5;
        ((api.p0.b) self).h = arg6;
        ((api.p0.b) self).i = arg7;
        arg1 = api.p0.b$c.$allocate();
        ((api.p0.b$c) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.p0.b) self).j = arg1;
        arg1 = api.p0.b$b.$allocate();
        ((api.p0.b$b) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.p0.b) self).k = arg1;
        return;
    }

    /** D(Lp0/b;)LD1/f; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.p0.b) arg1).h;
        return arg1;
    }

    /** z(Lp0/b;)LD1/d; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.p0.b) arg1).i;
        return arg1;
    }

    /** A5()I */
    public static int A5(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).c;
                    o0 = ((api.E1.F) o0).h3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** C7(Lr1/a;)V */
    public static void C7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localizations";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.p0.b) self).c;
        o1 = ((api.r1.a) arg1).c();
        ((api.E1.F) o0).i3(o1);
        o0 = ((api.p0.b) self).c;
        arg1 = ((api.r1.a) arg1).d();
        ((api.E1.F) o0).Z2(arg1);
        return;
    }

    /** K1(La0/a;)V */
    public static void K1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.a0.a) arg1).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.o.b(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.p0.b) self).c;
                    ((api.E1.F) o1).f3(o0);
                case 3:
                    arg1 = ((api.a0.a) arg1).c();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = api.x3.o.b(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.p0.b) self).c;
                    ((api.E1.F) o0).g3(arg1);
                case 6:
                    return;
            }
        }
    }

    /** N6(I)V */
    public static void N6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.p0.b) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.F) o0).c3(oA1);
        return;
    }

    /** O2()Lr1/a; */
    public static Object O2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.b) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.r1.a.class);
        return o0;
    }

    /** P0(I)Lq1/a; */
    public static Object P0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).c;
                    o0 = ((api.E1.F) o0).P0(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.b) self).O2();
                    o0 = ((api.r1.a) o0).c();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.b) self).s6(o0);
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** R0()Ljava/util/Map; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p0.b) self).c;
        o0 = ((api.E1.F) o0).Y2();
        o1 = ((api.p0.b) self).O2();
        o1 = ((api.r1.a) o1).c();
        o2 = ((api.p0.b) self).O2();
        o2 = ((api.r1.a) o2).c();
        o0 = ((api.p0.b) self).T9(o0, o1, o2);
        return o0;
    }

    /** S2()I */
    public static int S2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).c;
                    o0 = ((api.E1.F) o0).e3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** T9(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map; */
    public static Object T9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.Integer.valueOf(i2);
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = api.e7.t.a(o2, o1);
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (o1 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 9:
                    arg1 = api.f7.L.s(o0);
                    arg1 = api.x3.o.b(arg1);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg3 = arg1;
                case 12:
                    return arg3;
            }
        }
    }

    /** U0()Ljava/util/Map; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p0.b) self).c;
        o0 = ((api.E1.F) o0).a3();
        o1 = ((api.p0.b) self).O2();
        o1 = ((api.r1.a) o1).c();
        o2 = ((api.p0.b) self).O2();
        o2 = ((api.r1.a) o2).d();
        o0 = ((api.p0.b) self).T9(o0, o1, o2);
        return o0;
    }

    /** W2(I)Lq1/a; */
    public static Object W2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).c;
                    o0 = ((api.E1.F) o0).W2(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.b) self).e2();
                    o0 = ((api.r1.a) o0).d();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.b) self).s6(o0);
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** c2()La0/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.a0.a.$allocate();
        o1 = ((api.p0.b) self).R0();
        o2 = ((api.p0.b) self).U0();
        ((api.a0.a) o0).$init(o1, o2);
        return o0;
    }

    /** e2()Lr1/a; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.b) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.r1.a.class);
        return o0;
    }

    /** hb()V */
    public static void hb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p0.b) self).S2();
                    i0 = i0 + 1;
                    ((api.p0.b) self).N6(i0);
                    i0 = ((api.p0.b) self).S2();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p0.b) self).f;
                    o1 = ((api.p0.b) self).e;
                    o1 = ((api.D1.h) o1).d0();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Q3.a$a.f(o0, o1, o3, i2, o3);
                    o1 = api.r1.a.j;
                    o2 = ((api.p0.b) self).g;
                    o0 = api.Q3.m.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.r1.a.class);
                    i1 = 0;
                    o1 = null;
                    ((api.p0.b) self).N6(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.p0.b.m;
                    o2 = "Passing DNS tags localization to storage";
                    ((api.C3.n) o1).debug(o2);
                    o1 = ((api.p0.b) self).c;
                    o0 = ((api.r1.a) o0).d();
                    ((api.E1.F) o1).d3(o0);
                case 4:
                    return;
            }
        }
    }

    /** j0(I)Lq1/a; */
    public static Object j0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).c;
                    o0 = ((api.E1.F) o0).j0(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.b) self).O2();
                    o0 = ((api.r1.a) o0).d();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.b) self).s6(o0);
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** k8()V */
    public static void k8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p0.b) self).A5();
                    i0 = i0 + 1;
                    ((api.p0.b) self).o7(i0);
                    i0 = ((api.p0.b) self).A5();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p0.b) self).f;
                    o1 = ((api.p0.b) self).e;
                    o1 = ((api.D1.h) o1).x();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Q3.a$a.f(o0, o1, o3, i2, o3);
                    o1 = api.r1.a.j;
                    o2 = ((api.p0.b) self).g;
                    o0 = api.Q3.m.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.r1.a.class);
                    i1 = 0;
                    o1 = null;
                    ((api.p0.b) self).o7(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.p0.b.m;
                    o2 = "Passing filters localization to storage";
                    ((api.C3.n) o1).debug(o2);
                    ((api.p0.b) self).C7(o0);
                case 4:
                    return;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.a0.a.class);
        ((api.p0.b) self).K1(arg1);
        return;
    }

    /** o7(I)V */
    public static void o7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.p0.b) self).c;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.F) o0).j3(oA1);
        return;
    }

    /** s6(Ljava/util/Map;)Lq1/a; */
    public static Object s6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.b) self).d;
                    o0 = ((api.F5.f) o0).a();
                    o1 = ((api.F5.e) o0).d();
                    o1 = ((api.java.util.Map) arg1).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.q1.a.class);
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.F5.e) o0).c();
                    o1 = ((api.java.util.Map) arg1).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.q1.a.class);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.F5.e) o0).a();
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.q1.a.class);
                case 3:
                    return o1;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.b) self).c2();
        return o0;
    }
}
