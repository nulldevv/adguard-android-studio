package lowered.l7;

/** ProtoBuf.java (l7.g) */
public final class ProtoBuf$g {
    /** Ll7/g; */
    public static Object o;
    /** Ls7/s; */
    public static Object p;
    /** Ls7/d; */
    public Object j;
    public int k;
    public int l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$g$a.$allocate();
        ((api.l7.ProtoBuf$a$g$a) o0).$init();
        api.l7.ProtoBuf$g.p = o0;
        o0 = api.l7.ProtoBuf$g.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$g) o0).$init(i1);
        api.l7.ProtoBuf$g.o = o0;
        ((api.l7.ProtoBuf$g) o0).H();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$g) self).m = i0;
                    ((api.l7.ProtoBuf$g) self).n = i0;
                    ((api.l7.ProtoBuf$g) self).H();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 17; continue; }
                case 2:
                    try {
                        i4 = ((api.s7.CodedInputStream) arg1).K();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i5 = 8;
                        if (i4 == i5) { block = 9; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.s7.GeneratedMessageLite$d) self).p(arg1, o2, arg2, i4);
                        if (i4 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i4 = ((api.l7.ProtoBuf$g) self).k;
                        i4 = i4 | i1;
                        ((api.l7.ProtoBuf$g) self).k = i4;
                        i4 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$g) self).l = i4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 1; continue;
                case 11:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$g) self).j = arg2;
                    block = 16; continue;
                case 15:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$g) self).j = arg2;
                    throw (Throwable) arg1;
                case 16:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 17:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$g) self).j = arg1;
                    block = 20; continue;
                case 19:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$g) self).j = arg2;
                    throw (Throwable) arg1;
                case 20:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$g) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$g) self).m = i0;
        ((api.l7.ProtoBuf$g) self).n = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$g) self).j = arg1;
        return;
    }

    /** <init>(Ls7/i$c;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$g) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$g) self).m = arg1;
        ((api.l7.ProtoBuf$g) self).n = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$g) self).j = oA1;
        return;
    }

    /** A(Ll7/g;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$g) arg1).l = arg2;
        return arg2;
    }

    /** B(Ll7/g;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$g) arg1).k = arg2;
        return arg2;
    }

    /** C(Ll7/g;)Ls7/d; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$g) arg1).j;
        return arg1;
    }

    /** D()Ll7/g; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.o;
        return o0;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$g) self).l = i0;
        return;
    }

    /** I()Ll7/g$b; */
    public static Object I() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$g$b.s();
        return o0;
    }

    /** J(Ll7/g;)Ll7/g$b; */
    public static Object J(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.I();
        arg1 = ((api.l7.ProtoBuf$b$g$b) o0).y(arg1);
        return arg1;
    }

    /** E()Ll7/g; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.o;
        return o0;
    }

    /** F()I */
    public static int F(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$g) self).l;
        return i0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$g) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** K()Ll7/g$b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.I();
        return o0;
    }

    /** L()Ll7/g$b; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.J(self);
        return o0;
    }

    /** a()Ls7/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$g) self).E();
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$g) self).L();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$g) self).n;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$g) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$g) self).l;
                    i0 = api.s7.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.s7.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.l7.ProtoBuf$g) self).j;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$g) self).n = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$g) self).K();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$g.p;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$g) self).c();
                    o0 = ((api.s7.GeneratedMessageLite$d) self).y();
                    i1 = ((api.l7.ProtoBuf$g) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.l7.ProtoBuf$g) self).l;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    i1 = 200;
                    ((api.s7.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.l7.ProtoBuf$g) self).j;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$g) self).m;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).s();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.l7.ProtoBuf$g) self).m = i2;
                    return i2;
                case 6:
                    ((api.l7.ProtoBuf$g) self).m = i1;
                    return i1;
            }
        }
    }
}
