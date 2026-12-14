package lowered.C3;

/** C3.a */
public final class a {
    /** LC3/a$c; */
    public static Object k;
    /** LC3/n; */
    public Object a;
    /** Lt7/a; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public volatile Object d;
    /** Lm3/c; */
    public Object e;
    public volatile boolean f;
    /** Lm3/c; */
    public Object g;
    /** LC3/c; */
    public Object h;
    /** LC3/c; */
    public Object i;
    /** LC3/c; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C3.a$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C3.a$c) o0).$init(o1);
        api.C3.a.k = o0;
        return;
    }

    /** <init>(LC3/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$a.e;
        o1 = api.C3.a$b.e;
        ((api.C3.a) self).$init(arg1, o0, o1);
        return;
    }

    /** <init>(LC3/n;Lt7/a;Lt7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "callerThreadName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "dispatcherSource";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C3.a) self).a = arg1;
        ((api.C3.a) self).b = arg2;
        ((api.C3.a) self).c = arg3;
        arg1 = api.m3.c.$allocate();
        iA2 = 0;
        arg2 = null;
        ((api.m3.c) arg1).$init(iA2);
        ((api.C3.a) self).e = arg1;
        arg1 = api.m3.c.$allocate();
        ((api.m3.c) arg1).$init(iA2);
        ((api.C3.a) self).g = arg1;
        arg1 = api.C3.c.$allocate();
        ((api.C3.c) arg1).$init();
        ((api.C3.a) self).h = arg1;
        arg1 = api.C3.c.$allocate();
        ((api.C3.c) arg1).$init();
        ((api.C3.a) self).i = arg1;
        arg1 = api.C3.c.$allocate();
        ((api.C3.c) arg1).$init();
        ((api.C3.a) self).j = arg1;
        return;
    }

    /** r(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V */
    public static void r(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.C3.a) arg1).w(arg2, arg3, arg4);
        return;
    }

    /** s(LC3/a;)LC3/n; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.C3.a) arg1).a;
        return arg1;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        api.C3.n$a.d(self, arg1);
        return;
    }

    /** b(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.e(self, arg1, arg2);
        return;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.C3.n$a.k(self);
        return i0;
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        api.C3.n$a.b(self, arg1);
        return;
    }

    /** debug(Ljava/lang/String;)V */
    public static void debug(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$f.$allocate();
        ((api.C3.a$f) o0).$init(self, arg1);
        ((api.C3.a) self).u(o0);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void debug$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.a(self, arg1, arg2);
        return;
    }

    /** e(Lt7/a;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        api.C3.n$a.f(self, arg1);
        return;
    }

    /** error(Ljava/lang/String;)V */
    public static void error(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$g.$allocate();
        ((api.C3.a$g) o0).$init(self, arg1);
        ((api.C3.a) self).u(o0);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void error$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.c(self, arg1, arg2);
        return;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.C3.a) self).a;
                        o0 = ((api.C3.n) o0).f();
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = api.C3.g.a;
                    o2 = ((api.C3.a) self).j;
                    o3 = "AsyncLoggerDecorator(unknown)";
                    o4 = "label";
                    ((api.C3.g) o1).h(o2, o3, o4, o0);
                    o0 = "unknown";
                case 5:
                    return o0;
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/lang/Throwable;Lt7/a;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.i(self, arg1, arg2);
        return;
    }

    /** info(Ljava/lang/String;)V */
    public static void info(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$h.$allocate();
        ((api.C3.a$h) o0).$init(self, arg1);
        ((api.C3.a) self).u(o0);
        return;
    }

    /** info(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void info$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.g(self, arg1, arg2);
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        api.C3.n$a.h(self, arg1);
        return;
    }

    /** k(Lt7/a;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        api.C3.n$a.o(self, arg1);
        return;
    }

    /** m(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.n(self, arg1, arg2);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        api.C3.n$a.m(self, arg1);
        return;
    }

    /** o(Lt7/a;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        api.C3.n$a.j(self, arg1);
        return;
    }

    /** t(Ljava/lang/String;Ljava/lang/Exception;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.C3.a) self).f = i0;
                    o1 = ((api.C3.a) self).g;
                    i0 = ((api.m3.c) o1).c(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.C3.m.a;
                    ((api.C3.m) o0).e(self);
                case 3:
                    try {
                        o0 = api.C3.g.a;
                        o1 = ((api.C3.a) self).y();
                        o2 = "dispatcher";
                        arg2 = ((api.C3.g) o0).a(o1, o2, arg2);
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        arg1 = "\n";
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        ((api.java.lang.StringBuilder) o0).append(arg2);
                        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.C3.a) self).a;
                        ((api.C3.n) arg2).error(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = caughtError;
                    block = 9; continue;
                case 7:
                    try {
                        arg2 = api.C3.g.a;
                        ((api.C3.g) arg2).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    arg1 = api.C3.m.a;
                    ((api.C3.m) arg1).h(self);
                    return;
                case 9:
                    arg2 = api.C3.m.a;
                    ((api.C3.m) arg2).h(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** trace(Ljava/lang/String;)V */
    public static void trace(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$i.$allocate();
        ((api.C3.a$i) o0).$init(self, arg1);
        ((api.C3.a) self).u(o0);
        return;
    }

    /** u(Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.m.a;
                    i1 = ((api.C3.m) o0).m();
                    if (i1 != 0) { block = 16; continue; }
                case 1:
                    i0 = ((api.C3.m) o0).l(self);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = ((api.C3.a) self).v();
                    i1 = ((api.C3.a) self).f;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 7; continue;
                case 5:
                    o1 = ((api.C3.a) self).d;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.C3.a) self).x();
                case 7:
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    ((api.C3.a) self).w(o0, arg1, i2);
                    return;
                case 9:
                    o3 = api.C3.a$d.$allocate();
                    ((api.C3.a$d) o3).$init(self, o0, arg1);
                case 10:
                    try {
                        o4 = api.C3.a$e.$allocate();
                        ((api.C3.a$e) o4).$init(o3);
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o4);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 16; continue;
                case 12:
                    o1 = caughtError;
                    i3 = ((api.C3.a$d) o3).a();
                    o4 = "The dispatcher of the asynchronous logger failed; messages are written synchronously from now on";
                    ((api.C3.a) self).t(o4, o1);
                    if (i3 == 0) { block = 16; continue; }
                case 13:
                    ((api.C3.a) self).w(o0, arg1, i2);
                    block = 16; continue;
                case 14:
                    i1 = ((api.C3.a$d) o3).a();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    ((api.C3.a) self).w(o0, arg1, i2);
                case 16:
                    return;
            }
        }
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.C3.a) self).b;
                        o0 = ((api.t7.a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = api.C3.g.a;
                    o2 = ((api.C3.a) self).i;
                    o3 = ((api.C3.a) self).y();
                    o4 = "caller-thread source";
                    ((api.C3.g) o1).h(o2, o3, o4, o0);
                    o0 = "unknown";
                case 5:
                    return o0;
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V */
    public static void w(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.m.a;
                    ((api.C3.m) o0).e(self);
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.C3.m) o0).h(self);
                    block = 9; continue;
                case 3:
                    arg1 = caughtError;
                    block = 11; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    try {
                        arg2 = api.C3.g.a;
                        oA3 = ((api.C3.a) self).h;
                        o0 = ((api.C3.a) self).y();
                        o1 = "delivery";
                        ((api.C3.g) arg2).h(oA3, o0, o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    arg1 = api.C3.m.a;
                    ((api.C3.m) arg1).h(self);
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    if (arg3 == 0) { block = 10; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    return;
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    arg2 = api.C3.m.a;
                    ((api.C3.m) arg2).h(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** warn(Ljava/lang/String;)V */
    public static void warn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C3.a$j.$allocate();
        ((api.C3.a$j) o0).$init(self, arg1);
        ((api.C3.a) self).u(o0);
        return;
    }

    /** warn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void warn$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.n$a.l(self, arg1, arg2);
        return;
    }

    /** x()Lkotlin/jvm/functions/Function1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C3.a) self).e;
                    i1 = 1;
                    i0 = ((api.m3.c) o0).c(i1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        o2 = ((api.C3.a) self).c;
                        o2 = ((api.t7.a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.functions.Function1.class);
                        if (o2 == null) { block = 8; continue; }
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.C3.a) self).d = o2;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = o2;
                    block = 8; continue;
                case 6:
                    o1 = caughtError;
                    block = 16; continue;
                case 7:
                    o2 = caughtError;
                    block = 12; continue;
                case 8:
                    o2 = ((api.C3.a) self).d;
                    if (o2 != null) { block = 11; continue; }
                case 9:
                    i2 = ((api.C3.a) self).f;
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.C3.a) self).e;
                    ((api.m3.c) o2).d(i0);
                case 11:
                    return o1;
                case 12:
                    try {
                        o3 = "Cannot resolve the dispatcher of the asynchronous logger; messages are written synchronously from now on";
                        ((api.C3.a) self).t(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    o2 = ((api.C3.a) self).d;
                    if (o2 != null) { block = 23; continue; }
                case 14:
                    i2 = ((api.C3.a) self).f;
                    if (i2 != 0) { block = 23; continue; }
                case 15:
                    o2 = ((api.C3.a) self).e;
                    ((api.m3.c) o2).d(i0);
                    block = 23; continue;
                case 16:
                    o2 = ((api.C3.a) self).d;
                    if (o2 != null) { block = 19; continue; }
                case 17:
                    i2 = ((api.C3.a) self).f;
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.C3.a) self).e;
                    ((api.m3.c) o2).d(i0);
                case 19:
                    throw (Throwable) o1;
                case 20:
                    o2 = ((api.C3.a) self).d;
                    if (o2 != null) { block = 23; continue; }
                case 21:
                    i2 = ((api.C3.a) self).f;
                    if (i2 != 0) { block = 23; continue; }
                case 22:
                    block = 15; continue;
                case 23:
                    return o1;
            }
        }
    }

    /** y()Ljava/lang/String; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.m.a;
                    ((api.C3.m) o0).e(self);
                case 1:
                    try {
                        o1 = ((api.C3.a) self).a;
                        o1 = api.C3.p.b(o1);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "AsyncLoggerDecorator(";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ")";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.C3.m) o0).h(self);
                    return o1;
                case 3:
                    o0 = caughtError;
                    o1 = api.C3.m.a;
                    ((api.C3.m) o1).h(self);
                    throw (Throwable) o0;
            }
        }
    }
}
