package lowered.o7;

/** JvmProtoBuf.java (o7.a$e$b) */
public final class JvmProtoBuf$e$b {
    public int i;
    /** Ljava/util/List; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.o7.JvmProtoBuf$e$b) self).j = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.o7.JvmProtoBuf$e$b) self).k = o0;
        ((api.o7.JvmProtoBuf$e$b) self).u();
        return;
    }

    /** n()Lo7/a$e$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$b.r();
        return o0;
    }

    /** r()Lo7/a$e$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$b.$allocate();
        ((api.o7.JvmProtoBuf$e$b) o0).$init();
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        return;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$e$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$e$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$e.class);
        arg1 = ((api.o7.JvmProtoBuf$e$b) self).v(arg1);
        return arg1;
    }

    /** o()Lo7/a$e; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o7.JvmProtoBuf$e$b) self).p();
                    i1 = ((api.o7.JvmProtoBuf$e) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Lo7/a$e; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$e.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.o7.JvmProtoBuf$e) o0).$init$2(self, o1);
                    i1 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.o7.JvmProtoBuf$e$b) self).j;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.o7.JvmProtoBuf$e$b) self).j = o1;
                    i1 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i1 = i1 & -2;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i1;
                case 2:
                    o1 = ((api.o7.JvmProtoBuf$e$b) self).j;
                    api.o7.JvmProtoBuf$e.s(o0, o1);
                    i1 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.o7.JvmProtoBuf$e$b) self).k;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.o7.JvmProtoBuf$e$b) self).k = o1;
                    i1 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i1 = i1 & -3;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i1;
                case 4:
                    o1 = ((api.o7.JvmProtoBuf$e$b) self).k;
                    api.o7.JvmProtoBuf$e.u(o0, o1);
                    return o0;
            }
        }
    }

    /** q()Lo7/a$e$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o7.JvmProtoBuf$e$b.r();
        o1 = ((api.o7.JvmProtoBuf$e$b) self).p();
        o0 = ((api.o7.JvmProtoBuf$e$b) o0).v(o1);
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
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.o7.JvmProtoBuf$e$b) self).k;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.o7.JvmProtoBuf$e$b) self).k = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i0 = i0 | i1;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i0;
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
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.o7.JvmProtoBuf$e$b) self).j;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.o7.JvmProtoBuf$e$b) self).j = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i0 = i0 | i1;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** v(Lo7/a$e;)Lo7/a$e$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$e.w();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.o7.JvmProtoBuf$e.r(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.o7.JvmProtoBuf$e$b) self).j;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.o7.JvmProtoBuf$e.r(arg1);
                    ((api.o7.JvmProtoBuf$e$b) self).j = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i0 = i0 & -2;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i0;
                    block = 6; continue;
                case 5:
                    ((api.o7.JvmProtoBuf$e$b) self).t();
                    o0 = ((api.o7.JvmProtoBuf$e$b) self).j;
                    o1 = api.o7.JvmProtoBuf$e.r(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 6:
                    o0 = api.o7.JvmProtoBuf$e.t(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.o7.JvmProtoBuf$e$b) self).k;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.o7.JvmProtoBuf$e.t(arg1);
                    ((api.o7.JvmProtoBuf$e$b) self).k = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$b) self).i;
                    i0 = i0 & -3;
                    ((api.o7.JvmProtoBuf$e$b) self).i = i0;
                    block = 10; continue;
                case 9:
                    ((api.o7.JvmProtoBuf$e$b) self).s();
                    o0 = ((api.o7.JvmProtoBuf$e$b) self).k;
                    o1 = api.o7.JvmProtoBuf$e.t(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 10:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.o7.JvmProtoBuf$e.v(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Ls7/e;Ls7/g;)Lo7/a$e$b; */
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
                        o1 = api.o7.JvmProtoBuf$e.p;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$e.class);
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.o7.JvmProtoBuf$e$b) self).v(arg1);
                case 4:
                    return self;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        arg2 = ((api.s7.InvalidProtocolBufferException) arg1).a();
                        arg2 = bridge.Runtime.cast(arg2, api.o7.JvmProtoBuf$e.class);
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
                    ((api.o7.JvmProtoBuf$e$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }
}
