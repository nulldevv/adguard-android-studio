package lowered.d8;

/** ProtoBuf.java (d8.v) */
public final class ProtoBuf$v {
    /** Ld8/v; */
    public static Object s;
    /** Lk8/s; */
    public static Object t;
    /** Lk8/d; */
    public Object i;
    public int j;
    public int k;
    public int l;
    /** Ld8/v$c; */
    public Object m;
    public int n;
    public int o;
    /** Ld8/v$d; */
    public Object p;
    public byte q;
    public int r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$v$a.$allocate();
        ((api.d8.ProtoBuf$a$v$a) o0).$init();
        api.d8.ProtoBuf$v.t = o0;
        o0 = api.d8.ProtoBuf$v.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$v) o0).$init(i1);
        api.d8.ProtoBuf$v.s = o0;
        ((api.d8.ProtoBuf$v) o0).M();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$v) self).q = i0;
                    ((api.d8.ProtoBuf$v) self).r = i0;
                    ((api.d8.ProtoBuf$v) self).M();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 31; continue; }
                case 2:
                    try {
                        i4 = ((api.k8.CodedInputStream) arg1).K();
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        i5 = 8;
                        if (i4 == i5) { block = 23; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i6 = 16;
                        if (i4 == i6) { block = 22; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i7 = 24;
                        if (i4 == i7) { block = 19; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i7 = 32;
                        if (i4 == i7) { block = 18; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i5 = 40;
                        if (i4 == i5) { block = 17; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i5 = 48;
                        if (i4 == i5) { block = 14; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i4 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i4);
                        if (i4 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 27; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 25; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).n();
                        o6 = api.d8.ProtoBuf$d$v$d.valueOf(i5);
                        if (o6 != null) { block = 16; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        ((api.k8.CodedOutputStream) o2).o0(i4);
                        ((api.k8.CodedOutputStream) o2).o0(i5);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | i7;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        ((api.d8.ProtoBuf$v) self).p = o6;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | i6;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$v) self).o = i4;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | i5;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$v) self).n = i4;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).n();
                        o6 = api.d8.ProtoBuf$c$v$c.valueOf(i5);
                        if (o6 != null) { block = 21; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        ((api.k8.CodedOutputStream) o2).o0(i4);
                        ((api.k8.CodedOutputStream) o2).o0(i5);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | 4;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        ((api.d8.ProtoBuf$v) self).m = o6;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | 2;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$v) self).l = i4;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        i4 = ((api.d8.ProtoBuf$v) self).j;
                        i4 = i4 | i1;
                        ((api.d8.ProtoBuf$v) self).j = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$v) self).k = i4;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    block = 1; continue;
                case 25:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 26:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$v) self).i = arg2;
                    block = 30; continue;
                case 29:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$v) self).i = arg2;
                    throw (Throwable) arg1;
                case 30:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 31:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 32:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$v) self).i = arg1;
                    block = 34; continue;
                case 33:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$v) self).i = arg2;
                    throw (Throwable) arg1;
                case 34:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$v) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$v) self).q = i0;
        ((api.d8.ProtoBuf$v) self).r = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$v) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$v) self).q = arg1;
        ((api.d8.ProtoBuf$v) self).r = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$v) self).i = oA1;
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$v) self).k = i0;
        ((api.d8.ProtoBuf$v) self).l = i0;
        o1 = api.d8.ProtoBuf$c$v$c.ERROR;
        ((api.d8.ProtoBuf$v) self).m = o1;
        ((api.d8.ProtoBuf$v) self).n = i0;
        ((api.d8.ProtoBuf$v) self).o = i0;
        o0 = api.d8.ProtoBuf$d$v$d.LANGUAGE_VERSION;
        ((api.d8.ProtoBuf$v) self).p = o0;
        return;
    }

    /** N()Ld8/v$b; */
    public static Object N() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$v$b.n();
        return o0;
    }

    /** O(Ld8/v;)Ld8/v$b; */
    public static Object O(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$v.N();
        arg1 = ((api.d8.ProtoBuf$b$v$b) o0).t(arg1);
        return arg1;
    }

    /** q(Ld8/v;I)I */
    public static int q(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).k = arg2;
        return arg2;
    }

    /** r(Ld8/v;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).l = arg2;
        return arg2;
    }

    /** t(Ld8/v;Ld8/v$c;)Ld8/v$c; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).m = arg2;
        return arg2;
    }

    /** u(Ld8/v;I)I */
    public static int u(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).n = arg2;
        return arg2;
    }

    /** v(Ld8/v;I)I */
    public static int v(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).o = arg2;
        return arg2;
    }

    /** w(Ld8/v;Ld8/v$d;)Ld8/v$d; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).p = arg2;
        return arg2;
    }

    /** x(Ld8/v;I)I */
    public static int x(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$v) arg1).j = arg2;
        return arg2;
    }

    /** y(Ld8/v;)Lk8/d; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$v) arg1).i;
        return arg1;
    }

    /** z()Ld8/v; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$v.s;
        return o0;
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$v) self).n;
        return i0;
    }

    /** B()Ld8/v$c; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$v) self).m;
        return o0;
    }

    /** C()I */
    public static int C(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$v) self).o;
        return i0;
    }

    /** D()I */
    public static int D(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$v) self).k;
        return i0;
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$v) self).l;
        return i0;
    }

    /** F()Ld8/v$d; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$v) self).p;
        return o0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 8;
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

    /** H()Z */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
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

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 16;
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

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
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

    /** K()Z */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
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

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 32;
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

    /** P()Ld8/v$b; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$v.N();
        return o0;
    }

    /** Q()Ld8/v$b; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$v.O(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$v) self).Q();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$v) self).r;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$v) self).k;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.d8.ProtoBuf$v) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.d8.ProtoBuf$v) self).l;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.d8.ProtoBuf$v) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    o1 = ((api.d8.ProtoBuf$v) self).m;
                    i1 = ((api.d8.ProtoBuf$c$v$c) o1).getNumber();
                    i3 = 3;
                    i1 = api.k8.CodedOutputStream.h(i3, i1);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.d8.ProtoBuf$v) self).j;
                    i3 = 8;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 11; continue; }
                case 10:
                    i1 = ((api.d8.ProtoBuf$v) self).n;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.d8.ProtoBuf$v) self).j;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    i2 = ((api.d8.ProtoBuf$v) self).o;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 13:
                    i1 = ((api.d8.ProtoBuf$v) self).j;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    o1 = ((api.d8.ProtoBuf$v) self).p;
                    i1 = ((api.d8.ProtoBuf$d$v$d) o1).getNumber();
                    i2 = 6;
                    i1 = api.k8.CodedOutputStream.h(i2, i1);
                    i0 = i0 + i1;
                case 15:
                    o1 = ((api.d8.ProtoBuf$v) self).i;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$v) self).r = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$v) self).P();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$v.t;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$v) self).c();
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.d8.ProtoBuf$v) self).k;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$v) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 4:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.d8.ProtoBuf$v) self).m;
                    i0 = ((api.d8.ProtoBuf$c$v$c) o0).getNumber();
                    i2 = 3;
                    ((api.k8.CodedOutputStream) arg1).S(i2, i0);
                case 6:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i2 = 8;
                    i0 = i0 & i2;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    i0 = ((api.d8.ProtoBuf$v) self).n;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 8:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    i1 = ((api.d8.ProtoBuf$v) self).o;
                    ((api.k8.CodedOutputStream) arg1).a0(i0, i1);
                case 10:
                    i0 = ((api.d8.ProtoBuf$v) self).j;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    o0 = ((api.d8.ProtoBuf$v) self).p;
                    i0 = ((api.d8.ProtoBuf$d$v$d) o0).getNumber();
                    i1 = 6;
                    ((api.k8.CodedOutputStream) arg1).S(i1, i0);
                case 12:
                    o0 = ((api.d8.ProtoBuf$v) self).i;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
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
                    i0 = ((api.d8.ProtoBuf$v) self).q;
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
                    ((api.d8.ProtoBuf$v) self).q = i1;
                    return i1;
            }
        }
    }
}
