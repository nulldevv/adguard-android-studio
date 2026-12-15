package lowered.l7;

/** ProtoBuf.java (l7.v$b) */
public final class ProtoBuf$b$v$b {
    public int i;
    public int j;
    public int k;
    /** Ll7/v$c; */
    public Object l;
    public int m;
    public int n;
    /** Ll7/v$d; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        o0 = api.l7.ProtoBuf$c$v$c.ERROR;
        ((api.l7.ProtoBuf$b$v$b) self).l = o0;
        o0 = api.l7.ProtoBuf$d$v$d.LANGUAGE_VERSION;
        ((api.l7.ProtoBuf$b$v$b) self).o = o0;
        ((api.l7.ProtoBuf$b$v$b) self).s();
        return;
    }

    /** n()Ll7/v$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$v$b.r();
        return o0;
    }

    /** r()Ll7/v$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$v$b.$allocate();
        ((api.l7.ProtoBuf$b$v$b) o0).$init();
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        return;
    }

    /** A(Ll7/v$d;)Ll7/v$b; */
    public static Object A(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 32;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).o = arg1;
        return self;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$v$b) self).u(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$v$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$v$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$v$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$v$b) self).u(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$v$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$v.class);
        arg1 = ((api.l7.ProtoBuf$b$v$b) self).t(arg1);
        return arg1;
    }

    /** o()Ll7/v; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ProtoBuf$b$v$b) self).p();
                    i1 = ((api.l7.ProtoBuf$v) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ll7/v; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$v.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.l7.ProtoBuf$v) o0).$init$2(self, o1);
                    i1 = ((api.l7.ProtoBuf$b$v$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.l7.ProtoBuf$b$v$b) self).j;
                    api.l7.ProtoBuf$v.r(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.l7.ProtoBuf$b$v$b) self).k;
                    api.l7.ProtoBuf$v.s(o0, i2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o2 = ((api.l7.ProtoBuf$b$v$b) self).l;
                    api.l7.ProtoBuf$v.t(o0, o2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    i2 = ((api.l7.ProtoBuf$b$v$b) self).m;
                    api.l7.ProtoBuf$v.u(o0, i2);
                    i2 = i1 & 16;
                    i4 = 16;
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    i3 = i3 | 16;
                case 11:
                    i2 = ((api.l7.ProtoBuf$b$v$b) self).n;
                    api.l7.ProtoBuf$v.v(o0, i2);
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i3 = i3 | 32;
                case 13:
                    o1 = ((api.l7.ProtoBuf$b$v$b) self).o;
                    api.l7.ProtoBuf$v.w(o0, o1);
                    api.l7.ProtoBuf$v.x(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ll7/v$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l7.ProtoBuf$b$v$b.r();
        o1 = ((api.l7.ProtoBuf$b$v$b) self).p();
        o0 = ((api.l7.ProtoBuf$b$v$b) o0).t(o1);
        return o0;
    }

    /** t(Ll7/v;)Ll7/v$b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$v.z();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.l7.ProtoBuf$v) arg1).J();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$v) arg1).D();
                    ((api.l7.ProtoBuf$b$v$b) self).y(i0);
                case 4:
                    i0 = ((api.l7.ProtoBuf$v) arg1).K();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.l7.ProtoBuf$v) arg1).E();
                    ((api.l7.ProtoBuf$b$v$b) self).z(i0);
                case 6:
                    i0 = ((api.l7.ProtoBuf$v) arg1).H();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.l7.ProtoBuf$v) arg1).B();
                    ((api.l7.ProtoBuf$b$v$b) self).w(o0);
                case 8:
                    i0 = ((api.l7.ProtoBuf$v) arg1).G();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.l7.ProtoBuf$v) arg1).A();
                    ((api.l7.ProtoBuf$b$v$b) self).v(i0);
                case 10:
                    i0 = ((api.l7.ProtoBuf$v) arg1).I();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.l7.ProtoBuf$v) arg1).C();
                    ((api.l7.ProtoBuf$b$v$b) self).x(i0);
                case 12:
                    i0 = ((api.l7.ProtoBuf$v) arg1).L();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.l7.ProtoBuf$v) arg1).F();
                    ((api.l7.ProtoBuf$b$v$b) self).A(o0);
                case 14:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.l7.ProtoBuf$v.y(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** u(Ls7/e;Ls7/g;)Ll7/v$b; */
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
                        o1 = api.l7.ProtoBuf$v.t;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$v.class);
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
                    ((api.l7.ProtoBuf$b$v$b) self).t(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$v.class);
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
                    ((api.l7.ProtoBuf$b$v$b) self).t(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(I)Ll7/v$b; */
    public static Object v(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 8;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).m = arg1;
        return self;
    }

    /** w(Ll7/v$c;)Ll7/v$b; */
    public static Object w(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 4;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).l = arg1;
        return self;
    }

    /** x(I)Ll7/v$b; */
    public static Object x(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 16;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).n = arg1;
        return self;
    }

    /** y(I)Ll7/v$b; */
    public static Object y(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 1;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).j = arg1;
        return self;
    }

    /** z(I)Ll7/v$b; */
    public static Object z(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$v$b) self).i;
        i0 = i0 | 2;
        ((api.l7.ProtoBuf$b$v$b) self).i = i0;
        ((api.l7.ProtoBuf$b$v$b) self).k = arg1;
        return self;
    }
}
