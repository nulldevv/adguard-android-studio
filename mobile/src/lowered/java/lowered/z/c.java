package lowered.z;

/** z.c */
public final class c {
    /** Lz/c$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** LE1/e; */
    public Object a;
    /** LD1/h; */
    public Object b;
    /** LQ3/a; */
    public Object c;
    /** LX3/c; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z.c$a) o0).$init(o1);
        api.z.c.e = o0;
        o0 = api.C3.q.a;
        o1 = api.z.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.z.c.f = o0;
        return;
    }

    /** <init>(LE1/e;LD1/h;LQ3/a;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z.c) self).a = arg1;
        ((api.z.c) self).b = arg2;
        ((api.z.c) self).c = arg3;
        ((api.z.c) self).d = arg4;
        return;
    }

    /** a(LJ3/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.z.c) self).d;
                    o1 = ((api.z.c) self).d(arg1);
                    o0 = ((api.X3.c) o0).c(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.z.c.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Couldn\'t serialize event: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).warn(arg1);
                    return;
                case 2:
                    arg1 = ((api.z.c) self).b;
                    o1 = ((api.z.c) self).a;
                    o1 = ((api.E1.e) o1).c();
                    o1 = api.x3.v.d(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.z.c) self).b;
                    o1 = ((api.D1.h) o1).B();
                case 4:
                    arg1 = ((api.D1.h) arg1).l(o1);
                    o1 = ((api.z.c) self).c;
                    o2 = api.z.c$b.$allocate();
                    ((api.z.c$b) o2).$init(o0);
                    arg1 = ((api.Q3.a) o1).b(arg1, o2);
                    o0 = api.z.c.f;
                    api.x3.l.a(arg1, o0);
                    return;
            }
        }
    }

    /** b(LJ3/c;Ljava/util/Map;)LK3/i; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "tests";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.z.c) self).b;
                    o1 = ((api.z.c) self).a;
                    o1 = ((api.E1.e) o1).c();
                    o1 = api.x3.v.d(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z.c) self).b;
                    o1 = ((api.D1.h) o1).B();
                case 2:
                    o0 = ((api.D1.h) o0).j(o1);
                    o8 = api.A.h.$allocate();
                    o2 = ((api.J3.c) arg1).e();
                    o3 = ((api.J3.c) arg1).a();
                    o4 = ((api.J3.c) arg1).g();
                    o1 = ((api.J3.c) arg1).f();
                    o5 = ((api.z.c) self).g(o1);
                    arg1 = ((api.J3.c) arg1).d();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.z.c) self).e(arg1);
                case 4:
                    o6 = arg1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 4; continue;
                case 6:
                    o1 = o8;
                    o7 = arg2;
                    ((api.A.h) o1).$init(o2, o3, o4, o5, o6, o7);
                    arg1 = ((api.z.c) self).d;
                    arg1 = ((api.X3.c) arg1).c(o8);
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    arg2 = ((api.z.c) self).c;
                    o1 = api.z.c$d.$allocate();
                    ((api.z.c$d) o1).$init(arg1);
                    arg1 = ((api.Q3.a) arg2).b(o0, o1);
                    arg2 = api.z.c.f;
                    api.x3.l.a(arg1, arg2);
                    arg1 = ((api.Q3.l) arg1).a();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    arg2 = ((api.z.c) self).d;
                    o0 = api.z.c$c.e;
                    arg2 = ((api.X3.c) arg2).a(arg1, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.A.i.class);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.A.i) arg2).a();
                    return arg1;
                case 10:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to deserialize session start response: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Couldn\'t get response for session start request";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Failed to serialize session start request";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LJ3/b;)LA/a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.a.$allocate();
        o1 = ((api.J3.b) arg1).a();
        arg1 = ((api.J3.b) arg1).b();
        ((api.A.a) o0).$init(o1, arg1);
        return o0;
    }

    /** d(LJ3/c;)LA/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.A.b.$allocate();
                    o1 = ((api.J3.c) arg1).e();
                    o2 = ((api.J3.c) arg1).a();
                    o3 = ((api.J3.c) arg1).g();
                    o0 = ((api.J3.c) arg1).f();
                    o4 = ((api.z.c) self).g(o0);
                    o0 = ((api.J3.c) arg1).c();
                    i5 = 0;
                    o5 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.z.c) self).f(o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = o5;
                case 3:
                    o0 = ((api.J3.c) arg1).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.z.c) self).c(o0);
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = o5;
                case 6:
                    arg1 = ((api.J3.c) arg1).d();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.z.c) self).e(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = o5;
                case 9:
                    o0 = o8;
                    o5 = o6;
                    o6 = o7;
                    o7 = arg1;
                    ((api.A.b) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** e(LJ3/d;)LA/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.A.c.$allocate();
                    o1 = ((api.J3.d) arg1).a();
                    o2 = ((api.J3.d) arg1).h();
                    o0 = ((api.J3.d) arg1).e();
                    i3 = 0;
                    o3 = null;
                    o4 = "toUpperCase(...)";
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o5 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o5);
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o5 = o3;
                case 4:
                    o0 = ((api.J3.d) arg1).g();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o6);
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    o6 = o0;
                    block = 8; continue;
                case 7:
                    o6 = o3;
                case 8:
                    o0 = ((api.J3.d) arg1).i();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o7 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o7);
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    o7 = o0;
                    block = 12; continue;
                case 11:
                    o7 = o3;
                case 12:
                    o0 = ((api.J3.d) arg1).f();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o3 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o3);
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    o8 = o0;
                    block = 16; continue;
                case 15:
                    o8 = o3;
                case 16:
                    o9 = ((api.J3.d) arg1).b();
                    o11 = ((api.J3.d) arg1).c();
                    arg1 = ((api.J3.d) arg1).d();
                    o0 = o10;
                    o3 = o5;
                    o4 = o6;
                    o5 = o7;
                    o6 = o8;
                    o7 = o9;
                    o8 = o11;
                    o9 = arg1;
                    ((api.A.c) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    return o10;
            }
        }
    }

    /** f(LJ3/h;)LA/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.d.$allocate();
        o1 = ((api.J3.h) arg1).a();
        arg1 = ((api.J3.h) arg1).b();
        ((api.A.d) o0).$init(o1, arg1);
        return o0;
    }

    /** g(LJ3/o;)LA/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.e.$allocate();
                    o1 = ((api.J3.o) arg1).a();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z.c) self).h(o1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.J3.o) arg1).b();
                    arg1 = ((api.z.c) self).i(arg1);
                    ((api.A.e) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** h(LJ3/p;)LA/f; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.f.$allocate();
        o1 = ((api.J3.p) arg1).a();
        arg1 = ((api.J3.p) arg1).b();
        ((api.A.f) o0).$init(o1, arg1);
        return o0;
    }

    /** i(LJ3/q;)LA/g; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.A.g.$allocate();
        o1 = ((api.J3.q) arg1).a();
        o2 = ((api.J3.q) arg1).b();
        arg1 = ((api.J3.q) arg1).c();
        ((api.A.g) o0).$init(o1, o2, arg1);
        return o0;
    }
}
