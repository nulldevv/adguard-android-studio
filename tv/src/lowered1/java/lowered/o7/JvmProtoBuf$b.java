package lowered.o7;

/** JvmProtoBuf.java (o7.a$b) */
public final class JvmProtoBuf$b {
    /** Lo7/a$b; */
    public static Object o;
    /** Ls7/s; */
    public static Object p;
    /** Ls7/d; */
    public Object i;
    public int j;
    public int k;
    public int l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.o7.JvmProtoBuf$b$a.$allocate();
        ((api.o7.JvmProtoBuf$b$a) o0).$init();
        api.o7.JvmProtoBuf$b.p = o0;
        o0 = api.o7.JvmProtoBuf$b.$allocate();
        i1 = 1;
        ((api.o7.JvmProtoBuf$b) o0).$init(i1);
        api.o7.JvmProtoBuf$b.o = o0;
        ((api.o7.JvmProtoBuf$b) o0).A();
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
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.o7.JvmProtoBuf$b) self).m = i0;
                    ((api.o7.JvmProtoBuf$b) self).n = i0;
                    ((api.o7.JvmProtoBuf$b) self).A();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 19; continue; }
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
                        if (i4 == i5) { block = 11; continue; }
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
                        i5 = 16;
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
                        block = 15; continue;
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
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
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
                        i4 = ((api.o7.JvmProtoBuf$b) self).j;
                        i4 = i4 | 2;
                        ((api.o7.JvmProtoBuf$b) self).j = i4;
                        i4 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.o7.JvmProtoBuf$b) self).l = i4;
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
                case 11:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$b) self).j;
                        i4 = i4 | i1;
                        ((api.o7.JvmProtoBuf$b) self).j = i4;
                        i4 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.o7.JvmProtoBuf$b) self).k = i4;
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
                    block = 1; continue;
                case 13:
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
                case 14:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$b) self).i = arg2;
                    block = 18; continue;
                case 17:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 18:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 19:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$b) self).i = arg1;
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 22:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Lo7/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.o7.JvmProtoBuf$b) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.o7.JvmProtoBuf$b) self).m = i0;
        ((api.o7.JvmProtoBuf$b) self).n = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.o7.JvmProtoBuf$b) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Lo7/a$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$b) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.o7.JvmProtoBuf$b) self).m = arg1;
        ((api.o7.JvmProtoBuf$b) self).n = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.o7.JvmProtoBuf$b) self).i = oA1;
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.o7.JvmProtoBuf$b) self).k = i0;
        ((api.o7.JvmProtoBuf$b) self).l = i0;
        return;
    }

    /** B()Lo7/a$b$b; */
    public static Object B() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b$b.n();
        return o0;
    }

    /** C(Lo7/a$b;)Lo7/a$b$b; */
    public static Object C(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.B();
        arg1 = ((api.o7.JvmProtoBuf$b$b) o0).t(arg1);
        return arg1;
    }

    /** r(Lo7/a$b;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$b) arg1).k = arg2;
        return arg2;
    }

    /** s(Lo7/a$b;I)I */
    public static int s(Object arg1, int arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$b) arg1).l = arg2;
        return arg2;
    }

    /** t(Lo7/a$b;I)I */
    public static int t(Object arg1, int arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$b) arg1).j = arg2;
        return arg2;
    }

    /** u(Lo7/a$b;)Ls7/d; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$b) arg1).i;
        return arg1;
    }

    /** v()Lo7/a$b; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.o;
        return o0;
    }

    /** D()Lo7/a$b$b; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.B();
        return o0;
    }

    /** E()Lo7/a$b$b; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.C(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$b) self).E();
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
                    i0 = ((api.o7.JvmProtoBuf$b) self).n;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.o7.JvmProtoBuf$b) self).k;
                    i0 = api.s7.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.o7.JvmProtoBuf$b) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.o7.JvmProtoBuf$b) self).l;
                    i1 = api.s7.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 7:
                    o1 = ((api.o7.JvmProtoBuf$b) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.o7.JvmProtoBuf$b) self).n = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$b) self).D();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.p;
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
                    ((api.o7.JvmProtoBuf$b) self).c();
                    i0 = ((api.o7.JvmProtoBuf$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.o7.JvmProtoBuf$b) self).k;
                    ((api.s7.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$b) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.o7.JvmProtoBuf$b) self).l;
                    ((api.s7.CodedOutputStream) arg1).a0(i1, i0);
                case 4:
                    o0 = ((api.o7.JvmProtoBuf$b) self).i;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$b) self).m;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    ((api.o7.JvmProtoBuf$b) self).m = i1;
                    return i1;
            }
        }
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o7.JvmProtoBuf$b) self).l;
        return i0;
    }

    /** x()I */
    public static int x(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o7.JvmProtoBuf$b) self).k;
        return i0;
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$b) self).j;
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

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$b) self).j;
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
}
