package lowered.d8;

/** ProtoBuf.java (d8.g$b) */
public final class ProtoBuf$b$g$b {
    public int k;
    public int l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.k8.GeneratedMessageLite$c) self).$init();
        ((api.d8.ProtoBuf$b$g$b) self).x();
        return;
    }

    /** s()Ld8/g$b; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$g$b.w();
        return o0;
    }

    /** w()Ld8/g$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$g$b.$allocate();
        ((api.d8.ProtoBuf$b$g$b) o0).$init();
        return o0;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        return;
    }

    /** A(I)Ld8/g$b; */
    public static Object A(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$g$b) self).k;
        i0 = i0 | 1;
        ((api.d8.ProtoBuf$b$g$b) self).k = i0;
        ((api.d8.ProtoBuf$b$g$b) self).l = arg1;
        return self;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$g$b) self).z(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$g$b) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$g$b) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$g$b) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$g$b) self).z(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$g$b) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$g.class);
        arg1 = ((api.d8.ProtoBuf$b$g$b) self).y(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$g$b) self).v();
        return o0;
    }

    /** t()Ld8/g; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$g$b) self).u();
                    i1 = ((api.d8.ProtoBuf$g) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/g; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$g.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$g) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$g$b) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i1 = ((api.d8.ProtoBuf$b$g$b) self).l;
                    api.d8.ProtoBuf$g.A(o0, i1);
                    api.d8.ProtoBuf$g.B(o0, i2);
                    return o0;
            }
        }
    }

    /** v()Ld8/g$b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$g$b.w();
        o1 = ((api.d8.ProtoBuf$b$g$b) self).u();
        o0 = ((api.d8.ProtoBuf$b$g$b) o0).y(o1);
        return o0;
    }

    /** y(Ld8/g;)Ld8/g$b; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$g.D();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$g) arg1).G();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$g) arg1).F();
                    ((api.d8.ProtoBuf$b$g$b) self).A(i0);
                case 4:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$g.C(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** z(Lk8/e;Lk8/g;)Ld8/g$b; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$g.p;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$g.class);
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
                    ((api.d8.ProtoBuf$b$g$b) self).y(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$g.class);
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
                    ((api.d8.ProtoBuf$b$g$b) self).y(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }
}
