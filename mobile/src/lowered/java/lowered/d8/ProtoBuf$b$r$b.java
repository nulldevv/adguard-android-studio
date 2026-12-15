package lowered.d8;

/** ProtoBuf.java (d8.r$b) */
public final class ProtoBuf$b$r$b {
    public int k;
    public int l;
    public int m;
    /** Ljava/util/List; */
    public Object n;
    /** Ld8/q; */
    public Object o;
    public int p;
    /** Ld8/q; */
    public Object q;
    public int r;
    /** Ljava/util/List; */
    public Object s;
    /** Ljava/util/List; */
    public Object t;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$c) self).$init();
        i0 = 6;
        ((api.d8.ProtoBuf$b$r$b) self).l = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$r$b) self).n = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$b$r$b) self).o = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$b$r$b) self).q = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$r$b) self).s = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$r$b) self).t = o0;
        ((api.d8.ProtoBuf$b$r$b) self).A();
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        return;
    }

    /** s()Ld8/r$b; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$r$b.w();
        return o0;
    }

    /** w()Ld8/r$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$r$b.$allocate();
        ((api.d8.ProtoBuf$b$r$b) o0).$init();
        return o0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).n;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$r$b) self).n = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = 256;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).t;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$r$b) self).t = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** B(Ld8/q;)Ld8/r$b; */
    public static Object B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).q;
                    o2 = api.d8.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).q;
                    o0 = api.d8.ProtoBuf$q.z0(o0);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) arg1).u();
                    ((api.d8.ProtoBuf$b$r$b) self).q = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$r$b) self).q = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$r$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** C(Ld8/r;)Ld8/r$b; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$r.R();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$r) arg1).g0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$r) arg1).V();
                    ((api.d8.ProtoBuf$b$r$b) self).G(i0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$r) arg1).h0();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.d8.ProtoBuf$r) arg1).W();
                    ((api.d8.ProtoBuf$b$r$b) self).H(i0);
                case 6:
                    o0 = api.d8.ProtoBuf$r.C(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).n;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.d8.ProtoBuf$r.C(arg1);
                    ((api.d8.ProtoBuf$b$r$b) self).n = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 & -5;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                    block = 10; continue;
                case 9:
                    ((api.d8.ProtoBuf$b$r$b) self).y();
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).n;
                    o1 = api.d8.ProtoBuf$r.C(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 10:
                    i0 = ((api.d8.ProtoBuf$r) arg1).i0();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.d8.ProtoBuf$r) arg1).b0();
                    ((api.d8.ProtoBuf$b$r$b) self).E(o0);
                case 12:
                    i0 = ((api.d8.ProtoBuf$r) arg1).j0();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.d8.ProtoBuf$r) arg1).c0();
                    ((api.d8.ProtoBuf$b$r$b) self).I(i0);
                case 14:
                    i0 = ((api.d8.ProtoBuf$r) arg1).e0();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.d8.ProtoBuf$r) arg1).T();
                    ((api.d8.ProtoBuf$b$r$b) self).B(o0);
                case 16:
                    i0 = ((api.d8.ProtoBuf$r) arg1).f0();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.d8.ProtoBuf$r) arg1).U();
                    ((api.d8.ProtoBuf$b$r$b) self).F(i0);
                case 18:
                    o0 = api.d8.ProtoBuf$r.I(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 22; continue; }
                case 19:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).s;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.d8.ProtoBuf$r.I(arg1);
                    ((api.d8.ProtoBuf$b$r$b) self).s = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 & -129;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                    block = 22; continue;
                case 21:
                    ((api.d8.ProtoBuf$b$r$b) self).x();
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).s;
                    o1 = api.d8.ProtoBuf$r.I(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 22:
                    o0 = api.d8.ProtoBuf$r.K(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 26; continue; }
                case 23:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).t;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.d8.ProtoBuf$r.K(arg1);
                    ((api.d8.ProtoBuf$b$r$b) self).t = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 & -257;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                    block = 26; continue;
                case 25:
                    ((api.d8.ProtoBuf$b$r$b) self).z();
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).t;
                    o1 = api.d8.ProtoBuf$r.K(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 26:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$r.N(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** D(Lk8/e;Lk8/g;)Ld8/r$b; */
    public static Object D(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$r.x;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$r.class);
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
                    ((api.d8.ProtoBuf$b$r$b) self).C(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$r.class);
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
                    ((api.d8.ProtoBuf$b$r$b) self).C(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** E(Ld8/q;)Ld8/r$b; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).o;
                    o2 = api.d8.ProtoBuf$q.Y();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).o;
                    o0 = api.d8.ProtoBuf$q.z0(o0);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$c$q$c) arg1).u();
                    ((api.d8.ProtoBuf$b$r$b) self).o = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$r$b) self).o = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$r$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** F(I)Ld8/r$b; */
    public static Object F(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
        i0 = i0 | 64;
        ((api.d8.ProtoBuf$b$r$b) self).k = i0;
        ((api.d8.ProtoBuf$b$r$b) self).r = arg1;
        return self;
    }

    /** G(I)Ld8/r$b; */
    public static Object G(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
        i0 = i0 | 1;
        ((api.d8.ProtoBuf$b$r$b) self).k = i0;
        ((api.d8.ProtoBuf$b$r$b) self).l = arg1;
        return self;
    }

    /** H(I)Ld8/r$b; */
    public static Object H(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
        i0 = i0 | 2;
        ((api.d8.ProtoBuf$b$r$b) self).k = i0;
        ((api.d8.ProtoBuf$b$r$b) self).m = arg1;
        return self;
    }

    /** I(I)Ld8/r$b; */
    public static Object I(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
        i0 = i0 | 16;
        ((api.d8.ProtoBuf$b$r$b) self).k = i0;
        ((api.d8.ProtoBuf$b$r$b) self).p = arg1;
        return self;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$r$b) self).D(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$r$b) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$r$b) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$r$b) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$r$b) self).D(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$r$b) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$r.class);
        arg1 = ((api.d8.ProtoBuf$b$r$b) self).C(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$r$b) self).v();
        return o0;
    }

    /** t()Ld8/r; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$r$b) self).u();
                    i1 = ((api.d8.ProtoBuf$r) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/r; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$r.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$r) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.d8.ProtoBuf$b$r$b) self).l;
                    api.d8.ProtoBuf$r.A(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.d8.ProtoBuf$b$r$b) self).m;
                    api.d8.ProtoBuf$r.B(o0, i2);
                    i2 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i4 = 4;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).n;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$b$r$b) self).n = o2;
                    i2 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i2 = i2 & -5;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i2;
                case 7:
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).n;
                    api.d8.ProtoBuf$r.D(o0, o2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    i3 = i3 | 4;
                case 9:
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).o;
                    api.d8.ProtoBuf$r.E(o0, o2);
                    i2 = i1 & 16;
                    i4 = 16;
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    i3 = i3 | 8;
                case 11:
                    i2 = ((api.d8.ProtoBuf$b$r$b) self).p;
                    api.d8.ProtoBuf$r.F(o0, i2);
                    i2 = i1 & 32;
                    i4 = 32;
                    if (i2 != i4) { block = 13; continue; }
                case 12:
                    i3 = i3 | 16;
                case 13:
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).q;
                    api.d8.ProtoBuf$r.G(o0, o2);
                    i2 = 64;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i3 = i3 | 32;
                case 15:
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).r;
                    api.d8.ProtoBuf$r.H(o0, i1);
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i2 = 128;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    o1 = ((api.d8.ProtoBuf$b$r$b) self).s;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$b$r$b) self).s = o1;
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = i1 & -129;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i1;
                case 17:
                    o1 = ((api.d8.ProtoBuf$b$r$b) self).s;
                    api.d8.ProtoBuf$r.J(o0, o1);
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    o1 = ((api.d8.ProtoBuf$b$r$b) self).t;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$b$r$b) self).t = o1;
                    i1 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = i1 & -257;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i1;
                case 19:
                    o1 = ((api.d8.ProtoBuf$b$r$b) self).t;
                    api.d8.ProtoBuf$r.L(o0, o1);
                    api.d8.ProtoBuf$r.M(o0, i3);
                    return o0;
            }
        }
    }

    /** v()Ld8/r$b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$r$b.w();
        o1 = ((api.d8.ProtoBuf$b$r$b) self).u();
        o0 = ((api.d8.ProtoBuf$b$r$b) o0).C(o1);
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
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i1 = 128;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$r$b) self).s;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$r$b) self).s = o0;
                    i0 = ((api.d8.ProtoBuf$b$r$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$r$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }
}
