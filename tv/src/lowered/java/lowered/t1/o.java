package lowered.t1;

/** t1.o */
public final class o {
    /** Lt1/o$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** Lr3/b; */
    public Object a;
    /** La3/c; */
    public Object b;
    /** Lo3/a; */
    public Object c;
    public String d;
    public String e;
    /** Ljava/lang/Boolean; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.o$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.o$a) o0).$init(o1);
        api.t1.o.h = o0;
        o0 = api.F2.q.a;
        o1 = api.t1.n.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.t1.o.i = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;Lo3/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.o) self).a = arg1;
        ((api.t1.o) self).b = arg2;
        ((api.t1.o) self).c = arg3;
        arg1 = ".source";
        ((api.t1.o) self).d = arg1;
        arg1 = ".meta";
        ((api.t1.o) self).e = arg1;
        return;
    }

    /** d(Lt1/o;)La3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.t1.o) arg1).b;
        return arg1;
    }

    /** A()Ljava/lang/Boolean; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.o) self).a;
        o1 = api.o1.p.ExtensionsEnabled;
        o2 = ((api.t1.o) self).f;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** a(LA/a;I)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.o) self).c;
                    o1 = ((api.o3.a) o0).q();
                    o2 = "files";
                    o1 = ((api.o3.c) o1).b(o2);
                    o3 = "userscripts";
                    o1 = ((api.o3.c) o1).b(o3);
                    o4 = ((api.A.a) arg1).d();
                    o4 = ((api.A.c) o4).d();
                    o5 = ((api.t1.o) self).d;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = ((api.o3.c) o1).b(o4);
                    o4 = ((api.A.a) arg1).f();
                    ((api.o3.a) o0).l(o1, o4);
                    o0 = ((api.t1.o) self).c;
                    o1 = ((api.o3.a) o0).q();
                    o1 = ((api.o3.c) o1).b(o2);
                    o1 = ((api.o3.c) o1).b(o3);
                    o2 = ((api.A.a) arg1).d();
                    o2 = ((api.A.c) o2).d();
                    o3 = ((api.t1.o) self).e;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    o1 = ((api.o3.c) o1).b(o2);
                    o2 = ((api.A.a) arg1).e();
                    ((api.o3.a) o0).l(o1, o2);
                    arg1 = ((api.t1.o) self).h(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.t1.o$b.$allocate();
                    ((api.t1.o$b) o0).$init(arg2, arg1);
                    ((api.t1.o) self).i(o0);
                case 2:
                    return;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.o) self).e();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.g.class);
                    o2 = ((api.t1.o) self).g(o2);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return o1;
            }
        }
    }

    /** c(LA/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.o) self).c;
                    o1 = ((api.o3.a) o0).q();
                    o2 = "files";
                    o1 = ((api.o3.c) o1).b(o2);
                    o3 = "userscripts";
                    o1 = ((api.o3.c) o1).b(o3);
                    o4 = ((api.A.a) arg1).d();
                    o4 = ((api.A.c) o4).d();
                    o5 = ((api.t1.o) self).d;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = ((api.o3.c) o1).b(o4);
                    o4 = ((api.A.a) arg1).f();
                    ((api.o3.a) o0).l(o1, o4);
                    o0 = ((api.t1.o) self).c;
                    o1 = ((api.o3.a) o0).q();
                    o1 = ((api.o3.c) o1).b(o2);
                    o1 = ((api.o3.c) o1).b(o3);
                    o2 = ((api.A.a) arg1).d();
                    o2 = ((api.A.c) o2).d();
                    o3 = ((api.t1.o) self).e;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    o1 = ((api.o3.c) o1).b(o2);
                    o2 = ((api.A.a) arg1).e();
                    ((api.o3.a) o0).l(o1, o2);
                    o0 = ((api.t1.o) self).h(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.t1.o$e.$allocate();
                    ((api.t1.o$e) o1).$init(arg1, o0);
                    ((api.t1.o) self).i(o1);
                case 2:
                    return;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.o) self).a;
        o1 = api.o1.p.ExtensionInfos;
        o2 = ((api.t1.o) self).g;
        o3 = api.t1.o$c.$allocate();
        ((api.t1.o$c) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.o) self).a;
        o1 = api.o1.p.ExtensionInfos;
        o2 = api.t1.o$d.$allocate();
        ((api.t1.o$d) o2).$init(self);
        ((api.r3.b) o0).s(o1, arg1, o2);
        return;
    }

    /** g(Lo1/g;)LA/a; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.o) self).c;
                    o0 = ((api.o3.a) o0).q();
                    o1 = "files";
                    o0 = ((api.o3.c) o0).b(o1);
                    o2 = ((api.o1.g) arg1).c();
                    o0 = ((api.o3.c) o0).b(o2);
                    o2 = ((api.t1.o) self).c;
                    o2 = ((api.o3.a) o2).q();
                    o1 = ((api.o3.c) o2).b(o1);
                    o2 = ((api.o1.g) arg1).e();
                    o1 = ((api.o3.c) o1).b(o2);
                    o2 = ((api.t1.o) self).c;
                    o7 = ((api.o3.a) o2).g(o1);
                    i1 = 0;
                    o1 = null;
                    if (o7 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.t1.o.i;
                    o0 = "Can\'t convert to extension, source hasn\'t been provided";
                    ((api.F2.n) arg1).warn(o0);
                    return o1;
                case 2:
                    o2 = ((api.t1.o) self).c;
                    o8 = ((api.o3.a) o2).g(o0);
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.t1.o.i;
                    o0 = "Can\'t convert to extension, meta hasn\'t been provided";
                    ((api.F2.n) arg1).warn(o0);
                    return o1;
                case 4:
                    o3 = api.A.a.n;
                    o4 = ((api.t1.o) self).b;
                    o5 = ((api.o1.g) arg1).f();
                    i6 = ((api.o1.g) arg1).a();
                    l9 = ((api.o1.g) arg1).b();
                    arg1 = ((api.A.a$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    o0 = api.t1.o.i;
                    o1 = "Failed to convert ExtensionInfo to Extension";
                    ((api.F2.n) o0).warn(o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** h(LA/a;)Lo1/g; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i6 = 0, i9 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "/userscripts/";
                case 1:
                    try {
                        o9 = api.o1.g.$allocate();
                        o1 = ((api.A.a) arg1).d();
                        o2 = ((api.A.c) o1).d();
                        api.kotlin.jvm.internal.p.c(o2);
                        o3 = ((api.A.a) arg1).g();
                        o1 = ((api.A.a) arg1).d();
                        o1 = ((api.A.c) o1).d();
                        o4 = ((api.t1.o) self).d;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append(o1);
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        o1 = ((api.A.a) arg1).d();
                        o1 = ((api.A.c) o1).d();
                        o5 = ((api.t1.o) self).e;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o0);
                        ((api.java.lang.StringBuilder) o6).append(o1);
                        ((api.java.lang.StringBuilder) o6).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o6).$toString();
                        i6 = ((api.A.a) arg1).b();
                        l7 = ((api.A.a) arg1).c();
                        o1 = o9;
                        ((api.o1.g) o1).$init(o2, o3, o4, o5, i6, l7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.t1.o.i;
                    o1 = "Failed to convert Extension to ExtensionInfo";
                    ((api.F2.n) o0).warn(o1, arg1);
                    i9 = 0;
                    o9 = null;
                case 4:
                    return o9;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.o) self).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.b1(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    ((api.t1.o) self).f(o0);
                    return;
            }
        }
    }
}
