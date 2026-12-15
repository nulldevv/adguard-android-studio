package lowered.g8;

/** JvmProtoBuf.java (g8.a$c$b) */
public final class JvmProtoBuf$c$b {
    public int i;
    public int j;
    public int k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.k8.GeneratedMessageLite$b) self).$init();
        ((api.g8.JvmProtoBuf$c$b) self).s();
        return;
    }

    /** n()Lg8/a$c$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$c$b.r();
        return o0;
    }

    /** r()Lg8/a$c$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$c$b.$allocate();
        ((api.g8.JvmProtoBuf$c$b) o0).$init();
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        return;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$c$b) self).u(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$c$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$c$b) self).q();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$c$b) self).q();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$c$b) self).u(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$c$b) self).q();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.g8.JvmProtoBuf$c.class);
        arg1 = ((api.g8.JvmProtoBuf$c$b) self).t(arg1);
        return arg1;
    }

    /** o()Lg8/a$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g8.JvmProtoBuf$c$b) self).p();
                    i1 = ((api.g8.JvmProtoBuf$c) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Lg8/a$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.JvmProtoBuf$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.g8.JvmProtoBuf$c) o0).$init$2(self, o1);
                    i1 = ((api.g8.JvmProtoBuf$c$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.g8.JvmProtoBuf$c$b) self).j;
                    api.g8.JvmProtoBuf$c.q(o0, i2);
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i1 = ((api.g8.JvmProtoBuf$c$b) self).k;
                    api.g8.JvmProtoBuf$c.r(o0, i1);
                    api.g8.JvmProtoBuf$c.t(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Lg8/a$c$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g8.JvmProtoBuf$c$b.r();
        o1 = ((api.g8.JvmProtoBuf$c$b) self).p();
        o0 = ((api.g8.JvmProtoBuf$c$b) o0).t(o1);
        return o0;
    }

    /** t(Lg8/a$c;)Lg8/a$c$b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.JvmProtoBuf$c.v();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.g8.JvmProtoBuf$c) arg1).z();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.g8.JvmProtoBuf$c) arg1).x();
                    ((api.g8.JvmProtoBuf$c$b) self).w(i0);
                case 4:
                    i0 = ((api.g8.JvmProtoBuf$c) arg1).y();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.g8.JvmProtoBuf$c) arg1).w();
                    ((api.g8.JvmProtoBuf$c$b) self).v(i0);
                case 6:
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.g8.JvmProtoBuf$c.u(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** u(Lk8/e;Lk8/g;)Lg8/a$c$b; */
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
                        o1 = api.g8.JvmProtoBuf$c.p;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.g8.JvmProtoBuf$c.class);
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
                    ((api.g8.JvmProtoBuf$c$b) self).t(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.g8.JvmProtoBuf$c.class);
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
                    ((api.g8.JvmProtoBuf$c$b) self).t(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(I)Lg8/a$c$b; */
    public static Object v(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.g8.JvmProtoBuf$c$b) self).i;
        i0 = i0 | 2;
        ((api.g8.JvmProtoBuf$c$b) self).i = i0;
        ((api.g8.JvmProtoBuf$c$b) self).k = arg1;
        return self;
    }

    /** w(I)Lg8/a$c$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.g8.JvmProtoBuf$c$b) self).i;
        i0 = i0 | 1;
        ((api.g8.JvmProtoBuf$c$b) self).i = i0;
        ((api.g8.JvmProtoBuf$c$b) self).j = arg1;
        return self;
    }
}
