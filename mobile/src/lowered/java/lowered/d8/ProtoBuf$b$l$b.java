package lowered.d8;

/** ProtoBuf.java (d8.l$b) */
public final class ProtoBuf$b$l$b {
    public int k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** Ld8/t; */
    public Object o;
    /** Ld8/w; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$c) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$l$b) self).l = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$l$b) self).m = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$l$b) self).n = o0;
        o0 = api.d8.ProtoBuf$t.w();
        ((api.d8.ProtoBuf$b$l$b) self).o = o0;
        o0 = api.d8.ProtoBuf$w.u();
        ((api.d8.ProtoBuf$b$l$b) self).p = o0;
        ((api.d8.ProtoBuf$b$l$b) self).A();
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        return;
    }

    /** s()Ld8/l$b; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$l$b.w();
        return o0;
    }

    /** w()Ld8/l$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$l$b.$allocate();
        ((api.d8.ProtoBuf$b$l$b) o0).$init();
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
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).l;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).l = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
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
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).m;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).m = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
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
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).n;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).n = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** B(Ld8/l;)Ld8/l$b; */
    public static Object B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$l.K();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.d8.ProtoBuf$l.A(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).l;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.d8.ProtoBuf$l.A(arg1);
                    ((api.d8.ProtoBuf$b$l$b) self).l = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 & -2;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
                    block = 6; continue;
                case 5:
                    ((api.d8.ProtoBuf$b$l$b) self).x();
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).l;
                    o1 = api.d8.ProtoBuf$l.A(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 6:
                    o0 = api.d8.ProtoBuf$l.C(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).m;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.d8.ProtoBuf$l.C(arg1);
                    ((api.d8.ProtoBuf$b$l$b) self).m = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 & -3;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
                    block = 10; continue;
                case 9:
                    ((api.d8.ProtoBuf$b$l$b) self).y();
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).m;
                    o1 = api.d8.ProtoBuf$l.C(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 10:
                    o0 = api.d8.ProtoBuf$l.E(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 14; continue; }
                case 11:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).n;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.d8.ProtoBuf$l.E(arg1);
                    ((api.d8.ProtoBuf$b$l$b) self).n = o0;
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i0 = i0 & -5;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i0;
                    block = 14; continue;
                case 13:
                    ((api.d8.ProtoBuf$b$l$b) self).z();
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).n;
                    o1 = api.d8.ProtoBuf$l.E(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 14:
                    i0 = ((api.d8.ProtoBuf$l) arg1).Y();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.d8.ProtoBuf$l) arg1).V();
                    ((api.d8.ProtoBuf$b$l$b) self).D(o0);
                case 16:
                    i0 = ((api.d8.ProtoBuf$l) arg1).Z();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.d8.ProtoBuf$l) arg1).W();
                    ((api.d8.ProtoBuf$b$l$b) self).E(o0);
                case 18:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$l.J(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** C(Lk8/e;Lk8/g;)Ld8/l$b; */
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
                        o1 = api.d8.ProtoBuf$l.t;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$l.class);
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
                    ((api.d8.ProtoBuf$b$l$b) self).B(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$l.class);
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
                    ((api.d8.ProtoBuf$b$l$b) self).B(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(Ld8/t;)Ld8/l$b; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).o;
                    o2 = api.d8.ProtoBuf$t.w();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).o;
                    o0 = api.d8.ProtoBuf$t.E(o0);
                    arg1 = ((api.d8.ProtoBuf$b$t$b) o0).u(arg1);
                    arg1 = ((api.d8.ProtoBuf$b$t$b) arg1).p();
                    ((api.d8.ProtoBuf$b$l$b) self).o = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$l$b) self).o = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$l$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** E(Ld8/w;)Ld8/l$b; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).p;
                    o2 = api.d8.ProtoBuf$w.u();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).p;
                    o0 = api.d8.ProtoBuf$w.z(o0);
                    arg1 = ((api.d8.ProtoBuf$b$w$b) o0).u(arg1);
                    arg1 = ((api.d8.ProtoBuf$b$w$b) arg1).p();
                    ((api.d8.ProtoBuf$b$l$b) self).p = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$l$b) self).p = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$l$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$l$b) self).C(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$l$b) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$l$b) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$l$b) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$l$b) self).C(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$l$b) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$l.class);
        arg1 = ((api.d8.ProtoBuf$b$l$b) self).B(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$l$b) self).v();
        return o0;
    }

    /** t()Ld8/l; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$l$b) self).u();
                    i1 = ((api.d8.ProtoBuf$l) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/l; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$l.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$l) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).l;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).l = o2;
                    i2 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i2 = i2 & -2;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i2;
                case 2:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).l;
                    api.d8.ProtoBuf$l.B(o0, o2);
                    i2 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i4 = 2;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 4; continue; }
                case 3:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).m;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).m = o2;
                    i2 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i2 = i2 & -3;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i2;
                case 4:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).m;
                    api.d8.ProtoBuf$l.D(o0, o2);
                    i2 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i4 = 4;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 6; continue; }
                case 5:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).n;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.d8.ProtoBuf$b$l$b) self).n = o2;
                    i2 = ((api.d8.ProtoBuf$b$l$b) self).k;
                    i2 = i2 & -5;
                    ((api.d8.ProtoBuf$b$l$b) self).k = i2;
                case 6:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).n;
                    api.d8.ProtoBuf$l.F(o0, o2);
                    i2 = i1 & 8;
                    i4 = 8;
                    if (i2 != i4) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i3 = 0;
                    o3 = null;
                case 9:
                    o2 = ((api.d8.ProtoBuf$b$l$b) self).o;
                    api.d8.ProtoBuf$l.G(o0, o2);
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    i3 = i3 | 2;
                case 11:
                    o1 = ((api.d8.ProtoBuf$b$l$b) self).p;
                    api.d8.ProtoBuf$l.H(o0, o1);
                    api.d8.ProtoBuf$l.I(o0, i3);
                    return o0;
            }
        }
    }

    /** v()Ld8/l$b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$l$b.w();
        o1 = ((api.d8.ProtoBuf$b$l$b) self).u();
        o0 = ((api.d8.ProtoBuf$b$l$b) o0).B(o1);
        return o0;
    }
}
