package lowered.h1;

/** h1.b */
public final class b {
    /** Lh1/a; */
    public Object a;
    /** Lh1/a; */
    public Object b;
    /** Lh1/a; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** Ljava/util/HashMap; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object f;
    /** Ljava/util/HashMap; */
    public Object g;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o15 = null, o32 = null, o33 = null, o34 = null, o37 = null, o65 = null;
        int i31 = 0, i32 = 0, i33 = 0, i64 = 0, i65 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l17 = 0L, l18 = 0L, l19 = 0L, l20 = 0L, l21 = 0L, l22 = 0L, l23 = 0L, l24 = 0L, l25 = 0L, l26 = 0L, l27 = 0L, l28 = 0L, l29 = 0L, l30 = 0L, l35 = 0L, l38 = 0L, l40 = 0L, l42 = 0L, l44 = 0L, l46 = 0L, l48 = 0L, l50 = 0L, l52 = 0L, l54 = 0L, l56 = 0L, l58 = 0L, l60 = 0L, l62 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o15 = api.h1.a.$allocate();
        o1 = o15;
        l2 = api.java.lang.System.currentTimeMillis();
        o4 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
        i31 = 32764;
        i32 = 0;
        o32 = null;
        l5 = 0L;
        l7 = 0L;
        l9 = 0L;
        l11 = 0L;
        l13 = 0L;
        l16 = 0L;
        o33 = o15;
        l15 = l16;
        l17 = 0L;
        l19 = 0L;
        l21 = 0L;
        l23 = 0L;
        l25 = 0L;
        l27 = 0L;
        l29 = 0L;
        ((api.h1.a) o1).$init(l2, o4, l5, l7, l9, l11, l13, l15, l17, l19, l21, l23, l25, l27, l29, i31, o32);
        o1 = o33;
        ((api.h1.b) o0).a = o1;
        o1 = api.h1.a.$allocate();
        o2 = o1;
        l3 = api.java.lang.System.currentTimeMillis();
        o5 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
        o37 = o5;
        i32 = 32764;
        i33 = 0;
        o33 = null;
        l6 = 0L;
        l8 = 0L;
        l10 = 0L;
        l12 = 0L;
        l14 = 0L;
        l16 = 0L;
        l18 = 0L;
        l20 = 0L;
        l22 = 0L;
        l24 = 0L;
        l26 = 0L;
        l28 = 0L;
        l30 = 0L;
        ((api.h1.a) o2).$init(l3, o5, l6, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, i32, o33);
        ((api.h1.b) o0).b = o1;
        o1 = api.h1.a.$allocate();
        o34 = o1;
        l35 = api.java.lang.System.currentTimeMillis();
        i64 = 32764;
        i65 = 0;
        o65 = null;
        l38 = 0L;
        l40 = 0L;
        l42 = 0L;
        l44 = 0L;
        l46 = 0L;
        l48 = 0L;
        l50 = 0L;
        l52 = 0L;
        l54 = 0L;
        l56 = 0L;
        l58 = 0L;
        l60 = 0L;
        l62 = 0L;
        ((api.h1.a) o34).$init(l35, o37, l38, l40, l42, l44, l46, l48, l50, l52, l54, l56, l58, l60, l62, i64, o65);
        ((api.h1.b) o0).c = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.h1.b) o0).d = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.h1.b) o0).e = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.h1.b) o0).f = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.h1.b) o0).g = o1;
        return;
    }

    /** a(Lh1/a;LL5/l;Ljava/util/List;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.h1.a) arg1).o();
                    iA2 = ((api.L5.l) arg2).b(l0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) arg3).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** b(Ljava/util/Map;LL5/l;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.h1.a.class);
                    o1 = ((api.e7.n) o1).c();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l1 = ((api.java.lang.Number) o1).longValue();
                    i1 = ((api.L5.l) arg2).b(l1);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) arg3).add(o0);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).a;
        ((api.h1.a) o0).a();
        o0 = ((api.h1.b) self).b;
        ((api.h1.a) o0).a();
        o0 = ((api.h1.b) self).c;
        ((api.h1.a) o0).a();
        o0 = ((api.h1.b) self).d;
        ((api.java.util.HashMap) o0).clear();
        o0 = ((api.h1.b) self).e;
        ((api.java.util.HashMap) o0).clear();
        o0 = ((api.h1.b) self).f;
        ((api.java.util.HashMap) o0).clear();
        o0 = ((api.h1.b) self).g;
        ((api.java.util.HashMap) o0).clear();
        return;
    }

    /** d(LL5/l;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "timeRangeUnit";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = ((api.h1.b) self).a;
        ((api.h1.b) self).a(o1, arg1, o0);
        o1 = ((api.h1.b) self).b;
        ((api.h1.b) self).a(o1, arg1, o0);
        o1 = ((api.h1.b) self).c;
        ((api.h1.b) self).a(o1, arg1, o0);
        o1 = ((api.h1.b) self).d;
        ((api.h1.b) self).b(o1, arg1, o0);
        o1 = ((api.h1.b) self).e;
        ((api.h1.b) self).b(o1, arg1, o0);
        o1 = ((api.h1.b) self).f;
        ((api.h1.b) self).b(o1, arg1, o0);
        o1 = ((api.h1.b) self).g;
        ((api.h1.b) self).b(o1, arg1, o0);
        return o0;
    }

    /** e()Ljava/util/HashMap; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).e;
        return o0;
    }

    /** f()Ljava/util/HashMap; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).f;
        return o0;
    }

    /** g()Ljava/util/HashMap; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).d;
        return o0;
    }

    /** h()Ljava/util/HashMap; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).g;
        return o0;
    }

    /** i()Lh1/a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).c;
        return o0;
    }

    /** j()Lh1/a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).a;
        return o0;
    }

    /** k()Lh1/a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h1.b) self).b;
        return o0;
    }
}
