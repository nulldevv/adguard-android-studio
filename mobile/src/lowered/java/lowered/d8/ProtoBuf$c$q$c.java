package lowered.d8;

/** ProtoBuf.java (d8.q$c) */
public final class ProtoBuf$c$q$c {
    public int k;
    /** Ljava/util/List; */
    public Object l;
    public boolean m;
    public int n;
    /** Ld8/q; */
    public Object o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    /** Ld8/q; */
    public Object u;
    public int v;
    /** Ld8/q; */
    public Object w;
    public int x;
    public int y;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$c) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$c$q$c) self).l = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$c$q$c) self).o = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$c$q$c) self).u = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$c$q$c) self).w = o0;
        ((api.d8.ProtoBuf$c$q$c) self).y();
        return;
    }

    /** s()Ld8/q$c; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$q$c.w();
        return o0;
    }

    /** w()Ld8/q$c; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$q$c.$allocate();
        ((api.d8.ProtoBuf$c$q$c) o0).$init();
        return o0;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).l;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$c$q$c) self).l = o0;
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$c$q$c) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        return;
    }

    /** A(Ld8/q;)Ld8/q$c; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).o;
                    o2 = api.d8.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).o;
                    o0 = api.d8.ProtoBuf$q.z0(o0);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) arg1).u();
                    ((api.d8.ProtoBuf$c$q$c) self).o = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$c$q$c) self).o = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$c$q$c) self).k = iA1;
                    return self;
            }
        }
    }

    /** B(Ld8/q;)Ld8/q$c; */
    public static Object B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$q.Y();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.d8.ProtoBuf$q.A(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).l;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.d8.ProtoBuf$q.A(arg1);
                    ((api.d8.ProtoBuf$c$q$c) self).l = o0;
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i0 = i0 & -2;
                    ((api.d8.ProtoBuf$c$q$c) self).k = i0;
                    block = 6; continue;
                case 5:
                    ((api.d8.ProtoBuf$c$q$c) self).x();
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).l;
                    o1 = api.d8.ProtoBuf$q.A(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 6:
                    i0 = ((api.d8.ProtoBuf$q) arg1).r0();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.d8.ProtoBuf$q) arg1).e0();
                    ((api.d8.ProtoBuf$c$q$c) self).J(i0);
                case 8:
                    i0 = ((api.d8.ProtoBuf$q) arg1).o0();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.d8.ProtoBuf$q) arg1).b0();
                    ((api.d8.ProtoBuf$c$q$c) self).H(i0);
                case 10:
                    i0 = ((api.d8.ProtoBuf$q) arg1).p0();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.d8.ProtoBuf$q) arg1).c0();
                    ((api.d8.ProtoBuf$c$q$c) self).A(o0);
                case 12:
                    i0 = ((api.d8.ProtoBuf$q) arg1).q0();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.d8.ProtoBuf$q) arg1).d0();
                    ((api.d8.ProtoBuf$c$q$c) self).I(i0);
                case 14:
                    i0 = ((api.d8.ProtoBuf$q) arg1).m0();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.d8.ProtoBuf$q) arg1).W();
                    ((api.d8.ProtoBuf$c$q$c) self).F(i0);
                case 16:
                    i0 = ((api.d8.ProtoBuf$q) arg1).v0();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.d8.ProtoBuf$q) arg1).i0();
                    ((api.d8.ProtoBuf$c$q$c) self).M(i0);
                case 18:
                    i0 = ((api.d8.ProtoBuf$q) arg1).w0();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.d8.ProtoBuf$q) arg1).j0();
                    ((api.d8.ProtoBuf$c$q$c) self).O(i0);
                case 20:
                    i0 = ((api.d8.ProtoBuf$q) arg1).u0();
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    i0 = ((api.d8.ProtoBuf$q) arg1).h0();
                    ((api.d8.ProtoBuf$c$q$c) self).L(i0);
                case 22:
                    i0 = ((api.d8.ProtoBuf$q) arg1).s0();
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = ((api.d8.ProtoBuf$q) arg1).f0();
                    ((api.d8.ProtoBuf$c$q$c) self).D(o0);
                case 24:
                    i0 = ((api.d8.ProtoBuf$q) arg1).t0();
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    i0 = ((api.d8.ProtoBuf$q) arg1).g0();
                    ((api.d8.ProtoBuf$c$q$c) self).K(i0);
                case 26:
                    i0 = ((api.d8.ProtoBuf$q) arg1).k0();
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = ((api.d8.ProtoBuf$q) arg1).R();
                    ((api.d8.ProtoBuf$c$q$c) self).z(o0);
                case 28:
                    i0 = ((api.d8.ProtoBuf$q) arg1).l0();
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    i0 = ((api.d8.ProtoBuf$q) arg1).S();
                    ((api.d8.ProtoBuf$c$q$c) self).E(i0);
                case 30:
                    i0 = ((api.d8.ProtoBuf$q) arg1).n0();
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i0 = ((api.d8.ProtoBuf$q) arg1).a0();
                    ((api.d8.ProtoBuf$c$q$c) self).G(i0);
                case 32:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$q.Q(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** C(Lk8/e;Lk8/g;)Ld8/q$c; */
    public static Object C(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$q.C;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$q.class);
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
                    ((api.d8.ProtoBuf$c$q$c) self).B(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$q.class);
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
                    ((api.d8.ProtoBuf$c$q$c) self).B(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(Ld8/q;)Ld8/q$c; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i1 = 512;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).u;
                    o2 = api.d8.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).u;
                    o0 = api.d8.ProtoBuf$q.z0(o0);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) arg1).u();
                    ((api.d8.ProtoBuf$c$q$c) self).u = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$c$q$c) self).u = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$c$q$c) self).k = iA1;
                    return self;
            }
        }
    }

    /** E(I)Ld8/q$c; */
    public static Object E(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 4096;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).x = arg1;
        return self;
    }

    /** F(I)Ld8/q$c; */
    public static Object F(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 32;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).q = arg1;
        return self;
    }

    /** G(I)Ld8/q$c; */
    public static Object G(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 8192;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).y = arg1;
        return self;
    }

    /** H(I)Ld8/q$c; */
    public static Object H(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 4;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).n = arg1;
        return self;
    }

    /** I(I)Ld8/q$c; */
    public static Object I(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 16;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).p = arg1;
        return self;
    }

    /** J(Z)Ld8/q$c; */
    public static Object J(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 2;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).m = arg1;
        return self;
    }

    /** K(I)Ld8/q$c; */
    public static Object K(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 1024;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).v = arg1;
        return self;
    }

    /** L(I)Ld8/q$c; */
    public static Object L(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 256;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).t = arg1;
        return self;
    }

    /** M(I)Ld8/q$c; */
    public static Object M(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 64;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).r = arg1;
        return self;
    }

    /** O(I)Ld8/q$c; */
    public static Object O(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
        i0 = i0 | 128;
        ((api.d8.ProtoBuf$c$q$c) self).k = i0;
        ((api.d8.ProtoBuf$c$q$c) self).s = arg1;
        return self;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$c$q$c) self).C(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$q$c) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$q$c) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$q$c) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$c$q$c) self).C(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$q$c) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$q.class);
        arg1 = ((api.d8.ProtoBuf$c$q$c) self).B(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$q$c) self).v();
        return o0;
    }

    /** t()Ld8/q; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).u();
                    i1 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/q; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$q.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$q) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).l;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$c$q$c) self).l = o2;
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i2 = i2 & -2;
                    ((api.d8.ProtoBuf$c$q$c) self).k = i2;
                case 2:
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).l;
                    api.d8.ProtoBuf$q.B(o0, o2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).m;
                    api.d8.ProtoBuf$q.C(o0, i2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 2;
                case 7:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).n;
                    api.d8.ProtoBuf$q.D(o0, i2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 4;
                case 9:
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).o;
                    api.d8.ProtoBuf$q.E(o0, o2);
                    i2 = i1 & 16;
                    i4 = 16;
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    i3 = i3 | 8;
                case 11:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).p;
                    api.d8.ProtoBuf$q.F(o0, i2);
                    i2 = i1 & 32;
                    i4 = 32;
                    if (i2 != i4) { block = 13; continue; }
                case 12:
                    i3 = i3 | 16;
                case 13:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).q;
                    api.d8.ProtoBuf$q.G(o0, i2);
                    i2 = i1 & 64;
                    i4 = 64;
                    if (i2 != i4) { block = 15; continue; }
                case 14:
                    i3 = i3 | 32;
                case 15:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).r;
                    api.d8.ProtoBuf$q.H(o0, i2);
                    i2 = i1 & 128;
                    i4 = 128;
                    if (i2 != i4) { block = 17; continue; }
                case 16:
                    i3 = i3 | 64;
                case 17:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).s;
                    api.d8.ProtoBuf$q.I(o0, i2);
                    i2 = i1 & 256;
                    i4 = 256;
                    if (i2 != i4) { block = 19; continue; }
                case 18:
                    i3 = i3 | 128;
                case 19:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).t;
                    api.d8.ProtoBuf$q.J(o0, i2);
                    i2 = i1 & 512;
                    i4 = 512;
                    if (i2 != i4) { block = 21; continue; }
                case 20:
                    i3 = i3 | 256;
                case 21:
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).u;
                    api.d8.ProtoBuf$q.K(o0, o2);
                    i2 = i1 & 1024;
                    i4 = 1024;
                    if (i2 != i4) { block = 23; continue; }
                case 22:
                    i3 = i3 | 512;
                case 23:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).v;
                    api.d8.ProtoBuf$q.L(o0, i2);
                    i2 = i1 & 2048;
                    i4 = 2048;
                    if (i2 != i4) { block = 25; continue; }
                case 24:
                    i3 = i3 | 1024;
                case 25:
                    o2 = ((api.d8.ProtoBuf$c$q$c) self).w;
                    api.d8.ProtoBuf$q.M(o0, o2);
                    i2 = i1 & 4096;
                    i4 = 4096;
                    if (i2 != i4) { block = 27; continue; }
                case 26:
                    i3 = i3 | 2048;
                case 27:
                    i2 = ((api.d8.ProtoBuf$c$q$c) self).x;
                    api.d8.ProtoBuf$q.N(o0, i2);
                    i2 = 8192;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 29; continue; }
                case 28:
                    i3 = i3 | 4096;
                case 29:
                    i1 = ((api.d8.ProtoBuf$c$q$c) self).y;
                    api.d8.ProtoBuf$q.O(o0, i1);
                    api.d8.ProtoBuf$q.P(o0, i3);
                    return o0;
            }
        }
    }

    /** v()Ld8/q$c; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$c$q$c.w();
        o1 = ((api.d8.ProtoBuf$c$q$c) self).u();
        o0 = ((api.d8.ProtoBuf$c$q$c) o0).B(o1);
        return o0;
    }

    /** z(Ld8/q;)Ld8/q$c; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    i1 = 2048;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).w;
                    o2 = api.d8.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$c$q$c) self).w;
                    o0 = api.d8.ProtoBuf$q.z0(o0);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) arg1).u();
                    ((api.d8.ProtoBuf$c$q$c) self).w = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$c$q$c) self).w = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$c$q$c) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$c$q$c) self).k = iA1;
                    return self;
            }
        }
    }
}
