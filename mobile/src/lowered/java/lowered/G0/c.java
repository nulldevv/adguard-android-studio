package lowered.G0;

/** G0.c */
public final class c {
    /** LG0/c$a; */
    public static Object r;
    /** LC3/a; */
    public static Object s;
    /** LC2/c; */
    public Object l;
    /** Lm3/e; */
    public Object m;
    /** Lm3/N; */
    public Object n;
    public String o;
    public String p;
    /** LS4/g; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.G0.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G0.c$a) o0).$init(o1);
        api.G0.c.r = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.G0.c.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.G0.c.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LC2/c;Lm3/e;Lx5/u;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localeSwitchAssistant";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.S4.b) self).$init(arg1, arg4, arg5);
        ((api.G0.c) self).l = arg2;
        ((api.G0.c) self).m = arg3;
        ((api.G0.c) self).n = arg5;
        arg1 = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        ((api.G0.c) self).o = arg1;
        arg1 = "notification_id_extra";
        ((api.G0.c) self).p = arg1;
        arg1 = api.S4.g.$allocate();
        arg2 = api.G0.a.values();
        arg2 = bridge.Runtime.cast(arg2, api.S4.c[].class);
        ((api.S4.g) arg1).$init(arg2);
        ((api.G0.c) self).q = arg1;
        ((api.S4.b) self).t();
        return;
    }

    /** B(LG0/c;Lt7/a;)Ljava/lang/Object; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.S4.b) arg1).j(arg2);
        return arg1;
    }

    /** C()LC3/a; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.G0.c.s;
        return o0;
    }

    /** D(LG0/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.S4.b) arg1).p();
        return arg1;
    }

    /** E(LG0/c;Le4/b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.G0.c) arg1).J(arg2);
        return;
    }

    /** F(LG0/c;Lu1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.G0.c) arg1).K(arg2);
        return;
    }

    /** G(LG0/c;LC3/n;Lt7/a;Lt7/a;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G0.c) arg1).M(arg2, arg3, arg4);
        return;
    }

    /** P(LG0/c;IZILjava/lang/Object;)V */
    public static void P(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.G0.c) arg1).N(arg2, arg3);
                    return;
            }
        }
    }

    /** Q(LG0/c;Ljava/lang/CharSequence;ZILjava/lang/Object;)V */
    public static void Q(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.G0.c) arg1).O(arg2, arg3);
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
                    o0 = new api.S4.e[i0];
                    o1 = api.G0.c$d.b;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.G0.c$e.b;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.G0.c$c.b;
                    i2 = 2;
                    ((Object[]) o0)[i2] = o1;
                    o0 = api.f7.V.i(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.S4.e.class);
                    ((api.S4.b) self).k(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.S4.b) self).s();
        i0 = ((api.androidx.core.app.NotificationManagerCompat) o0).areNotificationsEnabled();
        return i0;
    }

    /** J(Le4/b;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e4.b) arg1).a();
                    o0 = api.z1.p.LanguageCode;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.G0.c) self).l;
                    o0 = ((api.S4.b) self).p();
                    arg1 = ((api.C2.c) arg1).i(o0);
                    ((api.S4.b) self).y(arg1);
                    ((api.S4.b) self).w();
                case 2:
                    return;
            }
        }
    }

    /** K(Lu1/f$b;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.G0.c) self).l;
        o0 = ((api.S4.b) self).p();
        arg1 = ((api.C2.c) arg1).i(o0);
        ((api.S4.b) self).y(arg1);
        ((api.S4.b) self).w();
        return;
    }

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S4.b) self).s();
                    o1 = api.G0.a.Protection;
                    o1 = ((api.G0.a) o1).getId();
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) o0).getNotificationChannel(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.app.NotificationChannel) o0).getImportance();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** M(LC3/n;Lt7/a;Lt7/a;)V */
    public static void M(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.c) self).n;
        o0 = ((api.m3.N) o0).a();
        o1 = api.G0.c$f.$allocate();
        ((api.G0.c$f) o1).$init(arg1, arg2, arg3);
        api.m3.M.a(o0, o1);
        return;
    }

    /** N(IZ)V */
    public static void N(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.c) self).n;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.G0.c$g.$allocate();
        ((api.G0.c$g) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** O(Ljava/lang/CharSequence;Z)V */
    public static void O(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.G0.c) self).n;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.G0.c$h.$allocate();
        ((api.G0.c$h) o1).$init(self, arg2, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(LJ4/a;LS4/c;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = ((api.J4.a) arg1).m();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = api.G0.a.Firewall;
                    if (arg2 != o0) { block = 3; continue; }
                case 2:
                    i0 = api.e.e.B;
                    block = 6; continue;
                case 3:
                    o0 = api.G0.a.AppConflict;
                    if (arg2 != o0) { block = 5; continue; }
                case 4:
                    i0 = api.e.e.E;
                    block = 6; continue;
                case 5:
                    i0 = api.e.e.z;
                case 6:
                    ((api.J4.a) arg1).w(i0);
                case 7:
                    o0 = ((api.J4.a) arg1).h();
                    o0 = ((api.C5.b) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 8:
                    o0 = api.G0.a.AppConflict;
                    if (arg2 != o0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.J4.a) arg1).h();
                    iA2 = api.e.b.x;
                    ((api.i5.a) arg1).g(iA2);
                    block = 12; continue;
                case 10:
                    arg2 = api.k3.a.a;
                    iA2 = ((api.k3.a) arg2).h();
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.J4.a) arg1).h();
                    iA2 = api.e.b.A;
                    ((api.i5.a) arg1).g(iA2);
                case 12:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.G0.c) self).l;
        o1 = ((api.S4.b) self).p();
        o0 = ((api.C2.c) o0).i(o1);
        ((api.S4.b) self).y(o0);
        o0 = ((api.G0.c) self).q;
        o1 = ((api.S4.b) self).s();
        ((api.S4.g) o0).b(o1);
        o0 = ((api.G0.c) self).q;
        o1 = ((api.S4.b) self).p();
        o2 = ((api.S4.b) self).s();
        ((api.S4.g) o0).a(o1, o2);
        return;
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.c) self).o;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.c) self).p;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.G0.c) self).m;
        o5 = api.G0.c$i.$allocate();
        ((api.G0.c$i) o5).$init(self);
        o1 = api.e4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o6 = ((api.G0.c) self).m;
        o11 = api.G0.c$j.$allocate();
        ((api.G0.c$j) o11).$init(self);
        o0 = api.u1.f$b.class;
        o7 = api.kotlin.jvm.internal.H.b(o0);
        i8 = 1;
        i9 = 0;
        o9 = null;
        i10 = 1;
        ((api.m3.e) o6).b(o7, i8, i9, i10, o11);
        o0 = api.G0.c.s;
        o1 = "Notification manager is initialized";
        ((api.C3.a) o0).info(o1);
        return;
    }
}
