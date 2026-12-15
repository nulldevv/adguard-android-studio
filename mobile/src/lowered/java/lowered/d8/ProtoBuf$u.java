package lowered.d8;

/** ProtoBuf.java (d8.u) */
public final class ProtoBuf$u {
    /** Ld8/u; */
    public static Object t;
    /** Lk8/s; */
    public static Object u;
    /** Lk8/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    /** Ld8/q; */
    public Object n;
    public int o;
    /** Ld8/q; */
    public Object p;
    public int q;
    public byte r;
    public int s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$u$a.$allocate();
        ((api.d8.ProtoBuf$a$u$a) o0).$init();
        api.d8.ProtoBuf$u.u = o0;
        o0 = api.d8.ProtoBuf$u.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$u) o0).$init(i1);
        api.d8.ProtoBuf$u.t = o0;
        ((api.d8.ProtoBuf$u) o0).W();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$u) self).r = i0;
                    ((api.d8.ProtoBuf$u) self).s = i0;
                    ((api.d8.ProtoBuf$u) self).W();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 35; continue; }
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
                        if (i4 == i5) { block = 27; continue; }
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
                        if (i4 == i6) { block = 26; continue; }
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
                        i7 = 26;
                        i8 = 0;
                        o8 = null;
                        if (i4 == i7) { block = 21; continue; }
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
                        i7 = 34;
                        if (i4 == i7) { block = 16; continue; }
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
                        i6 = 40;
                        if (i4 == i6) { block = 15; continue; }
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
                        i4 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i4);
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
                        block = 31; continue;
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
                        block = 29; continue;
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
                        block = 30; continue;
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
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | 32;
                        ((api.d8.ProtoBuf$u) self).k = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$u) self).q = i4;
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
                case 15:
                    try {
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | i5;
                        ((api.d8.ProtoBuf$u) self).k = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$u) self).o = i4;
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
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 & i6;
                        if (i4 != i6) { block = 18; continue; }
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
                        o4 = ((api.d8.ProtoBuf$u) self).p;
                        o8 = ((api.d8.ProtoBuf$q) o4).B0();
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
                        o4 = api.d8.ProtoBuf$q.C;
                        o4 = ((api.k8.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$u) self).p = o4;
                        if (o8 == null) { block = 20; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o8).B(o4);
                        o4 = ((api.d8.ProtoBuf$c$q$c) o8).u();
                        ((api.d8.ProtoBuf$u) self).p = o4;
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
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | i6;
                        ((api.d8.ProtoBuf$u) self).k = i4;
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
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i5 = 4;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 23; continue; }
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
                        o4 = ((api.d8.ProtoBuf$u) self).n;
                        o8 = ((api.d8.ProtoBuf$q) o4).B0();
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
                        o4 = api.d8.ProtoBuf$q.C;
                        o4 = ((api.k8.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$u) self).n = o4;
                        if (o8 == null) { block = 25; continue; }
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
                    try {
                        ((api.d8.ProtoBuf$c$q$c) o8).B(o4);
                        o4 = ((api.d8.ProtoBuf$c$q$c) o8).u();
                        ((api.d8.ProtoBuf$u) self).n = o4;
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
                case 25:
                    try {
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | i5;
                        ((api.d8.ProtoBuf$u) self).k = i4;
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
                case 26:
                    try {
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | 2;
                        ((api.d8.ProtoBuf$u) self).k = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$u) self).m = i4;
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
                case 27:
                    try {
                        i4 = ((api.d8.ProtoBuf$u) self).k;
                        i4 = i4 | i1;
                        ((api.d8.ProtoBuf$u) self).k = i4;
                        i4 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$u) self).l = i4;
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
                case 28:
                    block = 1; continue;
                case 29:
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
                case 30:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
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
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$u) self).j = arg2;
                    block = 34; continue;
                case 33:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$u) self).j = arg2;
                    throw (Throwable) arg1;
                case 34:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 35:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 36:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$u) self).j = arg1;
                    block = 38; continue;
                case 37:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$u) self).j = arg2;
                    throw (Throwable) arg1;
                case 38:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$u) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$u) self).r = i0;
        ((api.d8.ProtoBuf$u) self).s = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$u) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$u) self).r = arg1;
        ((api.d8.ProtoBuf$u) self).s = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$u) self).j = oA1;
        return;
    }

    /** A(Ld8/u;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).l = arg2;
        return arg2;
    }

    /** B(Ld8/u;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).m = arg2;
        return arg2;
    }

    /** C(Ld8/u;Ld8/q;)Ld8/q; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).n = arg2;
        return arg2;
    }

    /** D(Ld8/u;I)I */
    public static int D(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).o = arg2;
        return arg2;
    }

    /** E(Ld8/u;Ld8/q;)Ld8/q; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).p = arg2;
        return arg2;
    }

    /** F(Ld8/u;I)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).q = arg2;
        return arg2;
    }

    /** G(Ld8/u;I)I */
    public static int G(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$u) arg1).k = arg2;
        return arg2;
    }

    /** H(Ld8/u;)Lk8/d; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$u) arg1).j;
        return arg1;
    }

    /** I()Ld8/u; */
    public static Object I() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.t;
        return o0;
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$u) self).l = i0;
        ((api.d8.ProtoBuf$u) self).m = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$u) self).n = o1;
        ((api.d8.ProtoBuf$u) self).o = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$u) self).p = o1;
        ((api.d8.ProtoBuf$u) self).q = i0;
        return;
    }

    /** Y()Ld8/u$b; */
    public static Object Y() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$u$b.s();
        return o0;
    }

    /** Z(Ld8/u;)Ld8/u$b; */
    public static Object Z(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.Y();
        arg1 = ((api.d8.ProtoBuf$b$u$b) o0).y(arg1);
        return arg1;
    }

    /** J()Ld8/u; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.t;
        return o0;
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$u) self).l;
        return i0;
    }

    /** L()I */
    public static int L(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$u) self).m;
        return i0;
    }

    /** M()Ld8/q; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$u) self).n;
        return o0;
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$u) self).o;
        return i0;
    }

    /** O()Ld8/q; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$u) self).p;
        return o0;
    }

    /** P()I */
    public static int P(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$u) self).q;
        return i0;
    }

    /** Q()Z */
    public static int Q(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** S()Z */
    public static int S(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** T()Z */
    public static int T(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** U()Z */
    public static int U(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** V()Z */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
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

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$u) self).J();
        return o0;
    }

    /** a0()Ld8/u$b; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.Y();
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$u) self).b0();
        return o0;
    }

    /** b0()Ld8/u$b; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.Z(self);
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$u) self).s;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$u) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$u) self).l;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.d8.ProtoBuf$u) self).m;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    o3 = ((api.d8.ProtoBuf$u) self).n;
                    i1 = api.k8.CodedOutputStream.s(i1, o3);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i3 = 16;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 11; continue; }
                case 10:
                    o1 = ((api.d8.ProtoBuf$u) self).p;
                    i1 = api.k8.CodedOutputStream.s(i2, o1);
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    i2 = ((api.d8.ProtoBuf$u) self).o;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 13:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i1 = 6;
                    i2 = ((api.d8.ProtoBuf$u) self).q;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 15:
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$u) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$u) self).s = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$u) self).a0();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$u.u;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$u) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$u) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.d8.ProtoBuf$u) self).m;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 4:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    o3 = ((api.d8.ProtoBuf$u) self).n;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o3);
                case 6:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i3 = 16;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 8; continue; }
                case 7:
                    o1 = ((api.d8.ProtoBuf$u) self).p;
                    ((api.k8.CodedOutputStream) arg1).d0(i2, o1);
                case 8:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i1 = 5;
                    i2 = ((api.d8.ProtoBuf$u) self).o;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 10:
                    i1 = ((api.d8.ProtoBuf$u) self).k;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 12; continue; }
                case 11:
                    i1 = 6;
                    i2 = ((api.d8.ProtoBuf$u) self).q;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 12:
                    i1 = 200;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$u) self).j;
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
                    i0 = ((api.d8.ProtoBuf$u) self).r;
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
                    i0 = ((api.d8.ProtoBuf$u) self).R();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$u) self).r = i2;
                    return i2;
                case 6:
                    i0 = ((api.d8.ProtoBuf$u) self).S();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.d8.ProtoBuf$u) self).M();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.d8.ProtoBuf$u) self).r = i2;
                    return i2;
                case 9:
                    i0 = ((api.d8.ProtoBuf$u) self).U();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.d8.ProtoBuf$u) self).O();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.d8.ProtoBuf$u) self).r = i2;
                    return i2;
                case 12:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    ((api.d8.ProtoBuf$u) self).r = i2;
                    return i2;
                case 14:
                    ((api.d8.ProtoBuf$u) self).r = i1;
                    return i1;
            }
        }
    }
}
