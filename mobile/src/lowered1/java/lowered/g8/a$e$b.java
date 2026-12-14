package lowered.g8;

/** g8.a$e$b */
public final class a$e$b {
    public int i;
    /** Ljava/util/List; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.i$b) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.a$e$b) self).j = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.a$e$b) self).k = o0;
        ((api.g8.a$e$b) self).u();
        return;
    }

    /** n()Lg8/a$e$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.g8.a$e$b.r();
        return o0;
    }

    /** r()Lg8/a$e$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.g8.a$e$b.$allocate();
        ((api.g8.a$e$b) o0).$init();
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        return;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.g8.a$e$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.a$e$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.a$e$b) self).q();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.a$e$b) self).q();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.g8.a$e$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.a$e$b) self).q();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.g8.a$e.class);
        arg1 = ((api.g8.a$e$b) self).v(arg1);
        return arg1;
    }

    /** o()Lg8/a$e; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g8.a$e$b) self).p();
                    i1 = ((api.g8.a$e) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.a$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Lg8/a$e; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.a$e.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.g8.a$e) o0).$init$2(self, o1);
                    i1 = ((api.g8.a$e$b) self).i;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.g8.a$e$b) self).j;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.g8.a$e$b) self).j = o1;
                    i1 = ((api.g8.a$e$b) self).i;
                    i1 = i1 & -2;
                    ((api.g8.a$e$b) self).i = i1;
                case 2:
                    o1 = ((api.g8.a$e$b) self).j;
                    api.g8.a$e.r(o0, o1);
                    i1 = ((api.g8.a$e$b) self).i;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.g8.a$e$b) self).k;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.g8.a$e$b) self).k = o1;
                    i1 = ((api.g8.a$e$b) self).i;
                    i1 = i1 & -3;
                    ((api.g8.a$e$b) self).i = i1;
                case 4:
                    o1 = ((api.g8.a$e$b) self).k;
                    api.g8.a$e.u(o0, o1);
                    return o0;
            }
        }
    }

    /** q()Lg8/a$e$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g8.a$e$b.r();
        o1 = ((api.g8.a$e$b) self).p();
        o0 = ((api.g8.a$e$b) o0).v(o1);
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.a$e$b) self).i;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.g8.a$e$b) self).k;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.g8.a$e$b) self).k = o0;
                    i0 = ((api.g8.a$e$b) self).i;
                    i0 = i0 | i1;
                    ((api.g8.a$e$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.a$e$b) self).i;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.g8.a$e$b) self).j;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.g8.a$e$b) self).j = o0;
                    i0 = ((api.g8.a$e$b) self).i;
                    i0 = i0 | i1;
                    ((api.g8.a$e$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** v(Lg8/a$e;)Lg8/a$e$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.a$e.w();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.g8.a$e.q(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.g8.a$e$b) self).j;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.g8.a$e.q(arg1);
                    ((api.g8.a$e$b) self).j = o0;
                    i0 = ((api.g8.a$e$b) self).i;
                    i0 = i0 & -2;
                    ((api.g8.a$e$b) self).i = i0;
                    block = 6; continue;
                case 5:
                    ((api.g8.a$e$b) self).t();
                    o0 = ((api.g8.a$e$b) self).j;
                    o1 = api.g8.a$e.q(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 6:
                    o0 = api.g8.a$e.t(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.g8.a$e$b) self).k;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.g8.a$e.t(arg1);
                    ((api.g8.a$e$b) self).k = o0;
                    i0 = ((api.g8.a$e$b) self).i;
                    i0 = i0 & -3;
                    ((api.g8.a$e$b) self).i = i0;
                    block = 10; continue;
                case 9:
                    ((api.g8.a$e$b) self).s();
                    o0 = ((api.g8.a$e$b) self).k;
                    o1 = api.g8.a$e.t(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 10:
                    o0 = ((api.k8.i$b) self).k();
                    arg1 = api.g8.a$e.v(arg1);
                    arg1 = ((api.k8.d) o0).b(arg1);
                    ((api.k8.i$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Lk8/e;Lk8/g;)Lg8/a$e$b; */
    public static Object w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.g8.a$e.p;
                        arg1 = ((api.k8.s) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.g8.a$e.class);
                    } catch (caught.api.k8.k error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.g8.a$e$b) self).v(arg1);
                case 4:
                    return self;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        arg2 = ((api.k8.k) arg1).a();
                        arg2 = bridge.Runtime.cast(arg2, api.g8.a$e.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    arg1 = caughtError;
                    o0 = arg2;
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.g8.a$e$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }
}
