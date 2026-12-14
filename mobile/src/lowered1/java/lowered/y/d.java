package lowered.y;

/** y.d */
public final class d {
    /** Ly/d$b; */
    public static Object q;
    /** LC3/n; */
    public static Object r;
    /** Landroid/content/Context; */
    public Object c;
    /** LE1/l; */
    public Object d;
    /** LE1/i; */
    public Object e;
    /** LH3/f; */
    public Object f;
    /** Lm/b; */
    public Object g;
    /** LF5/f; */
    public Object h;
    /** Lm3/e; */
    public Object i;
    /** LH3/d; */
    public Object j;
    /** LE/d; */
    public Object k;
    /** LE/f; */
    public Object l;
    /** Lw3/b; */
    public Object m;
    /** LH3/g; */
    public Object n;
    /** Lm3/N; */
    public Object o;
    /** Ly/d$d; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.d$b) o0).$init(o1);
        api.y.d.q = o0;
        o0 = api.C3.q.a;
        o1 = api.y.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.y.d.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dnsSettingsStorage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "dnsFiltersStorage";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "dnsServersStorage";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "routingProvider";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "dnsValidator";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg13, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y.d) self).c = arg1;
        ((api.y.d) self).d = arg2;
        ((api.y.d) self).e = arg3;
        ((api.y.d) self).f = arg4;
        ((api.y.d) self).g = arg5;
        ((api.y.d) self).h = arg6;
        ((api.y.d) self).i = arg7;
        ((api.y.d) self).j = arg8;
        ((api.y.d) self).k = arg9;
        ((api.y.d) self).l = arg10;
        ((api.y.d) self).m = arg11;
        ((api.y.d) self).n = arg12;
        ((api.y.d) self).o = arg13;
        arg1 = api.y.d$d.$allocate();
        ((api.y.d$d) arg1).$init(self);
        ((api.y.d) self).p = arg1;
        arg1 = ((api.m3.N) arg13).getBackground();
        arg2 = api.y.d$a.$allocate();
        ((api.y.d$a) arg2).$init(self);
        ((api.m3.P) arg1).d(arg2);
        return;
    }

    /** A5(Ly/d;)LE/f; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).l;
        return arg1;
    }

    /** Ab()Ljava/lang/String; */
    public static Object Ab(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.y.d) self).a();
        o1 = ((api.y.d) self).c();
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
        i9 = 62;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** D(Ly/d;Ljava/lang/String;J)Z */
    public static int D(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).wb(arg2, arg3);
        return iA0;
    }

    /** Eb(Ljava/util/List;)V */
    public static void Eb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).e;
        ((api.E1.i) o0).f(arg1);
        return;
    }

    /** K1(Ly/d;)Lm3/e; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).i;
        return arg1;
    }

    /** Kb(Ljava/util/List;)V */
    public static void Kb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).e;
        ((api.E1.i) o0).g(arg1);
        return;
    }

    /** N6(Ly/d;)V */
    public static void N6(Object arg1) throws Throwable {
        ((api.y.d) arg1).Bb();
        return;
    }

    /** O2(Ly/d;)Ly/d$d; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).p;
        return arg1;
    }

    /** R0(Ly/d;Ljava/lang/String;Ly/c$c;)Z */
    public static int R0(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).xb(arg2, arg3);
        return iA0;
    }

    /** S2(Ly/d;)LH3/g; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).n;
        return arg1;
    }

    /** T9()Ljava/util/List; */
    public static Object T9(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).k;
                    o0 = ((api.E.d) o0).j();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getId();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.E.e.f(o1);
                    return o0;
            }
        }
    }

    /** U0(Ly/d;)Lm/b; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).g;
        return arg1;
    }

    /** c2()Ly/d$b; */
    public static Object c2() throws Throwable {
        Object o0 = null;
        o0 = api.y.d.q;
        return o0;
    }

    /** e2(Ly/d;)Landroid/content/Context; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).c;
        return arg1;
    }

    /** s6()LC3/n; */
    public static Object s6() throws Throwable {
        Object o0 = null;
        o0 = api.y.d.r;
        return o0;
    }

    /** z(Ly/d;Z)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).fa(arg2);
        return iA0;
    }

    /** A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).A0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** A7()V */
    public static void A7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).H3(o1);
        return;
    }

    /** B()Ljava/lang/String; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).B();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).h();
                    o1 = "<get-CUSTOM_BLOCKING_IPV6>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** B1()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object B1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).B1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).s();
                case 2:
                    return o0;
            }
        }
    }

    /** Bb()V */
    public static void Bb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.y.d) self).i;
        o1 = api.e4.b.$allocate();
        o2 = api.z1.p.DnsFiltersMeta;
        ((api.e4.b) o1).$init(o2);
        o2 = api.e4.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        ((api.m3.e) o0).a(o2, o1);
        return;
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.y.d) self).c();
                        i0 = ((api.java.util.List) o0).size();
                        o1 = ((api.y.d) self).a();
                        i1 = ((api.java.util.List) o1).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = ((api.y.d) self).a();
                        ((api.y.d) self).Kb(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** C5()Z */
    public static int C5(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).R();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).e();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.y.d) self).m;
                    i0 = ((api.w3.b) o0).s0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** C6()V */
    public static void C6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).W0(o1);
        return;
    }

    /** C7(LT/c;)V */
    public static void C7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.T.c) arg1).p();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).d2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.y.d) self).L6(i0);
                case 3:
                    o0 = ((api.T.c) arg1).o();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).i3();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.y.d) self).m5(i0);
                case 6:
                    o0 = ((api.T.c) arg1).F();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.y.d) self).f;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.H3.f) o1).v3(o0);
                case 8:
                    o0 = ((api.T.c) arg1).F();
                    if (o0 != null) { block = 12; continue; }
                case 9:
                    o0 = ((api.T.c) arg1).E();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.y.d) self).D7();
                    o2 = ((api.C5.b) o0).a();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.b.class);
                    ((api.y.d) self).Z9(o0);
                case 12:
                    o0 = ((api.T.c) arg1).j();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.y.d) self).N1();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    ((api.y.d) self).Jb(o0);
                case 15:
                    o0 = ((api.T.c) arg1).v();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.y.d) self).X1();
                    if (o1 == o0) { block = 18; continue; }
                case 17:
                    ((api.y.d) self).F3(o0);
                case 18:
                    o0 = ((api.T.c) arg1).u();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.y.d) self).J0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.y.d) self).Mb(o0);
                case 21:
                    o0 = ((api.T.c) arg1).g();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.y.d) self).L();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.y.d) self).Gb(o0);
                case 24:
                    o0 = ((api.T.c) arg1).m();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.y.d) self).A0();
                    if (o1 == o0) { block = 27; continue; }
                case 26:
                    ((api.y.d) self).i1(o0);
                case 27:
                    o0 = ((api.T.c) arg1).t();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.y.d) self).P();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.y.d) self).W0(o0);
                case 30:
                    o0 = ((api.T.c) arg1).k();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).x2();
                    if (i1 == i0) { block = 33; continue; }
                case 32:
                    ((api.y.d) self).b5(i0);
                case 33:
                    o0 = ((api.T.c) arg1).c();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.y.d) self).J1();
                    if (o1 == o0) { block = 36; continue; }
                case 35:
                    ((api.y.d) self).e1(o0);
                case 36:
                    o0 = ((api.T.c) arg1).z();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    o1 = ((api.y.d) self).m3();
                    if (o1 == o0) { block = 39; continue; }
                case 38:
                    ((api.y.d) self).n0(o0);
                case 39:
                    o0 = ((api.T.c) arg1).D();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).t();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 42; continue; }
                case 41:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Nb(o0);
                case 42:
                    o0 = ((api.T.c) arg1).f();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).f1();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 45; continue; }
                case 44:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Fb(o0);
                case 45:
                    o0 = ((api.T.c) arg1).h();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    o1 = ((api.y.d) self).W();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 48; continue; }
                case 47:
                    ((api.y.d) self).Hb(o0);
                case 48:
                    o0 = ((api.T.c) arg1).i();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    o1 = ((api.y.d) self).B();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 51; continue; }
                case 50:
                    ((api.y.d) self).Ib(o0);
                case 51:
                    o0 = ((api.T.c) arg1).n();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).W1();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 54; continue; }
                case 53:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Lb(o0);
                case 54:
                    o0 = ((api.T.c) arg1).I();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).d();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.y.d) self).j2(i0);
                case 57:
                    o0 = ((api.T.c) arg1).d();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    o1 = ((api.y.d) self).a();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    ((api.y.d) self).Eb(o0);
                case 60:
                    o0 = ((api.T.c) arg1).l();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    o1 = ((api.y.d) self).c();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 63; continue; }
                case 62:
                    ((api.y.d) self).Kb(o0);
                case 63:
                    o0 = ((api.T.c) arg1).e();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).r0();
                    if (i1 == i0) { block = 66; continue; }
                case 65:
                    ((api.y.d) self).O9(i0);
                case 66:
                    o0 = ((api.T.c) arg1).G();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).U();
                    if (i1 == i0) { block = 69; continue; }
                case 68:
                    ((api.y.d) self).Oa(i0);
                case 69:
                    o0 = ((api.T.c) arg1).r();
                    if (o0 == null) { block = 72; continue; }
                case 70:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).r1();
                    if (i1 == i0) { block = 72; continue; }
                case 71:
                    ((api.y.d) self).g6(i0);
                case 72:
                    o0 = ((api.T.c) arg1).q();
                    if (o0 == null) { block = 75; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).G();
                    if (i1 == i0) { block = 75; continue; }
                case 74:
                    ((api.y.d) self).v5(i0);
                case 75:
                    o0 = ((api.T.c) arg1).s();
                    if (o0 == null) { block = 78; continue; }
                case 76:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).M2();
                    if (i1 == i0) { block = 78; continue; }
                case 77:
                    ((api.y.d) self).n5(i0);
                case 78:
                    o0 = ((api.T.c) arg1).A();
                    if (o0 == null) { block = 81; continue; }
                case 79:
                    o1 = ((api.y.d) self).i2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 81; continue; }
                case 80:
                    ((api.y.d) self).U2(o0);
                case 81:
                    o0 = ((api.T.c) arg1).x();
                    if (o0 == null) { block = 84; continue; }
                case 82:
                    o1 = ((api.y.d) self).B1();
                    if (o1 == o0) { block = 84; continue; }
                case 83:
                    ((api.y.d) self).v(o0);
                case 84:
                    o0 = ((api.T.c) arg1).w();
                    if (o0 == null) { block = 87; continue; }
                case 85:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).L2();
                    if (i1 == i0) { block = 87; continue; }
                case 86:
                    ((api.y.d) self).tb(i0);
                case 87:
                    o0 = ((api.T.c) arg1).B();
                    if (o0 == null) { block = 90; continue; }
                case 88:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).E3();
                    if (i1 == i0) { block = 90; continue; }
                case 89:
                    ((api.y.d) self).X7(i0);
                case 90:
                    o0 = ((api.T.c) arg1).H();
                    if (o0 == null) { block = 93; continue; }
                case 91:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).R();
                    if (i1 == i0) { block = 93; continue; }
                case 92:
                    ((api.y.d) self).N3(i0);
                case 93:
                    o0 = ((api.T.c) arg1).C();
                    if (o0 == null) { block = 96; continue; }
                case 94:
                    o1 = ((api.y.d) self).f;
                    o1 = ((api.H3.f) o1).w3();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 96; continue; }
                case 95:
                    o1 = ((api.y.d) self).f;
                    ((api.H3.f) o1).A3(o0);
                case 96:
                    arg1 = ((api.T.c) arg1).y();
                    if (arg1 == null) { block = 126; continue; }
                case 97:
                    o0 = ((api.y.d) self).V5();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 98:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 101; continue; }
                case 99:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.b.class);
                    o3 = ((api.o1.b) o3).a();
                    i3 = ((api.y.d) self).S7(o3);
                    if (i3 == 0) { block = 98; continue; }
                case 100:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 98; continue;
                case 101:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 102:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 104; continue; }
                case 103:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    i2 = ((api.o1.b) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 102; continue;
                case 104:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 106; continue; }
                case 105:
                    o1 = ((api.y.d) self).k;
                    ((api.E.d) o1).b(o0);
                case 106:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 107:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 126; continue; }
                case 108:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.n.class);
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.o1.b.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.o1.b) o1).a();
                    i2 = ((api.y.d) self).S7(o2);
                    if (i2 == 0) { block = 125; continue; }
                case 109:
                    o3 = ((api.y.d) self).k;
                    o2 = ((api.o1.b) o1).a();
                    o2 = ((api.p1.a) o2).k();
                    if (o2 != null) { block = 111; continue; }
                case 110:
                    o2 = "";
                case 111:
                    o4 = o2;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 113; continue; }
                case 112:
                    o5 = api.java.io.File.$allocate();
                    ((api.java.io.File) o5).$init(o0);
                    block = 114; continue;
                case 113:
                    o5 = o2;
                case 114:
                    o0 = ((api.o1.b) o1).a();
                    o0 = ((api.p1.a) o0).g();
                    if (o0 == null) { block = 116; continue; }
                case 115:
                    l6 = ((api.java.util.Date) o0).getTime();
                    i0 = 1000;
                    l8 = (long) i0;
                    l6 = l6 / l8;
                    block = 117; continue;
                case 116:
                    l6 = 0L;
                case 117:
                    o0 = ((api.o1.b) o1).c();
                    i8 = ((api.o1.a) o0).a();
                    o0 = ((api.o1.b) o1).a();
                    o0 = ((api.p1.a) o0).h();
                    i9 = ((api.java.lang.CharSequence) o0).length();
                    if (i9 <= 0) { block = 119; continue; }
                case 118:
                    o10 = o0;
                    block = 120; continue;
                case 119:
                    o10 = o2;
                case 120:
                    o0 = ((api.o1.b) o1).a();
                    o0 = ((api.p1.a) o0).a();
                    if (o0 == null) { block = 123; continue; }
                case 121:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 123; continue; }
                case 122:
                    o11 = o0;
                    block = 124; continue;
                case 123:
                    o11 = o2;
                case 124:
                    i9 = 0;
                    o9 = null;
                    ((api.E.d) o3).r(o4, o5, l6, i8, i9, o10, o11);
                    block = 107; continue;
                case 125:
                    o0 = ((api.y.d) self).k;
                    i2 = ((api.o1.b) o1).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o1 = ((api.o1.b) o1).c();
                    i1 = ((api.o1.a) o1).a();
                    ((api.E.d) o0).c(o2, i1);
                    block = 107; continue;
                case 126:
                    return;
            }
        }
    }

    /** C8()V */
    public static void C8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).R3(o1);
        return;
    }

    /** Ca()V */
    public static void Ca(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).e1(o1);
        return;
    }

    /** Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z */
    public static int Cb(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** D0()Z */
    public static int D0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.y.d) self).a();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.y.d) self).Eb(o0);
                        o0 = api.f7.q.m();
                        ((api.y.d) self).Kb(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** D4(Ljava/util/List;)Z */
    public static int D4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.y.d$p.$allocate();
        ((api.y.d$p) o0).$init(self);
        o1 = api.y.d$q.$allocate();
        ((api.y.d$q) o1).$init(self);
        iA1 = ((api.y.d) self).Ob(arg1, o0, o1);
        return iA1;
    }

    /** D7()LI3/b; */
    public static Object D7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).f;
                    o0 = ((api.H3.f) o0).y3();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.y.d) self).j;
                    o2 = ((api.H3.d) o2).k();
                    o3 = ((api.H3.d$c) o2).b();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I3.b.class);
                    i5 = ((api.I3.b) o5).a();
                    if (i5 != i0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = o1;
                case 6:
                    o4 = bridge.Runtime.cast(o4, api.I3.b.class);
                    if (o4 != null) { block = 12; continue; }
                case 7:
                    o2 = ((api.H3.d$c) o2).d();
                    o2 = api.f7.q.Z(o2);
                    o3 = api.y.d$g.e;
                    o2 = api.M8.k.s(o2, o3);
                    o2 = ((api.M8.h) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I3.e.class);
                    i4 = ((api.I3.b) o4).a();
                    if (i4 != i0) { block = 8; continue; }
                case 10:
                    o1 = o3;
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.I3.b.class);
                    block = 13; continue;
                case 12:
                    o1 = o4;
                case 13:
                    return o1;
            }
        }
    }

    /** Db()V */
    public static void Db(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).k;
                    o0 = ((api.E.d) o0).j();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o2).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.y.d) self).k;
                    i3 = 0;
                    o3 = null;
                    ((api.E.d) o1).c(o0, i3);
                case 9:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = api.D.f.a;
                    o5 = ((api.D.f) o5).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.List) o5).contains(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 10; continue;
                case 13:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.y.d) self).k;
                    ((api.E.d) o0).c(o1, i2);
                case 15:
                    ((api.y.d) self).Bb();
                    return;
            }
        }
    }

    /** E1(Ljava/lang/String;)V */
    public static void E1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.y.d) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.y.d) self).c();
                        arg1 = api.f7.q.E0(o0, arg1);
                        ((api.y.d) self).Kb(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** E3()Z */
    public static int E3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).E3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).u();
                case 3:
                    return i0;
            }
        }
    }

    /** E5()V */
    public static void E5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).S3(o1);
        return;
    }

    /** F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V */
    public static void F3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).F3(arg1);
        return;
    }

    /** Fb(Ljava/lang/Long;)V */
    public static void Fb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.y.d$c.a;
                    l1 = ((api.y.d$c) arg1).c();
                    arg1 = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.l) o0).S3(arg1);
                    return;
            }
        }
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).G();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** G1()Ly/c$d; */
    public static Object G1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.y.c$d.$allocate();
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o1 = api.y.c$a.a(self, i3, i3, i1, o2);
        ((api.y.c$d) o0).$init(o1);
        return o0;
    }

    /** Gb(Ljava/util/List;)V */
    public static void Gb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).N3(arg1);
        return;
    }

    /** H9(Ljava/lang/Long;)Z */
    public static int H9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.d$s.$allocate();
        ((api.y.d$s) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(arg1, o0);
        return iA1;
    }

    /** Hb(Ljava/lang/String;)V */
    public static void Hb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).d;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y.d$c.a;
                    arg1 = ((api.y.d$c) arg1).g();
                case 2:
                    ((api.E1.l) o0).H3(arg1);
                    return;
            }
        }
    }

    /** I5()V */
    public static void I5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).O3(o1);
        return;
    }

    /** Ib(Ljava/lang/String;)V */
    public static void Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).d;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y.d$c.a;
                    arg1 = ((api.y.d$c) arg1).h();
                case 2:
                    ((api.E1.l) o0).X3(arg1);
                    return;
            }
        }
    }

    /** J0()Ljava/util/List; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).J0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).q();
                case 2:
                    return o0;
            }
        }
    }

    /** J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object J1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).J1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).a();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** J6(LI3/b;I)V */
    public static void J6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).j;
        i1 = 0;
        o1 = null;
        ((api.H3.d) o0).g(arg1, arg2, i1);
        return;
    }

    /** J9(Ly/f;)V */
    public static void J9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsSettings";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.f) arg1).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.b.class);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.y.d) self).D7();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.I3.b) o2).a();
                    i3 = ((api.I3.b) o0).a();
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    ((api.y.d) self).Z9(o0);
                    block = 7; continue;
                case 6:
                    ((api.y.d) self).Z9(o1);
                case 7:
                    o0 = ((api.y.f) arg1).a();
                    i2 = 1;
                    if (o0 == null) { block = 28; continue; }
                case 8:
                    o3 = ((api.y.f) arg1).c();
                    o4 = api.java.lang.Boolean.TRUE;
                    i3 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i3 == 0) { block = 18; continue; }
                case 9:
                    o3 = ((api.y.d) self).V5();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.b.class);
                    o6 = ((api.o1.b) o6).a();
                    i6 = ((api.y.d) self).S7(o6);
                    if (i6 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 10; continue;
                case 13:
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.o1.b.class);
                    i5 = ((api.o1.b) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 14; continue;
                case 16:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o4 = ((api.y.d) self).k;
                    ((api.E.d) o4).b(o3);
                case 18:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 20:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.y.b.class);
                    o4 = ((api.y.d) self).V5();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 21:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.b.class);
                    o6 = ((api.o1.b) o6).a();
                    o6 = ((api.p1.a) o6).k();
                    o7 = ((api.y.b) o3).d();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 == 0) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o5 = o1;
                case 25:
                    o5 = bridge.Runtime.cast(o5, api.o1.b.class);
                    if (o5 == null) { block = 27; continue; }
                case 26:
                    ((api.y.d) self).Q7(o5, i2);
                    block = 19; continue;
                case 27:
                    ((api.y.d) self).o9(o3);
                    block = 19; continue;
                case 28:
                    o0 = ((api.y.f) arg1).e();
                    if (o0 == null) { block = 42; continue; }
                case 29:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o3 = ((api.y.d) self).c();
                    o3 = api.f7.q.b1(o3);
                    o0 = api.f7.q.d1(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 30:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 39; continue; }
                case 31:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.y.d) self).a();
                    i5 = ((api.java.util.List) o5).contains(o4);
                    if (i5 == 0) { block = 38; continue; }
                case 32:
                    o5 = ((api.y.f) arg1).d();
                    o6 = api.java.lang.Boolean.TRUE;
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 34; continue; }
                case 33:
                    block = 38; continue;
                case 34:
                    o5 = ((api.y.f) arg1).d();
                    o6 = api.java.lang.Boolean.FALSE;
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 != 0) { block = 36; continue; }
                case 35:
                    o5 = ((api.y.f) arg1).d();
                    if (o5 != null) { block = 30; continue; }
                case 36:
                    o5 = ((api.y.d) self).c();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 30; continue; }
                case 37:
                    ((api.java.util.List) o3).remove(o4);
                    block = 30; continue;
                case 38:
                    ((api.java.util.List) o1).add(o4);
                    block = 30; continue;
                case 39:
                    arg1 = ((api.y.f) arg1).d();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 41; continue; }
                case 40:
                    arg1 = api.f7.q.m();
                    ((api.y.d) self).b1(o1, arg1);
                    block = 42; continue;
                case 41:
                    arg1 = ((api.y.d) self).a();
                    arg1 = api.f7.q.H0(arg1, o1);
                    ((api.y.d) self).b1(arg1, o3);
                case 42:
                    return;
            }
        }
    }

    /** Jb(Ljava/util/List;)V */
    public static void Jb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).j;
        ((api.H3.d) o0).q(arg1);
        return;
    }

    /** K7(Ljava/lang/String;)Z */
    public static int K7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.y.d$k.e;
        o1 = api.y.d$l.$allocate();
        ((api.y.d$l) o1).$init(self);
        iA1 = ((api.y.d) self).o7(arg1, o0, o1);
        return iA1;
    }

    /** K8()V */
    public static void K8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).v(o1);
        return;
    }

    /** L()Ljava/util/List; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).L();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).e();
                case 2:
                    return o0;
            }
        }
    }

    /** L2()Z */
    public static int L2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).L2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** L3(I)Lo1/b; */
    public static Object L3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).V5();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    i2 = ((api.o1.b) o2).b();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o1.b.class);
                    return o1;
            }
        }
    }

    /** L4()V */
    public static void L4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).N3(o1);
        return;
    }

    /** L6(Z)V */
    public static void L6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).T3(oA1);
        return;
    }

    /** Lb(Ljava/lang/Long;)V */
    public static void Lb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.y.d$c.a;
                    l1 = ((api.y.d$c) arg1).k();
                    arg1 = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.l) o0).I3(arg1);
                    return;
            }
        }
    }

    /** M2()Z */
    public static int M2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).M2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** M3()V */
    public static void M3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.y.d) self).f;
        o1 = api.y.d$c.a;
        o1 = ((api.y.d$c) o1).v();
        ((api.H3.f) o0).A3(o1);
        o0 = api.f7.q.m();
        ((api.y.d) self).Jb(o0);
        i0 = 0;
        o0 = null;
        ((api.y.d) self).Z9(o0);
        return;
    }

    /** Mb(Ljava/util/List;)V */
    public static void Mb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).W3(arg1);
        return;
    }

    /** N1()Ljava/util/List; */
    public static Object N1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).j;
        o0 = ((api.H3.d) o0).k();
        o0 = ((api.H3.d$c) o0).b();
        return o0;
    }

    /** N3(Z)V */
    public static void N3(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).L3(oA1);
        return;
    }

    /** Nb(Ljava/lang/Long;)V */
    public static void Nb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    l1 = 5000L;
                    arg1 = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.l) o0).Q3(arg1);
                    return;
            }
        }
    }

    /** O9(Z)V */
    public static void O9(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).V3(oA1);
        return;
    }

    /** Oa(Z)V */
    public static void Oa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).R3(oA1);
        return;
    }

    /** Ob(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int Ob(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    i3 = i3 ^ i2;
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    return i1;
                case 8:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return i2;
            }
        }
    }

    /** P()Ljava/util/List; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).P();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).p();
                    o1 = "<get-FALLBACK_DOMAINS>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** P5(I)Ljava/util/List; */
    public static Object P5(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).j;
                    o0 = ((api.H3.d) o0).k();
                    o0 = ((api.H3.d$c) o0).d();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    o2 = ((api.I3.a) o2).g();
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i3 = (o2 instanceof api.I3.e ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 7:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    i2 = ((api.I3.b) o2).a();
                    if (i2 != arg1) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.I3.e.class);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    oA1 = ((api.I3.e) o1).g();
                    if (oA1 != null) { block = 15; continue; }
                case 14:
                    oA1 = api.f7.q.m();
                case 15:
                    return oA1;
            }
        }
    }

    /** P9(LI3/b;)LI3/a; */
    public static Object P9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).u3();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    o2 = ((api.I3.a) o2).g();
                    i3 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.e.class);
                    i3 = ((api.I3.b) o3).a();
                    i4 = ((api.I3.b) arg1).a();
                    if (i3 != i4) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.I3.a.class);
                    return o1;
            }
        }
    }

    /** Pb(LI3/b;)Ly/h; */
    public static Object Pb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).M2();
                    o0 = api.x3.b.a(i0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.y.h$b.a;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = ((api.I3.b) arg1).d();
                    arg1 = api.x3.g.b(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    l0 = ((api.y.d) self).t();
                    o0 = ((api.y.d) self).Qb(arg1, l0);
                    block = 6; continue;
                case 5:
                    o0 = api.y.h$a.a;
                case 6:
                    return o0;
            }
        }
    }

    /** Q7(Lo1/b;Z)V */
    public static void Q7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).k;
                    i1 = ((api.o1.b) arg1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    ((api.E.d) o0).c(o1, arg2);
                    ((api.y.d) self).Bb();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.y.d) self).o;
                    oA2 = ((api.m3.N) oA2).getBackground();
                    o0 = api.y.d$r.$allocate();
                    ((api.y.d$r) o0).$init(self, arg1);
                    ((api.m3.P) oA2).d(o0);
                case 2:
                    return;
            }
        }
    }

    /** Q8()V */
    public static void Q8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).V3(o1);
        return;
    }

    /** Qb(Ljava/util/List;J)Ly/h; */
    public static Object Qb(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.y.h$a.a;
                    o2 = api.y.d.r;
                case 1:
                    try {
                        o0 = api.y.i.e;
                        i3 = ((api.java.util.List) arg1).size();
                        o0 = ((api.y.i$a) o0).a(i3);
                        o3 = ((api.e7.n) o0).a();
                        o3 = bridge.Runtime.cast(o3, api.y.i.class);
                        o0 = ((api.e7.n) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.C5.a.class);
                        o10 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o10).hasNext();
                        if (i4 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o10).next();
                        o7 = o4;
                        o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    o11 = self;
                case 5:
                    try {
                        o4 = ((api.y.d) o11).o;
                        o12 = ((api.m3.N) o4).getBackground();
                        o13 = api.y.d$t.$allocate();
                        o4 = o13;
                        o5 = o3;
                        o6 = self;
                        l8 = arg2;
                        ((api.y.d$t) o4).$init(o5, o6, o7, l8);
                        ((api.m3.P) o12).d(o13);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        o11 = self;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o11 = self;
                        ((api.y.i) o3).a();
                        o0 = ((api.C5.a) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = api.y.h$b.a;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = api.y.h$a.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    return o0;
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Upstreams ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = arg1;
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    o4 = " validation failed";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o2).error(o3, o0);
                    return o1;
            }
        }
    }

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).R();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** R3(I)LI3/b; */
    public static Object R3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).N1();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.b.class);
                    i2 = ((api.I3.b) o2).a();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.b.class);
                    return o1;
            }
        }
    }

    /** R4(Ljava/lang/Long;)Z */
    public static int R4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.d$h.$allocate();
        ((api.y.d$h) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(arg1, o0);
        return iA1;
    }

    /** S3()V */
    public static void S3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).I3(o1);
        return;
    }

    /** S7(Lp1/a;)Z */
    public static int S7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filter";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.p1.a) arg1).c();
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** T8(ILI3/c;)V */
    public static void T8(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "serverType";
                        api.kotlin.jvm.internal.p.g(arg2, o0);
                        o0 = ((api.y.d) self).f;
                        o0 = ((api.H3.f) o0).w3();
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.y.d$c.a;
                        o0 = ((api.y.d$c) o0).v();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y.d) self).f;
                        o0 = api.f7.L.w(o0);
                        oA1 = api.java.lang.Integer.valueOf(arg1);
                        ((api.java.util.Map) o0).put(oA1, arg2);
                        ((api.H3.f) o1).A3(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U()Z */
    public static int U(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).U();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).w();
                case 3:
                    return i0;
            }
        }
    }

    /** U2(Ljava/util/List;)V */
    public static void U2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        arg1 = api.x3.g.b(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.E1.l) o0).U2(arg1);
        return;
    }

    /** V5()Ljava/util/List; */
    public static Object V5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).T9();
        return o0;
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).W();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).g();
                    o1 = "<get-CUSTOM_BLOCKING_IPV4>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** W0(Ljava/util/List;)V */
    public static void W0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).W0(arg1);
        return;
    }

    /** W1()J */
    public static long W1(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).W1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    l0 = ((api.y.d$c) o0).k();
                case 3:
                    return l0;
            }
        }
    }

    /** X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).X1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).r();
                case 2:
                    return o0;
            }
        }
    }

    /** X3()V */
    public static void X3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).Q3(o1);
        return;
    }

    /** X7(Z)V */
    public static void X7(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).P3(oA1);
        return;
    }

    /** Z9(LI3/b;)V */
    public static void Z9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).j;
        ((api.H3.d) o0).r(arg1);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).e;
                    o0 = ((api.E1.i) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** a6()V */
    public static void a6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).M3(o1);
        return;
    }

    /** ab()V */
    public static void ab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).U3(o1);
        return;
    }

    /** b1(Ljava/util/List;Ljava/util/List;)V */
    public static void b1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rules";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = "disabledRules";
                        api.kotlin.jvm.internal.p.g(arg2, o0);
                        ((api.y.d) self).Eb(arg1);
                        ((api.y.d) self).Kb(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b5(Z)V */
    public static void b5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).M3(oA1);
        return;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).e;
                    o0 = ((api.E1.i) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).j();
                case 2:
                    return o0;
            }
        }
    }

    /** ca(ZZ)Ljava/util/List; */
    public static Object ca(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).C5();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "system://";
                    oA1 = api.f7.q.e(oA1);
                    return oA1;
                case 2:
                    o0 = ((api.y.d) self).c;
                    oA1 = api.com.adguard.corelibs.network.CoreNetworkUtils.getSystemDnsServers(o0, arg1, arg2);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.f7.q.m();
                case 4:
                    return oA1;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).e;
                    o0 = ((api.E1.i) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** d2()Z */
    public static int d2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).d2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** d6()V */
    public static void d6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).G3(o1);
        return;
    }

    /** e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void e1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).e1(arg1);
        return;
    }

    /** e4()LI3/a; */
    public static Object e4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).j;
        o0 = ((api.H3.d) o0).k();
        o0 = ((api.H3.d$c) o0).f();
        return o0;
    }

    /** f1()J */
    public static long f1(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).f1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    l0 = ((api.y.d$c) o0).c();
                case 3:
                    return l0;
            }
        }
    }

    /** f7()V */
    public static void f7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).V5();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.b.class);
                    o3 = ((api.o1.b) o3).a();
                    i3 = ((api.y.d) self).S7(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    i2 = ((api.o1.b) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.y.d) self).k;
                    ((api.E.d) o1).b(o0);
                case 9:
                    ((api.y.d) self).Db();
                    ((api.y.d) self).D0();
                    ((api.y.d) self).j2(i2);
                    return;
            }
        }
    }

    /** fa(Z)Z */
    public static int fa(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).d2();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.y.d.r;
                    o0 = "DNS module already enabled, skip changing enabled state";
                    ((api.C3.n) oA1).debug(o0);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.y.d) self).L6(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** g3(Ljava/lang/String;)V */
    public static void g3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.y.d) self).c();
                        o0 = api.f7.q.E0(o0, arg1);
                        ((api.y.d) self).Kb(o0);
                        o0 = ((api.y.d) self).a();
                        arg1 = api.f7.q.E0(o0, arg1);
                        ((api.y.d) self).Eb(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g5()V */
    public static void g5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).T3(o1);
        return;
    }

    /** g6(Z)V */
    public static void g6(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).U3(oA1);
        return;
    }

    /** g8()V */
    public static void g8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).F3(o1);
        return;
    }

    /** h0(Ljava/lang/String;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.y.d) self).a();
                        arg1 = api.f7.q.I0(o0, arg1);
                        ((api.y.d) self).Eb(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h8()V */
    public static void h8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).n0(o1);
        return;
    }

    /** i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void i1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).i1(arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).i2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** i3()Z */
    public static int i3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).i3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** ia(Ljava/lang/String;)Z */
    public static int ia(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.y.d$m.e;
        o1 = api.y.d$n.$allocate();
        ((api.y.d$n) o1).$init(self);
        iA1 = ((api.y.d) self).o7(arg1, o0, o1);
        return iA1;
    }

    /** ib(Ljava/lang/String;)Ly/b; */
    public static Object ib(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).k;
                    o0 = ((api.E.d) o0).e(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o9 = api.y.b.$allocate();
                    o3 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getFilter_body();
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getTitle();
                    o5 = o2;
                    block = 5; continue;
                case 4:
                    o5 = o1;
                case 5:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getDescription();
                    o6 = o2;
                    block = 8; continue;
                case 7:
                    o6 = o1;
                case 8:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getVersion();
                    o7 = o2;
                    block = 11; continue;
                case 10:
                    o7 = o1;
                case 11:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o0).getHomepage();
                case 13:
                    o8 = o1;
                    o2 = o9;
                    o4 = arg1;
                    ((api.y.b) o2).$init(o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** j1(Ljava/lang/String;)V */
    public static void j1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.p.g(arg1, o0);
                        o0 = ((api.y.d) self).a();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.y.d) self).c();
                        i0 = ((api.java.util.List) o0).contains(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o0 = ((api.y.d) self).c();
                        arg1 = api.f7.q.I0(o0, arg1);
                        ((api.y.d) self).Kb(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j2(Z)V */
    public static void j2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).e;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.i) o0).h(oA1);
        return;
    }

    /** j4()V */
    public static void j4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).X3(o1);
        return;
    }

    /** ka()V */
    public static void ka(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).L3(o1);
        return;
    }

    /** l4()Ljava/util/List; */
    public static Object l4(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.a;
        o0 = ((api.y.d$c) o0).t();
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.y.d) self).c();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.y.d) self).Kb(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object m3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).m3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.d$c.a;
                    o0 = ((api.y.d$c) o0).a();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** m5(Z)V */
    public static void m5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).J3(oA1);
        return;
    }

    /** mb(ZZZ)Ly/c$e; */
    public static Object mb(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null, o11 = null, o16 = null, o17 = null, o18 = null, o24 = null, o25 = null, o33 = null, o34 = null, o35 = null, o36 = null, o38 = null, o41 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0, i11 = 0, i19 = 0, i20 = 0, i21 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i37 = 0, i39 = 0, i40 = 0;
        long l5 = 0L, l12 = 0L, l14 = 0L, l22 = 0L, l26 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    i40 = i1;
                    block = 4; continue;
                case 3:
                    i40 = i2;
                case 4:
                    o3 = ((api.y.d) self).D7();
                    i4 = 2;
                    i11 = 0;
                    o11 = null;
                    o35 = api.y.c$a.a(o0, i1, i2, i4, o11);
                    o36 = api.y.c$a.a(o0, i2, i2, i4, o11);
                    o4 = ((api.y.d) self).X1();
                    o5 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.None;
                    if (o4 != o5) { block = 6; continue; }
                case 5:
                    i9 = i1;
                    block = 7; continue;
                case 6:
                    i9 = i2;
                case 7:
                    if (i9 == 0) { block = 9; continue; }
                case 8:
                    i19 = i2;
                    block = 10; continue;
                case 9:
                    i4 = ((api.y.d) self).x2();
                    i19 = i4;
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    i4 = i1;
                    block = 13; continue;
                case 12:
                    i4 = i2;
                case 13:
                    l5 = ((api.y.d) self).t();
                    if (o3 == null) { block = 16; continue; }
                case 14:
                    o1 = ((api.I3.b) o3).d();
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    o1 = api.x3.g.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o7 = o1;
                    block = 17; continue;
                case 16:
                    o7 = o11;
                case 17:
                    o1 = ((api.y.d) self).L();
                    o1 = api.x3.g.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.y.d) self).A0();
                    o3 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o1 = o11;
                case 20:
                    o8 = o1;
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o1 = ((api.y.d) self).J0();
                    o1 = api.x3.g.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.y.d) self).X1();
                    o3 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    o1 = o11;
                case 23:
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    o1 = ((api.y.d) self).P();
                    o16 = ((api.y.d) self).yb();
                    o17 = ((api.y.d) self).J1();
                    o18 = ((api.y.d) self).m3();
                    i20 = arg1 ^ 1;
                    l22 = ((api.y.d) self).f1();
                    o24 = ((api.y.d) self).W();
                    o25 = ((api.y.d) self).B();
                    l26 = ((api.y.d) self).W1();
                    i28 = ((api.y.d) self).r0();
                    i29 = ((api.y.d) self).U();
                    i30 = ((api.y.d) self).r1();
                    i31 = ((api.y.d) self).G();
                    o2 = api.y.d$c.a;
                    i32 = ((api.y.d$c) o2).n();
                    o2 = ((api.y.d) self).i2();
                    o2 = api.x3.g.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    o2 = ((api.y.d) self).l4();
                case 25:
                    o33 = o2;
                    o34 = ((api.y.d) self).l4();
                    i37 = ((api.y.d) self).L2();
                    o38 = ((api.y.d) self).B1();
                    i39 = ((api.y.d) self).E3();
                    o2 = api.y.c$e.$allocate();
                    o3 = o2;
                    l12 = 2000L;
                    l14 = 5L;
                    o41 = o11;
                    o11 = o1;
                    i21 = arg1;
                    ((api.y.c$e) o3).$init(i4, l5, o7, o8, i9, o10, o11, l12, l14, o16, o17, o18, i19, i20, i21, l22, o24, o25, l26, i28, i29, i30, i31, i32, o33, o34, o35, o36, i37, o38, i39, i40);
                    i1 = ((api.y.d) self).d2();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o11 = o2;
                    block = 28; continue;
                case 27:
                    o11 = o41;
                case 28:
                    return o11;
            }
        }
    }

    /** n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).n0(arg1);
        return;
    }

    /** n4()V */
    public static void n4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).K3(o1);
        return;
    }

    /** n5(Z)V */
    public static void n5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).G3(oA1);
        return;
    }

    /** n8(I)V */
    public static void n8(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).j;
        ((api.H3.d) o0).p(arg1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.T.c.class);
        ((api.y.d) self).C7(arg1);
        return;
    }

    /** o3(Ljava/lang/String;)V */
    public static void o3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).o;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.y.d$f.$allocate();
        ((api.y.d$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o4()V */
    public static void o4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).i1(o1);
        return;
    }

    /** o6()V */
    public static void o6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).U2(o1);
        return;
    }

    /** o7(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int o7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** o9(Ly/b;)Lo1/b; */
    public static Object o9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterInfo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.b) arg1).e();
                    o1 = ((api.y.b) arg1).a();
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 10; continue; }
                case 1:
                    o3 = ((api.y.d) self).k;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    o4 = o0;
                    l0 = api.java.lang.System.currentTimeMillis();
                    i5 = 1000;
                    l5 = (long) i5;
                    l5 = l0 / l5;
                    o9 = ((api.y.b) arg1).a();
                    o0 = ((api.y.b) arg1).c();
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    o10 = o0;
                    block = 6; continue;
                case 5:
                    o10 = o2;
                case 6:
                    arg1 = ((api.y.b) arg1).b();
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o11 = arg1;
                    block = 9; continue;
                case 8:
                    o11 = o2;
                case 9:
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    arg1 = ((api.E.d) o3).s(o4, l5, i7, i8, o9, o10, o11);
                    block = 19; continue;
                case 10:
                    if (o0 == null) { block = 18; continue; }
                case 11:
                    o1 = ((api.y.d) self).k;
                    o3 = ((api.y.b) arg1).c();
                    i4 = ((api.java.lang.CharSequence) o3).length();
                    if (i4 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o3 = o2;
                case 14:
                    arg1 = ((api.y.b) arg1).b();
                    i4 = ((api.java.lang.CharSequence) arg1).length();
                    if (i4 <= 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = o2;
                case 17:
                    i4 = 0;
                    o4 = null;
                    arg1 = ((api.E.d) o1).q(o0, i4, o3, arg1);
                    block = 19; continue;
                case 18:
                    arg1 = api.y.d.r;
                    o0 = "DNS filter has no content and no URL";
                    ((api.C3.n) arg1).error(o0);
                    arg1 = o2;
                case 19:
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    ((api.y.d) self).Bb();
                    block = 22; continue;
                case 21:
                    arg1 = o2;
                case 22:
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    o2 = api.E.e.d(arg1);
                case 24:
                    return o2;
            }
        }
    }

    /** oa(Ly/g;)V */
    public static void oa(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsSettings";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.g) arg1).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).d2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.y.d) self).L6(i0);
                case 3:
                    o0 = ((api.y.g) arg1).a();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).i3();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.y.d) self).m5(i0);
                case 6:
                    o0 = ((api.y.g) arg1).f();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.y.d) self).X1();
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    ((api.y.d) self).F3(o0);
                case 9:
                    o0 = ((api.y.g) arg1).e();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).t();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Nb(o0);
                case 12:
                    o0 = ((api.y.g) arg1).d();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = api.y.c$c$a.a;
                    ((api.y.d) self).xb(o0, o1);
                case 14:
                    arg1 = ((api.y.g) arg1).b();
                    if (arg1 == null) { block = 25; continue; }
                case 15:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 16:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.y.b.class);
                    o1 = ((api.y.d) self).V5();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 18:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.b.class);
                    o3 = ((api.o1.b) o3).a();
                    o3 = ((api.p1.a) o3).k();
                    o4 = ((api.y.b) o0).d();
                    i3 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i3 == 0) { block = 18; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i2 = 0;
                    o2 = null;
                case 22:
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    if (o2 == null) { block = 24; continue; }
                case 23:
                    i0 = 1;
                    ((api.y.d) self).Q7(o2, i0);
                    block = 16; continue;
                case 24:
                    ((api.y.d) self).o9(o0);
                    block = 16; continue;
                case 25:
                    return;
            }
        }
    }

    /** ob(LI3/b;)Z */
    public static int ob(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).j;
                    o0 = ((api.H3.d) o0).k();
                    o0 = ((api.H3.d$c) o0).b();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I3.b.class);
                    i1 = ((api.I3.b) o1).a();
                    i3 = ((api.I3.b) arg1).a();
                    if (i1 != i3) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** q4(I)LI3/a; */
    public static Object q4(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).u3();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    i2 = ((api.I3.a) o2).d();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.a.class);
                    return o1;
            }
        }
    }

    /** r0()Z */
    public static int r0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).r0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).d();
                case 3:
                    return i0;
            }
        }
    }

    /** r1()Z */
    public static int r1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).r1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** r6(Lo1/b;ILjava/lang/String;)Lo1/b; */
    public static Object r6(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i4 = 0, i5 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, oA2);
                    oA2 = "filterBody";
                    api.kotlin.jvm.internal.p.g(arg3, oA2);
                    o0 = ((api.y.d) self).k;
                    oA2 = ((api.o1.b) arg1).a();
                    oA2 = ((api.p1.a) oA2).k();
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    oA2 = "";
                case 2:
                    o1 = oA2;
                    oA2 = ((api.o1.b) arg1).a();
                    oA2 = ((api.p1.a) oA2).g();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    l2 = ((api.java.util.Date) oA2).getTime();
                    arg2 = 1000;
                    l4 = (long) arg2;
                    l2 = l2 / l4;
                    block = 5; continue;
                case 4:
                    l2 = 0L;
                case 5:
                    oA2 = ((api.o1.b) arg1).c();
                    i4 = ((api.o1.a) oA2).a();
                    oA2 = ((api.o1.b) arg1).a();
                    oA2 = ((api.p1.a) oA2).h();
                    i5 = ((api.java.lang.CharSequence) oA2).length();
                    i9 = 0;
                    o9 = null;
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    o7 = oA2;
                    block = 8; continue;
                case 7:
                    o7 = o9;
                case 8:
                    arg1 = ((api.o1.b) arg1).a();
                    arg1 = ((api.p1.a) arg1).a();
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = o9;
                case 12:
                    o8 = arg1;
                    block = 14; continue;
                case 13:
                    o8 = o9;
                case 14:
                    i5 = 0;
                    o5 = null;
                    o6 = arg3;
                    arg1 = ((api.E.d) o0).s(o1, l2, i4, i5, o6, o7, o8);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    return o9;
                case 16:
                    ((api.y.d) self).Bb();
                    arg1 = api.E.e.d(arg1);
                    return arg1;
            }
        }
    }

    /** r8(LI3/b;)LI3/b; */
    public static Object r8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).Pb(arg1);
                    o1 = api.y.h$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.y.d.r;
                    iA1 = ((api.I3.b) arg1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to validate server ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return o1;
                case 2:
                    o0 = ((api.y.d) self).j;
                    o0 = ((api.H3.d) o0).k();
                    o0 = ((api.H3.d$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.b.class);
                    i3 = ((api.I3.b) o3).a();
                    i4 = ((api.I3.b) arg1).a();
                    if (i3 != i4) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.I3.b.class);
                    if (o2 == null) { block = 15; continue; }
                case 8:
                    o0 = ((api.y.d) self).j;
                    i2 = ((api.I3.b) arg1).a();
                    o3 = ((api.I3.b) arg1).b();
                    o4 = ((api.I3.b) arg1).d();
                    ((api.H3.d) o0).s(i2, o3, o4);
                    o0 = ((api.y.d) self).j;
                    o0 = ((api.H3.d) o0).k();
                    o0 = ((api.H3.d$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.b.class);
                    i3 = ((api.I3.b) o3).a();
                    i4 = ((api.I3.b) arg1).a();
                    if (i3 != i4) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    o2 = bridge.Runtime.cast(o2, api.I3.b.class);
                    if (o2 == null) { block = 18; continue; }
                case 14:
                    arg1 = ((api.y.d) self).j;
                    ((api.H3.d) arg1).r(o2);
                    o1 = o2;
                    block = 18; continue;
                case 15:
                    o0 = ((api.y.d) self).j;
                    o1 = ((api.I3.b) arg1).b();
                    o2 = ((api.I3.b) arg1).d();
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.f7.q.m();
                case 17:
                    arg1 = ((api.I3.b) arg1).c();
                    o1 = ((api.H3.d) o0).e(o1, o2, arg1);
                case 18:
                    return o1;
            }
        }
    }

    /** r9(Ljava/util/List;)Z */
    public static int r9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.y.d$i.e;
        o1 = api.y.d$j.$allocate();
        ((api.y.d$j) o1).$init(self);
        iA1 = ((api.y.d) self).Ob(arg1, o0, o1);
        return iA1;
    }

    /** s4()V */
    public static void s4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).W3(o1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).zb();
        return o0;
    }

    /** t()J */
    public static long t(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).t();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    l0 = 5000L;
                case 3:
                    return l0;
            }
        }
    }

    /** t0(I)Ljava/lang/Integer; */
    public static Object t0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).k;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = api.f7.q.e(oA1);
                    oA1 = ((api.E.d) o0).i(oA1);
                    oA1 = api.f7.q.n0(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.flm.protobuf.RulesCountByFilter.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.flm.protobuf.RulesCountByFilter) oA1).getRules_count();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** tb(Z)V */
    public static void tb(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).O3(oA1);
        return;
    }

    /** u3()Ljava/util/List; */
    public static Object u3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).j;
        o0 = ((api.H3.d) o0).k();
        o0 = ((api.H3.d$c) o0).d();
        return o0;
    }

    /** v(Lcom/adguard/android/storage/FilterSecureDnsType;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y.d) self).d;
        ((api.E1.l) o0).v(arg1);
        return;
    }

    /** v5(Z)V */
    public static void v5(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.l) o0).K3(oA1);
        return;
    }

    /** w5(Lo1/b;)LD/c; */
    public static Object w5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y.d) self).V5();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    i2 = ((api.o1.b) o2).b();
                    i3 = ((api.o1.b) arg1).b();
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = -1;
                case 6:
                    o0 = ((api.y.d) self).k;
                    i2 = ((api.o1.b) arg1).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o0 = ((api.E.d) o0).h(o2);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o0).getRules();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = "";
                case 9:
                    o2 = ((api.y.d) self).k;
                    iA1 = ((api.o1.b) arg1).b();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = api.f7.q.e(arg1);
                    ((api.E.d) o2).b(arg1);
                    ((api.y.d) self).Bb();
                    arg1 = api.D.c.$allocate();
                    ((api.D.c) arg1).$init(i1, o0);
                    return arg1;
            }
        }
    }

    /** wa()V */
    public static void wa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).J3(o1);
        return;
    }

    /** wb(Ljava/lang/String;J)Z */
    public static int wb(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.com.adguard.dnslibs.proxy.UpstreamSettings.$allocate();
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).$init();
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).setAddress(arg1);
                        iA1 = 2;
                        i2 = 0;
                        o2 = null;
                        arg1 = api.y.c$a.a(self, i0, i0, iA1, o2);
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).setBootstrap(arg1);
                        iA1 = 1;
                        api.com.adguard.dnslibs.proxy.DnsProxy.testUpstream(o1, arg2, iA1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = iA1;
                case 3:
                    return i0;
            }
        }
    }

    /** x2()Z */
    public static int x2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).d;
                    o0 = ((api.E1.l) o0).x2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.d$c.a;
                    i0 = ((api.y.d$c) o0).i();
                case 3:
                    return i0;
            }
        }
    }

    /** xb(Ljava/lang/String;Ly/c$c;)Z */
    public static int xb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y.d.r;
                    arg2 = "Passed DNS server is empty";
                    ((api.C3.n) arg1).debug(arg2);
                    return i1;
                case 2:
                    o0 = api.y.d.r;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Try to choose DNS server with name/upstreams ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(o2);
                    o2 = "system";
                    i2 = api.kotlin.jvm.internal.p.b(arg1, o2);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.y.d) self).Z9(o3);
                    arg1 = "Selected System DNS server";
                    ((api.C3.n) o0).debug(arg1);
                    return i4;
                case 4:
                    o0 = ((api.y.d) self).u3();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.a.class);
                    o6 = ((api.y.d) self).h;
                    o5 = ((api.I3.a) o5).f(o6);
                    i5 = api.N8.o.x(o5, arg1, i4);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.y.d) self).j;
                    o0 = ((api.H3.d) arg2).k();
                    arg2 = ((api.H3.d) arg2).l(o2, o0);
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    ((api.y.d) self).Z9(arg2);
                    arg2 = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).debug(arg1);
                    return i4;
                case 12:
                    arg2 = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No DNS server associated with ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " name";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).debug(arg1);
                    return i1;
                case 13:
                    o0 = ((api.y.d) self).N1();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.b.class);
                    o5 = ((api.I3.b) o5).b();
                    o6 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o5).toLowerCase(o6);
                    o7 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(o5, o7);
                    o6 = ((api.java.lang.String) arg1).toLowerCase(o6);
                    api.kotlin.jvm.internal.p.f(o6, o7);
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o2 = o3;
                case 18:
                    o2 = bridge.Runtime.cast(o2, api.I3.b.class);
                    o0 = "Selected DNS server: ";
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.y.d) self).Z9(o2);
                    arg1 = api.y.d.r;
                    arg2 = ((api.I3.b) o2).b();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).debug(arg2);
                    return i4;
                case 20:
                    o2 = ",";
                    i5 = 2;
                    o2 = api.x3.e.e(arg1, o2, i1, i5, o3);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o2, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = "://";
                    o6 = api.x3.v.c(o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 21; continue;
                case 23:
                    o2 = ((api.y.d) self).N1();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 24:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 33; continue; }
                case 25:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.I3.b.class);
                    o7 = ((api.I3.b) o7).d();
                    if (o7 == null) { block = 24; continue; }
                case 26:
                    i8 = ((api.java.util.Collection) o7).size();
                    i9 = ((api.java.util.Collection) o5).size();
                    if (i8 == i9) { block = 28; continue; }
                case 27:
                    block = 24; continue;
                case 28:
                    o7 = api.f7.q.b1(o7);
                    o8 = ((api.java.util.Collection) o5).iterator();
                case 29:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 34; continue; }
                case 30:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i10 = ((api.java.util.List) o7).contains(o9);
                    if (i10 != 0) { block = 32; continue; }
                case 31:
                    block = 24; continue;
                case 32:
                    ((api.java.util.List) o7).remove(o9);
                    block = 29; continue;
                case 33:
                    o6 = o3;
                case 34:
                    o6 = bridge.Runtime.cast(o6, api.I3.b.class);
                    if (o6 == null) { block = 36; continue; }
                case 35:
                    ((api.y.d) self).Z9(o6);
                    arg1 = api.y.d.r;
                    arg2 = ((api.I3.b) o6).b();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).debug(arg2);
                    return i4;
                case 36:
                    o0 = ((api.y.d) self).u3();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 37:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 51; continue; }
                case 38:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.a.class);
                    o6 = ((api.I3.a) o2).g();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 39:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 48; continue; }
                case 40:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.I3.e.class);
                    o8 = ((api.I3.b) o8).d();
                    if (o8 == null) { block = 39; continue; }
                case 41:
                    i9 = ((api.java.util.Collection) o8).size();
                    i10 = ((api.java.util.Collection) o5).size();
                    if (i9 == i10) { block = 43; continue; }
                case 42:
                    block = 39; continue;
                case 43:
                    o8 = api.f7.q.b1(o8);
                    o9 = ((api.java.util.Collection) o5).iterator();
                case 44:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 49; continue; }
                case 45:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.List) o8).contains(o10);
                    if (i11 != 0) { block = 47; continue; }
                case 46:
                    block = 39; continue;
                case 47:
                    ((api.java.util.List) o8).remove(o10);
                    block = 44; continue;
                case 48:
                    o7 = o3;
                case 49:
                    o7 = bridge.Runtime.cast(o7, api.I3.e.class);
                    if (o7 == null) { block = 37; continue; }
                case 50:
                    ((api.y.d) self).Z9(o7);
                    arg1 = api.y.d.r;
                    arg2 = ((api.y.d) self).h;
                    arg2 = ((api.I3.a) o2).f(arg2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg1).debug(arg2);
                    return i4;
                case 51:
                    o0 = api.g.g.a(o5);
                    if (o0 != null) { block = 53; continue; }
                case 52:
                    arg1 = api.y.d.r;
                    arg2 = "Received incorrect DNS server name or DNS server type";
                    ((api.C3.n) arg1).debug(arg2);
                    return i1;
                case 53:
                    i1 = (arg2 instanceof api.y.c$c$b ? 1 : 0);
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    arg2 = bridge.Runtime.cast(arg2, api.y.c$c$b.class);
                    arg1 = ((api.y.c$c$b) arg2).a();
                    block = 56; continue;
                case 55:
                    iA2 = (arg2 instanceof api.y.c$c$a ? 1 : 0);
                    if (iA2 == 0) { block = 57; continue; }
                case 56:
                    arg2 = ((api.y.d) self).j;
                    ((api.H3.d) arg2).e(arg1, o5, o0);
                    arg2 = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DNS server ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " selected";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).debug(arg1);
                    return i4;
                case 57:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** yb()Ljava/util/List; */
    public static Object yb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).i3();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.y.d) self).c;
                    o3 = ((api.android.content.Context) o3).getFilesDir();
                    o4 = "dns_filters";
                    ((api.java.io.File) o2).$init(o3, o4);
                    ((api.java.io.File) o2).mkdirs();
                    o3 = ((api.y.d) self).V5();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.b.class);
                    o6 = ((api.o1.b) o6).c();
                    i6 = ((api.o1.a) o6).a();
                    if (i6 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 6:
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.o1.b.class);
                    o5 = api.java.io.File.$allocate();
                    i6 = ((api.o1.b) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "filter_";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ".txt";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.io.File) o5).$init(o2, o6);
                    o6 = ((api.y.d) self).k;
                    i7 = ((api.o1.b) o4).b();
                    o8 = ((api.java.io.File) o5).getAbsolutePath();
                    o9 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.f(o8, o9);
                    i6 = ((api.E.d) o6).t(i7, o8);
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 11; continue; }
                case 9:
                    i6 = ((api.java.io.File) o5).exists();
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.o1.b) o4).b();
                    o5 = ((api.java.io.File) o5).getAbsolutePath();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o6).$init(i4, o5, i7);
                    ((api.java.util.ArrayList) o0).add(o6);
                    block = 7; continue;
                case 11:
                    i6 = ((api.java.io.File) o5).exists();
                    if (i6 == 0) { block = 14; continue; }
                case 12:
                    l8 = ((api.java.io.File) o5).length();
                    l10 = 0L;
                    i6 = Long.compare(l8, l10);
                    if (i6 <= 0) { block = 14; continue; }
                case 13:
                    o6 = api.y.d.r;
                    i8 = ((api.o1.b) o4).b();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Reusing existing DNS filter ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(i8);
                    o8 = ": rules not available in FLM DB";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.n) o6).warn(o8);
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.o1.b) o4).b();
                    o5 = ((api.java.io.File) o5).getAbsolutePath();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o6).$init(i4, o5, i7);
                    ((api.java.util.ArrayList) o0).add(o6);
                    block = 7; continue;
                case 14:
                    o5 = api.y.d.r;
                    i6 = ((api.o1.b) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Skipping DNS filter ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ": rules not available on disk";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.n) o5).warn(o6);
                    i4 = ((api.o1.b) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.List) o1).add(o4);
                    block = 7; continue;
                case 15:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i3 = 1;
                    i2 = i2 ^ i3;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.y.d) self).o;
                    o2 = ((api.m3.N) o2).getBackground();
                    o4 = api.y.d$e.$allocate();
                    ((api.y.d$e) o4).$init(o1, self);
                    ((api.m3.P) o2).d(o4);
                case 17:
                    i1 = ((api.y.d) self).d();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i2 = -1;
                    o4 = ((api.y.d) self).Ab();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o1).$init(i2, o4, i3);
                    ((api.java.util.ArrayList) o0).add(o1);
                case 19:
                    return o0;
            }
        }
    }

    /** z9()V */
    public static void z9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.l) o0).P3(o1);
        return;
    }

    /** za(Ljava/lang/Long;)Z */
    public static int za(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.d$o.$allocate();
        ((api.y.d$o) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(arg1, o0);
        return iA1;
    }

    /** zb()LT/c; */
    public static Object zb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i15 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.y.d) o0).c;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "dns_filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    i2 = ((api.y.d) self).d2();
                    o4 = api.java.lang.Boolean.valueOf(i2);
                    i2 = ((api.y.d) self).i3();
                    o5 = api.java.lang.Boolean.valueOf(i2);
                    o2 = ((api.y.d) o0).f;
                    o6 = ((api.H3.f) o2).y3();
                    o8 = ((api.y.d) self).N1();
                    o2 = ((api.y.d) o0).f;
                    o9 = ((api.H3.f) o2).w3();
                    o10 = ((api.y.d) self).X1();
                    o11 = ((api.y.d) self).J0();
                    o12 = ((api.y.d) self).L();
                    o13 = ((api.y.d) self).P();
                    i2 = ((api.y.d) self).x2();
                    o14 = api.java.lang.Boolean.valueOf(i2);
                    o15 = ((api.y.d) self).J1();
                    o16 = ((api.y.d) self).m3();
                    l2 = ((api.y.d) self).t();
                    o17 = api.java.lang.Long.valueOf(l2);
                    l2 = ((api.y.d) self).f1();
                    o18 = api.java.lang.Long.valueOf(l2);
                    o19 = ((api.y.d) self).W();
                    o20 = ((api.y.d) self).B();
                    l2 = ((api.y.d) self).W1();
                    o21 = api.java.lang.Long.valueOf(l2);
                    i2 = ((api.y.d) self).d();
                    o22 = api.java.lang.Boolean.valueOf(i2);
                    o23 = ((api.y.d) self).a();
                    o24 = ((api.y.d) self).c();
                    o25 = ((api.y.d) self).A0();
                    o2 = ((api.y.d) self).T9();
                    o7 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o2, i3);
                    ((api.java.util.ArrayList) o7).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.o1.b.class);
                    o26 = o2;
                    o2 = api.java.io.File.$allocate();
                    o37 = o15;
                    i15 = ((api.o1.b) o3).b();
                    o38 = o14;
                    o14 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o14).$init();
                    o39 = o13;
                    o13 = "filter_";
                    ((api.java.lang.StringBuilder) o14).append(o13);
                    ((api.java.lang.StringBuilder) o14).append(i15);
                    o13 = ".txt";
                    ((api.java.lang.StringBuilder) o14).append(o13);
                    o13 = ((api.java.lang.StringBuilder) o14).$toString();
                    ((api.java.io.File) o2).$init(o1, o13);
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o13 = ((api.y.d) o0).k;
                    i14 = ((api.o1.b) o3).b();
                    api.kotlin.jvm.internal.p.d(o2);
                    ((api.E.d) o13).t(i14, o2);
                    o2 = api.e7.t.a(o3, o2);
                    ((api.java.util.Collection) o7).add(o2);
                    o2 = o26;
                    o15 = o37;
                    o14 = o38;
                    o13 = o39;
                    block = 1; continue;
                case 3:
                    o39 = o13;
                    o38 = o14;
                    o37 = o15;
                    i1 = ((api.y.d) self).r0();
                    o27 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).U();
                    o28 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).r1();
                    o29 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).G();
                    o30 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).M2();
                    o31 = api.java.lang.Boolean.valueOf(i1);
                    o32 = ((api.y.d) self).i2();
                    i1 = ((api.y.d) self).L2();
                    o33 = api.java.lang.Boolean.valueOf(i1);
                    o34 = ((api.y.d) self).B1();
                    i1 = ((api.y.d) self).E3();
                    o35 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).R();
                    o36 = api.java.lang.Boolean.valueOf(i1);
                    o1 = api.T.c.$allocate();
                    o3 = o1;
                    i2 = 0;
                    o2 = null;
                    o26 = o7;
                    o7 = o2;
                    ((api.T.c) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36);
                    return o1;
            }
        }
    }
}
