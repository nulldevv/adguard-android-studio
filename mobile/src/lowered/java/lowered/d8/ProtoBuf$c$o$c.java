package lowered.d8;

/** ProtoBuf.java (d8.o$c) */
public final class ProtoBuf$c$o$c {
    /** Ld8/o$c; */
    public static Object p;
    /** Lk8/s; */
    public static Object q;
    /** Lk8/d; */
    public Object i;
    public int j;
    public int k;
    public int l;
    /** Ld8/o$c$c; */
    public Object m;
    public byte n;
    public int o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$c$a$o$c$a.$allocate();
        ((api.d8.ProtoBuf$c$a$o$c$a) o0).$init();
        api.d8.ProtoBuf$c$o$c.q = o0;
        o0 = api.d8.ProtoBuf$c$o$c.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$c$o$c) o0).$init(i1);
        api.d8.ProtoBuf$c$o$c.p = o0;
        ((api.d8.ProtoBuf$c$o$c) o0).D();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$c$o$c) self).n = i0;
                    ((api.d8.ProtoBuf$c$o$c) self).o = i0;
                    ((api.d8.ProtoBuf$c$o$c) self).D();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 23; continue; }
                case 2:
                    try {
                        i4 = ((api.k8.CodedInputStream) arg1).K();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i5 = 8;
                        if (i4 == i5) { block = 15; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i5 = 16;
                        if (i4 == i5) { block = 14; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i5 = 24;
                        if (i4 == i5) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i4);
                        if (i4 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).n();
                        o6 = api.d8.ProtoBuf$c$c.valueOf(i5);
                        if (o6 != null) { block = 13; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.k8.CodedOutputStream) o2).o0(i4);
                        ((api.k8.CodedOutputStream) o2).o0(i5);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.d8.ProtoBuf$c$o$c) self).j;
                        i4 = i4 | 4;
                        ((api.d8.ProtoBuf$c$o$c) self).j = i4;
                        ((api.d8.ProtoBuf$c$o$c) self).m = o6;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i4 = ((api.d8.ProtoBuf$c$o$c) self).j;
                        i4 = i4 | 2;
                        ((api.d8.ProtoBuf$c$o$c) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$c$o$c) self).l = i4;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        i4 = ((api.d8.ProtoBuf$c$o$c) self).j;
                        i4 = i4 | i1;
                        ((api.d8.ProtoBuf$c$o$c) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$c$o$c) self).k = i4;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    block = 1; continue;
                case 17:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$c$o$c) self).i = arg2;
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$c$o$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 22:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 23:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$c$o$c) self).i = arg1;
                    block = 26; continue;
                case 25:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$c$o$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 26:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$c$o$c) self).n = i0;
        ((api.d8.ProtoBuf$c$o$c) self).o = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$c$o$c) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$c$o$c) self).n = arg1;
        ((api.d8.ProtoBuf$c$o$c) self).o = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$c$o$c) self).i = oA1;
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = -1;
        ((api.d8.ProtoBuf$c$o$c) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$c$o$c) self).l = i0;
        o0 = api.d8.ProtoBuf$c$c.PACKAGE;
        ((api.d8.ProtoBuf$c$o$c) self).m = o0;
        return;
    }

    /** E()Ld8/o$c$b; */
    public static Object E() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$b.n();
        return o0;
    }

    /** F(Ld8/o$c;)Ld8/o$c$b; */
    public static Object F(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$o$c.E();
        arg1 = ((api.d8.ProtoBuf$c$b) o0).t(arg1);
        return arg1;
    }

    /** q(Ld8/o$c;I)I */
    public static int q(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) arg1).l = arg2;
        return arg2;
    }

    /** r(Ld8/o$c;Ld8/o$c$c;)Ld8/o$c$c; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) arg1).m = arg2;
        return arg2;
    }

    /** t(Ld8/o$c;I)I */
    public static int t(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) arg1).j = arg2;
        return arg2;
    }

    /** u(Ld8/o$c;)Lk8/d; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$c$o$c) arg1).i;
        return arg1;
    }

    /** v(Ld8/o$c;I)I */
    public static int v(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$c$o$c) arg1).k = arg2;
        return arg2;
    }

    /** w()Ld8/o$c; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$o$c.p;
        return o0;
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i1 = 4;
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

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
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

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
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

    /** G()Ld8/o$c$b; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$o$c.E();
        return o0;
    }

    /** H()Ld8/o$c$b; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$o$c.F(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$o$c) self).H();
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
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).o;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).k;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.d8.ProtoBuf$c$o$c) self).l;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    o1 = ((api.d8.ProtoBuf$c$o$c) self).m;
                    i1 = ((api.d8.ProtoBuf$c$c) o1).getNumber();
                    i2 = 3;
                    i1 = api.k8.CodedOutputStream.h(i2, i1);
                    i0 = i0 + i1;
                case 9:
                    o1 = ((api.d8.ProtoBuf$c$o$c) self).i;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$c$o$c) self).o = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$o$c) self).G();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$o$c.q;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$c$o$c) self).c();
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).k;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$c$o$c) self).m;
                    i0 = ((api.d8.ProtoBuf$c$c) o0).getNumber();
                    i1 = 3;
                    ((api.k8.CodedOutputStream) arg1).S(i1, i0);
                case 6:
                    o0 = ((api.d8.ProtoBuf$c$o$c) self).i;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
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
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).n;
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
                    i0 = ((api.d8.ProtoBuf$c$o$c) self).C();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$c$o$c) self).n = i2;
                    return i2;
                case 6:
                    ((api.d8.ProtoBuf$c$o$c) self).n = i1;
                    return i1;
            }
        }
    }

    /** x()Ld8/o$c$c; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$c$o$c) self).m;
        return o0;
    }

    /** y()I */
    public static int y(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$o$c) self).k;
        return i0;
    }

    /** z()I */
    public static int z(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$o$c) self).l;
        return i0;
    }
}
