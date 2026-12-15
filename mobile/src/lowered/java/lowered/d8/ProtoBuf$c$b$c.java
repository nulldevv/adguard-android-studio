package lowered.d8;

/** ProtoBuf.java (d8.b$c) */
public final class ProtoBuf$c$b$c {
    public int i;
    public int j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.k8.GeneratedMessageLite$b) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$c$b$c) self).k = o0;
        ((api.d8.ProtoBuf$c$b$c) self).t();
        return;
    }

    /** n()Ld8/b$c; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$b$c.r();
        return o0;
    }

    /** r()Ld8/b$c; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$b$c.$allocate();
        ((api.d8.ProtoBuf$c$b$c) o0).$init();
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        return;
    }

    /** X(Lk8/e;Lk8/g;)Lk8/q$a; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$c$b$c) self).v(arg1, arg2);
        return arg1;
    }

    /** build()Lk8/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$b$c) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$b$c) self).q();
        return o0;
    }

    /** g()Lk8/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$b$c) self).q();
        return o0;
    }

    /** h(Lk8/e;Lk8/g;)Lk8/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$c$b$c) self).v(arg1, arg2);
        return arg1;
    }

    /** j()Lk8/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$b$c) self).q();
        return o0;
    }

    /** l(Lk8/i;)Lk8/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$b.class);
        arg1 = ((api.d8.ProtoBuf$c$b$c) self).u(arg1);
        return arg1;
    }

    /** o()Ld8/b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d8.ProtoBuf$c$b$c) self).p();
                    i1 = ((api.d8.ProtoBuf$b) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.k8.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Ld8/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.d8.ProtoBuf$b) o0).$init$2(self, o1);
                    i1 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i1 = ((api.d8.ProtoBuf$c$b$c) self).j;
                    api.d8.ProtoBuf$b.q(o0, i1);
                    i1 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 5; continue; }
                case 4:
                    o1 = ((api.d8.ProtoBuf$c$b$c) self).k;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.d8.ProtoBuf$c$b$c) self).k = o1;
                    i1 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i1 = i1 & -3;
                    ((api.d8.ProtoBuf$c$b$c) self).i = i1;
                case 5:
                    o1 = ((api.d8.ProtoBuf$c$b$c) self).k;
                    api.d8.ProtoBuf$b.t(o0, o1);
                    api.d8.ProtoBuf$b.u(o0, i2);
                    return o0;
            }
        }
    }

    /** q()Ld8/b$c; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.d8.ProtoBuf$c$b$c.r();
        o1 = ((api.d8.ProtoBuf$c$b$c) self).p();
        o0 = ((api.d8.ProtoBuf$c$b$c) o0).u(o1);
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
                    i0 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.d8.ProtoBuf$c$b$c) self).k;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.d8.ProtoBuf$c$b$c) self).k = o0;
                    i0 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i0 = i0 | i1;
                    ((api.d8.ProtoBuf$c$b$c) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** u(Ld8/b;)Ld8/b$c; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d8.ProtoBuf$b.z();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.d8.ProtoBuf$b) arg1).B();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$b) arg1).A();
                    ((api.d8.ProtoBuf$c$b$c) self).w(i0);
                case 4:
                    o0 = api.d8.ProtoBuf$b.r(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$c$b$c) self).k;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.d8.ProtoBuf$b.r(arg1);
                    ((api.d8.ProtoBuf$c$b$c) self).k = o0;
                    i0 = ((api.d8.ProtoBuf$c$b$c) self).i;
                    i0 = i0 & -3;
                    ((api.d8.ProtoBuf$c$b$c) self).i = i0;
                    block = 8; continue;
                case 7:
                    ((api.d8.ProtoBuf$c$b$c) self).s();
                    o0 = ((api.d8.ProtoBuf$c$b$c) self).k;
                    o1 = api.d8.ProtoBuf$b.r(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 8:
                    o0 = ((api.k8.GeneratedMessageLite$b) self).k();
                    arg1 = api.d8.ProtoBuf$b.v(arg1);
                    arg1 = ((api.k8.ByteString) o0).b(arg1);
                    ((api.k8.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** v(Lk8/e;Lk8/g;)Ld8/b$c; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.d8.ProtoBuf$b.p;
                        arg1 = ((api.k8.Parser) o1).d(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$b.class);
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
                    ((api.d8.ProtoBuf$c$b$c) self).u(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$b.class);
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
                    ((api.d8.ProtoBuf$c$b$c) self).u(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** w(I)Ld8/b$c; */
    public static Object w(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$b$c) self).i;
        i0 = i0 | 1;
        ((api.d8.ProtoBuf$c$b$c) self).i = i0;
        ((api.d8.ProtoBuf$c$b$c) self).j = arg1;
        return self;
    }
}
