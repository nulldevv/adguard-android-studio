package lowered.I0;

/** I0.f */
public final class f {
    /** LI0/f$e; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object c;
    /** LE1/J; */
    public Object d;
    /** Lm/b; */
    public Object e;
    /** Lh/d; */
    public Object f;
    /** LF5/f; */
    public Object g;
    /** Lm3/e; */
    public Object h;
    /** Ly1/l; */
    public Object i;
    /** LI0/b; */
    public Object j;
    /** Lm3/L; */
    public Object k;
    /** LI0/f$f; */
    public Object l;
    /** Le7/g; */
    public Object m;
    /** Lj3/a; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I0.f$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I0.f$e) o0).$init(o1);
        api.I0.f.o = o0;
        o0 = api.C3.q.a;
        o1 = api.I0.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.I0.f.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/J;Lm/b;Lh/d;LF5/f;Lm3/e;Ly1/l;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "socketProtectorHolder";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I0.f) self).c = arg1;
        ((api.I0.f) self).d = arg2;
        ((api.I0.f) self).e = arg3;
        ((api.I0.f) self).f = arg4;
        ((api.I0.f) self).g = arg5;
        ((api.I0.f) self).h = arg6;
        ((api.I0.f) self).i = arg7;
        arg2 = "outbound-proxy-manager-permissions";
        arg2 = ((api.m3.N) arg8).b(arg2);
        ((api.I0.f) self).k = arg2;
        arg3 = api.I0.f$f.$allocate();
        ((api.I0.f$f) arg3).$init(self);
        ((api.I0.f) self).l = arg3;
        arg4 = api.I0.f$h.e;
        arg4 = api.e7.h.b(arg4);
        ((api.I0.f) self).m = arg4;
        arg4 = api.j3.a.$allocate();
        o1 = api.j3.b$b.b;
        o4 = api.I0.f$o.$allocate();
        ((api.I0.f$o) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg4;
        ((api.j3.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.I0.f) self).n = arg4;
        arg4 = api.I0.f$a.e;
        ((api.m3.P) arg2).d(arg4);
        arg4 = api.I0.b.$allocate();
        ((api.I0.b) arg4).$init(arg1, arg6);
        ((api.I0.f) self).j = arg4;
        ((api.I0.f$f) arg3).b();
        o5 = api.I0.f$b.$allocate();
        ((api.I0.f$b) o5).$init(self);
        arg1 = api.h.d$e.class;
        o1 = api.kotlin.jvm.internal.H.b(arg1);
        i4 = 1;
        o0 = arg6;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        arg1 = api.I0.f$c.e;
        ((api.m3.P) arg2).d(arg1);
        return;
    }

    /** A5(LI0/f;)LE1/J; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).d;
        return arg1;
    }

    /** D(LI0/f;Z)Z */
    public static int D(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.f) arg1).fa(arg2);
        return iA0;
    }

    /** Fb(Lh/d$e;)V */
    public static void Fb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$j.$allocate();
        ((api.I0.f$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** K1(LI0/f;)Lm/b; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).e;
        return arg1;
    }

    /** Mb(LI0/f;I)Z */
    public static int Mb(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA0 = ((api.I0.f) arg1).Gb(arg2);
        return iA0;
    }

    /** N6(LI0/f;Ljava/lang/String;)Z */
    public static int N6(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.f) arg1).Ib(arg2);
        return iA0;
    }

    /** O2()LC3/n; */
    public static Object O2() throws Throwable {
        Object o0 = null;
        o0 = api.I0.f.p;
        return o0;
    }

    /** R0(LI0/f;Ljava/lang/String;)Z */
    public static int R0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.f) arg1).wb(arg2);
        return iA0;
    }

    /** S2(LI0/f;)Lj3/a; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).n;
        return arg1;
    }

    /** U0(LI0/f;)Lh/d; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).f;
        return arg1;
    }

    /** c2(LI0/f;)Lm3/e; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).h;
        return arg1;
    }

    /** e2(LI0/f;)Landroid/content/Context; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.I0.f) arg1).c;
        return arg1;
    }

    /** fa(Z)Z */
    public static int fa(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I0.f) self).f0();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.I0.f) self).s8(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** o7(LI0/f;Lkotlin/jvm/functions/Function1;)V */
    public static void o7(Object arg1, Object arg2) throws Throwable {
        ((api.I0.f) arg1).Ob(arg2);
        return;
    }

    /** s6(LI0/f;Lh/d$e;)V */
    public static void s6(Object arg1, Object arg2) throws Throwable {
        ((api.I0.f) arg1).Fb(arg2);
        return;
    }

    /** z(LI0/f;I)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.I0.f.Mb(arg1, arg2);
        return iA0;
    }

    /** Ab()LI0/f$d; */
    public static Object Ab(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I0.f$d.class);
        return o0;
    }

    /** Bb()Ljava/util/Map; */
    public static Object Bb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$k.$allocate();
        ((api.I0.f$k) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** C4()V */
    public static void C4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.f) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.J) o0).r2(o1);
        return;
    }

    /** C7(LI0/c;Z)Ljava/util/List; */
    public static Object C7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).p2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                    block = 14; continue;
                case 4:
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.I0.c.class);
                    o3 = ((api.I0.c) o3).e();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 7; continue;
                case 6:
                    i3 = i2;
                case 7:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I0.c.class);
                    o5 = ((api.I0.c) o5).e();
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    block = 10; continue;
                case 9:
                    i5 = i2;
                case 10:
                    if (i3 >= i5) { block = 12; continue; }
                case 11:
                    o1 = o4;
                    i3 = i5;
                case 12:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 != 0) { block = 7; continue; }
                case 13:
                    block = 3; continue;
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.I0.c.class);
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.I0.c) o0).e();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                case 17:
                    i2 = i2 + 1;
                    o0 = api.java.lang.Integer.valueOf(i2);
                    ((api.I0.c) arg1).i(o0);
                    if (arg2 != 0) { block = 19; continue; }
                case 18:
                    oA2 = ((api.I0.f) self).Eb();
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    oA2 = ((api.I0.c) arg1).e();
                    ((api.I0.f) self).w1(oA2);
                case 20:
                    oA2 = ((api.I0.f) self).p2();
                    arg1 = api.f7.q.I0(oA2, arg1);
                    return arg1;
            }
        }
    }

    /** Cb()Ljava/util/List; */
    public static Object Cb(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).d;
                    o0 = ((api.E1.J) o0).q2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** Db(Ljava/lang/String;)LI0/c$a; */
    public static Object Db(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null;
        int i0 = 0, i1 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "?";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = api.android.net.Uri.parse(arg1);
                    o0 = "type";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 26; continue; }
                case 1:
                    o5 = ((api.I0.f) self).Nb(o0);
                    if (o5 != null) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    o0 = "host";
                    o3 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = "port";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    if (o0 == null) { block = 26; continue; }
                case 6:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 26; continue; }
                case 7:
                    i4 = ((api.java.lang.Integer) o0).intValue();
                    o0 = "username";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    o1 = "";
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o6 = o1;
                    block = 10; continue;
                case 9:
                    o6 = o0;
                case 10:
                    o0 = "password";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o7 = o1;
                    block = 13; continue;
                case 12:
                    o7 = o0;
                case 13:
                    o0 = "udp";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = api.N8.o.b1(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i10 = i0;
                    block = 17; continue;
                case 16:
                    i10 = i1;
                case 17:
                    o0 = "trust";
                    o0 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = api.N8.o.b1(o0);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i9 = i0;
                    block = 21; continue;
                case 20:
                    i9 = i1;
                case 21:
                    o0 = "fakeDnsEnabled";
                    arg1 = ((api.android.net.Uri) arg1).getQueryParameter(o0);
                    if (arg1 == null) { block = 24; continue; }
                case 22:
                    arg1 = api.N8.o.b1(arg1);
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i11 = iA1;
                    block = 25; continue;
                case 24:
                    i11 = i1;
                case 25:
                    arg1 = api.I0.c$a.$allocate();
                    i12 = 32;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg1;
                    ((api.I0.c$a) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    return arg1;
                case 26:
                    return o1;
            }
        }
    }

    /** E7(LI0/c;Z)V */
    public static void E7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.I0.f) self).Jb(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.f) self).C7(arg1, arg2);
                case 2:
                    ((api.I0.f) self).Lb(o0);
                    return;
            }
        }
    }

    /** Ea()V */
    public static void Ea(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.f) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.J) o0).u2(o1);
        return;
    }

    /** Eb()Ljava/lang/Integer; */
    public static Object Eb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).d;
        o0 = ((api.E1.J) o0).v2();
        return o0;
    }

    /** F4()Z */
    public static int F4(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I0.f) self).j;
        i0 = ((api.I0.b) o0).c();
        return i0;
    }

    /** Ga(Z)V */
    public static void Ga(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.I0.f) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.J) o0).t2(oA1);
        return;
    }

    /** Gb(I)Z */
    public static int Gb(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).i;
                    o0 = ((api.y1.l) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.I0.f.p;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The VPN service is not running, no need to protect the test socket ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(oA1);
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.y1.k) o0).a(arg1);
                    return arg1;
            }
        }
    }

    /** Hb()Ljava/util/List; */
    public static Object Hb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$l.$allocate();
        ((api.I0.f$l) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.C5.b.class);
        o0 = ((api.C5.b) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** Ib(Ljava/lang/String;)Z */
    public static int Ib(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).Db(arg1);
                    o0 = ((api.I0.f) self).zb(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I0.c) o0).e();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 8; continue;
                case 3:
                    arg1 = ((api.I0.f) self).yb(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.I0.c) arg1).e();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 8:
                    ((api.I0.f) self).n9(iA1);
                    iA1 = 1;
                    return iA1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** Jb(LI0/c;)Ljava/util/List; */
    public static Object Jb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).p2();
                    o0 = api.f7.q.b1(o0);
                    o1 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I0.c.class);
                    o3 = ((api.I0.c) o3).e();
                    o4 = ((api.I0.c) arg1).e();
                    i3 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i2 = -1;
                case 6:
                    o1 = api.java.lang.Integer.valueOf(i2);
                    i2 = ((api.java.lang.Number) o1).intValue();
                    i3 = 0;
                    o3 = null;
                    if (i2 < 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = o3;
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.java.util.List) o0).set(i1, arg1);
                    return o0;
                case 11:
                    return o3;
            }
        }
    }

    /** Kb(Ljava/util/List;)V */
    public static void Kb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I0.f) self).d;
        ((api.E1.J) o0).s2(arg1);
        return;
    }

    /** Lb(Ljava/util/List;)V */
    public static void Lb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I0.f) self).d;
        ((api.E1.J) o0).r2(arg1);
        return;
    }

    /** Ma()V */
    public static void Ma(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.I0.f) self).w1(o0);
        return;
    }

    /** N7(I)LI0/c; */
    public static Object N7(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).p2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.c.class);
                    o2 = ((api.I0.c) o2).e();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != arg1) { block = 1; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.I0.c.class);
                    return o1;
            }
        }
    }

    /** Nb(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object Nb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).g;
                    o0 = ((api.F5.f) o0).a();
                    o0 = ((api.F5.e) o0).b();
                    o0 = ((api.F5.c) o0).a();
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -897048347: block = 11; continue;
                        case -897048346: block = 8; continue;
                        case 3213448: block = 5; continue;
                        case 99617003: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    o0 = "https";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTPS_CONNECT;
                    block = 14; continue;
                case 5:
                    o0 = "http";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
                    block = 14; continue;
                case 8:
                    o0 = "socks5";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    block = 14; continue;
                case 11:
                    o0 = "socks4";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    block = 14; continue;
                case 13:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS4;
                case 14:
                    return arg1;
            }
        }
    }

    /** O6(LI0/c;I)V */
    public static void O6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I0.f) self).p2();
                    i0 = ((api.java.util.List) o0).size();
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.I0.f) self).p2();
                    o0 = api.f7.q.b1(o0);
                    ((api.java.util.List) o0).add(arg2, arg1);
                    block = 4; continue;
                case 3:
                    oA2 = ((api.I0.f) self).p2();
                    o0 = api.f7.q.I0(oA2, arg1);
                case 4:
                    ((api.I0.f) self).Lb(o0);
                    return;
            }
        }
    }

    /** Ob(Lkotlin/jvm/functions/Function1;)V */
    public static void Ob(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).Cb();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.I0.f) self).Kb(o0);
        return;
    }

    /** P4(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus; */
    public static Object P4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "outboundProxy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.I0.a.a(arg1);
        o0 = api.I0.e.$allocate();
        ((api.I0.e) o0).$init(self);
        i1 = 10;
        arg1 = api.com.adguard.corelibs.proxy.ProxyUtils.testProxy(arg1, i1, o0);
        o0 = api.I0.f.p;
        o1 = ((api.java.lang.Enum) arg1).name();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Test Outbound Proxy connection result ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.n) o0).debug(o1);
        return arg1;
    }

    /** S4(I)Z */
    public static int S4(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$i.$allocate();
        ((api.I0.f$i) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        oA1 = ((api.m3.s) oA1).c();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
        return arg1;
    }

    /** S6(Ljava/util/List;Z)Lm3/s; */
    public static Object S6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$q.$allocate();
        ((api.I0.f$q) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        return arg1;
    }

    /** T9(Lb0/a;)V */
    public static void T9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.b0.a) arg1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.I0.f) self).f0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.I0.f) self).s8(i0);
                case 3:
                    o0 = ((api.b0.a) arg1).f();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.I0.f) self).p2();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.I0.f) self).Lb(o0);
                case 6:
                    o0 = ((api.b0.a) arg1).g();
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.I0.f) self).Eb();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i1 == i0) { block = 11; continue; }
                case 10:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.I0.f) self).w1(o0);
                case 11:
                    o0 = ((api.b0.a) arg1).c();
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.I0.f) self).k();
                    if (i1 == i0) { block = 14; continue; }
                case 13:
                    ((api.I0.f) self).Ga(i0);
                case 14:
                    arg1 = ((api.b0.a) arg1).e();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.I0.f) self).k;
                    o1 = api.I0.f$g.$allocate();
                    ((api.I0.f$g) o1).$init(self, arg1);
                    arg1 = api.m3.Q.a(o0, o1);
                    ((api.m3.s) arg1).c();
                case 16:
                    return;
            }
        }
    }

    /** V8(I)Lm3/s; */
    public static Object V8(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$m.$allocate();
        ((api.I0.f$m) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** Va()V */
    public static void Va(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).j;
        ((api.I0.b) o0).e();
        return;
    }

    /** b(Z)LI0/d$b; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).h5();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.I0.d$b$a.$allocate();
                    ((api.I0.d$b$a) o2).$init(o0);
                    i0 = ((api.I0.f) self).f0();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    o1 = o2;
                case 4:
                    oA1 = ((api.I0.f) self).Bb();
                    o0 = api.I0.d$b.$allocate();
                    ((api.I0.d$b) o0).$init(o1, oA1);
                    return o0;
            }
        }
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).d;
                    o0 = ((api.E1.J) o0).f0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.I0.f) self).Ab();
                    i0 = ((api.I0.f$d) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** f4()Z */
    public static int f4(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I0.f) self).j;
        i0 = ((api.I0.b) o0).f();
        return i0;
    }

    /** f6()Lm3/s; */
    public static Object f6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$n.$allocate();
        ((api.I0.f$n) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** h5()LI0/c; */
    public static Object h5(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).Eb();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = ((api.I0.f) self).N7(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** j9(IZ)Lm3/s; */
    public static Object j9(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.f) self).k;
        o1 = api.I0.f$p.$allocate();
        ((api.I0.f$p) o1).$init(self, arg1, arg2);
        oA1 = api.m3.Q.a(o0, o1);
        return oA1;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).d;
                    o0 = ((api.E1.J) o0).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.I0.f) self).Ab();
                    i0 = ((api.I0.f$d) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** n6()V */
    public static void n6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.f) self).d;
        i1 = 0;
        o1 = null;
        ((api.E1.J) o0).t2(o1);
        return;
    }

    /** n9(I)I */
    public static int n9(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).N7(arg1);
                    i1 = -1;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o2 = ((api.I0.f) self).Eb();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != arg1) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.I0.f) self).w1(o2);
                case 5:
                    o2 = ((api.I0.f) self).p2();
                    o2 = ((api.java.util.List) o2).iterator();
                    i3 = 0;
                    o3 = null;
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.I0.c.class);
                    o4 = ((api.I0.c) o4).e();
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    if (i4 != arg1) { block = 11; continue; }
                case 10:
                    i1 = i3;
                    block = 12; continue;
                case 11:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 12:
                    oA1 = ((api.I0.f) self).p2();
                    oA1 = api.f7.q.E0(oA1, o0);
                    ((api.I0.f) self).Lb(oA1);
                case 13:
                    return i1;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.b0.a.class);
        ((api.I0.f) self).T9(arg1);
        return;
    }

    /** p2()Ljava/util/List; */
    public static Object p2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).d;
                    o0 = ((api.E1.J) o0).p2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.f) self).Ab();
                    o0 = ((api.I0.f$d) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** s8(Z)V */
    public static void s8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.I0.f) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.J) o0).u2(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).xb();
        return o0;
    }

    /** w1(Ljava/lang/Integer;)V */
    public static void w1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.f) self).d;
        ((api.E1.J) o0).w1(arg1);
        return;
    }

    /** wb(Ljava/lang/String;)Z */
    public static int wb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.I0.f) self).Db(arg1);
                    o0 = ((api.I0.f) self).zb(o3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.c) o0).e();
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.I0.f) self).yb(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.I0.c) arg1).e();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    iA1 = 1;
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 8:
                    o7 = api.I0.c.$allocate();
                    o2 = ((api.I0.c$a) o3).h();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o7;
                    ((api.I0.c) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.I0.f) self).E7(o7, iA1);
                    return iA1;
                case 9:
                    ((api.I0.f) self).w1(o0);
                    return iA1;
            }
        }
    }

    /** xb()Lb0/a; */
    public static Object xb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        o6 = api.b0.a.$allocate();
        i0 = ((api.I0.f) self).f0();
        o1 = api.java.lang.Boolean.valueOf(i0);
        o2 = ((api.I0.f) self).p2();
        o3 = ((api.I0.f) self).Eb();
        i0 = ((api.I0.f) self).k();
        o4 = api.java.lang.Boolean.valueOf(i0);
        o5 = ((api.I0.f) self).Hb();
        o0 = o6;
        ((api.b0.a) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** yb(Ljava/lang/String;)LI0/c; */
    public static Object yb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).p2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.c.class);
                    o2 = ((api.I0.c) o2).f();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I0.c.class);
                    return o1;
            }
        }
    }

    /** zb(LI0/c$a;)LI0/c; */
    public static Object zb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.f) self).p2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.c.class);
                    o2 = ((api.I0.c) o2).h();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I0.c.class);
                    return o1;
            }
        }
    }
}
