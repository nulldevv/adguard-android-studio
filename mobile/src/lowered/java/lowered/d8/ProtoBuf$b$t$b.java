package lowered.d8;

/** ProtoBuf.java (d8.t$b) */
public final class ProtoBuf$b$t$b {
    public int i;
    /** Ljava/util/List; */
    public Object j;
    public int k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$b) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$t$b) self).j = o0;
        i0 = -1;
        ((api.d8.ProtoBuf$b$t$b) self).k = i0;
        ((api.d8.ProtoBuf$b$t$b) self).t();
        return;
    }

    /** n()Ld8/t$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$t$b.r();
        return o0;
    }

    /** r()Ld8/t$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$t$b.$allocate();
        ((api.d8.ProtoBuf$b$t$b) o0).$init();
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        return;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$t$b) self).v(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$t$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$t$b) self).q();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$t$b) self).q();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$t$b) self).v(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$t$b) self).q();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$t.class);
        arg1 = ((api.d8.ProtoBuf$b$t$b) self).u(arg1);
        return arg1;
    }

    /** o()Ld8/t; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$t$b) self).p();
                    i1 = ((api.d8.ProtoBuf$t) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ld8/t; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$t.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$t) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$t$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    o2 = ((api.d8.ProtoBuf$b$t$b) self).j;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$b$t$b) self).j = o2;
                    i2 = ((api.d8.ProtoBuf$b$t$b) self).i;
                    i2 = i2 & -2;
                    ((api.d8.ProtoBuf$b$t$b) self).i = i2;
                case 2:
                    o2 = ((api.d8.ProtoBuf$b$t$b) self).j;
                    api.d8.ProtoBuf$t.r(o0, o2);
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    i1 = ((api.d8.ProtoBuf$b$t$b) self).k;
                    api.d8.ProtoBuf$t.t(o0, i1);
                    api.d8.ProtoBuf$t.u(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ld8/t$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$t$b.r();
        o1 = ((api.d8.ProtoBuf$b$t$b) self).p();
        o0 = ((api.d8.ProtoBuf$b$t$b) o0).u(o1);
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
                    i0 = ((api.d8.ProtoBuf$b$t$b) self).i;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$t$b) self).j;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$t$b) self).j = o0;
                    i0 = ((api.d8.ProtoBuf$b$t$b) self).i;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$t$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** u(Ld8/t;)Ld8/t$b; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$t.w();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.d8.ProtoBuf$t.q(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$b$t$b) self).j;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.d8.ProtoBuf$t.q(arg1);
                    ((api.d8.ProtoBuf$b$t$b) self).j = o0;
                    i0 = ((api.d8.ProtoBuf$b$t$b) self).i;
                    i0 = i0 & -2;
                    ((api.d8.ProtoBuf$b$t$b) self).i = i0;
                    block = 6; continue;
                case 5:
                    ((api.d8.ProtoBuf$b$t$b) self).s();
                    o0 = ((api.d8.ProtoBuf$b$t$b) self).j;
                    o1 = api.d8.ProtoBuf$t.q(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 6:
                    i0 = ((api.d8.ProtoBuf$t) arg1).B();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.d8.ProtoBuf$t) arg1).x();
                    ((api.d8.ProtoBuf$b$t$b) self).w(i0);
                case 8:
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$t.v(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** v(Lk8/e;Lk8/g;)Ld8/t$b; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$t.p;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$t.class);
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.d8.ProtoBuf$b$t$b) self).u(arg1);
                case 4:
                    return self;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        arg2 = ((api.k8.InvalidProtocolBufferException) arg1).a();
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$t.class);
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
                    ((api.d8.ProtoBuf$b$t$b) self).u(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** w(I)Ld8/t$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$t$b) self).i;
        i0 = i0 | 2;
        ((api.d8.ProtoBuf$b$t$b) self).i = i0;
        ((api.d8.ProtoBuf$b$t$b) self).k = arg1;
        return self;
    }
}
