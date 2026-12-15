package lowered.o7;

/** JvmProtoBuf.java (o7.a$e$c$b) */
public final class JvmProtoBuf$e$c$b {
    public int i;
    public int j;
    public int k;
    /** Ljava/lang/Object; */
    public Object l;
    /** Lo7/a$e$c$c; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$b) self).$init();
        i0 = 1;
        ((api.o7.JvmProtoBuf$e$c$b) self).j = i0;
        o0 = "";
        ((api.o7.JvmProtoBuf$e$c$b) self).l = o0;
        o0 = api.o7.JvmProtoBuf$e$c$c.NONE;
        ((api.o7.JvmProtoBuf$e$c$b) self).m = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.o7.JvmProtoBuf$e$c$b) self).n = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.o7.JvmProtoBuf$e$c$b) self).o = o0;
        ((api.o7.JvmProtoBuf$e$c$b) self).u();
        return;
    }

    /** n()Lo7/a$e$c$b; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$c$b.r();
        return o0;
    }

    /** r()Lo7/a$e$c$b; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$c$b.$allocate();
        ((api.o7.JvmProtoBuf$e$c$b) o0).$init();
        return o0;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        return;
    }

    /** W(Ls7/e;Ls7/g;)Ls7/q$a; */
    public static Object W(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$e$c$b) self).w(arg1, arg2);
        return arg1;
    }

    /** build()Ls7/q; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$c$b) self).o();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$c$b) self).q();
        return o0;
    }

    /** g()Ls7/a$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$c$b) self).q();
        return o0;
    }

    /** h(Ls7/e;Ls7/g;)Ls7/a$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$e$c$b) self).w(arg1, arg2);
        return arg1;
    }

    /** j()Ls7/i$b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$e$c$b) self).q();
        return o0;
    }

    /** l(Ls7/i;)Ls7/i$b; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$e$c.class);
        arg1 = ((api.o7.JvmProtoBuf$e$c$b) self).v(arg1);
        return arg1;
    }

    /** o()Lo7/a$e$c; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o7.JvmProtoBuf$e$c$b) self).p();
                    i1 = ((api.o7.JvmProtoBuf$e$c) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.AbstractMessageLite$a.i(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** p()Lo7/a$e$c; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$e$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.o7.JvmProtoBuf$e$c) o0).$init$2(self, o1);
                    i1 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i2 = i1 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    i2 = ((api.o7.JvmProtoBuf$e$c$b) self).j;
                    api.o7.JvmProtoBuf$e$c.t(o0, i2);
                    i2 = i1 & 2;
                    i4 = 2;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i3 = i3 | 2;
                case 5:
                    i2 = ((api.o7.JvmProtoBuf$e$c$b) self).k;
                    api.o7.JvmProtoBuf$e$c.u(o0, i2);
                    i2 = i1 & 4;
                    i4 = 4;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = i3 | 4;
                case 7:
                    o2 = ((api.o7.JvmProtoBuf$e$c$b) self).l;
                    api.o7.JvmProtoBuf$e$c.w(o0, o2);
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i3 = i3 | 8;
                case 9:
                    o1 = ((api.o7.JvmProtoBuf$e$c$b) self).m;
                    api.o7.JvmProtoBuf$e$c.x(o0, o1);
                    i1 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.o7.JvmProtoBuf$e$c$b) self).n;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.o7.JvmProtoBuf$e$c$b) self).n = o1;
                    i1 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i1 = i1 & -17;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i1;
                case 11:
                    o1 = ((api.o7.JvmProtoBuf$e$c$b) self).n;
                    api.o7.JvmProtoBuf$e$c.z(o0, o1);
                    i1 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    o1 = ((api.o7.JvmProtoBuf$e$c$b) self).o;
                    o1 = api.java.util.Collections.unmodifiableList(o1);
                    ((api.o7.JvmProtoBuf$e$c$b) self).o = o1;
                    i1 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i1 = i1 & -33;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i1;
                case 13:
                    o1 = ((api.o7.JvmProtoBuf$e$c$b) self).o;
                    api.o7.JvmProtoBuf$e$c.B(o0, o1);
                    api.o7.JvmProtoBuf$e$c.r(o0, i3);
                    return o0;
            }
        }
    }

    /** q()Lo7/a$e$c$b; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o7.JvmProtoBuf$e$c$b.r();
        o1 = ((api.o7.JvmProtoBuf$e$c$b) self).p();
        o0 = ((api.o7.JvmProtoBuf$e$c$b) o0).v(o1);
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
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.o7.JvmProtoBuf$e$c$b) self).o;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.o7.JvmProtoBuf$e$c$b) self).o = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i0 = i0 | i1;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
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
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.o7.JvmProtoBuf$e$c$b) self).n;
                    ((api.java.util.ArrayList) o0).$init(o2);
                    ((api.o7.JvmProtoBuf$e$c$b) self).n = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i0 = i0 | i1;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
                case 2:
                    return;
            }
        }
    }

    /** v(Lo7/a$e$c;)Lo7/a$e$c$b; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o7.JvmProtoBuf$e$c.C();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).O();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).F();
                    ((api.o7.JvmProtoBuf$e$c$b) self).z(i0);
                case 4:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).N();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).E();
                    ((api.o7.JvmProtoBuf$e$c$b) self).y(i0);
                case 6:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).P();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i0 = i0 | 4;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
                    o0 = api.o7.JvmProtoBuf$e$c.v(arg1);
                    ((api.o7.JvmProtoBuf$e$c$b) self).l = o0;
                case 8:
                    i0 = ((api.o7.JvmProtoBuf$e$c) arg1).M();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.o7.JvmProtoBuf$e$c) arg1).D();
                    ((api.o7.JvmProtoBuf$e$c$b) self).x(o0);
                case 10:
                    o0 = api.o7.JvmProtoBuf$e$c.y(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 14; continue; }
                case 11:
                    o0 = ((api.o7.JvmProtoBuf$e$c$b) self).n;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.o7.JvmProtoBuf$e$c.y(arg1);
                    ((api.o7.JvmProtoBuf$e$c$b) self).n = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i0 = i0 & -17;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
                    block = 14; continue;
                case 13:
                    ((api.o7.JvmProtoBuf$e$c$b) self).t();
                    o0 = ((api.o7.JvmProtoBuf$e$c$b) self).n;
                    o1 = api.o7.JvmProtoBuf$e$c.y(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 14:
                    o0 = api.o7.JvmProtoBuf$e$c.A(arg1);
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.o7.JvmProtoBuf$e$c$b) self).o;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.o7.JvmProtoBuf$e$c.A(arg1);
                    ((api.o7.JvmProtoBuf$e$c$b) self).o = o0;
                    i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
                    i0 = i0 & -33;
                    ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
                    block = 18; continue;
                case 17:
                    ((api.o7.JvmProtoBuf$e$c$b) self).s();
                    o0 = ((api.o7.JvmProtoBuf$e$c$b) self).o;
                    o1 = api.o7.JvmProtoBuf$e$c.A(arg1);
                    ((api.java.util.List) o0).addAll(o1);
                case 18:
                    o0 = ((api.s7.GeneratedMessageLite$b) self).k();
                    arg1 = api.o7.JvmProtoBuf$e$c.s(arg1);
                    arg1 = ((api.s7.ByteString) o0).b(arg1);
                    ((api.s7.GeneratedMessageLite$b) self).m(arg1);
                    return self;
            }
        }
    }

    /** w(Ls7/e;Ls7/g;)Lo7/a$e$c$b; */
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
                        o1 = api.o7.JvmProtoBuf$e$c.v;
                        arg1 = ((api.s7.Parser) o1).b(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$e$c.class);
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
                    ((api.o7.JvmProtoBuf$e$c$b) self).v(arg1);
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
                        arg2 = bridge.Runtime.cast(arg2, api.o7.JvmProtoBuf$e$c.class);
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
                    ((api.o7.JvmProtoBuf$e$c$b) self).v(o0);
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(Lo7/a$e$c$c;)Lo7/a$e$c$b; */
    public static Object x(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
        i0 = i0 | 8;
        ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
        ((api.o7.JvmProtoBuf$e$c$b) self).m = arg1;
        return self;
    }

    /** y(I)Lo7/a$e$c$b; */
    public static Object y(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
        i0 = i0 | 2;
        ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
        ((api.o7.JvmProtoBuf$e$c$b) self).k = arg1;
        return self;
    }

    /** z(I)Lo7/a$e$c$b; */
    public static Object z(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.o7.JvmProtoBuf$e$c$b) self).i;
        i0 = i0 | 1;
        ((api.o7.JvmProtoBuf$e$c$b) self).i = i0;
        ((api.o7.JvmProtoBuf$e$c$b) self).j = arg1;
        return self;
    }
}
