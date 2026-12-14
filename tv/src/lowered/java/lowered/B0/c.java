package lowered.B0;

/** B0.c */
public final class c {
    /** LB0/c$a; */
    public static Object r;
    /** LF2/a; */
    public static Object s;
    /** LR1/b; */
    public Object l;
    /** Lp2/e; */
    public Object m;
    /** Lp2/M; */
    public Object n;
    public String o;
    public String p;
    /** LP3/g; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.B0.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B0.c$a) o0).$init(o1);
        api.B0.c.r = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.B0.c.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.B0.c.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LR1/b;Lp2/e;Lt4/t;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "localeSwitchAssistant";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.P3.b) self).$init(arg1, arg4, arg5);
        ((api.B0.c) self).l = arg2;
        ((api.B0.c) self).m = arg3;
        ((api.B0.c) self).n = arg5;
        arg1 = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        ((api.B0.c) self).o = arg1;
        arg1 = "notification_id_extra";
        ((api.B0.c) self).p = arg1;
        arg1 = api.P3.g.$allocate();
        arg2 = api.B0.a.values();
        arg2 = bridge.Runtime.cast(arg2, api.P3.c[].class);
        ((api.P3.g) arg1).$init(arg2);
        ((api.B0.c) self).q = arg1;
        ((api.P3.b) self).t();
        return;
    }

    /** B(LB0/c;LB6/a;)Ljava/lang/Object; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.P3.b) arg1).j(arg2);
        return arg1;
    }

    /** C()LF2/a; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.B0.c.s;
        return o0;
    }

    /** D(LB0/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.P3.b) arg1).p();
        return arg1;
    }

    /** E(LB0/c;Lh3/b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.B0.c) arg1).I(arg2);
        return;
    }

    /** F(LB0/c;Ll1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.B0.c) arg1).J(arg2);
        return;
    }

    /** G(LB0/c;LF2/n;LB6/a;LB6/a;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.B0.c) arg1).K(arg2, arg3, arg4);
        return;
    }

    /** N(LB0/c;IZILjava/lang/Object;)V */
    public static void N(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.B0.c) arg1).L(arg2, arg3);
                    return;
            }
        }
    }

    /** O(LB0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V */
    public static void O(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.B0.c) arg1).M(arg2, arg3);
                    return;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.P3.e[i0];
                    o1 = api.B0.c$d.b;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.B0.c$e.b;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.B0.c$c.b;
                    i2 = 2;
                    ((Object[]) o0)[i2] = o1;
                    o0 = api.n6.V.i(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.P3.e.class);
                    ((api.P3.b) self).k(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** I(Lh3/b;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h3.b) arg1).a();
                    o0 = api.o1.p.LanguageCode;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B0.c) self).l;
                    o0 = ((api.P3.b) self).p();
                    arg1 = ((api.R1.b) arg1).g(o0);
                    ((api.P3.b) self).y(arg1);
                    ((api.P3.b) self).w();
                case 2:
                    return;
            }
        }
    }

    /** J(Ll1/f$b;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.B0.c) self).l;
        o0 = ((api.P3.b) self).p();
        arg1 = ((api.R1.b) arg1).g(o0);
        ((api.P3.b) self).y(arg1);
        ((api.P3.b) self).w();
        return;
    }

    /** K(LF2/n;LB6/a;LB6/a;)V */
    public static void K(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.c) self).n;
        o0 = ((api.p2.M) o0).a();
        o1 = api.B0.c$f.$allocate();
        ((api.B0.c$f) o1).$init(arg1, arg2, arg3);
        api.p2.L.a(o0, o1);
        return;
    }

    /** L(IZ)V */
    public static void L(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.c) self).n;
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.B0.c$g.$allocate();
        ((api.B0.c$g) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** M(Ljava/lang/CharSequence;Z)V */
    public static void M(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.B0.c) self).n;
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.B0.c$h.$allocate();
        ((api.B0.c$h) o1).$init(self, arg2, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** h(LJ3/a;LP3/c;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.J3.a) arg1).m();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = api.B0.a.Firewall;
                    if (arg2 != o0) { block = 3; continue; }
                case 2:
                    i0 = api.e.d.d;
                    block = 6; continue;
                case 3:
                    o0 = api.B0.a.AppConflict;
                    if (arg2 != o0) { block = 5; continue; }
                case 4:
                    i0 = api.e.d.g;
                    block = 6; continue;
                case 5:
                    i0 = api.e.d.b;
                case 6:
                    ((api.J3.a) arg1).w(i0);
                case 7:
                    o0 = ((api.J3.a) arg1).h();
                    o0 = ((api.y4.b) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 8:
                    o0 = api.B0.a.AppConflict;
                    if (arg2 != o0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.J3.a) arg1).h();
                    iA2 = api.e.b.f;
                    ((api.e4.a) arg1).f(iA2);
                    block = 12; continue;
                case 10:
                    arg2 = api.n2.a.a;
                    iA2 = ((api.n2.a) arg2).h();
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.J3.a) arg1).h();
                    iA2 = api.e.b.g;
                    ((api.e4.a) arg1).f(iA2);
                case 12:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.B0.c) self).l;
        o1 = ((api.P3.b) self).p();
        o0 = ((api.R1.b) o0).g(o1);
        ((api.P3.b) self).y(o0);
        o0 = ((api.B0.c) self).q;
        o1 = ((api.P3.b) self).s();
        ((api.P3.g) o0).b(o1);
        o0 = ((api.B0.c) self).q;
        o1 = ((api.P3.b) self).p();
        o2 = ((api.P3.b) self).s();
        ((api.P3.g) o0).a(o1, o2);
        return;
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.c) self).o;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.c) self).p;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.B0.c) self).m;
        o5 = api.B0.c$i.$allocate();
        ((api.B0.c$i) o5).$init(self);
        o1 = api.h3.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        o6 = ((api.B0.c) self).m;
        o11 = api.B0.c$j.$allocate();
        ((api.B0.c$j) o11).$init(self);
        o0 = api.l1.f$b.class;
        o7 = api.kotlin.jvm.internal.G.b(o0);
        i8 = 1;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.p2.e) o6).c(o7, i8, i9, i10, o11);
        o0 = api.B0.c.s;
        o1 = "Notification manager is initialized";
        ((api.F2.a) o0).info(o1);
        return;
    }
}
