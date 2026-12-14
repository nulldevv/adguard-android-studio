package lowered.h;

/** h.e */
public final class e {
    /** Lh/e$d; */
    public static Object j;
    /** LC3/n; */
    public static Object k;
    /** LE1/e; */
    public Object g;
    /** LQ3/a; */
    public Object h;
    /** Lh/e$a; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.e$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.e$d) o0).$init(o1);
        api.h.e.j = o0;
        o0 = api.C3.q.a;
        o1 = api.h.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.h.e.k = o0;
        return;
    }

    /** <init>(LE1/e;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "crlite";
        ((api.M3.a) self).$init(o0, arg3);
        ((api.h.e) self).g = arg1;
        ((api.h.e) self).h = arg2;
        arg1 = api.h.e$a.$allocate();
        ((api.h.e$a) arg1).$init();
        ((api.h.e) self).i = arg1;
        return;
    }

    /** A5(Lh/e;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lh/e$b; */
    public static Object A5(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.h.e) arg1).T9(arg2, arg3);
        return arg1;
    }

    /** O2(Lh/e;)LQ3/a; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.h.e) arg1).h;
        return arg1;
    }

    /** S2(Lh/e;Lh/e$b;)Ljava/lang/String; */
    public static Object S2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h.e) arg1).o7(arg2);
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.h.e.k;
        return o0;
    }

    /** e2(Lh/e;)J */
    public static long e2(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.h.e) arg1).s6();
        return l0;
    }

    /** C7(J)V */
    public static void C7(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.h.e) self).g;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.E1.e) o0).b(oA1);
        return;
    }

    /** N6()J */
    public static long N6(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.e) self).g;
                    o0 = ((api.E1.e) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.h.e) self).i;
                    l0 = ((api.h.e$a) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** T9(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lh/e$b; */
    public static Object T9(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.h.e$b$a.a;
                    block = 11; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.h.e$b$a.a;
                    block = 11; continue;
                case 4:
                    l0 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).timeToNextUpdateSeconds;
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    l4 = 1000L;
                    if (iA2 <= 0) { block = 7; continue; }
                case 5:
                    iA2 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.h.e$b$b.$allocate();
                    l0 = l0 * l4;
                    ((api.h.e$b$b) arg1).$init(l0);
                    block = 11; continue;
                case 7:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.h.e$b$c.$allocate();
                    l0 = l0 * l4;
                    ((api.h.e$b$c) arg1).$init(l0);
                    block = 11; continue;
                case 10:
                    arg1 = api.h.e$b$c.$allocate();
                    l0 = 43200000L;
                    ((api.h.e$b$c) arg1).$init(l0);
                case 11:
                    return arg1;
            }
        }
    }

    /** o7(Lh/e$b;)Ljava/lang/String; */
    public static Object o7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.h.e$b$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "CRLite DB update failed";
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.h.e$b$c ? 1 : 0);
                    o1 = " milliseconds";
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.h.e$b$c.class);
                    l2 = ((api.h.e$b$c) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "CRLite DB is up to date, next update in ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.h.e$b$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.h.e$b$b.class);
                    l2 = ((api.h.e$b$b) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "CRLite DB has been updated, next update in ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** s6()J */
    public static long s6(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = api.x7.c.e;
        i1 = 10;
        i2 = 50;
        i0 = ((api.x7.c$a) o0).e(i1, i2);
        i0 = i0 * 60;
        l0 = (long) i0;
        l2 = 1000L;
        l0 = l0 * l2;
        return l0;
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.h.e$g.$allocate();
        ((api.h.e$g) o0).$init(self);
        i1 = 2;
        o1 = new api.t7.a[i1];
        o2 = api.h.e$f.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.f7.q.p(o1);
        return o0;
    }
}
