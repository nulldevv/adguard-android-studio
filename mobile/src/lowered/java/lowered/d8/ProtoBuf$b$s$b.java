package lowered.d8;

/** ProtoBuf.java (d8.s$b) */
public final class ProtoBuf$b$s$b {
    public int k;
    public int l;
    public int m;
    public boolean n;
    /** Ld8/s$c; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$c) self).$init();
        o0 = api.d8.ProtoBuf$c$s$c.INV;
        ((api.d8.ProtoBuf$b$s$b) self).o = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$s$b) self).p = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$s$b) self).q = o0;
        ((api.d8.ProtoBuf$b$s$b) self).z();
        return;
    }

    /** s()Ld8/s$b; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$s$b.w();
        return o0;
    }

    /** w()Ld8/s$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$s$b.$allocate();
        ((api.d8.ProtoBuf$b$s$b) o0).$init();
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        return;
    }

    /** A(Ld8/s;)Ld8/s$b; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$s.K();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$s) arg1).U();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$s) arg1).M();
                    ((api.d8.ProtoBuf$b$s$b) self).C(i0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$s) arg1).V();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.d8.ProtoBuf$s) arg1).N();
                    ((api.d8.ProtoBuf$b$s$b) self).D(i0);
                case 6:
                    i0 = ((api.d8.ProtoBuf$s) arg1).W();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.d8.ProtoBuf$s) arg1).O();
                    ((api.d8.ProtoBuf$b$s$b) self).E(i0);
                case 8:
                    i0 = ((api.d8.ProtoBuf$s) arg1).Y();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.d8.ProtoBuf$s) arg1).T();
                    ((api.d8.ProtoBuf$b$s$b) self).F(o0);
                case 10:
                    o0 = api.d8.ProtoBuf$s.E(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 14; continue; }
                case 11:
                    o0 = ((api.d8.ProtoBuf$b$s$b) self).p;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.d8.ProtoBuf$s.E(arg1);
                    ((api.d8.ProtoBuf$b$s$b) self).p = o0;
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i0 = i0 & -17;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i0;
                    block = 14; continue;
                case 13:
                    ((api.d8.ProtoBuf$b$s$b) self).y();
                    o0 = ((api.d8.ProtoBuf$b$s$b) self).p;
                    o1 = api.d8.ProtoBuf$s.E(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 14:
                    o0 = api.d8.ProtoBuf$s.G(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.d8.ProtoBuf$b$s$b) self).q;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.d8.ProtoBuf$s.G(arg1);
                    ((api.d8.ProtoBuf$b$s$b) self).q = o0;
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i0 = i0 & -33;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i0;
                    block = 18; continue;
                case 17:
                    ((api.d8.ProtoBuf$b$s$b) self).x();
                    o0 = ((api.d8.ProtoBuf$b$s$b) self).q;
                    o1 = api.d8.ProtoBuf$s.G(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 18:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$s.J(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** B(Lk8/e;Lk8/g;)Ld8/s$b; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$s.v;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$s.class);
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
                    ((api.d8.ProtoBuf$b$s$b) self).A(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$s.class);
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
                    ((api.d8.ProtoBuf$b$s$b) self).A(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** C(I)Ld8/s$b; */
    public static Object C(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
        i0 = i0 | 1;
        ((api.d8.ProtoBuf$b$s$b) self).k = i0;
        ((api.d8.ProtoBuf$b$s$b) self).l = arg1;
        return self;
    }

    /** D(I)Ld8/s$b; */
    public static Object D(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
        i0 = i0 | 2;
        ((api.d8.ProtoBuf$b$s$b) self).k = i0;
        ((api.d8.ProtoBuf$b$s$b) self).m = arg1;
        return self;
    }

    /** E(Z)Ld8/s$b; */
    public static Object E(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
        i0 = i0 | 4;
        ((api.d8.ProtoBuf$b$s$b) self).k = i0;
        ((api.d8.ProtoBuf$b$s$b) self).n = arg1;
        return self;
    }

    /** F(Ld8/s$c;)Ld8/s$b; */
    public static Object F(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
        i0 = i0 | 8;
        ((api.d8.ProtoBuf$b$s$b) self).k = i0;
        ((api.d8.ProtoBuf$b$s$b) self).o = arg1;
        return self;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$s$b) self).B(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$s$b) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$s$b) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$s$b) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$s$b) self).B(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$s$b) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$s.class);
        arg1 = ((api.d8.ProtoBuf$b$s$b) self).A(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$s$b) self).v();
        return o0;
    }

    /** t()Ld8/s; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$s$b) self).u();
                    i1 = ((api.d8.ProtoBuf$s) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/s; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$s.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$s) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.d8.ProtoBuf$b$s$b) self).l;
                    api.d8.ProtoBuf$s.A(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.d8.ProtoBuf$b$s$b) self).m;
                    api.d8.ProtoBuf$s.B(o0, i2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    i2 = ((api.d8.ProtoBuf$b$s$b) self).n;
                    api.d8.ProtoBuf$s.C(o0, i2);
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    o1 = ((api.d8.ProtoBuf$b$s$b) self).o;
                    api.d8.ProtoBuf$s.D(o0, o1);
                    i1 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.d8.ProtoBuf$b$s$b) self).p;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$b$s$b) self).p = o1;
                    i1 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i1 = i1 & -17;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i1;
                case 11:
                    o1 = ((api.d8.ProtoBuf$b$s$b) self).p;
                    api.d8.ProtoBuf$s.F(o0, o1);
                    i1 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    o1 = ((api.d8.ProtoBuf$b$s$b) self).q;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$b$s$b) self).q = o1;
                    i1 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i1 = i1 & -33;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i1;
                case 13:
                    o1 = ((api.d8.ProtoBuf$b$s$b) self).q;
                    api.d8.ProtoBuf$s.H(o0, o1);
                    api.d8.ProtoBuf$s.I(o0, i3);
                    return o0;
            }
        }
    }

    /** v()Ld8/s$b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$s$b.w();
        o1 = ((api.d8.ProtoBuf$b$s$b) self).u();
        o0 = ((api.d8.ProtoBuf$b$s$b) o0).A(o1);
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
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$s$b) self).q;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$s$b) self).q = o0;
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$s$b) self).p;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$s$b) self).p = o0;
                    i0 = ((api.d8.ProtoBuf$b$s$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$s$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }
}
