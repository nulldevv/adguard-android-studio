package lowered.C0;

/** C0.e */
public final class e {
    /** LC0/e$e; */
    public static Object o;
    /** LF2/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object c;
    /** Lt1/J; */
    public Object d;
    /** Lk/b; */
    public Object e;
    /** Lh/d; */
    public Object f;
    /** LB4/f; */
    public Object g;
    /** Lp2/e; */
    public Object h;
    /** Ln1/l; */
    public Object i;
    /** LC0/b; */
    public Object j;
    /** Lp2/K; */
    public Object k;
    /** LC0/e$f; */
    public Object l;
    /** Lm6/g; */
    public Object m;
    /** Lm2/a; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C0.e$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C0.e$e) o0).$init(o1);
        api.C0.e.o = o0;
        o0 = api.F2.q.a;
        o1 = api.C0.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.C0.e.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/J;Lk/b;Lh/d;LB4/f;Lp2/e;Ln1/l;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "socketProtectorHolder";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C0.e) self).c = arg1;
        ((api.C0.e) self).d = arg2;
        ((api.C0.e) self).e = arg3;
        ((api.C0.e) self).f = arg4;
        ((api.C0.e) self).g = arg5;
        ((api.C0.e) self).h = arg6;
        ((api.C0.e) self).i = arg7;
        arg2 = "outbound-proxy-manager-permissions";
        arg2 = ((api.p2.M) arg8).b(arg2);
        ((api.C0.e) self).k = arg2;
        arg3 = api.C0.e$f.$allocate();
        ((api.C0.e$f) arg3).$init(self);
        ((api.C0.e) self).l = arg3;
        arg4 = api.C0.e$g.e;
        arg4 = api.m6.h.a(arg4);
        ((api.C0.e) self).m = arg4;
        arg4 = api.m2.a.$allocate();
        o1 = api.m2.b$b.b;
        o4 = api.C0.e$k.$allocate();
        ((api.C0.e$k) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg4;
        ((api.m2.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.C0.e) self).n = arg4;
        arg4 = api.C0.e$a.e;
        ((api.p2.O) arg2).a(arg4);
        arg4 = api.C0.b.$allocate();
        ((api.C0.b) arg4).$init(arg1, arg6);
        ((api.C0.e) self).j = arg4;
        ((api.C0.e$f) arg3).b();
        o5 = api.C0.e$b.$allocate();
        ((api.C0.e$b) o5).$init(self);
        arg1 = api.h.d$e.class;
        o1 = api.kotlin.jvm.internal.G.b(arg1);
        i4 = 1;
        o0 = arg6;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        arg1 = api.C0.e$c.e;
        ((api.p2.O) arg2).a(arg1);
        return;
    }

    /** O0(LC0/e;Ljava/lang/String;)Z */
    public static int O0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.e) arg1).d2(arg2);
        return iA0;
    }

    /** R1(LC0/e;)Lh/d; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).f;
        return arg1;
    }

    /** S1(LC0/e;)Lk/b; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).e;
        return arg1;
    }

    /** T1(LC0/e;)Lp2/e; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).h;
        return arg1;
    }

    /** U1(LC0/e;)Landroid/content/Context; */
    public static Object U1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).c;
        return arg1;
    }

    /** V1()LF2/n; */
    public static Object V1() throws Throwable {
        Object o0 = null;
        o0 = api.C0.e.p;
        return o0;
    }

    /** W1(LC0/e;)Lm2/a; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).n;
        return arg1;
    }

    /** X1(LC0/e;)Lt1/J; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.C0.e) arg1).d;
        return arg1;
    }

    /** Y1(LC0/e;Lh/d$e;)V */
    public static void Y1(Object arg1, Object arg2) throws Throwable {
        ((api.C0.e) arg1).p2(arg2);
        return;
    }

    /** Z1(LC0/e;Ljava/lang/String;)Z */
    public static int Z1(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.e) arg1).r2(arg2);
        return iA0;
    }

    /** a2(LC0/e;Lkotlin/jvm/functions/Function1;)V */
    public static void a2(Object arg1, Object arg2) throws Throwable {
        ((api.C0.e) arg1).z2(arg2);
        return;
    }

    /** c2(Z)Z */
    public static int c2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C0.e) self).s();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.C0.e) self).s1(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** p2(Lh/d$e;)V */
    public static void p2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.e) self).k;
        o1 = api.C0.e$h.$allocate();
        ((api.C0.e$h) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** z0(LC0/e;Z)Z */
    public static int z0(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.e) arg1).c2(arg2);
        return iA0;
    }

    /** E0()LC0/c; */
    public static Object E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).o2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = ((api.C0.e) self).m2(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** J1()V */
    public static void J1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).j;
        ((api.C0.b) o0).d();
        return;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).e2();
        return o0;
    }

    /** b(Z)LC0/d$b; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).E0();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.C0.d$b$a.$allocate();
                    ((api.C0.d$b$a) o2).$init(o0);
                    i0 = ((api.C0.e) self).s();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    o1 = o2;
                case 4:
                    oA1 = ((api.C0.e) self).j2();
                    o0 = api.C0.d$b.$allocate();
                    ((api.C0.d$b) o0).$init(o1, oA1);
                    return o0;
            }
        }
    }

    /** b2(LC0/c;Z)Ljava/util/List; */
    public static Object b2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).l2();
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
                    o3 = bridge.Runtime.cast(o3, api.C0.c.class);
                    o3 = ((api.C0.c) o3).e();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 7; continue;
                case 6:
                    i3 = i2;
                case 7:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.C0.c.class);
                    o5 = ((api.C0.c) o5).e();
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
                    o0 = bridge.Runtime.cast(o0, api.C0.c.class);
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.C0.c) o0).e();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                case 17:
                    i2 = i2 + 1;
                    o0 = api.java.lang.Integer.valueOf(i2);
                    ((api.C0.c) arg1).i(o0);
                    if (arg2 != 0) { block = 19; continue; }
                case 18:
                    oA2 = ((api.C0.e) self).o2();
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    oA2 = ((api.C0.c) arg1).e();
                    ((api.C0.e) self).x2(oA2);
                case 20:
                    oA2 = ((api.C0.e) self).l2();
                    arg1 = api.n6.q.I0(oA2, arg1);
                    return arg1;
            }
        }
    }

    /** d2(Ljava/lang/String;)Z */
    public static int d2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.C0.e) self).n2(arg1);
                    o0 = ((api.C0.e) self).g2(o3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.c) o0).e();
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.C0.e) self).f2(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.C0.c) arg1).e();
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
                    o7 = api.C0.c.$allocate();
                    o2 = ((api.C0.c$a) o3).h();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o7;
                    ((api.C0.c) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.C0.e) self).u2(o7, iA1);
                    return iA1;
                case 9:
                    ((api.C0.e) self).x2(o0);
                    return iA1;
            }
        }
    }

    /** e2()LX/a; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        o6 = api.X.a.$allocate();
        i0 = ((api.C0.e) self).s();
        o1 = api.java.lang.Boolean.valueOf(i0);
        o2 = ((api.C0.e) self).l2();
        o3 = ((api.C0.e) self).o2();
        i0 = ((api.C0.e) self).h2();
        o4 = api.java.lang.Boolean.valueOf(i0);
        o5 = ((api.C0.e) self).q2();
        o0 = o6;
        ((api.X.a) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** f2(Ljava/lang/String;)LC0/c; */
    public static Object f2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).l2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.c.class);
                    o2 = ((api.C0.c) o2).f();
                    i2 = api.kotlin.jvm.internal.p.a(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C0.c.class);
                    return o1;
            }
        }
    }

    /** g2(LC0/c$a;)LC0/c; */
    public static Object g2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).l2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.c.class);
                    o2 = ((api.C0.c) o2).h();
                    i2 = api.kotlin.jvm.internal.p.a(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C0.c.class);
                    return o1;
            }
        }
    }

    /** h2()Z */
    public static int h2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).d;
                    o0 = ((api.t1.J) o0).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C0.e) self).i2();
                    i0 = ((api.C0.e$d) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** i2()LC0/e$d; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).m;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C0.e$d.class);
        return o0;
    }

    /** j2()Ljava/util/Map; */
    public static Object j2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.e) self).k;
        o1 = api.C0.e$i.$allocate();
        ((api.C0.e$i) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        o0 = ((api.p2.r) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** k2()Ljava/util/List; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).d;
                    o0 = ((api.t1.J) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** l2()Ljava/util/List; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).d;
                    o0 = ((api.t1.J) o0).g();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.e) self).i2();
                    o0 = ((api.C0.e$d) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** m2(I)LC0/c; */
    public static Object m2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).l2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.c.class);
                    o2 = ((api.C0.c) o2).e();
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
                    o1 = bridge.Runtime.cast(o1, api.C0.c.class);
                    return o1;
            }
        }
    }

    /** n2(Ljava/lang/String;)LC0/c$a; */
    public static Object n2(Object self, Object arg1) throws Throwable {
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
                    o5 = ((api.C0.e) self).y2(o0);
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
                    o0 = api.V7.o.m(o0);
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
                    o0 = api.V7.o.b1(o0);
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
                    o0 = api.V7.o.b1(o0);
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
                    arg1 = api.V7.o.b1(arg1);
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    i11 = iA1;
                    block = 25; continue;
                case 24:
                    i11 = i1;
                case 25:
                    arg1 = api.C0.c$a.$allocate();
                    i12 = 32;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg1;
                    ((api.C0.c$a) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    return arg1;
                case 26:
                    return o1;
            }
        }
    }

    /** o2()Ljava/lang/Integer; */
    public static Object o2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).d;
        o0 = ((api.t1.J) o0).h();
        return o0;
    }

    /** q2()Ljava/util/List; */
    public static Object q2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.e) self).k;
        o1 = api.C0.e$j.$allocate();
        ((api.C0.e$j) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        o0 = ((api.p2.r) o0).c();
        o0 = bridge.Runtime.cast(o0, api.y4.b.class);
        o0 = ((api.y4.b) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** r2(Ljava/lang/String;)Z */
    public static int r2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).n2(arg1);
                    o0 = ((api.C0.e) self).g2(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.C0.c) o0).e();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 8; continue;
                case 3:
                    arg1 = ((api.C0.e) self).f2(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.C0.c) arg1).e();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 8:
                    ((api.C0.e) self).s2(iA1);
                    iA1 = 1;
                    return iA1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).d;
                    o0 = ((api.t1.J) o0).s();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C0.e) self).i2();
                    i0 = ((api.C0.e$d) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** s1(Z)V */
    public static void s1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.C0.e) self).d;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.J) o0).e(oA1);
        return;
    }

    /** s2(I)I */
    public static int s2(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).m2(arg1);
                    i1 = -1;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o2 = ((api.C0.e) self).o2();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != arg1) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.C0.e) self).x2(o2);
                case 5:
                    o2 = ((api.C0.e) self).l2();
                    o2 = ((api.java.util.List) o2).iterator();
                    i3 = 0;
                    o3 = null;
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.C0.c.class);
                    o4 = ((api.C0.c) o4).e();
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
                    oA1 = ((api.C0.e) self).l2();
                    oA1 = api.n6.q.E0(oA1, o0);
                    ((api.C0.e) self).w2(oA1);
                case 13:
                    return i1;
            }
        }
    }

    /** t2(LC0/c;)Ljava/util/List; */
    public static Object t2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).l2();
                    o0 = api.n6.q.b1(o0);
                    o1 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C0.c.class);
                    o3 = ((api.C0.c) o3).e();
                    o4 = ((api.C0.c) arg1).e();
                    i3 = api.kotlin.jvm.internal.p.a(o3, o4);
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

    /** u2(LC0/c;Z)V */
    public static void u2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.C0.e) self).t2(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.e) self).b2(arg1, arg2);
                case 2:
                    ((api.C0.e) self).w2(o0);
                    return;
            }
        }
    }

    /** v2(Ljava/util/List;)V */
    public static void v2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.C0.e) self).d;
        ((api.t1.J) o0).d(arg1);
        return;
    }

    /** w2(Ljava/util/List;)V */
    public static void w2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.C0.e) self).d;
        ((api.t1.J) o0).c(arg1);
        return;
    }

    /** x2(Ljava/lang/Integer;)V */
    public static void x2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).d;
        ((api.t1.J) o0).f(arg1);
        return;
    }

    /** y2(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object y2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.e) self).g;
                    o0 = ((api.B4.f) o0).a();
                    o0 = ((api.B4.e) o0).b();
                    o0 = ((api.B4.c) o0).a();
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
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

    /** z2(Lkotlin/jvm/functions/Function1;)V */
    public static void z2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.e) self).k2();
        o0 = api.n6.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.C0.e) self).v2(o0);
        return;
    }
}
