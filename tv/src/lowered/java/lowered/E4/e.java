package lowered.E4;

/** E4.e */
public final class e {
    /** LE4/e; */
    public static Object a;
    public static String b;
    public static String c;
    /** LF2/n; */
    public static Object d;
    /** Lt4/t; */
    public static Object e;
    /** LE4/a; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.E4.e.$allocate();
        ((api.E4.e) o0).$init();
        api.E4.e.a = o0;
        o0 = "MAGISK";
        api.E4.e.b = o0;
        o0 = "KERNELSU";
        api.E4.e.c = o0;
        o0 = api.F2.q.a;
        o1 = api.E4.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.E4.e.d = o0;
        o0 = api.t4.u.$allocate();
        ((api.t4.u) o0).$init();
        o0 = ((api.t4.u) o0).a();
        api.E4.e.e = o0;
        o0 = api.E4.a.$allocate();
        ((api.E4.a) o0).$init();
        api.E4.e.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/nio/CharBuffer;)LE4/f$a; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.java.nio.CharBuffer) arg2).clear();
                    o0 = ((api.E4.e) self).e();
                    o1 = api.E4.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.E4.f$a.$allocate();
                    ((api.E4.f$a) arg1).$init(arg2);
                    return arg1;
                case 2:
                    o0 = api.E4.e.f;
                    arg1 = ((api.E4.a) o0).i(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E4.e) self).e();
                    o1 = api.E4.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = api.E4.e.f;
                    arg1 = ((api.E4.a) o0).j(arg1);
                    arg1 = ((api.E4.f) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
            }
        }
    }

    /** c([Ljava/lang/String;LE4/f$c;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "commandsArray";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.E4.e) self).e();
                    o1 = api.E4.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((Object[]) arg1)[i2];
                    o3 = api.E4.e.f;
                    o1 = ((api.E4.a) o3).k(o1, arg2);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.E4.f) o1).get();
                case 7:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)LE4/e$a; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                case 1:
                    try {
                        o2 = api.E4.e.d;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Executing command ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.n) o2).debug(o3);
                        o2 = api.java.lang.Runtime.getRuntime();
                        o3 = "su -v";
                        o2 = ((api.java.lang.Runtime) o2).exec(o3);
                        i1 = ((api.java.lang.Process) o2).waitFor();
                        o2 = ((api.java.lang.Process) o2).getInputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.p.c(o2);
                        o3 = api.java.nio.charset.Charset.defaultCharset();
                        o4 = "defaultCharset(...)";
                        api.kotlin.jvm.internal.p.e(o3, o4);
                        o3 = api.A2.m.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.y6.c.a(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o3;
                    block = 11; continue;
                case 5:
                    o2 = caughtError;
                    block = 10; continue;
                case 6:
                    o3 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o4 = caughtError;
                case 9:
                    try {
                        api.y6.c.a(o2, o3);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o3 = api.E4.e.d;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "An error occurred while executing command \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o3).debug(arg1, o2);
                case 11:
                    arg1 = api.E4.e$a.$allocate();
                    ((api.E4.e$a) arg1).$init(i1, o0);
                    return arg1;
            }
        }
    }

    /** e()LE4/b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "su -v";
                    o0 = ((api.E4.e) self).d(o0);
                    o1 = ((api.E4.e$a) o0).b();
                    i2 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.E4.e$a) o0).b();
                    o3 = api.E4.e.b;
                    i1 = api.V7.o.N(o1, o3, i2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.E4.b$c.$allocate();
                    o1 = api.E4.d.a;
                    ((api.E4.b$c) o0).$init(o1);
                    return o0;
                case 3:
                    o1 = ((api.E4.e$a) o0).b();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.E4.e$a) o0).b();
                    o3 = api.E4.e.c;
                    i1 = api.V7.o.N(o1, o3, i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.E4.b$c.$allocate();
                    o1 = api.E4.c.a;
                    ((api.E4.b$c) o0).$init(o1);
                    return o0;
                case 6:
                    i0 = ((api.E4.e$a) o0).a();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.E4.b$c.$allocate();
                    o1 = api.E4.b$b$a.a;
                    ((api.E4.b$c) o0).$init(o1);
                    return o0;
                case 8:
                    o0 = "/system/bin/which su";
                    o1 = "which su";
                    o2 = "/system/xbin/which su";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.n6.q.p(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.E4.e.a;
                    o1 = ((api.E4.e) o2).d(o1);
                    i1 = ((api.E4.e$a) o1).a();
                    if (i1 != 0) { block = 9; continue; }
                case 11:
                    o0 = api.E4.b$c.$allocate();
                    o1 = api.E4.b$b$a.a;
                    ((api.E4.b$c) o0).$init(o1);
                    return o0;
                case 12:
                    o0 = api.E4.b$a.a;
                    return o0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E4.e) self).e();
                    o1 = api.E4.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        o0 = api.E4.e.f;
                        o2 = "id";
                        o0 = ((api.E4.a) o0).j(o2);
                        o2 = ((api.E4.f) o0).get();
                        o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                        i0 = ((api.E4.f) o0).isCancelled();
                        if (i0 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        if (i2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = "uid=0";
                        i4 = 2;
                        i5 = 0;
                        o5 = null;
                        i2 = api.V7.o.P(o2, o3, i1, i4, o5);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i0 = 1;
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = api.java.io.IOException.$allocate();
                        o2 = "Command id canceled";
                        ((api.java.io.IOException) o0).$init(o2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    o2 = api.E4.e.d;
                    o3 = "Root check failed:";
                    ((api.F2.n) o2).warn(o3, o0);
                case 10:
                    return i1;
            }
        }
    }
}
