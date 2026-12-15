package lowered.l7;

/** ProtoBuf.java (l7.o$c$b) */
public final class ProtoBuf$c$b {
    public int i;
    public int j;
    public int k;
    /** Ll7/o$c$c; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        i0 = -1;
        ((api.l7.ProtoBuf$c$b) self).j = i0;
        o0 = api.l7.ProtoBuf$c$c.PACKAGE;
        ((api.l7.ProtoBuf$c$b) self).l = o0;
        ((api.l7.ProtoBuf$c$b) self).s();
        return;
    }

    /** n()Ll7/o$c$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$b.r();
        return o0;
    }

    /** r()Ll7/o$c$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$b.$allocate();
        ((api.l7.ProtoBuf$c$b) o0).$init();
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        return;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c$b) self).u(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c$b) self).u(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$c$o$c.class);
        arg1 = ((api.l7.ProtoBuf$c$b) self).t(arg1);
        return arg1;
    }

    /** o()Ll7/o$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ProtoBuf$c$b) self).p();
                    i1 = ((api.l7.ProtoBuf$c$o$c) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ll7/o$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$c$o$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.l7.ProtoBuf$c$o$c) o0).$init$2(self, o1);
                    i1 = ((api.l7.ProtoBuf$c$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.l7.ProtoBuf$c$b) self).j;
                    api.l7.ProtoBuf$c$o$c.v(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.l7.ProtoBuf$c$b) self).k;
                    api.l7.ProtoBuf$c$o$c.r(o0, i2);
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o1 = ((api.l7.ProtoBuf$c$b) self).l;
                    api.l7.ProtoBuf$c$o$c.s(o0, o1);
                    api.l7.ProtoBuf$c$o$c.t(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ll7/o$c$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l7.ProtoBuf$c$b.r();
        o1 = ((api.l7.ProtoBuf$c$b) self).p();
        o0 = ((api.l7.ProtoBuf$c$b) o0).t(o1);
        return o0;
    }

    /** t(Ll7/o$c;)Ll7/o$c$b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$c$o$c.w();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.l7.ProtoBuf$c$o$c) arg1).B();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$c$o$c) arg1).y();
                    ((api.l7.ProtoBuf$c$b) self).w(i0);
                case 4:
                    i0 = ((api.l7.ProtoBuf$c$o$c) arg1).C();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.l7.ProtoBuf$c$o$c) arg1).z();
                    ((api.l7.ProtoBuf$c$b) self).x(i0);
                case 6:
                    i0 = ((api.l7.ProtoBuf$c$o$c) arg1).A();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.l7.ProtoBuf$c$o$c) arg1).x();
                    ((api.l7.ProtoBuf$c$b) self).v(o0);
                case 8:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.l7.ProtoBuf$c$o$c.u(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** u(Ls7/e;Ls7/g;)Ll7/o$c$b; */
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
                        o1 = api.l7.ProtoBuf$c$o$c.q;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$c$o$c.class);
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
                    ((api.l7.ProtoBuf$c$b) self).t(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$c$o$c.class);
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
                    ((api.l7.ProtoBuf$c$b) self).t(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Ll7/o$c$c;)Ll7/o$c$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.l7.ProtoBuf$c$b) self).i;
        i0 = i0 | 4;
        ((api.l7.ProtoBuf$c$b) self).i = i0;
        ((api.l7.ProtoBuf$c$b) self).l = arg1;
        return self;
    }

    /** w(I)Ll7/o$c$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c$b) self).i;
        i0 = i0 | 1;
        ((api.l7.ProtoBuf$c$b) self).i = i0;
        ((api.l7.ProtoBuf$c$b) self).j = arg1;
        return self;
    }

    /** x(I)Ll7/o$c$b; */
    public static Object x(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c$b) self).i;
        i0 = i0 | 2;
        ((api.l7.ProtoBuf$c$b) self).i = i0;
        ((api.l7.ProtoBuf$c$b) self).k = arg1;
        return self;
    }
}
