package lowered.o7;

/** JvmProtoBuf.java (o7.a$d$b) */
public final class JvmProtoBuf$d$b {
    public int i;
    /** Lo7/a$b; */
    public Object j;
    /** Lo7/a$c; */
    public Object k;
    /** Lo7/a$c; */
    public Object l;
    /** Lo7/a$c; */
    public Object m;
    /** Lo7/a$c; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        o0 = api.o7.JvmProtoBuf$b.v();
        ((api.o7.JvmProtoBuf$d$b) self).j = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d$b) self).k = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d$b) self).l = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d$b) self).m = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d$b) self).n = o0;
        ((api.o7.JvmProtoBuf$d$b) self).s();
        return;
    }

    /** n()Lo7/a$d$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d$b.r();
        return o0;
    }

    /** r()Lo7/a$d$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d$b.$allocate();
        ((api.o7.JvmProtoBuf$d$b) o0).$init();
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        return;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$d$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$d$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$d.class);
        arg1 = ((api.o7.JvmProtoBuf$d$b) self).v(arg1);
        return arg1;
    }

    /** o()Lo7/a$d; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).p();
                    i1 = ((api.o7.JvmProtoBuf$d) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Lo7/a$d; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$d.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.o7.JvmProtoBuf$d) o0).$init$2(self, o1);
                    i1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o2 = ((api.o7.JvmProtoBuf$d$b) self).j;
                    api.o7.JvmProtoBuf$d.r(o0, o2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    o2 = ((api.o7.JvmProtoBuf$d$b) self).k;
                    api.o7.JvmProtoBuf$d.s(o0, o2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o2 = ((api.o7.JvmProtoBuf$d$b) self).l;
                    api.o7.JvmProtoBuf$d.t(o0, o2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    o2 = ((api.o7.JvmProtoBuf$d$b) self).m;
                    api.o7.JvmProtoBuf$d.u(o0, o2);
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    i3 = i3 | 16;
                case 11:
                    o1 = ((api.o7.JvmProtoBuf$d$b) self).n;
                    api.o7.JvmProtoBuf$d.v(o0, o1);
                    api.o7.JvmProtoBuf$d.w(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Lo7/a$d$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o7.JvmProtoBuf$d$b.r();
        o1 = ((api.o7.JvmProtoBuf$d$b) self).p();
        o0 = ((api.o7.JvmProtoBuf$d$b) o0).v(o1);
        return o0;
    }

    /** t(Lo7/a$c;)Lo7/a$d$b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).n;
                    o2 = api.o7.JvmProtoBuf$c.v();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).n;
                    o0 = api.o7.JvmProtoBuf$c.C(o0);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) o0).t(arg1);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) arg1).p();
                    ((api.o7.JvmProtoBuf$d$b) self).n = arg1;
                    block = 4; continue;
                case 3:
                    ((api.o7.JvmProtoBuf$d$b) self).n = arg1;
                case 4:
                    iA1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.o7.JvmProtoBuf$d$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** u(Lo7/a$b;)Lo7/a$d$b; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).j;
                    o2 = api.o7.JvmProtoBuf$b.v();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).j;
                    o0 = api.o7.JvmProtoBuf$b.C(o0);
                    arg1 = ((api.o7.JvmProtoBuf$b$b) o0).t(arg1);
                    arg1 = ((api.o7.JvmProtoBuf$b$b) arg1).p();
                    ((api.o7.JvmProtoBuf$d$b) self).j = arg1;
                    block = 4; continue;
                case 3:
                    ((api.o7.JvmProtoBuf$d$b) self).j = arg1;
                case 4:
                    iA1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.o7.JvmProtoBuf$d$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** v(Lo7/a$d;)Lo7/a$d$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$d.y();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$d) arg1).F();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.o7.JvmProtoBuf$d) arg1).A();
                    ((api.o7.JvmProtoBuf$d$b) self).u(o0);
                case 4:
                    i0 = ((api.o7.JvmProtoBuf$d) arg1).I();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.o7.JvmProtoBuf$d) arg1).D();
                    ((api.o7.JvmProtoBuf$d$b) self).z(o0);
                case 6:
                    i0 = ((api.o7.JvmProtoBuf$d) arg1).G();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.o7.JvmProtoBuf$d) arg1).B();
                    ((api.o7.JvmProtoBuf$d$b) self).x(o0);
                case 8:
                    i0 = ((api.o7.JvmProtoBuf$d) arg1).H();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.o7.JvmProtoBuf$d) arg1).C();
                    ((api.o7.JvmProtoBuf$d$b) self).y(o0);
                case 10:
                    i0 = ((api.o7.JvmProtoBuf$d) arg1).E();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.o7.JvmProtoBuf$d) arg1).z();
                    ((api.o7.JvmProtoBuf$d$b) self).t(o0);
                case 12:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.o7.JvmProtoBuf$d.x(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Ls7/e;Ls7/g;)Lo7/a$d$b; */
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
                        o1 = api.o7.JvmProtoBuf$d.s;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$d.class);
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
                    ((api.o7.JvmProtoBuf$d$b) self).v(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.o7.JvmProtoBuf$d.class);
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
                    ((api.o7.JvmProtoBuf$d$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Lo7/a$c;)Lo7/a$d$b; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).l;
                    o2 = api.o7.JvmProtoBuf$c.v();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).l;
                    o0 = api.o7.JvmProtoBuf$c.C(o0);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) o0).t(arg1);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) arg1).p();
                    ((api.o7.JvmProtoBuf$d$b) self).l = arg1;
                    block = 4; continue;
                case 3:
                    ((api.o7.JvmProtoBuf$d$b) self).l = arg1;
                case 4:
                    iA1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.o7.JvmProtoBuf$d$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** y(Lo7/a$c;)Lo7/a$d$b; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).m;
                    o2 = api.o7.JvmProtoBuf$c.v();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).m;
                    o0 = api.o7.JvmProtoBuf$c.C(o0);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) o0).t(arg1);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) arg1).p();
                    ((api.o7.JvmProtoBuf$d$b) self).m = arg1;
                    block = 4; continue;
                case 3:
                    ((api.o7.JvmProtoBuf$d$b) self).m = arg1;
                case 4:
                    iA1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.o7.JvmProtoBuf$d$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** z(Lo7/a$c;)Lo7/a$d$b; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).k;
                    o2 = api.o7.JvmProtoBuf$c.v();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.o7.JvmProtoBuf$d$b) self).k;
                    o0 = api.o7.JvmProtoBuf$c.C(o0);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) o0).t(arg1);
                    arg1 = ((api.o7.JvmProtoBuf$c$b) arg1).p();
                    ((api.o7.JvmProtoBuf$d$b) self).k = arg1;
                    block = 4; continue;
                case 3:
                    ((api.o7.JvmProtoBuf$d$b) self).k = arg1;
                case 4:
                    iA1 = ((api.o7.JvmProtoBuf$d$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.o7.JvmProtoBuf$d$b) self).i = iA1;
                    return self;
            }
        }
    }
}
