package lowered.m;

/** m.c */
public final class c {
    /** Lm/c$b; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object c;
    /** LG0/c; */
    public Object d;
    /** LE1/a; */
    public Object e;
    /** Lm/c$a; */
    public Object f;
    /** Lm3/L; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m.c$b) o0).$init(o1);
        api.m.c.i = o0;
        o0 = api.C3.q.a;
        o1 = api.m.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.m.c.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LG0/c;LE1/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m.c) self).c = arg1;
        ((api.m.c) self).d = arg2;
        ((api.m.c) self).e = arg3;
        arg1 = api.m.c$a.$allocate();
        ((api.m.c$a) arg1).$init();
        ((api.m.c) self).f = arg1;
        arg1 = "automation-manager";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.m.c) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.m.c) self).h = arg1;
        return;
    }

    /** D(Lm/c;)Landroid/content/Context; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.m.c) arg1).c;
        return arg1;
    }

    /** R0()LC3/n; */
    public static Object R0() throws Throwable {
        Object o0 = null;
        o0 = api.m.c.j;
        return o0;
    }

    /** U0(Lm/c;)LG0/c; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.m.c) arg1).d;
        return arg1;
    }

    /** z(Lm/c;)Ljava/util/HashMap; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.m.c) arg1).h;
        return arg1;
    }

    /** F9()V */
    public static void F9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.m.c) self).e;
        i1 = 0;
        o1 = null;
        ((api.E1.a) o0).O2(o1);
        return;
    }

    /** G8(Z)V */
    public static void G8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.m.c) self).e;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.a) o0).O2(oA1);
        return;
    }

    /** J()Ljava/lang/String; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m.c) self).e;
                    o0 = ((api.E1.a) o0).J();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.m.c) self).f;
                    o0 = ((api.m.c$a) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 4; continue;
                case 3:
                    o0 = api.Y2.g.a;
                    o0 = ((api.Y2.g) o0).a();
                    o1 = ((api.m.c) self).e;
                    ((api.E1.a) o1).w(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** K1(LR/a;)V */
    public static void K1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.R.a) arg1).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.m.c) self).N2();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.m.c) self).G8(i0);
                case 3:
                    arg1 = ((api.R.a) arg1).c();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.m.c) self).J();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.m.c) self).w(arg1);
                case 6:
                    return;
            }
        }
    }

    /** K9(Ljava/lang/String;Lm/a;)V */
    public static void K9(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "moduleAction";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.m.c) self).g;
        o1 = api.m.c$d.$allocate();
        ((api.m.c$d) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** N2()Z */
    public static int N2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m.c) self).e;
                    o0 = ((api.E1.a) o0).N2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.m.c) self).f;
                    i0 = ((api.m.c$a) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** Z3(Ljava/lang/String;Ljava/lang/String;ZLn/b;)V */
    public static void Z3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0;
        o0 = "action";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "password";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.m.c) self).g;
        o7 = api.m.c$c.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg2;
        i4 = arg3;
        o5 = arg1;
        o6 = arg4;
        ((api.m.c$c) o1).$init(o2, o3, i4, o5, o6);
        ((api.m3.P) o0).d(o7);
        return;
    }

    /** b9()V */
    public static void b9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.m.c) self).e;
        i1 = 0;
        o1 = null;
        ((api.E1.a) o0).w(o1);
        return;
    }

    /** c2()LR/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.R.a.$allocate();
        i1 = ((api.m.c) self).N2();
        o1 = api.java.lang.Boolean.valueOf(i1);
        o2 = ((api.m.c) self).J();
        ((api.R.a) o0).$init(o1, o2);
        return o0;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R.a.class);
        ((api.m.c) self).K1(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m.c) self).c2();
        return o0;
    }

    /** w(Ljava/lang/String;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.m.c) self).e;
        ((api.E1.a) o0).w(arg1);
        return;
    }
}
