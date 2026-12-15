package lowered.d8;

/** ProtoBuf.java (d8.m$b) */
public final class ProtoBuf$b$m$b {
    public int k;
    /** Ld8/p; */
    public Object l;
    /** Ld8/o; */
    public Object m;
    /** Ld8/l; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$c) self).$init();
        o0 = api.d8.ProtoBuf$p.u();
        ((api.d8.ProtoBuf$b$m$b) self).l = o0;
        o0 = api.d8.ProtoBuf$o.u();
        ((api.d8.ProtoBuf$b$m$b) self).m = o0;
        o0 = api.d8.ProtoBuf$l.K();
        ((api.d8.ProtoBuf$b$m$b) self).n = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b$m$b) self).o = o0;
        ((api.d8.ProtoBuf$b$m$b) self).y();
        return;
    }

    /** s()Ld8/m$b; */
    public static Object s() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$m$b.w();
        return o0;
    }

    /** w()Ld8/m$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$m$b.$allocate();
        ((api.d8.ProtoBuf$b$m$b) o0).$init();
        return o0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        return;
    }

    /** A(Lk8/e;Lk8/g;)Ld8/m$b; */
    public static Object A(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$m.s;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$m.class);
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
                    ((api.d8.ProtoBuf$b$m$b) self).z(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$m.class);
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
                    ((api.d8.ProtoBuf$b$m$b) self).z(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** B(Ld8/l;)Ld8/m$b; */
    public static Object B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).n;
                    o2 = api.d8.ProtoBuf$l.K();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).n;
                    o0 = api.d8.ProtoBuf$l.c0(o0);
                    arg1 = ((api.d8.ProtoBuf$b$l$b) o0).B(arg1);
                    arg1 = ((api.d8.ProtoBuf$b$l$b) arg1).u();
                    ((api.d8.ProtoBuf$b$m$b) self).n = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$m$b) self).n = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$m$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** C(Ld8/o;)Ld8/m$b; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).m;
                    o2 = api.d8.ProtoBuf$o.u();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).m;
                    o0 = api.d8.ProtoBuf$o.z(o0);
                    arg1 = ((api.d8.ProtoBuf$b$o$b) o0).u(arg1);
                    arg1 = ((api.d8.ProtoBuf$b$o$b) arg1).p();
                    ((api.d8.ProtoBuf$b$m$b) self).m = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$m$b) self).m = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$m$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** D(Ld8/p;)Ld8/m$b; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).l;
                    o2 = api.d8.ProtoBuf$p.u();
                    if (o0 == o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).l;
                    o0 = api.d8.ProtoBuf$p.z(o0);
                    arg1 = ((api.d8.ProtoBuf$b$p$b) o0).u(arg1);
                    arg1 = ((api.d8.ProtoBuf$b$p$b) arg1).p();
                    ((api.d8.ProtoBuf$b$m$b) self).l = arg1;
                    block = 4; continue;
                case 3:
                    ((api.d8.ProtoBuf$b$m$b) self).l = arg1;
                case 4:
                    iA1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    iA1 = iA1 | i1;
                    ((api.d8.ProtoBuf$b$m$b) self).k = iA1;
                    return self;
            }
        }
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$m$b) self).A(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$m$b) self).t();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$m$b) self).v();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$m$b) self).v();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$m$b) self).A(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$m$b) self).v();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$m.class);
        arg1 = ((api.d8.ProtoBuf$b$m$b) self).z(arg1);
        return arg1;
    }

    /** p()Lk8/i$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$m$b) self).v();
        return o0;
    }

    /** t()Ld8/m; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).u();
                    i1 = ((api.d8.ProtoBuf$m) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** u()Ld8/m; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$m.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$m) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o2 = ((api.d8.ProtoBuf$b$m$b) self).l;
                    api.d8.ProtoBuf$m.A(o0, o2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    o2 = ((api.d8.ProtoBuf$b$m$b) self).m;
                    api.d8.ProtoBuf$m.B(o0, o2);
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o1 = ((api.d8.ProtoBuf$b$m$b) self).n;
                    api.d8.ProtoBuf$m.C(o0, o1);
                    i1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    o1 = ((api.d8.ProtoBuf$b$m$b) self).o;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$b$m$b) self).o = o1;
                    i1 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i1 = i1 & -9;
                    ((api.d8.ProtoBuf$b$m$b) self).k = i1;
                case 9:
                    o1 = ((api.d8.ProtoBuf$b$m$b) self).o;
                    api.d8.ProtoBuf$m.E(o0, o1);
                    api.d8.ProtoBuf$m.F(o0, i3);
                    return o0;
            }
        }
    }

    /** v()Ld8/m$b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$b$m$b.w();
        o1 = ((api.d8.ProtoBuf$b$m$b) self).u();
        o0 = ((api.d8.ProtoBuf$b$m$b) o0).z(o1);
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
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$b$m$b) self).o;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$b$m$b) self).o = o0;
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$b$m$b) self).k = i0;
                case 2:
                    return;
            }
        }
    }

    /** z(Ld8/m;)Ld8/m$b; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$m.K();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$m) arg1).R();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$m) arg1).O();
                    ((api.d8.ProtoBuf$b$m$b) self).D(o0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$m) arg1).Q();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$m) arg1).N();
                    ((api.d8.ProtoBuf$b$m$b) self).C(o0);
                case 6:
                    i0 = ((api.d8.ProtoBuf$m) arg1).P();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.d8.ProtoBuf$m) arg1).M();
                    ((api.d8.ProtoBuf$b$m$b) self).B(o0);
                case 8:
                    o0 = api.d8.ProtoBuf$m.D(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).o;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.d8.ProtoBuf$m.D(arg1);
                    ((api.d8.ProtoBuf$b$m$b) self).o = o0;
                    i0 = ((api.d8.ProtoBuf$b$m$b) self).k;
                    i0 = i0 & -9;
                    ((api.d8.ProtoBuf$b$m$b) self).k = i0;
                    block = 12; continue;
                case 11:
                    ((api.d8.ProtoBuf$b$m$b) self).x();
                    o0 = ((api.d8.ProtoBuf$b$m$b) self).o;
                    o1 = api.d8.ProtoBuf$m.D(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 12:
                    ((api.k8.GeneratedMessageLite$c) self).r(arg1);
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$m.G(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }
}
