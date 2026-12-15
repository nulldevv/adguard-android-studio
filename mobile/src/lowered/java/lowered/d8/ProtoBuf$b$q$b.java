package lowered.d8;

/** ProtoBuf.java (d8.q$b) */
public final class ProtoBuf$b$q$b {
    /** Ld8/q$b; */
    public static Object p;
    /** Lk8/s; */
    public static Object q;
    /** Lk8/d; */
    public Object i;
    public int j;
    /** Ld8/q$b$c; */
    public Object k;
    /** Ld8/q; */
    public Object l;
    public int m;
    public byte n;
    public int o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$b$a$q$b$a.$allocate();
        ((api.d8.ProtoBuf$b$a$q$b$a) o0).$init();
        api.d8.ProtoBuf$b$q$b.q = o0;
        o0 = api.d8.ProtoBuf$b$q$b.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$b$q$b) o0).$init(i1);
        api.d8.ProtoBuf$b$q$b.p = o0;
        ((api.d8.ProtoBuf$b$q$b) o0).D();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$b$q$b) self).n = i0;
                    ((api.d8.ProtoBuf$b$q$b) self).o = i0;
                    ((api.d8.ProtoBuf$b$q$b) self).D();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 28; continue; }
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
                        if (i4 == i5) { block = 18; continue; }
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
                        i5 = 18;
                        if (i4 == i5) { block = 12; continue; }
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
                        block = 24; continue;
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
                        block = 22; continue;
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
                        block = 23; continue;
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
                        i4 = ((api.d8.ProtoBuf$b$q$b) self).j;
                        i4 = i4 | 4;
                        ((api.d8.ProtoBuf$b$q$b) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$b$q$b) self).m = i4;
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
                case 12:
                    try {
                        i4 = ((api.d8.ProtoBuf$b$q$b) self).j;
                        i5 = 2;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 14; continue; }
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
                        o4 = ((api.d8.ProtoBuf$b$q$b) self).l;
                        o4 = ((api.d8.ProtoBuf$q) o4).B0();
                        block = 15; continue;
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
                        i4 = 0;
                        o4 = null;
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
                        o6 = api.d8.ProtoBuf$q.C;
                        o6 = ((api.k8.CodedInputStream) arg1).u(o6, arg2);
                        o6 = bridge.Runtime.cast(o6, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$b$q$b) self).l = o6;
                        if (o4 == null) { block = 17; continue; }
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
                    try {
                        ((api.d8.ProtoBuf$c$q$c) o4).B(o6);
                        o4 = ((api.d8.ProtoBuf$c$q$c) o4).u();
                        ((api.d8.ProtoBuf$b$q$b) self).l = o4;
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
                case 17:
                    try {
                        i4 = ((api.d8.ProtoBuf$b$q$b) self).j;
                        i4 = i4 | i5;
                        ((api.d8.ProtoBuf$b$q$b) self).j = i4;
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
                case 18:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).n();
                        o6 = api.d8.ProtoBuf$b$c$q$b$c.valueOf(i5);
                        if (o6 != null) { block = 20; continue; }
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
                case 19:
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
                case 20:
                    try {
                        i4 = ((api.d8.ProtoBuf$b$q$b) self).j;
                        i4 = i4 | i1;
                        ((api.d8.ProtoBuf$b$q$b) self).j = i4;
                        ((api.d8.ProtoBuf$b$q$b) self).k = o6;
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
                case 21:
                    block = 1; continue;
                case 22:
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
                case 23:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b$q$b) self).i = arg2;
                    block = 27; continue;
                case 26:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b$q$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 27:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 28:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b$q$b) self).i = arg1;
                    block = 31; continue;
                case 30:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b$q$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 31:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$b$q$b) self).n = i0;
        ((api.d8.ProtoBuf$b$q$b) self).o = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$b$q$b) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$b$q$b) self).n = arg1;
        ((api.d8.ProtoBuf$b$q$b) self).o = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$b$q$b) self).i = oA1;
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.d8.ProtoBuf$b$c$q$b$c.INV;
        ((api.d8.ProtoBuf$b$q$b) self).k = o0;
        o0 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$b$q$b) self).l = o0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$b$q$b) self).m = i0;
        return;
    }

    /** E()Ld8/q$b$b; */
    public static Object E() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$b$q$b$b.n();
        return o0;
    }

    /** F(Ld8/q$b;)Ld8/q$b$b; */
    public static Object F(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$q$b.E();
        arg1 = ((api.d8.ProtoBuf$b$b$q$b$b) o0).t(arg1);
        return arg1;
    }

    /** q(Ld8/q$b;Ld8/q$b$c;)Ld8/q$b$c; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) arg1).k = arg2;
        return arg2;
    }

    /** r(Ld8/q$b;Ld8/q;)Ld8/q; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) arg1).l = arg2;
        return arg2;
    }

    /** t(Ld8/q$b;I)I */
    public static int t(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) arg1).m = arg2;
        return arg2;
    }

    /** u(Ld8/q$b;I)I */
    public static int u(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$b$q$b) arg1).j = arg2;
        return arg2;
    }

    /** v(Ld8/q$b;)Lk8/d; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b$q$b) arg1).i;
        return arg1;
    }

    /** w()Ld8/q$b; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$q$b.p;
        return o0;
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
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

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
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

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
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

    /** G()Ld8/q$b$b; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$q$b.E();
        return o0;
    }

    /** H()Ld8/q$b$b; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$q$b.F(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$q$b) self).H();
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
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).o;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$b$q$b) self).k;
                    i0 = ((api.d8.ProtoBuf$b$c$q$b$c) o0).getNumber();
                    i0 = api.k8.CodedOutputStream.h(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.d8.ProtoBuf$b$q$b) self).l;
                    i1 = api.k8.CodedOutputStream.s(i2, o1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    i2 = ((api.d8.ProtoBuf$b$q$b) self).m;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 9:
                    o1 = ((api.d8.ProtoBuf$b$q$b) self).i;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$b$q$b) self).o = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$q$b) self).G();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$q$b.q;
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
                    ((api.d8.ProtoBuf$b$q$b) self).c();
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.d8.ProtoBuf$b$q$b) self).k;
                    i0 = ((api.d8.ProtoBuf$b$c$q$b$c) o0).getNumber();
                    ((api.k8.CodedOutputStream) arg1).S(i1, i0);
                case 2:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.d8.ProtoBuf$b$q$b) self).l;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 3;
                    i1 = ((api.d8.ProtoBuf$b$q$b) self).m;
                    ((api.k8.CodedOutputStream) arg1).a0(i0, i1);
                case 6:
                    o0 = ((api.d8.ProtoBuf$b$q$b) self).i;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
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
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).n;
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
                    i0 = ((api.d8.ProtoBuf$b$q$b) self).B();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$b$q$b) self).y();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.d8.ProtoBuf$b$q$b) self).n = i2;
                    return i2;
                case 7:
                    ((api.d8.ProtoBuf$b$q$b) self).n = i1;
                    return i1;
            }
        }
    }

    /** x()Ld8/q$b$c; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$q$b) self).k;
        return o0;
    }

    /** y()Ld8/q; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b$q$b) self).l;
        return o0;
    }

    /** z()I */
    public static int z(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$q$b) self).m;
        return i0;
    }
}
