package lowered.d8;

/** ProtoBuf.java (d8.b$b$b) */
public final class ProtoBuf$b$b$b$b$b {
    public int i;
    public int j;
    /** Ld8/b$b$c; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$b) self).$init();
        o0 = api.d8.ProtoBuf$b$c$b$b$c.L();
        ((api.d8.ProtoBuf$b$b$b$b$b) self).k = o0;
        ((api.d8.ProtoBuf$b$b$b$b$b) self).s();
        return;
    }

    /** n()Ld8/b$b$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$b$b$b$b.r();
        return o0;
    }

    /** r()Ld8/b$b$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$b$b$b$b.$allocate();
        ((api.d8.ProtoBuf$b$b$b$b$b) o0).$init();
        return o0;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).u(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).q();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).q();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).u(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).q();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$b$b$b.class);
        arg1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).t(arg1);
        return arg1;
    }

    /** o()Ld8/b$b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).p();
                    i1 = ((api.d8.ProtoBuf$b$b$b) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ld8/b$b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$b$b$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$b$b$b) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.d8.ProtoBuf$b$b$b$b$b) self).j;
                    api.d8.ProtoBuf$b$b$b.q(o0, i2);
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    o1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).k;
                    api.d8.ProtoBuf$b$b$b.r(o0, o1);
                    api.d8.ProtoBuf$b$b$b.t(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ld8/b$b$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$b$b$b$b.r();
        o1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).p();
        o0 = ((api.d8.ProtoBuf$b$b$b$b$b) o0).t(o1);
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        return;
    }

    /** t(Ld8/b$b;)Ld8/b$b$b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$b$b$b.v();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$b$b$b) arg1).y();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$b$b$b) arg1).w();
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).w(i0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$b$b$b) arg1).z();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$b$b$b) arg1).x();
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).v(o0);
                case 6:
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$b$b$b.u(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** u(Lk8/e;Lk8/g;)Ld8/b$b$b; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$b$b$b.p;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$b$b$b.class);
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
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).t(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$b$b$b.class);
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
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).t(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Ld8/b$b$c;)Ld8/b$b$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).i;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).k;
                    o2 = api.d8.ProtoBuf$b$c$b$b$c.L();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).k;
                    o0 = api.d8.ProtoBuf$b$c$b$b$c.g0(o0);
                    arg1 = ((api.d8.b$b$c$b) o0).v(arg1);
                    arg1 = ((api.d8.b$b$c$b) arg1).p();
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).k = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).k = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$b$b$b$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$b$b$b$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** w(I)Ld8/b$b$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$b$b$b$b) self).i;
        i0 = i0 | 1;
        ((api.d8.ProtoBuf$b$b$b$b$b) self).i = i0;
        ((api.d8.ProtoBuf$b$b$b$b$b) self).j = arg1;
        return self;
    }
}
