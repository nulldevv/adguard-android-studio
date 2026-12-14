package lowered.k;

/** k.c */
public final class c {
    /** Lk/c$b; */
    public static Object i;
    /** LF2/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object c;
    /** LB0/c; */
    public Object d;
    /** Lt1/a; */
    public Object e;
    /** Lk/c$a; */
    public Object f;
    /** Lp2/K; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k.c$b) o0).$init(o1);
        api.k.c.i = o0;
        o0 = api.F2.q.a;
        o1 = api.k.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.k.c.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LB0/c;Lt1/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k.c) self).c = arg1;
        ((api.k.c) self).d = arg2;
        ((api.k.c) self).e = arg3;
        arg1 = api.k.c$a.$allocate();
        ((api.k.c$a) arg1).$init();
        ((api.k.c) self).f = arg1;
        arg1 = "automation-manager";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.k.c) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.k.c) self).h = arg1;
        return;
    }

    /** O0(Lk/c;)Landroid/content/Context; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.k.c) arg1).c;
        return arg1;
    }

    /** R1()LF2/n; */
    public static Object R1() throws Throwable {
        Object o0 = null;
        o0 = api.k.c.j;
        return o0;
    }

    /** S1(Lk/c;)LB0/c; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.k.c) arg1).d;
        return arg1;
    }

    /** z0(Lk/c;)Ljava/util/HashMap; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.k.c) arg1).h;
        return arg1;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.c) self).T1();
        return o0;
    }

    /** T0(Ljava/lang/String;Lk/a;)V */
    public static void T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "moduleAction";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.k.c) self).g;
        o1 = api.k.c$d.$allocate();
        ((api.k.c$d) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** T1()LN/a; */
    public static Object T1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N.a.$allocate();
        i1 = ((api.k.c) self).U1();
        o1 = api.java.lang.Boolean.valueOf(i1);
        o2 = ((api.k.c) self).V1();
        ((api.N.a) o0).$init(o1, o2);
        return o0;
    }

    /** U1()Z */
    public static int U1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.c) self).e;
                    o0 = ((api.t1.a) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.k.c) self).f;
                    i0 = ((api.k.c$a) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** V1()Ljava/lang/String; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.c) self).e;
                    o0 = ((api.t1.a) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.k.c) self).f;
                    o0 = ((api.k.c$a) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 4; continue;
                case 3:
                    o0 = api.d2.g.a;
                    o0 = ((api.d2.g) o0).a();
                    o1 = ((api.k.c) self).e;
                    ((api.t1.a) o1).a(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** X0(Ljava/lang/String;Ljava/lang/String;ZLl/b;)V */
    public static void X0(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0;
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "password";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.k.c) self).g;
        o7 = api.k.c$c.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg2;
        i4 = arg3;
        o5 = arg1;
        o6 = arg4;
        ((api.k.c$c) o1).$init(o2, o3, i4, o5, o6);
        ((api.p2.O) o0).a(o7);
        return;
    }
}
