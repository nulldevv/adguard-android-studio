package lowered.V2;

/** V2.l */
public final class l {
    /** LV2/l$f; */
    public static Object r;
    /** LG/n; */
    public Object e;
    /** Lh/d; */
    public Object f;
    /** La1/a; */
    public Object g;
    /** Lm3/e; */
    public Object h;
    /** LC5/a; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** LC5/a; */
    public Object k;
    /** Ljava/util/Set; */
    public Object l;
    /** LW2/c; */
    public Object m;
    /** Lm3/L; */
    public Object n;
    /** Lm3/O; */
    public Object o;
    public String p;
    /** Ljava/util/ArrayList; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V2.l$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V2.l$f) o0).$init(o1);
        api.V2.l.r = o0;
        return;
    }

    /** <init>(LD1/h;Lc1/n;LG/n;Lh/d;La1/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        long l2 = 0L, l4 = 0L;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "recent-activity";
        ((api.M5.b) self).$init(arg7, o0, arg8);
        ((api.V2.l) self).e = arg3;
        ((api.V2.l) self).f = arg4;
        ((api.V2.l) self).g = arg5;
        ((api.V2.l) self).h = arg6;
        arg3 = api.C5.a.$allocate();
        arg4 = api.f7.q.m();
        ((api.C5.a) arg3).$init(arg4);
        ((api.V2.l) self).i = arg3;
        arg3 = api.C5.a.$allocate();
        arg4 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg4).$init();
        ((api.C5.a) arg3).$init(arg4);
        ((api.V2.l) self).j = arg3;
        arg3 = api.C5.a.$allocate();
        arg4 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg4).$init();
        ((api.C5.a) arg3).$init(arg4);
        ((api.V2.l) self).k = arg3;
        arg3 = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        arg4 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) arg3).getInjectionsHost();
        arg3 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) arg3).getAltInjectionsHost();
        arg3 = new api.java.lang.String[] {(api.java.lang.String) arg4, (api.java.lang.String) arg3};
        arg3 = api.f7.V.i(arg3);
        ((api.V2.l) self).l = arg3;
        arg3 = api.W2.c.$allocate();
        arg1 = ((api.D1.h) arg1).I();
        arg2 = ((api.c1.n) arg2).G();
        ((api.W2.c) arg3).$init(arg1, arg2);
        ((api.V2.l) self).m = arg3;
        arg1 = "recent-activity-view-model-companies";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.V2.l) self).n = arg1;
        arg1 = api.m3.O.$allocate();
        o1 = ((api.m3.N) arg8).getBackground();
        l2 = 500L;
        l4 = 100L;
        o0 = arg1;
        ((api.m3.O) o0).$init(o1, l2, l4);
        ((api.V2.l) self).o = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.V2.l) self).q = arg1;
        o5 = api.V2.l$a.$allocate();
        ((api.V2.l$a) o5).$init(self);
        arg2 = api.G.o.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = arg6;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.V2.l$b.$allocate();
        ((api.V2.l$b) o5).$init(self);
        arg2 = api.h.d$e.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i3 = 0;
        o3 = null;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.V2.l$c.$allocate();
        ((api.V2.l$c) o5).$init(self);
        arg2 = api.u1.f$b.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.V2.l$d.$allocate();
        ((api.V2.l$d) o5).$init(self);
        arg2 = api.G.n$f.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg8 = api.V2.l$e.$allocate();
        ((api.V2.l$e) arg8).$init(self);
        arg2 = api.G.n$d.class;
        arg4 = api.kotlin.jvm.internal.H.b(arg2);
        iA5 = 0;
        arg5 = null;
        iA2 = 0;
        arg2 = null;
        iA7 = 1;
        arg3 = arg6;
        iA6 = iA2;
        arg2 = ((api.m3.e) arg3).b(arg4, iA5, iA6, iA7, arg8);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** A(LV2/l;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z */
    public static int A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.l) arg1).a0(arg2, arg3, arg4);
        return iA0;
    }

    /** B(LV2/l;Lh/d$e;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).b0(arg2);
        return;
    }

    /** C(LV2/l;LG/n$f;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).c0(arg2);
        return;
    }

    /** D(LV2/l;LG/n$d;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).d0(arg2);
        return;
    }

    /** E(LV2/l;LG/o;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).e0(arg2);
        return;
    }

    /** F(LV2/l;Lu1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).f0(arg2);
        return;
    }

    /** G(LV2/l;Ljava/util/List;)Ljava/util/HashMap; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.l) arg1).g0(arg2);
        return arg1;
    }

    /** H(LV2/l;)V */
    public static void H(Object arg1) throws Throwable {
        ((api.V2.l) arg1).h0();
        return;
    }

    /** I(LV2/l;Ljava/util/List;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).i0(arg2);
        return;
    }

    /** J(LV2/l;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.V2.l) arg1).k0();
        return;
    }

    /** K(LV2/l;Ljava/lang/String;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.V2.l) arg1).p = arg2;
        return;
    }

    /** L(LV2/l;LG/h;JZ)LV2/l$i; */
    public static Object L(Object arg1, Object arg2, long arg3, int arg4) throws Throwable {
        arg1 = ((api.V2.l) arg1).n0(arg2, arg3, arg4);
        return arg1;
    }

    /** f0(Lu1/f$b;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.M5.b) self).h();
        o0 = api.V2.l$s.$allocate();
        ((api.V2.l$s) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** m(LV2/l;LV2/l$g;)LV2/l$g; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M5.b) arg1).c(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.V2.l$g.class);
        return arg1;
    }

    /** n(LV2/l;LM8/h;)LM8/h; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.l) arg1).S(arg2);
        return arg1;
    }

    /** o(LV2/l;Ljava/lang/String;)Lkotlin/jvm/functions/Function1; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.l) arg1).V(arg2);
        return arg1;
    }

    /** p(LV2/l;)LC5/a; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).j;
        return arg1;
    }

    /** q(LV2/l;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).p;
        return arg1;
    }

    /** r(LV2/l;LG/h;)Ljava/lang/String; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.l) arg1).X(arg2);
        return arg1;
    }

    /** s(LV2/l;)LC5/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).i;
        return arg1;
    }

    /** t(LV2/l;)LG/n; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).e;
        return arg1;
    }

    /** u(LV2/l;)Ljava/util/Set; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).l;
        return arg1;
    }

    /** v(LV2/l;)Lf5/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).g();
        return arg1;
    }

    /** w(LV2/l;)LC5/a; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).k;
        return arg1;
    }

    /** x(LV2/l;)Lm3/L; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.M5.b) arg1).h();
        return arg1;
    }

    /** y(LV2/l;)La1/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.V2.l) arg1).g;
        return arg1;
    }

    /** z(LV2/l;LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z */
    public static int z(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.l) arg1).Y(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l) self).e;
        ((api.G.n) o0).Nb();
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.V2.l$k.$allocate();
        ((api.V2.l$k) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** O(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int O(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i1 = 1;
                    iA1 = api.N8.o.N(arg1, arg2, i1);
                    if (iA1 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** P(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/lang/String;)Z */
    public static int P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).url;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i1 = ((api.V2.l) self).O(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 6:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrer;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    i1 = ((api.V2.l) self).O(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 10:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).basicContent;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                case 12:
                    i1 = ((api.V2.l) self).O(o2, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 13:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).replace;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 14:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).urltransform;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 15:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).csp;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 16:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).cookie;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 17:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).stealth;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 18:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).badfilter;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 19:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeparam;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 20:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeheader;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 21:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).hls;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 22:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).jsonprune;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 23:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).permissions;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 24:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrerpolicy;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).extension;
                    i1 = ((api.V2.l) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).xmlprune;
                    iA1 = ((api.V2.l) self).R(arg1, arg2);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    i0 = 1;
                case 28:
                    return i0;
            }
        }
    }

    /** Q(Ljava/util/Map;Ljava/lang/String;)Z */
    public static int Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i1 = ((api.java.util.Map) arg1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    i2 = api.N8.o.N(o2, arg2, i3);
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    i0 = i3;
                case 12:
                    return i0;
            }
        }
    }

    /** R([Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;)Z */
    public static int R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.com.adguard.filter.NativeFilterRule) o3).ruleText;
                    o4 = "ruleText";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    i4 = 1;
                    i3 = api.N8.o.N(o3, arg2, i4);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i0 = i4;
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** S(LM8/h;)LM8/h; */
    public static Object S(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        o1 = api.V2.l$l.$allocate();
        ((api.V2.l$l) o1).$init(o0);
        arg1 = api.M8.k.o(arg1, o1);
        return arg1;
    }

    /** T(Landroid/net/Uri;)V */
    public static void T(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M5.b) self).h();
        o1 = api.V2.l$m.$allocate();
        ((api.V2.l$m) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        o0 = ((api.V2.l) self).e;
        ((api.G.n) o0).Qb(arg1);
        return;
    }

    /** U(Ljava/lang/String;)Le7/n; */
    public static Object U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o1 = ":";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    arg1 = api.N8.o.D0(o2, o3, i4, i5, i6, o7);
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.util.List) arg1).get(i0);
                    i1 = 1;
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = api.e7.t.a(o0, arg1);
                    return arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** V(Ljava/lang/String;)Lkotlin/jvm/functions/Function1; */
    public static Object V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V2.l$n.$allocate();
        ((api.V2.l$n) o0).$init(arg1, self);
        return o0;
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l) self).e;
        o0 = ((api.G.n) o0).Tb();
        return o0;
    }

    /** X(LG/h;)Ljava/lang/String; */
    public static Object X(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$c.class);
                    arg1 = ((api.G.h$c) arg1).c();
                    block = 18; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    arg1 = ((api.G.h$d) arg1).d();
                    block = 18; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$f.class);
                    arg1 = ((api.G.h$f) arg1).c();
                    block = 18; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    arg1 = ((api.G.h$h) arg1).c();
                    block = 18; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$s.class);
                    arg1 = ((api.G.h$s) arg1).d();
                    block = 18; continue;
                case 10:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).g();
                    block = 18; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    arg1 = ((api.G.h$r) arg1).d();
                    block = 18; continue;
                case 14:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$n.class);
                    arg1 = ((api.G.h$n) arg1).e();
                    block = 18; continue;
                case 16:
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    arg1 = ((api.G.h$k) arg1).b();
                    arg1 = ((api.G.a) arg1).b();
                case 18:
                    return arg1;
                case 19:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Y(LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z */
    public static int Y(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = ((api.V2.l) self).Z(arg1, arg2, arg4);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg4).booleanValue();
                    return iA1;
                case 2:
                    iA4 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$c.class);
                    o0 = ((api.G.h$c) o0).f();
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$d.class);
                    o0 = ((api.G.h$d) o0).f();
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$f.class);
                    o0 = ((api.G.h$f) o0).e();
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$h.class);
                    o0 = ((api.G.h$h) o0).e();
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$s.class);
                    o0 = ((api.G.h$s) o0).f();
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$o.class);
                    o0 = ((api.G.h$o) o0).b();
                    o0 = ((api.G.p) o0).m();
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$r.class);
                    o0 = ((api.G.h$r) o0).g();
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$n.class);
                    o0 = ((api.G.h$n) o0).j();
                    block = 20; continue;
                case 18:
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 84; continue; }
                case 19:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$k.class);
                    o0 = ((api.G.h$k) o0).b();
                    o0 = ((api.G.a) o0).e();
                case 20:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i1 = api.N8.o.P(o0, arg2, i2, i1, o3);
                    i4 = 1;
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i4;
                case 22:
                    arg3 = ((api.java.util.HashMap) arg3).get(o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 == 0) { block = 24; continue; }
                case 23:
                    return i4;
                case 24:
                    if (iA4 == 0) { block = 29; continue; }
                case 25:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$c.class);
                    arg3 = ((api.G.h$c) arg1).c();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 26:
                    arg3 = ((api.G.h$c) arg1).g();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.G.h$c) arg1).b();
                    arg1 = api.java.lang.String.valueOf(arg1);
                    iA1 = ((api.V2.l) self).O(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 28:
                    i2 = i4;
                    block = 82; continue;
                case 29:
                    iA3 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (iA3 == 0) { block = 37; continue; }
                case 30:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    arg3 = ((api.G.h$d) arg1).d();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 31:
                    arg3 = ((api.G.h$d) arg1).h();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 32:
                    arg3 = ((api.G.h$d) arg1).c();
                    arg3 = api.java.lang.String.valueOf(arg3);
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 33:
                    arg1 = ((api.G.h$d) arg1).a();
                    if (arg1 == null) { block = 35; continue; }
                case 34:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                case 35:
                    iA1 = ((api.V2.l) self).O(o3, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 36:
                    block = 28; continue;
                case 37:
                    iA3 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (iA3 == 0) { block = 42; continue; }
                case 38:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$f.class);
                    arg3 = ((api.G.h$f) arg1).c();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 39:
                    arg3 = ((api.G.h$f) arg1).f();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 40:
                    arg1 = ((api.G.h$f) arg1).b();
                    arg1 = api.java.lang.String.valueOf(arg1);
                    iA1 = ((api.V2.l) self).O(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 41:
                    block = 28; continue;
                case 42:
                    iA3 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (iA3 == 0) { block = 47; continue; }
                case 43:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    arg3 = ((api.G.h$h) arg1).c();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 44:
                    arg3 = ((api.G.h$h) arg1).g();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 45:
                    arg1 = ((api.G.h$h) arg1).b();
                    arg1 = api.java.lang.String.valueOf(arg1);
                    iA1 = ((api.V2.l) self).O(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 46:
                    block = 28; continue;
                case 47:
                    iA3 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (iA3 == 0) { block = 55; continue; }
                case 48:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$s.class);
                    arg3 = ((api.G.h$s) arg1).d();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 49:
                    arg3 = ((api.G.h$s) arg1).h();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 50:
                    arg3 = ((api.G.h$s) arg1).c();
                    arg3 = api.java.lang.String.valueOf(arg3);
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 51:
                    arg1 = ((api.G.h$s) arg1).a();
                    if (arg1 == null) { block = 53; continue; }
                case 52:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                case 53:
                    iA1 = ((api.V2.l) self).O(o3, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 54:
                    block = 28; continue;
                case 55:
                    iA3 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (iA3 == 0) { block = 63; continue; }
                case 56:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg3 = ((api.G.h$o) arg1).b();
                    arg3 = ((api.G.p) arg3).g();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 57:
                    arg3 = ((api.G.h$o) arg1).b();
                    arg3 = ((api.G.p) arg3).s();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 58:
                    arg3 = ((api.G.h$o) arg1).b();
                    arg3 = ((api.G.p) arg3).f();
                    arg3 = api.java.lang.String.valueOf(arg3);
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 59:
                    arg3 = ((api.G.h$o) arg1).b();
                    arg3 = ((api.G.p) arg3).q();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 60:
                    arg3 = ((api.G.h$o) arg1).b();
                    arg3 = ((api.G.p) arg3).p();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 61:
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).c();
                    iA1 = ((api.V2.l) self).P(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 62:
                    block = 28; continue;
                case 63:
                    iA3 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (iA3 == 0) { block = 71; continue; }
                case 64:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    arg3 = ((api.G.h$r) arg1).d();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 65:
                    arg3 = ((api.G.h$r) arg1).i();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 66:
                    arg3 = ((api.G.h$r) arg1).e();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 67:
                    arg1 = ((api.G.h$r) arg1).a();
                    if (arg1 == null) { block = 69; continue; }
                case 68:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) arg1).ruleText;
                case 69:
                    iA1 = ((api.V2.l) self).O(o3, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 70:
                    block = 28; continue;
                case 71:
                    iA3 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (iA3 == 0) { block = 76; continue; }
                case 72:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$n.class);
                    arg3 = ((api.G.h$n) arg1).e();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 73:
                    arg3 = ((api.G.h$n) arg1).l();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 74:
                    arg1 = ((api.G.h$n) arg1).c();
                    iA1 = ((api.V2.l) self).R(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 75:
                    block = 28; continue;
                case 76:
                    iA3 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (iA3 == 0) { block = 83; continue; }
                case 77:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    arg3 = ((api.G.h$k) arg1).b();
                    arg3 = ((api.G.a) arg3).b();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 78:
                    arg3 = ((api.G.h$k) arg1).b();
                    arg3 = ((api.G.a) arg3).h();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 79:
                    arg3 = ((api.G.h$k) arg1).b();
                    arg3 = ((api.G.a) arg3).a();
                    iA3 = ((api.V2.l) self).O(arg3, arg2);
                    if (iA3 != 0) { block = 28; continue; }
                case 80:
                    arg1 = ((api.G.h$k) arg1).c();
                    iA1 = ((api.V2.l) self).Q(arg1, arg2);
                    if (iA1 == 0) { block = 82; continue; }
                case 81:
                    block = 28; continue;
                case 82:
                    return i2;
                case 83:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 84:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Z(LG/h;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/Boolean; */
    public static Object Z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.V2.l) self).U(arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.e7.n) arg2).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    arg2 = ((api.e7.n) arg2).b();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    o2 = "company";
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 16; continue; }
                case 3:
                    i1 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).g();
                    if (arg1 == null) { block = 15; continue; }
                case 5:
                    arg1 = ((api.java.util.HashMap) arg3).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.t1.c.class);
                    if (arg1 == null) { block = 15; continue; }
                case 6:
                    o0 = ((api.t1.c) arg1).e();
                    block = 15; continue;
                case 7:
                    i1 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    arg1 = ((api.G.h$r) arg1).d();
                    if (arg1 == null) { block = 15; continue; }
                case 9:
                    arg1 = ((api.java.util.HashMap) arg3).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.t1.c.class);
                    if (arg1 == null) { block = 15; continue; }
                case 10:
                    o0 = ((api.t1.c) arg1).e();
                    block = 15; continue;
                case 11:
                    i1 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    arg1 = ((api.G.h$k) arg1).b();
                    arg1 = ((api.G.a) arg1).b();
                    if (arg1 == null) { block = 15; continue; }
                case 13:
                    arg1 = ((api.java.util.HashMap) arg3).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.t1.c.class);
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.t1.c) arg1).e();
                case 15:
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg2);
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 16:
                    return o0;
            }
        }
    }

    /** a0(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z */
    public static int a0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Set) arg3).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = ((api.java.util.HashMap) arg2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.t1.c.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = ((api.t1.c) arg1).e();
                    iA1 = ((api.java.util.Set) arg3).contains(arg1);
                    return iA1;
            }
        }
    }

    /** b0(Lh/d$e;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.M5.b) self).h();
        o0 = api.V2.l$o.$allocate();
        ((api.V2.l$o) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** c0(LG/n$f;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.G.n$f) arg1).a();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) arg1).intValue();
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i1 = 100;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o0 = api.V2.l$h$c.$allocate();
                    ((api.V2.l$h$c) o0).$init(iA1);
                    block = 7; continue;
                case 6:
                    o0 = api.V2.l$h$b.a;
                case 7:
                    arg1 = ((api.M5.b) self).h();
                    o1 = api.V2.l$p.$allocate();
                    ((api.V2.l$p) o1).$init(self, o0);
                    ((api.m3.P) arg1).d(o1);
                    return;
            }
        }
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.l) self).k();
        return o0;
    }

    /** d0(LG/n$d;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.V2.l$q.$allocate();
        ((api.V2.l$q) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.V2.l$g.class);
        arg2 = bridge.Runtime.cast(arg2, api.V2.l$g.class);
        ((api.V2.l) self).l(arg1, arg2);
        return;
    }

    /** e0(LG/o;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.V2.l) self).o;
        o0 = api.V2.l$r.$allocate();
        ((api.V2.l$r) o0).$init(self);
        ((api.m3.O) arg1).t(o0);
        return;
    }

    /** g0(Ljava/util/List;)Ljava/util/HashMap; */
    public static Object g0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o1 = ((api.e7.n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    i2 = (o1 instanceof api.G.h$k ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.G.h$k.class);
                    o1 = ((api.G.h$k) o1).b();
                    o1 = ((api.G.a) o1).b();
                    block = 8; continue;
                case 4:
                    i2 = (o1 instanceof api.G.h$o ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.G.h$o.class);
                    o1 = ((api.G.h$o) o1).b();
                    o1 = ((api.G.p) o1).g();
                    block = 8; continue;
                case 6:
                    i2 = (o1 instanceof api.G.h$r ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.G.h$r.class);
                    o1 = ((api.G.h$r) o1).d();
                case 8:
                    o2 = ((api.java.util.Map) o0).get(o1);
                    if (o2 != null) { block = 1; continue; }
                case 9:
                    o2 = ((api.V2.l) self).m;
                    o2 = ((api.W2.c) o2).a(o1);
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    o3 = ((api.e7.n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.e7.n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.t1.c.class);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    o1 = o3;
                case 13:
                    ((api.java.util.Map) o0).put(o1, o2);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.V2.l) self).j0();
        o0 = ((api.M5.b) self).g();
        o1 = api.V2.l$t.e;
        o2 = ((api.V2.l) self).p;
        o2 = ((api.V2.l) self).V(o2);
        ((api.f5.a) o0).e(o1, o2);
        return;
    }

    /** i0(Ljava/util/List;)V */
    public static void i0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.l) self).e;
                    o0 = ((api.G.n) o0).K1();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.V2.l) self).j;
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashMap.class);
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.V2.l) self).j;
                    arg1 = ((api.V2.l) self).g0(arg1);
                    ((api.C5.a) o0).b(arg1);
                    return;
                case 3:
                    o0 = ((api.V2.l) self).n;
                    o1 = api.V2.l$u.$allocate();
                    ((api.V2.l$u) o1).$init(self, arg1);
                    ((api.m3.P) o0).d(o1);
                    return;
            }
        }
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.V2.l) self).f;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = api.h.l$a.a(o1, i4, i2, o3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.d$d.class);
                    o3 = ((api.h.d$d) o2).b();
                    o2 = ((api.h.d$d) o2).a();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.V2.l) self).k;
                    ((api.C5.a) o1).b(o0);
                    return;
            }
        }
    }

    /** k()LV2/l$g; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.V2.l$g.$allocate();
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.V2.l$g) o0).$init(o1, o2, i3, i4, o5);
        return o6;
    }

    /** k0()V */
    public static void k0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.V2.l$v.$allocate();
        ((api.V2.l$v) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(LV2/l$g;LV2/l$g;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "configuration";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.M5.b) self).$parent$e(arg1, arg2);
        arg1 = ((api.V2.l) self).e;
        arg1 = ((api.G.n) arg1).ic();
        arg2 = ((api.V2.l) self).i;
        ((api.C5.a) arg2).b(arg1);
        ((api.V2.l) self).j0();
        ((api.V2.l) self).i0(arg1);
        return;
    }

    /** l0(Ljava/lang/String;)V */
    public static void l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.b) self).h();
        o1 = api.V2.l$w.$allocate();
        ((api.V2.l$w) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m0(Ljava/lang/String;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.l) self).o;
        o1 = api.V2.l$x.$allocate();
        ((api.V2.l$x) o1).$init(self, arg1);
        ((api.m3.O) o0).t(o1);
        return;
    }

    /** n0(LG/h;JZ)LV2/l$i; */
    public static Object n0(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o13 = null, o15 = null;
        int i2 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = (o1 instanceof api.G.h$c ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$c.class);
                    o6 = ((api.G.h$c) o1).f();
                    o7 = ((api.G.h$c) o1).c();
                    o8 = ((api.G.h$c) o1).g();
                    o9 = api.V2.l$j.Danger;
                    l10 = ((api.G.h$c) o1).a();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 2:
                    i2 = (o1 instanceof api.G.h$d ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$d.class);
                    o6 = ((api.G.h$d) o1).f();
                    o7 = ((api.G.h$d) o1).d();
                    o8 = ((api.G.h$d) o1).h();
                    o9 = api.V2.l$j.Danger;
                    l10 = ((api.G.h$d) o1).b();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 4:
                    i2 = (o1 instanceof api.G.h$f ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$f.class);
                    o6 = ((api.G.h$f) o1).e();
                    o7 = ((api.G.h$f) o1).c();
                    o8 = ((api.G.h$f) o1).f();
                    o9 = api.V2.l$j.Danger;
                    l10 = ((api.G.h$f) o1).a();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 6:
                    i2 = (o1 instanceof api.G.h$h ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$h.class);
                    o6 = ((api.G.h$h) o1).e();
                    o7 = ((api.G.h$h) o1).c();
                    o8 = ((api.G.h$h) o1).g();
                    o9 = api.V2.l$j.Default;
                    l10 = ((api.G.h$h) o1).a();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 8:
                    i2 = (o1 instanceof api.G.h$s ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$s.class);
                    o6 = ((api.G.h$s) o1).f();
                    o7 = ((api.G.h$s) o1).d();
                    o8 = ((api.G.h$s) o1).h();
                    o9 = api.V2.l$j.Good;
                    l10 = ((api.G.h$s) o1).b();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 10:
                    i2 = (o1 instanceof api.G.h$o ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.V2.l$i.$allocate();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.G.h$o.class);
                    o4 = ((api.G.h$o) o3).b();
                    o6 = ((api.G.p) o4).m();
                    o4 = ((api.G.h$o) o3).b();
                    o7 = ((api.G.p) o4).g();
                    o4 = ((api.G.h$o) o3).b();
                    o8 = ((api.G.p) o4).s();
                    o9 = ((api.V2.l) o0).p0(o3);
                    o3 = ((api.G.h$o) o3).b();
                    l10 = ((api.G.p) o3).e();
                    i13 = (o1 instanceof api.G.h$l ? 1 : 0);
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13);
                    block = 23; continue;
                case 12:
                    i2 = (o1 instanceof api.G.h$r ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 13:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$r.class);
                    o6 = ((api.G.h$r) o1).g();
                    o7 = ((api.G.h$r) o1).d();
                    o3 = ((api.G.h$r) o1).b();
                    if (o3 != null) { block = 16; continue; }
                case 14:
                    o3 = ((api.G.h$r) o1).i();
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    o3 = ((api.G.h$r) o1).h();
                case 16:
                    o8 = o3;
                    o9 = api.V2.l$j.Warning;
                    l10 = ((api.G.h$r) o1).c();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 17:
                    i2 = (o1 instanceof api.G.h$n ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 18:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$n.class);
                    o6 = ((api.G.h$n) o1).j();
                    o7 = ((api.G.h$n) o1).e();
                    o3 = ((api.G.h$n) o1).l();
                    if (o3 != null) { block = 20; continue; }
                case 19:
                    o3 = ((api.G.h$n) o1).i();
                case 20:
                    o8 = o3;
                    o9 = api.V2.l$j.MinimalWarning;
                    l10 = ((api.G.h$n) o1).d();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 21:
                    i2 = (o1 instanceof api.G.h$k ? 1 : 0);
                    if (i2 == 0) { block = 24; continue; }
                case 22:
                    o2 = api.V2.l$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.h$k.class);
                    o3 = ((api.G.h$k) o1).b();
                    o6 = ((api.G.a) o3).e();
                    o3 = ((api.G.h$k) o1).b();
                    o3 = ((api.G.a) o3).b();
                    o7 = api.m2.b.l(o3);
                    o3 = ((api.G.h$k) o1).b();
                    o8 = ((api.G.a) o3).a();
                    o9 = ((api.V2.l) o0).o0(o1);
                    o1 = ((api.G.h$k) o1).b();
                    l10 = ((api.G.a) o1).j();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.l$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                case 23:
                    return o2;
                case 24:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** o0(LG/h$k;)LV2/l$j; */
    public static Object o0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.h$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.V2.l$j.Danger;
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.V2.l$j.Good;
                    block = 6; continue;
                case 4:
                    iA1 = (arg1 instanceof api.G.h$p ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    arg1 = api.V2.l$j.Default;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.V2.l) self).h;
        o1 = ((api.V2.l) self).q;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        o0 = ((api.V2.l) self).o;
        ((api.m3.O) o0).k();
        return;
    }

    /** p0(LG/h$o;)LV2/l$j; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.h$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.V2.l$j.Danger;
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.V2.l$j.Good;
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.h$m ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.V2.l$j.MinimalWarning;
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$j ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.V2.l$j.Warning;
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$q ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    iA1 = (arg1 instanceof api.G.h$l ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = api.V2.l$j.Default;
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
