package lowered.l7;

/** ProtoBuf.java (l7.b$b) */
public final class ProtoBuf$b$b$b {
    /** Ll7/b$b; */
    public static Object o;
    /** Ls7/s; */
    public static Object p;
    /** Ls7/d; */
    public Object i;
    public int j;
    public int k;
    /** Ll7/b$b$c; */
    public Object l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$b$a$b$b$a.$allocate();
        ((api.l7.ProtoBuf$b$a$b$b$a) o0).$init();
        api.l7.ProtoBuf$b$b$b.p = o0;
        o0 = api.l7.ProtoBuf$b$b$b.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$b$b$b) o0).$init(i1);
        api.l7.ProtoBuf$b$b$b.o = o0;
        ((api.l7.ProtoBuf$b$b$b) o0).A();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$b$b$b) self).m = i0;
                    ((api.l7.ProtoBuf$b$b$b) self).n = i0;
                    ((api.l7.ProtoBuf$b$b$b) self).A();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 24; continue; }
                case 2:
                    try {
                        i4 = ((api.s7.CodedInputStream) arg1).K();
                        if (i4 == 0) { block = 6; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i5 = 8;
                        if (i4 == i5) { block = 16; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i5 = 18;
                        if (i4 == i5) { block = 10; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i4 = ((api.s7.GeneratedMessageLite) self).p(arg1, o2, arg2, i4);
                        if (i4 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.l7.ProtoBuf$b$b$b) self).j;
                        i5 = 2;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 12; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.l7.ProtoBuf$b$b$b) self).l;
                        o4 = ((api.l7.ProtoBuf$b$c$b$b$c) o4).i0();
                        block = 13; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        i4 = 0;
                        o4 = null;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        o6 = api.l7.ProtoBuf$b$c$b$b$c.y;
                        o6 = ((api.s7.CodedInputStream) arg1).u(o6, arg2);
                        o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$b$c$b$b$c.class);
                        ((api.l7.ProtoBuf$b$b$b) self).l = o6;
                        if (o4 == null) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        ((api.l7.b$b$c$b) o4).v(o6);
                        o4 = ((api.l7.b$b$c$b) o4).p();
                        ((api.l7.ProtoBuf$b$b$b) self).l = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        i4 = ((api.l7.ProtoBuf$b$b$b) self).j;
                        i4 = i4 | i5;
                        ((api.l7.ProtoBuf$b$b$b) self).j = i4;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i4 = ((api.l7.ProtoBuf$b$b$b) self).j;
                        i4 = i4 | i1;
                        ((api.l7.ProtoBuf$b$b$b) self).j = i4;
                        i4 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$b$b) self).k = i4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    block = 1; continue;
                case 18:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$b$b) self).i = arg2;
                    block = 23; continue;
                case 22:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$b$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 23:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 24:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$b$b) self).i = arg1;
                    block = 27; continue;
                case 26:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$b$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 27:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$b$b$b) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$b$b$b) self).m = i0;
        ((api.l7.ProtoBuf$b$b$b) self).n = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$b$b$b) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$b$b) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$b$b$b) self).m = arg1;
        ((api.l7.ProtoBuf$b$b$b) self).n = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$b$b$b) self).i = oA1;
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$b$b$b) self).k = i0;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.L();
        ((api.l7.ProtoBuf$b$b$b) self).l = o0;
        return;
    }

    /** B()Ll7/b$b$b; */
    public static Object B() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b$b$b.n();
        return o0;
    }

    /** C(Ll7/b$b;)Ll7/b$b$b; */
    public static Object C(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b.B();
        arg1 = ((api.l7.ProtoBuf$b$b$b$b$b) o0).t(arg1);
        return arg1;
    }

    /** r(Ll7/b$b;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$b$b) arg1).k = arg2;
        return arg2;
    }

    /** s(Ll7/b$b;Ll7/b$b$c;)Ll7/b$b$c; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$b$b) arg1).l = arg2;
        return arg2;
    }

    /** t(Ll7/b$b;I)I */
    public static int t(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$b$b) arg1).j = arg2;
        return arg2;
    }

    /** u(Ll7/b$b;)Ls7/d; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$b$b) arg1).i;
        return arg1;
    }

    /** v()Ll7/b$b; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b.o;
        return o0;
    }

    /** D()Ll7/b$b$b; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b.B();
        return o0;
    }

    /** E()Ll7/b$b$b; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b.C(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$b$b) self).E();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).n;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).k;
                    i0 = api.s7.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.l7.ProtoBuf$b$b$b) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.l7.ProtoBuf$b$b$b) self).l;
                    i1 = api.s7.CodedOutputStream.s(i2, o1);
                    i0 = i0 + i1;
                case 7:
                    o1 = ((api.l7.ProtoBuf$b$b$b) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$b$b$b) self).n = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$b$b) self).D();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$b$b.p;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$b$b$b) self).c();
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).k;
                    ((api.s7.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.l7.ProtoBuf$b$b$b) self).l;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o0);
                case 4:
                    o0 = ((api.l7.ProtoBuf$b$b$b) self).i;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).m;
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
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).y();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.l7.ProtoBuf$b$b$b) self).m = i2;
                    return i2;
                case 6:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).z();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.l7.ProtoBuf$b$b$b) self).m = i2;
                    return i2;
                case 8:
                    o0 = ((api.l7.ProtoBuf$b$b$b) self).x();
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) o0).isInitialized();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    ((api.l7.ProtoBuf$b$b$b) self).m = i2;
                    return i2;
                case 10:
                    ((api.l7.ProtoBuf$b$b$b) self).m = i1;
                    return i1;
            }
        }
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$b$b) self).k;
        return i0;
    }

    /** x()Ll7/b$b$c; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$b$b) self).l;
        return o0;
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).j;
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

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$b$b) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
