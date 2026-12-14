package lowered.s7;

/** s7.b */
public final class b {
    /** Ls7/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.s7.g.c();
        api.s7.b.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/io/InputStream;Ls7/g;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).h(arg1, arg2);
        return arg1;
    }

    /** c(Ls7/d;Ls7/g;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).i(arg1, arg2);
        return arg1;
    }

    /** d(Ljava/io/InputStream;Ls7/g;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).g(arg1, arg2);
        return arg1;
    }

    /** e(Ls7/q;)Ls7/q; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.s7.r) arg1).isInitialized();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.s7.b) self).f(arg1);
                    o0 = ((api.s7.w) o0).a();
                    arg1 = ((api.s7.k) o0).i(arg1);
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Ls7/q;)Ls7/w; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.s7.a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.a.class);
                    arg1 = ((api.s7.a) arg1).g();
                    return arg1;
                case 2:
                    o0 = api.s7.w.$allocate();
                    ((api.s7.w) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** g(Ljava/io/InputStream;Ls7/g;)Ls7/q; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).j(arg1, arg2);
        arg1 = ((api.s7.b) self).e(arg1);
        return arg1;
    }

    /** h(Ljava/io/InputStream;Ls7/g;)Ls7/q; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).k(arg1, arg2);
        arg1 = ((api.s7.b) self).e(arg1);
        return arg1;
    }

    /** i(Ls7/d;Ls7/g;)Ls7/q; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.s7.b) self).l(arg1, arg2);
        arg1 = ((api.s7.b) self).e(arg1);
        return arg1;
    }

    /** j(Ljava/io/InputStream;Ls7/g;)Ls7/q; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.io.InputStream) arg1).read();
                        i1 = -1;
                        if (i0 != i1) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        return arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = api.s7.e.B(i0, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o1 = api.s7.a$a$a.$allocate();
                    ((api.s7.a$a$a) o1).$init(arg1, i0);
                    arg1 = ((api.s7.b) self).k(o1, arg2);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    arg2 = api.s7.k.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.s7.k) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** k(Ljava/io/InputStream;Ls7/g;)Ls7/q; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.s7.e.g(arg1);
                    arg2 = ((api.s7.s) self).b(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.s7.q.class);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.s7.e) arg1).a(i0);
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.s7.k) arg1).i(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Ls7/d;Ls7/g;)Ls7/q; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.s7.d) arg1).q();
                    arg2 = ((api.s7.s) self).b(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.s7.q.class);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.s7.e) arg1).a(i0);
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg1 = caughtError;
                    arg1 = ((api.s7.k) arg1).i(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
