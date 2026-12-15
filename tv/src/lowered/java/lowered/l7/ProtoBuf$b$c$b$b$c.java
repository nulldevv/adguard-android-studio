package lowered.l7;

/** ProtoBuf.java (l7.b$b$c) */
public final class ProtoBuf$b$c$b$b$c {
    /** Ll7/b$b$c; */
    public static Object x;
    /** Ls7/s; */
    public static Object y;
    /** Ls7/d; */
    public Object i;
    public int j;
    /** Ll7/b$b$c$c; */
    public Object k;
    public long l;
    public float m;
    public double n;
    public int o;
    public int p;
    public int q;
    /** Ll7/b; */
    public Object r;
    /** Ljava/util/List; */
    public Object s;
    public int t;
    public int u;
    public byte v;
    public int w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$b$c$a$b$b$c$a.$allocate();
        ((api.l7.ProtoBuf$b$c$a$b$b$c$a) o0).$init();
        api.l7.ProtoBuf$b$c$b$b$c.y = o0;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$b$c$b$b$c) o0).$init(i1);
        api.l7.ProtoBuf$b$c$b$b$c.x = o0;
        ((api.l7.ProtoBuf$b$c$b$b$c) o0).e0();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).v = i0;
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).w = i0;
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).e0();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 256;
                    if (i3 != 0) { block = 37; continue; }
                case 2:
                    try {
                        i6 = ((api.s7.CodedInputStream) arg1).K();
                        switch (i6) {
                            case 0: block = 4; continue;
                            case 8: block = 25; continue;
                            case 16: block = 24; continue;
                            case 29: block = 23; continue;
                            case 33: block = 22; continue;
                            case 40: block = 21; continue;
                            case 48: block = 20; continue;
                            case 56: block = 19; continue;
                            case 66: block = 13; continue;
                            case 74: block = 10; continue;
                            case 80: block = 9; continue;
                            case 88: block = 8; continue;
                        }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i5 = ((api.s7.GeneratedMessageLite) self).p(arg1, o2, arg2, i6);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 31; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 29; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 30; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | i5;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).t = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 512;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).u = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i6 = i4 & 256;
                        if (i6 == i5) { block = 12; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).s = o6;
                        i4 = i5;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                        o7 = api.l7.ProtoBuf$b$c$b$b$c.y;
                        o7 = ((api.s7.CodedInputStream) arg1).u(o7, arg2);
                        ((api.java.util.List) o6).add(o7);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i7 = 128;
                        i6 = i6 & i7;
                        if (i6 != i7) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).r;
                        o6 = ((api.l7.ProtoBuf$b) o6).G();
                        block = 16; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        i6 = 0;
                        o6 = null;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        o8 = api.l7.ProtoBuf$b.p;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        o8 = bridge.Runtime.cast(o8, api.l7.ProtoBuf$b.class);
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).r = o8;
                        if (o6 == null) { block = 18; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        ((api.l7.ProtoBuf$c$b$c) o6).u(o8);
                        o6 = ((api.l7.ProtoBuf$c$b$c) o6).p();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).r = o6;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | i7;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 64;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).q = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 32;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).p = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 16;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).o = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 8;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        l6 = Double.doubleToRawLongBits(((api.s7.CodedInputStream) arg1).m());
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).n = Double.longBitsToDouble(l6);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 4;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        i6 = Float.floatToRawIntBits(((api.s7.CodedInputStream) arg1).q());
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).m = Float.intBitsToFloat(i6);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | 2;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        l6 = ((api.s7.CodedInputStream) arg1).H();
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).l = l6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        i7 = ((api.s7.CodedInputStream) arg1).n();
                        o8 = api.l7.ProtoBuf$b$c$c.valueOf(i7);
                        if (o8 != null) { block = 27; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        ((api.s7.CodedOutputStream) o2).o0(i6);
                        ((api.s7.CodedOutputStream) o2).o0(i7);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    try {
                        i6 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                        i6 = i6 | i1;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).j = i6;
                        ((api.l7.ProtoBuf$b$c$b$b$c) self).k = o8;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    block = 1; continue;
                case 29:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 30:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 31:
                    iA2 = i4 & 256;
                    if (iA2 != i5) { block = 33; continue; }
                case 32:
                    arg2 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).s = arg2;
                case 33:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 34; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).i = arg2;
                    block = 36; continue;
                case 35:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 36:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 37:
                    iA1 = i4 & 256;
                    if (iA1 != i5) { block = 39; continue; }
                case 38:
                    arg1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).s = arg1;
                case 39:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 40:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).i = arg1;
                    block = 42; continue;
                case 41:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 42:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).v = i0;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).w = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$b$c$b$b$c) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).v = arg1;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).w = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).i = oA1;
        return;
    }

    /** A(Ll7/b$b$c;Ljava/util/List;)Ljava/util/List; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).s = arg2;
        return arg2;
    }

    /** B(Ll7/b$b$c;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).t = arg2;
        return arg2;
    }

    /** C(Ll7/b$b$c;I)I */
    public static int C(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).u = arg2;
        return arg2;
    }

    /** D(Ll7/b$b$c;I)I */
    public static int D(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).j = arg2;
        return arg2;
    }

    /** E(Ll7/b$b$c;)Ls7/d; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).i;
        return arg1;
    }

    /** L()Ll7/b$b$c; */
    public static Object L() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.x;
        return o0;
    }

    /** f0()Ll7/b$b$c$b; */
    public static Object f0() throws Throwable {
        Object o0 = null;
        o0 = api.l7.b$b$c$b.n();
        return o0;
    }

    /** g0(Ll7/b$b$c;)Ll7/b$b$c$b; */
    public static Object g0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.f0();
        arg1 = ((api.l7.b$b$c$b) o0).v(arg1);
        return arg1;
    }

    /** r(Ll7/b$b$c;Ll7/b$b$c$c;)Ll7/b$b$c$c; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).k = arg2;
        return arg2;
    }

    /** s(Ll7/b$b$c;J)J */
    public static long s(Object arg1, long arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).l = arg2;
        return arg2;
    }

    /** t(Ll7/b$b$c;F)F */
    public static float t(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).m = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** u(Ll7/b$b$c;D)D */
    public static double u(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).n = Double.longBitsToDouble(bits1);
        return Double.longBitsToDouble(bits1);
    }

    /** v(Ll7/b$b$c;I)I */
    public static int v(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).o = arg2;
        return arg2;
    }

    /** w(Ll7/b$b$c;I)I */
    public static int w(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).p = arg2;
        return arg2;
    }

    /** x(Ll7/b$b$c;I)I */
    public static int x(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).q = arg2;
        return arg2;
    }

    /** y(Ll7/b$b$c;Ll7/b;)Ll7/b; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$b$c$b$b$c) arg1).r = arg2;
        return arg2;
    }

    /** z(Ll7/b$b$c;)Ljava/util/List; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$b$c$b$b$c) arg1).s;
        return arg1;
    }

    /** F()Ll7/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).r;
        return o0;
    }

    /** G()I */
    public static int G(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).t;
        return i0;
    }

    /** H(I)Ll7/b$b$c; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$b$c$b$b$c.class);
        return oA1;
    }

    /** I()I */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** J()Ljava/util/List; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
        return o0;
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).p;
        return i0;
    }

    /** M()D */
    public static double M(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.l7.ProtoBuf$b$c$b$b$c) self).n);
        return Double.longBitsToDouble(l0);
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).q;
        return i0;
    }

    /** O()I */
    public static int O(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).u;
        return i0;
    }

    /** P()F */
    public static float P(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.l7.ProtoBuf$b$c$b$b$c) self).m);
        return Float.intBitsToFloat(i0);
    }

    /** Q()J */
    public static long Q(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).l;
        return l0;
    }

    /** R()I */
    public static int R(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).o;
        return i0;
    }

    /** S()Ll7/b$b$c$c; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).k;
        return o0;
    }

    /** T()Z */
    public static int T(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 128;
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
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 256;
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
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** X()Z */
    public static int X(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 64;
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

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 512;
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

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).i0();
        return o0;
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).w;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).k;
                    i0 = ((api.l7.ProtoBuf$b$c$c) o0).getNumber();
                    i0 = api.s7.CodedOutputStream.h(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    l4 = ((api.l7.ProtoBuf$b$c$b$b$c) self).l;
                    i1 = api.s7.CodedOutputStream.A(i3, l4);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 4;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    i4 = Float.floatToRawIntBits(((api.l7.ProtoBuf$b$c$b$b$c) self).m);
                    i1 = api.s7.CodedOutputStream.l(i1, Float.intBitsToFloat(i4));
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i4 = 8;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 11; continue; }
                case 10:
                    l5 = Double.doubleToRawLongBits(((api.l7.ProtoBuf$b$c$b$b$c) self).n);
                    i1 = api.s7.CodedOutputStream.f(i3, Double.longBitsToDouble(l5));
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 16;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    i3 = ((api.l7.ProtoBuf$b$c$b$b$c) self).o;
                    i1 = api.s7.CodedOutputStream.o(i1, i3);
                    i0 = i0 + i1;
                case 13:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 32;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 15; continue; }
                case 14:
                    i1 = 6;
                    i3 = ((api.l7.ProtoBuf$b$c$b$b$c) self).p;
                    i1 = api.s7.CodedOutputStream.o(i1, i3);
                    i0 = i0 + i1;
                case 15:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 64;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 17; continue; }
                case 16:
                    i1 = 7;
                    i3 = ((api.l7.ProtoBuf$b$c$b$b$c) self).q;
                    i1 = api.s7.CodedOutputStream.o(i1, i3);
                    i0 = i0 + i1;
                case 17:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i3 = 128;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 19; continue; }
                case 18:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).r;
                    i1 = api.s7.CodedOutputStream.s(i4, o1);
                    i0 = i0 + i1;
                case 19:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    i1 = ((api.java.util.List) o1).size();
                    if (i2 >= i1) { block = 21; continue; }
                case 20:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i3 = 9;
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 19; continue;
                case 21:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i2 = 512;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i1 = 10;
                    i2 = ((api.l7.ProtoBuf$b$c$b$b$c) self).u;
                    i1 = api.s7.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 23:
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 25; continue; }
                case 24:
                    i1 = 11;
                    i2 = ((api.l7.ProtoBuf$b$c$b$b$c) self).t;
                    i1 = api.s7.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 25:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).w = i0;
                    return i0;
            }
        }
    }

    /** c0()Z */
    public static int c0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).h0();
        return o0;
    }

    /** d0()Z */
    public static int d0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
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

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.y;
        return o0;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = api.l7.ProtoBuf$b$c$c.BYTE;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).k = o0;
        l0 = 0L;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).l = l0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).m = Float.intBitsToFloat(i0);
        l0 = 0L;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).n = Double.longBitsToDouble(l0);
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).o = i0;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).p = i0;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).q = i0;
        o1 = api.l7.ProtoBuf$b.z();
        ((api.l7.ProtoBuf$b$c$b$b$c) self).r = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$b$c$b$b$c) self).s = o1;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).t = i0;
        ((api.l7.ProtoBuf$b$c$b$b$c) self).u = i0;
        return;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).c();
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).k;
                    i0 = ((api.l7.ProtoBuf$b$c$c) o0).getNumber();
                    ((api.s7.CodedOutputStream) arg1).S(i1, i0);
                case 2:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    l2 = ((api.l7.ProtoBuf$b$c$b$b$c) self).l;
                    ((api.s7.CodedOutputStream) arg1).t0(i1, l2);
                case 4:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 3;
                    i2 = Float.floatToRawIntBits(((api.l7.ProtoBuf$b$c$b$b$c) self).m);
                    ((api.s7.CodedOutputStream) arg1).W(i0, Float.intBitsToFloat(i2));
                case 6:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i2 = 8;
                    i0 = i0 & i2;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    l3 = Double.doubleToRawLongBits(((api.l7.ProtoBuf$b$c$b$b$c) self).n);
                    ((api.s7.CodedOutputStream) arg1).Q(i1, Double.longBitsToDouble(l3));
                case 8:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).o;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 10:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 32;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    i0 = 6;
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).p;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 12:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 64;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    i0 = 7;
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).q;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 14:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 128;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).r;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o0);
                case 16:
                    i0 = 0;
                    o0 = null;
                case 17:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 19; continue; }
                case 18:
                    o1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).s;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i2 = 9;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 17; continue;
                case 19:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 512;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 21; continue; }
                case 20:
                    i0 = 10;
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).u;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 21:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).j;
                    i1 = 256;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 23; continue; }
                case 22:
                    i0 = 11;
                    i1 = ((api.l7.ProtoBuf$b$c$b$b$c) self).t;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 23:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).i;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** h0()Ll7/b$b$c$b; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.f0();
        return o0;
    }

    /** i0()Ll7/b$b$c$b; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b$b$c.g0(self);
        return o0;
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).v;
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
                    i0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).T();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.l7.ProtoBuf$b$c$b$b$c) self).F();
                    i0 = ((api.l7.ProtoBuf$b) o0).isInitialized();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).v = i2;
                    return i2;
                case 7:
                    i0 = i2;
                case 8:
                    i3 = ((api.l7.ProtoBuf$b$c$b$b$c) self).I();
                    if (i0 >= i3) { block = 12; continue; }
                case 9:
                    o3 = ((api.l7.ProtoBuf$b$c$b$b$c) self).H(i0);
                    i3 = ((api.l7.ProtoBuf$b$c$b$b$c) o3).isInitialized();
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).v = i2;
                    return i2;
                case 11:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 12:
                    ((api.l7.ProtoBuf$b$c$b$b$c) self).v = i1;
                    return i1;
            }
        }
    }
}
