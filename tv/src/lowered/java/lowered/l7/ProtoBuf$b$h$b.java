package lowered.l7;

/** ProtoBuf.java (l7.h$b) */
public final class ProtoBuf$b$h$b {
    public int i;
    public int j;
    public int k;
    /** Ll7/h$c; */
    public Object l;
    /** Ll7/q; */
    public Object m;
    public int n;
    /** Ljava/util/List; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        o0 = api.l7.ProtoBuf$c$h$c.TRUE;
        ((api.l7.ProtoBuf$b$h$b) self).l = o0;
        o0 = api.l7.ProtoBuf$q.Y();
        ((api.l7.ProtoBuf$b$h$b) self).m = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$b$h$b) self).o = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$b$h$b) self).p = o0;
        ((api.l7.ProtoBuf$b$h$b) self).u();
        return;
    }

    /** n()Ll7/h$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$h$b.r();
        return o0;
    }

    /** r()Ll7/h$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$h$b.$allocate();
        ((api.l7.ProtoBuf$b$h$b) o0).$init();
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        return;
    }

    /** A(I)Ll7/h$b; */
    public static Object A(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
        i0 = i0 | 16;
        ((api.l7.ProtoBuf$b$h$b) self).i = i0;
        ((api.l7.ProtoBuf$b$h$b) self).n = arg1;
        return self;
    }

    /** B(I)Ll7/h$b; */
    public static Object B(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
        i0 = i0 | 2;
        ((api.l7.ProtoBuf$b$h$b) self).i = i0;
        ((api.l7.ProtoBuf$b$h$b) self).k = arg1;
        return self;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$h$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$h$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$h$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$h$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$h$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$h$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$h.class);
        arg1 = ((api.l7.ProtoBuf$b$h$b) self).v(arg1);
        return arg1;
    }

    /** o()Ll7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).p();
                    i1 = ((api.l7.ProtoBuf$h) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ll7/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$h.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.l7.ProtoBuf$h) o0).$init$2(self, o1);
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.l7.ProtoBuf$b$h$b) self).j;
                    api.l7.ProtoBuf$h.r(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.l7.ProtoBuf$b$h$b) self).k;
                    api.l7.ProtoBuf$h.s(o0, i2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o2 = ((api.l7.ProtoBuf$b$h$b) self).l;
                    api.l7.ProtoBuf$h.t(o0, o2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    o2 = ((api.l7.ProtoBuf$b$h$b) self).m;
                    api.l7.ProtoBuf$h.u(o0, o2);
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    i3 = i3 | 16;
                case 11:
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).n;
                    api.l7.ProtoBuf$h.v(o0, i1);
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    o1 = ((api.l7.ProtoBuf$b$h$b) self).o;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.l7.ProtoBuf$b$h$b) self).o = o1;
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i1 = i1 & -33;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i1;
                case 13:
                    o1 = ((api.l7.ProtoBuf$b$h$b) self).o;
                    api.l7.ProtoBuf$h.x(o0, o1);
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i2 = 64;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    o1 = ((api.l7.ProtoBuf$b$h$b) self).p;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.l7.ProtoBuf$b$h$b) self).p = o1;
                    i1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i1 = i1 & -65;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i1;
                case 15:
                    o1 = ((api.l7.ProtoBuf$b$h$b) self).p;
                    api.l7.ProtoBuf$h.z(o0, o1);
                    api.l7.ProtoBuf$h.A(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ll7/h$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l7.ProtoBuf$b$h$b.r();
        o1 = ((api.l7.ProtoBuf$b$h$b) self).p();
        o0 = ((api.l7.ProtoBuf$b$h$b) o0).v(o1);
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
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.l7.ProtoBuf$b$h$b) self).o;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.l7.ProtoBuf$b$h$b) self).o = o0;
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i0 = i0 | i1;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i0;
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
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i1 = 64;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.l7.ProtoBuf$b$h$b) self).p;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.l7.ProtoBuf$b$h$b) self).p = o0;
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i0 = i0 | i1;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** v(Ll7/h;)Ll7/h$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$h.F();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.l7.ProtoBuf$h) arg1).N();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$h) arg1).G();
                    ((api.l7.ProtoBuf$b$h$b) self).z(i0);
                case 4:
                    i0 = ((api.l7.ProtoBuf$h) arg1).Q();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.l7.ProtoBuf$h) arg1).L();
                    ((api.l7.ProtoBuf$b$h$b) self).B(i0);
                case 6:
                    i0 = ((api.l7.ProtoBuf$h) arg1).M();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.l7.ProtoBuf$h) arg1).E();
                    ((api.l7.ProtoBuf$b$h$b) self).y(o0);
                case 8:
                    i0 = ((api.l7.ProtoBuf$h) arg1).O();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.l7.ProtoBuf$h) arg1).H();
                    ((api.l7.ProtoBuf$b$h$b) self).x(o0);
                case 10:
                    i0 = ((api.l7.ProtoBuf$h) arg1).P();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.l7.ProtoBuf$h) arg1).I();
                    ((api.l7.ProtoBuf$b$h$b) self).A(i0);
                case 12:
                    o0 = api.l7.ProtoBuf$h.w(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).o;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.l7.ProtoBuf$h.w(arg1);
                    ((api.l7.ProtoBuf$b$h$b) self).o = o0;
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i0 = i0 & -33;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i0;
                    block = 16; continue;
                case 15:
                    ((api.l7.ProtoBuf$b$h$b) self).s();
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).o;
                    o1 = api.l7.ProtoBuf$h.w(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 16:
                    o0 = api.l7.ProtoBuf$h.y(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).p;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.l7.ProtoBuf$h.y(arg1);
                    ((api.l7.ProtoBuf$b$h$b) self).p = o0;
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i0 = i0 & -65;
                    ((api.l7.ProtoBuf$b$h$b) self).i = i0;
                    block = 20; continue;
                case 19:
                    ((api.l7.ProtoBuf$b$h$b) self).t();
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).p;
                    o1 = api.l7.ProtoBuf$h.y(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 20:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.l7.ProtoBuf$h.B(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Ls7/e;Ls7/g;)Ll7/h$b; */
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
                        o1 = api.l7.ProtoBuf$h.u;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$h.class);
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
                    ((api.l7.ProtoBuf$b$h$b) self).v(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$h.class);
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
                    ((api.l7.ProtoBuf$b$h$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Ll7/q;)Ll7/h$b; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).m;
                    o2 = api.l7.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.l7.ProtoBuf$b$h$b) self).m;
                    o0 = api.l7.ProtoBuf$q.z0(o0);
                    arg1 = ((api.l7.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.l7.ProtoBuf$c$q$c) arg1).u();
                    ((api.l7.ProtoBuf$b$h$b) self).m = arg1;
                    block = 4; continue;
                case 3:
                    ((api.l7.ProtoBuf$b$h$b) self).m = arg1;
                case 4:
                    iA1 = ((api.l7.ProtoBuf$b$h$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.l7.ProtoBuf$b$h$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** y(Ll7/h$c;)Ll7/h$b; */
    public static Object y(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
        i0 = i0 | 4;
        ((api.l7.ProtoBuf$b$h$b) self).i = i0;
        ((api.l7.ProtoBuf$b$h$b) self).l = arg1;
        return self;
    }

    /** z(I)Ll7/h$b; */
    public static Object z(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$h$b) self).i;
        i0 = i0 | 1;
        ((api.l7.ProtoBuf$b$h$b) self).i = i0;
        ((api.l7.ProtoBuf$b$h$b) self).j = arg1;
        return self;
    }
}
