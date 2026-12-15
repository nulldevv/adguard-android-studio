package lowered.l7;

/** ProtoBuf.java (l7.b$b$c$b) */
public final class b$b$c$b {
    public int i;
    /** Ll7/b$b$c$c; */
    public Object j;
    public long k;
    public float l;
    public double m;
    public int n;
    public int o;
    public int p;
    /** Ll7/b; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    public int s;
    public int t;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        o0 = api.l7.ProtoBuf$b$c$c.BYTE;
        ((api.l7.b$b$c$b) self).j = o0;
        o0 = api.l7.ProtoBuf$b.z();
        ((api.l7.b$b$c$b) self).q = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.b$b$c$b) self).r = o0;
        ((api.l7.b$b$c$b) self).t();
        return;
    }

    /** n()Ll7/b$b$c$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.l7.b$b$c$b.r();
        return o0;
    }

    /** r()Ll7/b$b$c$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.l7.b$b$c$b.$allocate();
        ((api.l7.b$b$c$b) o0).$init();
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        return;
    }

    /** A(I)Ll7/b$b$c$b; */
    public static Object A(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 64;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).p = arg1;
        return self;
    }

    /** B(I)Ll7/b$b$c$b; */
    public static Object B(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 1024;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).t = arg1;
        return self;
    }

    /** C(F)Ll7/b$b$c$b; */
    public static Object C(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 4;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).l = Float.intBitsToFloat(bits1);
        return self;
    }

    /** D(J)Ll7/b$b$c$b; */
    public static Object D(Object self, long arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 2;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).k = arg1;
        return self;
    }

    /** E(I)Ll7/b$b$c$b; */
    public static Object E(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 16;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).n = arg1;
        return self;
    }

    /** F(Ll7/b$b$c$c;)Ll7/b$b$c$b; */
    public static Object F(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 1;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).j = arg1;
        return self;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.b$b$c$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b$b$c$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b$b$c$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b$b$c$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l7.b$b$c$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.b$b$c$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$b$c$b$b$c.class);
        arg1 = ((api.l7.b$b$c$b) self).v(arg1);
        return arg1;
    }

    /** o()Ll7/b$b$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.b$b$c$b) self).p();
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ll7/b$b$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$b$c$b$b$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.l7.ProtoBuf$b$c$b$b$c) o0).$init$2(self, o1);
                    i1 = ((api.l7.b$b$c$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o2 = ((api.l7.b$b$c$b) self).j;
                    api.l7.ProtoBuf$b$c$b$b$c.r(o0, o2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    l4 = ((api.l7.b$b$c$b) self).k;
                    api.l7.ProtoBuf$b$c$b$b$c.s(o0, l4);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    i2 = Float.floatToRawIntBits(((api.l7.b$b$c$b) self).l);
                    api.l7.ProtoBuf$b$c$b$b$c.t(o0, Float.intBitsToFloat(i2));
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    l4 = Double.doubleToRawLongBits(((api.l7.b$b$c$b) self).m);
                    api.l7.ProtoBuf$b$c$b$b$c.u(o0, Double.longBitsToDouble(l4));
                    i2 = i1 & 16;
                    i4 = 16;
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    i3 = i3 | 16;
                case 11:
                    i2 = ((api.l7.b$b$c$b) self).n;
                    api.l7.ProtoBuf$b$c$b$b$c.v(o0, i2);
                    i2 = i1 & 32;
                    i4 = 32;
                    if (i2 != i4) { block = 13; continue; }
                case 12:
                    i3 = i3 | 32;
                case 13:
                    i2 = ((api.l7.b$b$c$b) self).o;
                    api.l7.ProtoBuf$b$c$b$b$c.w(o0, i2);
                    i2 = i1 & 64;
                    i4 = 64;
                    if (i2 != i4) { block = 15; continue; }
                case 14:
                    i3 = i3 | 64;
                case 15:
                    i2 = ((api.l7.b$b$c$b) self).p;
                    api.l7.ProtoBuf$b$c$b$b$c.x(o0, i2);
                    i2 = i1 & 128;
                    i4 = 128;
                    if (i2 != i4) { block = 17; continue; }
                case 16:
                    i3 = i3 | 128;
                case 17:
                    o2 = ((api.l7.b$b$c$b) self).q;
                    api.l7.ProtoBuf$b$c$b$b$c.y(o0, o2);
                    i2 = ((api.l7.b$b$c$b) self).i;
                    i4 = 256;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 19; continue; }
                case 18:
                    o2 = ((api.l7.b$b$c$b) self).r;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.b$b$c$b) self).r = o2;
                    i2 = ((api.l7.b$b$c$b) self).i;
                    i2 = i2 & -257;
                    ((api.l7.b$b$c$b) self).i = i2;
                case 19:
                    o2 = ((api.l7.b$b$c$b) self).r;
                    api.l7.ProtoBuf$b$c$b$b$c.A(o0, o2);
                    i2 = i1 & 512;
                    i4 = 512;
                    if (i2 != i4) { block = 21; continue; }
                case 20:
                    i3 = i3 | 256;
                case 21:
                    i2 = ((api.l7.b$b$c$b) self).s;
                    api.l7.ProtoBuf$b$c$b$b$c.B(o0, i2);
                    i2 = 1024;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i3 = i3 | 512;
                case 23:
                    i1 = ((api.l7.b$b$c$b) self).t;
                    api.l7.ProtoBuf$b$c$b$b$c.C(o0, i1);
                    api.l7.ProtoBuf$b$c$b$b$c.D(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Ll7/b$b$c$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l7.b$b$c$b.r();
        o1 = ((api.l7.b$b$c$b) self).p();
        o0 = ((api.l7.b$b$c$b) o0).v(o1);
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
                    i0 = ((api.l7.b$b$c$b) self).i;
                    i1 = 256;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.l7.b$b$c$b) self).r;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.l7.b$b$c$b) self).r = o0;
                    i0 = ((api.l7.b$b$c$b) self).i;
                    i0 = i0 | i1;
                    ((api.l7.b$b$c$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** u(Ll7/b;)Ll7/b$b$c$b; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.b$b$c$b) self).i;
                    i1 = 128;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.l7.b$b$c$b) self).q;
                    o2 = api.l7.ProtoBuf$b.z();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.l7.b$b$c$b) self).q;
                    o0 = api.l7.ProtoBuf$b.E(o0);
                    arg1 = ((api.l7.ProtoBuf$c$b$c) o0).u(arg1);
                    arg1 = ((api.l7.ProtoBuf$c$b$c) arg1).p();
                    ((api.l7.b$b$c$b) self).q = arg1;
                    block = 4; continue;
                case 3:
                    ((api.l7.b$b$c$b) self).q = arg1;
                case 4:
                    iA1 = ((api.l7.b$b$c$b) self).i;
                    iA1 = iA1 | i1;
                    ((api.l7.b$b$c$b) self).i = iA1;
                    return self;
            }
        }
    }

    /** v(Ll7/b$b$c;)Ll7/b$b$c$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l7.ProtoBuf$b$c$b$b$c.L();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).d0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).S();
                    ((api.l7.b$b$c$b) self).F(o0);
                case 4:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).b0();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    l0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).Q();
                    ((api.l7.b$b$c$b) self).D(l0);
                case 6:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).a0();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.l7.ProtoBuf$b$c$b$b$c) arg1).P());
                    ((api.l7.b$b$c$b) self).C(Float.intBitsToFloat(i0));
                case 8:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).X();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    l0 = Double.doubleToRawLongBits(((api.l7.ProtoBuf$b$c$b$b$c) arg1).M());
                    ((api.l7.b$b$c$b) self).z(Double.longBitsToDouble(l0));
                case 10:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).c0();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).R();
                    ((api.l7.b$b$c$b) self).E(i0);
                case 12:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).V();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).K();
                    ((api.l7.b$b$c$b) self).y(i0);
                case 14:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).Y();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).N();
                    ((api.l7.b$b$c$b) self).A(i0);
                case 16:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).T();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).F();
                    ((api.l7.b$b$c$b) self).u(o0);
                case 18:
                    o0 = api.l7.ProtoBuf$b$c$b$b$c.z(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 22; continue; }
                case 19:
                    o0 = ((api.l7.b$b$c$b) self).r;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.l7.ProtoBuf$b$c$b$b$c.z(arg1);
                    ((api.l7.b$b$c$b) self).r = o0;
                    i0 = ((api.l7.b$b$c$b) self).i;
                    i0 = i0 & -257;
                    ((api.l7.b$b$c$b) self).i = i0;
                    block = 22; continue;
                case 21:
                    ((api.l7.b$b$c$b) self).s();
                    o0 = ((api.l7.b$b$c$b) self).r;
                    o1 = api.l7.ProtoBuf$b$c$b$b$c.z(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 22:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).U();
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).G();
                    ((api.l7.b$b$c$b) self).x(i0);
                case 24:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).Z();
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).O();
                    ((api.l7.b$b$c$b) self).B(i0);
                case 26:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.l7.ProtoBuf$b$c$b$b$c.E(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Ls7/e;Ls7/g;)Ll7/b$b$c$b; */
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
                        o1 = api.l7.ProtoBuf$b$c$b$b$c.y;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$b$c$b$b$c.class);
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
                    ((api.l7.b$b$c$b) self).v(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$b$c$b$b$c.class);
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
                    ((api.l7.b$b$c$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(I)Ll7/b$b$c$b; */
    public static Object x(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 512;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).s = arg1;
        return self;
    }

    /** y(I)Ll7/b$b$c$b; */
    public static Object y(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 32;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).o = arg1;
        return self;
    }

    /** z(D)Ll7/b$b$c$b; */
    public static Object z(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        i0 = ((api.l7.b$b$c$b) self).i;
        i0 = i0 | 8;
        ((api.l7.b$b$c$b) self).i = i0;
        ((api.l7.b$b$c$b) self).m = Double.longBitsToDouble(bits1);
        return self;
    }
}
