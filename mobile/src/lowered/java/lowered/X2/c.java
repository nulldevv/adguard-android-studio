package lowered.X2;

/** X2.c */
public final class c {
    /** LX2/c$b; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Ly/c; */
    public Object c;
    /** LY0/c; */
    public Object d;
    /** Lw3/f; */
    public Object e;
    /** LD1/h; */
    public Object f;
    /** LI0/d; */
    public Object g;
    /** Lq4/a; */
    public Object h;
    /** Lm3/e; */
    public Object i;
    /** Lg5/l; */
    public Object j;
    /** LC5/b; */
    public Object k;
    /** Lm3/L; */
    public Object l;
    /** LX2/a; */
    public Object m;
    /** LX2/c$f; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X2.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X2.c$b) o0).$init(o1);
        api.X2.c.p = o0;
        o0 = api.C3.q.a;
        o1 = api.X2.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.X2.c.q = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;Lw3/f;LD1/h;LI0/d;Lq4/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        ((api.M5.a) self).$init(arg9);
        ((api.X2.c) self).b = arg1;
        ((api.X2.c) self).c = arg2;
        ((api.X2.c) self).d = arg3;
        ((api.X2.c) self).e = arg4;
        ((api.X2.c) self).f = arg5;
        ((api.X2.c) self).g = arg6;
        ((api.X2.c) self).h = arg7;
        ((api.X2.c) self).i = arg8;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.X2.c) self).j = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.X2.c) self).k = arg1;
        arg1 = "user-rules-view-model";
        arg1 = ((api.m3.N) arg10).b(arg1);
        ((api.X2.c) self).l = arg1;
        arg1 = api.X2.c$f.$allocate();
        ((api.X2.c$f) arg1).$init(self);
        ((api.X2.c) self).n = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.X2.c) self).o = arg1;
        arg7 = api.X2.c$a.$allocate();
        ((api.X2.c$a) arg7).$init(self);
        arg2 = api.w3.e.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg8;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** N(Lw3/e;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$y.$allocate();
        ((api.X2.c$y) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Q(LX2/c;LX2/a;Lw3/c;ILjava/lang/Object;)V */
    public static void Q(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.X2.c) arg1).P(arg2, arg3);
                    return;
            }
        }
    }

    /** S(LX2/c;Lw3/c;ILjava/lang/Object;)V */
    public static void S(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.X2.c) arg1).R(arg2);
                    return;
            }
        }
    }

    /** c(LX2/c;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.X2.c) arg1).u(arg2, arg3, arg4);
        return arg1;
    }

    /** d(LX2/c;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        arg1 = ((api.X2.c) arg1).C(arg2, arg3, arg4, arg5, arg6, arg7);
        return arg1;
    }

    /** e(LX2/c;Ljava/util/List;Ljava/util/List;)LX2/c$h; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.X2.c) arg1).J(arg2, arg3);
        return arg1;
    }

    /** f(LX2/c;)Ly/c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).c;
        return arg1;
    }

    /** g(LX2/c;)Lcom/adguard/android/management/filtering/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).b;
        return arg1;
    }

    /** h(LX2/c;)Lq4/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).h;
        return arg1;
    }

    /** i()LC3/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.X2.c.q;
        return o0;
    }

    /** j(LX2/c;)LI0/d; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).g;
        return arg1;
    }

    /** k(LX2/c;)LX2/c$f; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).n;
        return arg1;
    }

    /** l(LX2/c;)LX2/a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.X2.c) arg1).m;
        return arg1;
    }

    /** m(LX2/c;Lw3/e;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.X2.c) arg1).N(arg2);
        return;
    }

    /** n(LX2/c;Lw3/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.X2.c) arg1).R(arg2);
        return;
    }

    /** o(LX2/c;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.X2.c) arg1).T();
        return;
    }

    /** p(LX2/c;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X2.c) arg1).W(arg2, arg3, arg4);
        return iA0;
    }

    /** q(LX2/c;ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void q(Object arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.X2.c) arg1).Z(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** r(LX2/c;LX2/a;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.X2.c) arg1).m = arg2;
        return;
    }

    /** A(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c; */
    public static Object A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldRule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$q.$allocate();
        ((api.X2.c$q) o1).$init(self, arg1, arg2, arg3);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$c.class);
        return arg1;
    }

    /** B(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c; */
    public static Object B(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldRule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$r.$allocate();
        ((api.X2.c$r) o1).$init(self, arg1, arg2, arg3);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$c.class);
        return arg1;
    }

    /** C(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c; */
    public static Object C(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 20; continue; }
                case 1:
                    i0 = api.N8.o.y(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o0 = api.N8.o.k0(arg2);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.MoreThanOne;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
                case 5:
                    i0 = api.kotlin.jvm.internal.p.b(arg2, arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.X2.c$c$b.a;
                    return arg1;
                case 7:
                    arg4 = api.f7.q.b1(arg4);
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) arg2).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(arg4, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.java.lang.Iterable) arg4).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.util.Locale.ROOT;
                    o4 = ((api.java.lang.String) o4).toLowerCase(o5);
                    api.kotlin.jvm.internal.p.f(o4, o1);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 8; continue;
                case 10:
                    i0 = ((api.java.util.List) o2).contains(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.X2.c) self).M(arg2);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.Duplicate;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
                case 13:
                    try {
                        i0 = ((api.java.util.List) arg4).indexOf(arg1);
                        ((api.java.util.List) arg4).remove(i0);
                        ((api.java.util.List) arg4).add(i0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.java.util.List) arg4).remove(arg1);
                    ((api.java.util.List) arg4).add(arg2);
                case 16:
                    if (arg3 != 0) { block = 19; continue; }
                case 17:
                    arg5 = api.f7.q.b1(arg5);
                    ((api.java.util.List) arg5).remove(arg1);
                    iA1 = ((api.java.util.List) arg5).contains(arg2);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    ((api.java.util.List) arg5).add(arg2);
                case 19:
                    ((api.kotlin.jvm.functions.Function2) arg6).invoke(arg4, arg5);
                    arg1 = api.X2.c$c$b.a;
                    return arg1;
                case 20:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.Empty;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$s.$allocate();
        ((api.X2.c$s) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$t.$allocate();
        ((api.X2.c$t) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** F(LX2/a;Landroid/net/Uri;)LX2/c$e; */
    public static Object F(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$u.$allocate();
        ((api.X2.c$u) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$e.class);
        return arg1;
    }

    /** G(LX2/a;)Ljava/lang/String; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).n;
        arg1 = ((api.X2.c$f) o0).c(arg1);
        return arg1;
    }

    /** H()LX2/c$h; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$v.$allocate();
        ((api.X2.c$v) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.X2.c$h.class);
        return o0;
    }

    /** I()LX2/c$h; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$w.$allocate();
        ((api.X2.c$w) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.X2.c$h.class);
        return o0;
    }

    /** J(Ljava/util/List;Ljava/util/List;)LX2/c$h; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.X2.c$h.NoRules;
                    return arg1;
                case 2:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.X2.c$h.AllEnabled;
                    return arg1;
                case 4:
                    iA1 = ((api.java.util.List) arg1).size();
                    iA2 = ((api.java.util.List) arg2).size();
                    if (iA1 != iA2) { block = 6; continue; }
                case 5:
                    arg1 = api.X2.c$h.AllDisabled;
                    return arg1;
                case 6:
                    arg1 = api.X2.c$h.Mixed;
                    return arg1;
            }
        }
    }

    /** K()Lg5/l; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.c) self).j;
        return o0;
    }

    /** L(LX2/a;Landroid/net/Uri;)LX2/c$g; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$x.$allocate();
        ((api.X2.c$x) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$g.class);
        return arg1;
    }

    /** M(Ljava/lang/String;)Z */
    public static int M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.N8.o.K(arg1, o2, i3, i0, o1);
        return iA1;
    }

    /** O(LX2/a;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$z.$allocate();
        ((api.X2.c$z) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** P(LX2/a;Lw3/c;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X2.c$i.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.X2.c) self).R(arg2);
                    block = 5; continue;
                case 4:
                    ((api.X2.c) self).T();
                case 5:
                    return;
            }
        }
    }

    /** R(Lw3/c;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.X2.c) self).e;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.w3.f$a.a(arg1, i0, i1, o2);
                case 2:
                    i2 = (arg1 instanceof api.w3.c$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i11 = i0;
                    block = 6; continue;
                case 4:
                    iA1 = (arg1 instanceof api.w3.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 23; continue; }
                case 5:
                    i11 = i1;
                case 6:
                    arg1 = ((api.X2.c) self).g;
                    o13 = ((api.I0.d) arg1).h5();
                    if (o13 == null) { block = 11; continue; }
                case 7:
                    arg1 = ((api.I0.c) o13).h();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    iA1 = ((api.I0.c$a) arg1).e();
                    if (iA1 != i1) { block = 11; continue; }
                case 9:
                    arg1 = ((api.X2.c) self).g;
                    iA1 = ((api.I0.d) arg1).f0();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i1;
                    block = 12; continue;
                case 11:
                    i12 = i0;
                case 12:
                    arg1 = ((api.X2.c) self).d;
                    arg1 = ((api.Y0.c) arg1).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg1 != o2) { block = 14; continue; }
                case 13:
                    i10 = i1;
                    block = 15; continue;
                case 14:
                    i10 = i0;
                case 15:
                    arg1 = ((api.X2.c) self).c;
                    iA1 = ((api.y.c) arg1).d2();
                    o2 = ((api.X2.c) self).c;
                    i8 = ((api.y.c) o2).d();
                    o2 = ((api.X2.c) self).c;
                    i9 = ((api.y.c) o2).i3();
                    o2 = ((api.X2.c) self).c;
                    o5 = ((api.y.c) o2).a();
                    o2 = ((api.X2.c) self).c;
                    o6 = ((api.y.c) o2).c();
                    o2 = ((api.X2.c) self).f;
                    o7 = ((api.D1.h) o2).T();
                    if (i12 != 0) { block = 22; continue; }
                case 16:
                    if (i10 != 0) { block = 22; continue; }
                case 17:
                    if (i11 != 0) { block = 22; continue; }
                case 18:
                    if (iA1 == 0) { block = 22; continue; }
                case 19:
                    if (i9 == 0) { block = 22; continue; }
                case 20:
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    i0 = i1;
                case 22:
                    o4 = api.X4.b.j(i0);
                    o0 = api.X2.c$d$a.$allocate();
                    o3 = api.java.lang.Boolean.valueOf(iA1);
                    o2 = o0;
                    ((api.X2.c$d$a) o2).$init(o3, o4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    arg1 = ((api.X2.c) self).k;
                    ((api.C5.b) arg1).e(o0);
                    arg1 = ((api.X2.c) self).j;
                    o0 = ((api.X2.c) self).k;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
                case 23:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0;
        o0 = ((api.X2.c) self).b;
        i6 = ((api.com.adguard.android.management.filtering.a) o0).d();
        o0 = api.X2.c$d$b.$allocate();
        o2 = api.X4.b.j(i6);
        o1 = ((api.X2.c) self).b;
        o3 = ((api.com.adguard.android.management.filtering.a) o1).a();
        o1 = ((api.X2.c) self).b;
        o4 = ((api.com.adguard.android.management.filtering.a) o1).c();
        o1 = ((api.X2.c) self).f;
        o5 = ((api.D1.h) o1).c();
        o1 = o0;
        ((api.X2.c$d$b) o1).$init(o2, o3, o4, o5, i6);
        o1 = ((api.X2.c) self).k;
        ((api.C5.b) o1).e(o0);
        o0 = ((api.X2.c) self).j;
        o1 = ((api.X2.c) self).k;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** U(Ljava/lang/String;)I */
    public static int U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$A.$allocate();
        ((api.X2.c$A) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }

    /** V(Ljava/lang/String;)I */
    public static int V(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$B.$allocate();
        ((api.X2.c$B) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }

    /** W(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I */
    public static int W(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.java.util.List) arg2).indexOf(arg1);
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        return iA2;
    }

    /** X(ILjava/lang/String;Z)V */
    public static void X(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$C.$allocate();
        ((api.X2.c$C) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Y(ILjava/lang/String;Z)V */
    public static void Y(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$D.$allocate();
        ((api.X2.c$D) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** Z(ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void Z(Object self, int arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = api.f7.q.b1(arg4);
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg4).size();
                    if (i0 > arg1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.List) arg4).size();
                case 3:
                    ((api.java.util.List) arg4).add(arg1, arg2);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg5 = api.f7.q.I0(arg5, arg2);
                case 6:
                    ((api.kotlin.jvm.functions.Function2) arg6).invoke(arg4, arg5);
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$E.$allocate();
        ((api.X2.c$E) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$F.$allocate();
        ((api.X2.c$F) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** c0(Ljava/lang/String;Z)V */
    public static void c0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$G.$allocate();
        ((api.X2.c$G) o1).$init(arg2, self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** d0(Z)V */
    public static void d0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$H.$allocate();
        ((api.X2.c$H) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e0(Ljava/lang/String;Z)V */
    public static void e0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$I.$allocate();
        ((api.X2.c$I) o1).$init(arg2, self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** f0(Z)V */
    public static void f0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$J.$allocate();
        ((api.X2.c$J) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.X2.c) self).i;
        o1 = ((api.X2.c) self).o;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** s(Ljava/lang/String;)LX2/c$c; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$j.$allocate();
        ((api.X2.c$j) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$c.class);
        return arg1;
    }

    /** t(Ljava/lang/String;)LX2/c$c; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$k.$allocate();
        ((api.X2.c$k) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.X2.c$c.class);
        return arg1;
    }

    /** u(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c; */
    public static Object u(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i0 = api.N8.o.y(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = api.N8.o.k0(arg1);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.MoreThanOne;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
                case 5:
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(arg2, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    api.kotlin.jvm.internal.p.f(o3, o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 6; continue;
                case 8:
                    iA2 = ((api.java.util.List) o2).contains(o0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    iA2 = ((api.X2.c) self).M(arg1);
                    if (iA2 != 0) { block = 11; continue; }
                case 10:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.Duplicate;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
                case 11:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    arg1 = api.X2.c$c$b.a;
                    return arg1;
                case 12:
                    arg1 = api.X2.c$c$a.$allocate();
                    arg2 = api.X2.c$c$a$a.Empty;
                    ((api.X2.c$c$a) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$l.$allocate();
        ((api.X2.c$l) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$m.$allocate();
        ((api.X2.c$m) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$n.$allocate();
        ((api.X2.c$n) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$o.$allocate();
        ((api.X2.c$o) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.c) self).l;
        o1 = api.X2.c$p.$allocate();
        ((api.X2.c$p) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
