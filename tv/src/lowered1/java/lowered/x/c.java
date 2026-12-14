package lowered.x;

/** x.c */
public final class c {
    /** Lx/c$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lt1/e; */
    public Object a;
    /** Ls1/h; */
    public Object b;
    /** LT2/a; */
    public Object c;
    /** La3/c; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x.c$a) o0).$init(o1);
        api.x.c.e = o0;
        o0 = api.F2.q.a;
        o1 = api.x.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.x.c.f = o0;
        return;
    }

    /** <init>(Lt1/e;Ls1/h;LT2/a;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.x.c) self).a = arg1;
        ((api.x.c) self).b = arg2;
        ((api.x.c) self).c = arg3;
        ((api.x.c) self).d = arg4;
        return;
    }

    /** a(LM2/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.x.c) self).d;
                    o1 = ((api.x.c) self).d(arg1);
                    o0 = ((api.a3.c) o0).c(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.x.c.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Couldn\'t serialize event: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).warn(arg1);
                    return;
                case 2:
                    arg1 = ((api.x.c) self).b;
                    o1 = ((api.x.c) self).a;
                    o1 = ((api.t1.e) o1).c();
                    o1 = api.A2.u.d(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.x.c) self).b;
                    o1 = ((api.s1.h) o1).p();
                case 4:
                    arg1 = ((api.s1.h) arg1).f(o1);
                    o1 = ((api.x.c) self).c;
                    o2 = api.x.c$b.$allocate();
                    ((api.x.c$b) o2).$init(o0);
                    arg1 = ((api.T2.a) o1).b(arg1, o2);
                    o0 = api.x.c.f;
                    api.A2.l.a(arg1, o0);
                    return;
            }
        }
    }

    /** b(LM2/c;Ljava/util/Map;)LN2/i; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "tests";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.x.c) self).b;
                    o1 = ((api.x.c) self).a;
                    o1 = ((api.t1.e) o1).c();
                    o1 = api.A2.u.d(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.x.c) self).b;
                    o1 = ((api.s1.h) o1).p();
                case 2:
                    o0 = ((api.s1.h) o0).d(o1);
                    o8 = api.y.h.$allocate();
                    o2 = ((api.M2.c) arg1).e();
                    o3 = ((api.M2.c) arg1).a();
                    o4 = ((api.M2.c) arg1).g();
                    o1 = ((api.M2.c) arg1).f();
                    o5 = ((api.x.c) self).f(o1);
                    arg1 = ((api.M2.c) arg1).d();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.x.c) self).e(arg1);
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
                    ((api.y.h) o1).$init(o2, o3, o4, o5, o6, o7);
                    arg1 = ((api.x.c) self).d;
                    arg1 = ((api.a3.c) arg1).c(o8);
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    arg2 = ((api.x.c) self).c;
                    o1 = api.x.c$d.$allocate();
                    ((api.x.c$d) o1).$init(arg1);
                    arg1 = ((api.T2.a) arg2).b(o0, o1);
                    arg2 = api.x.c.f;
                    api.A2.l.a(arg1, arg2);
                    arg1 = ((api.T2.l) arg1).a();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    arg2 = ((api.x.c) self).d;
                    o0 = api.x.c$c.e;
                    arg2 = ((api.a3.c) arg2).b(arg1, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.y.i.class);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.y.i) arg2).a();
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

    /** c(LM2/b;)Ly/a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.y.a.$allocate();
        o1 = ((api.M2.b) arg1).a();
        arg1 = ((api.M2.b) arg1).b();
        ((api.y.a) o0).$init(o1, arg1);
        return o0;
    }

    /** d(LM2/c;)Ly/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.y.b.$allocate();
                    o1 = ((api.M2.c) arg1).e();
                    o2 = ((api.M2.c) arg1).a();
                    o3 = ((api.M2.c) arg1).g();
                    o0 = ((api.M2.c) arg1).f();
                    o4 = ((api.x.c) self).f(o0);
                    ((api.M2.c) arg1).c();
                    o0 = ((api.M2.c) arg1).b();
                    i5 = 0;
                    o5 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.x.c) self).c(o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = o5;
                case 3:
                    arg1 = ((api.M2.c) arg1).d();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.x.c) self).e(arg1);
                    o7 = arg1;
                    block = 6; continue;
                case 5:
                    o7 = o5;
                case 6:
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    ((api.y.b) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** e(LM2/d;)Ly/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.y.c.$allocate();
                    o1 = ((api.M2.d) arg1).a();
                    o2 = ((api.M2.d) arg1).h();
                    o0 = ((api.M2.d) arg1).e();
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
                    api.kotlin.jvm.internal.p.e(o0, o4);
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o5 = o3;
                case 4:
                    o0 = ((api.M2.d) arg1).g();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o6);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                    o6 = o0;
                    block = 8; continue;
                case 7:
                    o6 = o3;
                case 8:
                    o0 = ((api.M2.d) arg1).i();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o7 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o7);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                    o7 = o0;
                    block = 12; continue;
                case 11:
                    o7 = o3;
                case 12:
                    o0 = ((api.M2.d) arg1).f();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o3 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o3);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                    o8 = o0;
                    block = 16; continue;
                case 15:
                    o8 = o3;
                case 16:
                    o9 = ((api.M2.d) arg1).b();
                    o11 = ((api.M2.d) arg1).c();
                    arg1 = ((api.M2.d) arg1).d();
                    o0 = o10;
                    o3 = o5;
                    o4 = o6;
                    o5 = o7;
                    o6 = o8;
                    o7 = o9;
                    o8 = o11;
                    o9 = arg1;
                    ((api.y.c) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    return o10;
            }
        }
    }

    /** f(LM2/n;)Ly/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y.e.$allocate();
                    o1 = ((api.M2.n) arg1).a();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.x.c) self).g(o1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.M2.n) arg1).b();
                    arg1 = ((api.x.c) self).h(arg1);
                    ((api.y.e) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** g(LM2/o;)Ly/f; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.y.f.$allocate();
        o1 = ((api.M2.o) arg1).a();
        arg1 = ((api.M2.o) arg1).b();
        ((api.y.f) o0).$init(o1, arg1);
        return o0;
    }

    /** h(LM2/p;)Ly/g; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.y.g.$allocate();
        o1 = ((api.M2.p) arg1).a();
        o2 = ((api.M2.p) arg1).b();
        arg1 = ((api.M2.p) arg1).c();
        ((api.y.g) o0).$init(o1, o2, arg1);
        return o0;
    }
}
