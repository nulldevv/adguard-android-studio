package lowered.l7;

/** ProtoBuf.java (l7.i) */
public final class ProtoBuf$i {
    /** Ll7/i; */
    public static Object C;
    /** Ls7/s; */
    public static Object D;
    public byte A;
    public int B;
    /** Ls7/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public int n;
    /** Ll7/q; */
    public Object o;
    public int p;
    /** Ljava/util/List; */
    public Object q;
    /** Ll7/q; */
    public Object r;
    public int s;
    /** Ljava/util/List; */
    public Object t;
    /** Ljava/util/List; */
    public Object u;
    public int v;
    /** Ljava/util/List; */
    public Object w;
    /** Ll7/t; */
    public Object x;
    /** Ljava/util/List; */
    public Object y;
    /** Ll7/e; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$i$a.$allocate();
        ((api.l7.ProtoBuf$a$i$a) o0).$init();
        api.l7.ProtoBuf$i.D = o0;
        o0 = api.l7.ProtoBuf$i.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$i) o0).$init(i1);
        api.l7.ProtoBuf$i.C = o0;
        ((api.l7.ProtoBuf$i) o0).B0();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$i) self).v = i0;
                    ((api.l7.ProtoBuf$i) self).A = i0;
                    ((api.l7.ProtoBuf$i) self).B = i0;
                    ((api.l7.ProtoBuf$i) self).B0();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 1024;
                    i6 = 32;
                    i7 = 512;
                    i8 = 4096;
                    i9 = 256;
                    if (i3 != 0) { block = 77; continue; }
                case 2:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).K();
                        i11 = 0;
                        o11 = null;
                        switch (i10) {
                            case 0: block = 4; continue;
                            case 8: block = 59; continue;
                            case 16: block = 58; continue;
                            case 26: block = 53; continue;
                            case 34: block = 50; continue;
                            case 42: block = 45; continue;
                            case 50: block = 42; continue;
                            case 56: block = 41; continue;
                            case 64: block = 40; continue;
                            case 72: block = 39; continue;
                            case 82: block = 36; continue;
                            case 88: block = 33; continue;
                            case 90: block = 27; continue;
                            case 242: block = 22; continue;
                            case 248: block = 19; continue;
                            case 250: block = 13; continue;
                            case 258: block = 8; continue;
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
                        i5 = ((api.s7.GeneratedMessageLite$d) self).p(arg1, o2, arg2, i10);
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
                        block = 63; continue;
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
                        block = 61; continue;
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
                        block = 62; continue;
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
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 & i9;
                        if (i10 != i9) { block = 10; continue; }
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
                        o10 = ((api.l7.ProtoBuf$i) self).z;
                        o11 = ((api.l7.ProtoBuf$e) o10).B();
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
                        o10 = api.l7.ProtoBuf$e.n;
                        o10 = ((api.s7.CodedInputStream) arg1).u(o10, arg2);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$e.class);
                        ((api.l7.ProtoBuf$i) self).z = o10;
                        if (o11 == null) { block = 12; continue; }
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
                        ((api.l7.ProtoBuf$b$e$b) o11).u(o10);
                        o10 = ((api.l7.ProtoBuf$b$e$b) o11).p();
                        ((api.l7.ProtoBuf$i) self).z = o10;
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
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | i9;
                        ((api.l7.ProtoBuf$i) self).k = i10;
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
                        i10 = ((api.s7.CodedInputStream) arg1).A();
                        i10 = ((api.s7.CodedInputStream) arg1).j(i10);
                        i11 = i4 & 4096;
                        if (i11 == i8) { block = 16; continue; }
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
                        i11 = ((api.s7.CodedInputStream) arg1).e();
                        if (i11 <= 0) { block = 16; continue; }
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
                        o11 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o11).$init();
                        ((api.l7.ProtoBuf$i) self).y = o11;
                        i4 = i4 | 4096;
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
                        i11 = ((api.s7.CodedInputStream) arg1).e();
                        if (i11 <= 0) { block = 18; continue; }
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
                        o11 = ((api.l7.ProtoBuf$i) self).y;
                        i12 = ((api.s7.CodedInputStream) arg1).s();
                        o12 = api.java.lang.Integer.valueOf(i12);
                        ((api.java.util.List) o11).add(o12);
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
                case 18:
                    try {
                        ((api.s7.CodedInputStream) arg1).i(i10);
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
                        i10 = i4 & 4096;
                        if (i10 == i8) { block = 21; continue; }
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
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$i) self).y = o10;
                        i4 = i4 | 4096;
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
                        o10 = ((api.l7.ProtoBuf$i) self).y;
                        i11 = ((api.s7.CodedInputStream) arg1).s();
                        o11 = api.java.lang.Integer.valueOf(i11);
                        ((api.java.util.List) o10).add(o11);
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
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i12 = 128;
                        i10 = i10 & i12;
                        if (i10 != i12) { block = 24; continue; }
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
                        o10 = ((api.l7.ProtoBuf$i) self).x;
                        o11 = ((api.l7.ProtoBuf$t) o10).G();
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
                        o10 = api.l7.ProtoBuf$t.p;
                        o10 = ((api.s7.CodedInputStream) arg1).u(o10, arg2);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$t.class);
                        ((api.l7.ProtoBuf$i) self).x = o10;
                        if (o11 == null) { block = 26; continue; }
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
                        ((api.l7.ProtoBuf$b$t$b) o11).u(o10);
                        o10 = ((api.l7.ProtoBuf$b$t$b) o11).p();
                        ((api.l7.ProtoBuf$i) self).x = o10;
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
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | i12;
                        ((api.l7.ProtoBuf$i) self).k = i10;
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
                        i10 = ((api.s7.CodedInputStream) arg1).A();
                        i10 = ((api.s7.CodedInputStream) arg1).j(i10);
                        i11 = i4 & 512;
                        if (i11 == i7) { block = 30; continue; }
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
                    try {
                        i11 = ((api.s7.CodedInputStream) arg1).e();
                        if (i11 <= 0) { block = 30; continue; }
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
                case 29:
                    try {
                        o11 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o11).$init();
                        ((api.l7.ProtoBuf$i) self).u = o11;
                        i4 = i4 | 512;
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
                case 30:
                    try {
                        i11 = ((api.s7.CodedInputStream) arg1).e();
                        if (i11 <= 0) { block = 32; continue; }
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
                case 31:
                    try {
                        o11 = ((api.l7.ProtoBuf$i) self).u;
                        i12 = ((api.s7.CodedInputStream) arg1).s();
                        o12 = api.java.lang.Integer.valueOf(i12);
                        ((api.java.util.List) o11).add(o12);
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
                case 32:
                    try {
                        ((api.s7.CodedInputStream) arg1).i(i10);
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
                case 33:
                    try {
                        i10 = i4 & 512;
                        if (i10 == i7) { block = 35; continue; }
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
                case 34:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$i) self).u = o10;
                        i4 = i4 | 512;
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
                case 35:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).u;
                        i11 = ((api.s7.CodedInputStream) arg1).s();
                        o11 = api.java.lang.Integer.valueOf(i11);
                        ((api.java.util.List) o10).add(o11);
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
                case 36:
                    try {
                        i10 = i4 & 256;
                        if (i10 == i9) { block = 38; continue; }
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
                case 37:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$i) self).t = o10;
                        i4 = i4 | 256;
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
                case 38:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).t;
                        o11 = api.l7.ProtoBuf$q.C;
                        o11 = ((api.s7.CodedInputStream) arg1).u(o11, arg2);
                        ((api.java.util.List) o10).add(o11);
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
                case 39:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | i1;
                        ((api.l7.ProtoBuf$i) self).k = i10;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$i) self).l = i10;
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
                case 40:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | 64;
                        ((api.l7.ProtoBuf$i) self).k = i10;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$i) self).s = i10;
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
                case 41:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | 16;
                        ((api.l7.ProtoBuf$i) self).k = i10;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$i) self).p = i10;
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
                case 42:
                    try {
                        i10 = i4 & 1024;
                        if (i10 == i5) { block = 44; continue; }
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
                case 43:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$i) self).w = o10;
                        i4 = i4 | 1024;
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
                case 44:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).w;
                        o11 = api.l7.ProtoBuf$u.u;
                        o11 = ((api.s7.CodedInputStream) arg1).u(o11, arg2);
                        ((api.java.util.List) o10).add(o11);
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
                case 45:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 & i6;
                        if (i10 != i6) { block = 47; continue; }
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
                case 46:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).r;
                        o11 = ((api.l7.ProtoBuf$q) o10).B0();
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
                case 47:
                    try {
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) arg1).u(o10, arg2);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$q.class);
                        ((api.l7.ProtoBuf$i) self).r = o10;
                        if (o11 == null) { block = 49; continue; }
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
                case 48:
                    try {
                        ((api.l7.ProtoBuf$c$q$c) o11).B(o10);
                        o10 = ((api.l7.ProtoBuf$c$q$c) o11).u();
                        ((api.l7.ProtoBuf$i) self).r = o10;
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
                case 49:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | i6;
                        ((api.l7.ProtoBuf$i) self).k = i10;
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
                case 50:
                    try {
                        i10 = i4 & 32;
                        if (i10 == i6) { block = 52; continue; }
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
                case 51:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$i) self).q = o10;
                        i4 = i4 | 32;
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
                case 52:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).q;
                        o11 = api.l7.ProtoBuf$s.v;
                        o11 = ((api.s7.CodedInputStream) arg1).u(o11, arg2);
                        ((api.java.util.List) o10).add(o11);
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
                case 53:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i12 = 8;
                        i10 = i10 & i12;
                        if (i10 != i12) { block = 55; continue; }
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
                case 54:
                    try {
                        o10 = ((api.l7.ProtoBuf$i) self).o;
                        o11 = ((api.l7.ProtoBuf$q) o10).B0();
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
                case 55:
                    try {
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) arg1).u(o10, arg2);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$q.class);
                        ((api.l7.ProtoBuf$i) self).o = o10;
                        if (o11 == null) { block = 57; continue; }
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
                case 56:
                    try {
                        ((api.l7.ProtoBuf$c$q$c) o11).B(o10);
                        o10 = ((api.l7.ProtoBuf$c$q$c) o11).u();
                        ((api.l7.ProtoBuf$i) self).o = o10;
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
                case 57:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | i12;
                        ((api.l7.ProtoBuf$i) self).k = i10;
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
                case 58:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | 4;
                        ((api.l7.ProtoBuf$i) self).k = i10;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$i) self).n = i10;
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
                case 59:
                    try {
                        i10 = ((api.l7.ProtoBuf$i) self).k;
                        i10 = i10 | 2;
                        ((api.l7.ProtoBuf$i) self).k = i10;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$i) self).m = i10;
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
                case 60:
                    block = 1; continue;
                case 61:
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
                case 62:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 63:
                    iA2 = i4 & 32;
                    if (iA2 != i6) { block = 65; continue; }
                case 64:
                    arg2 = ((api.l7.ProtoBuf$i) self).q;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$i) self).q = arg2;
                case 65:
                    iA2 = i4 & 1024;
                    if (iA2 != i5) { block = 67; continue; }
                case 66:
                    arg2 = ((api.l7.ProtoBuf$i) self).w;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$i) self).w = arg2;
                case 67:
                    iA2 = i4 & 256;
                    if (iA2 != i9) { block = 69; continue; }
                case 68:
                    arg2 = ((api.l7.ProtoBuf$i) self).t;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$i) self).t = arg2;
                case 69:
                    iA2 = i4 & 512;
                    if (iA2 != i7) { block = 71; continue; }
                case 70:
                    arg2 = ((api.l7.ProtoBuf$i) self).u;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$i) self).u = arg2;
                case 71:
                    iA2 = i4 & 4096;
                    if (iA2 != i8) { block = 73; continue; }
                case 72:
                    arg2 = ((api.l7.ProtoBuf$i) self).y;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$i) self).y = arg2;
                case 73:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 74; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 75; continue;
                    }
                case 74:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$i) self).j = arg2;
                    block = 76; continue;
                case 75:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$i) self).j = arg2;
                    throw (Throwable) arg1;
                case 76:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 77:
                    iA1 = i4 & 32;
                    if (iA1 != i6) { block = 79; continue; }
                case 78:
                    arg1 = ((api.l7.ProtoBuf$i) self).q;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$i) self).q = arg1;
                case 79:
                    iA1 = i4 & 1024;
                    if (iA1 != i5) { block = 81; continue; }
                case 80:
                    arg1 = ((api.l7.ProtoBuf$i) self).w;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$i) self).w = arg1;
                case 81:
                    iA1 = i4 & 256;
                    if (iA1 != i9) { block = 83; continue; }
                case 82:
                    arg1 = ((api.l7.ProtoBuf$i) self).t;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$i) self).t = arg1;
                case 83:
                    iA1 = i4 & 512;
                    if (iA1 != i7) { block = 85; continue; }
                case 84:
                    arg1 = ((api.l7.ProtoBuf$i) self).u;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$i) self).u = arg1;
                case 85:
                    iA1 = i4 & 4096;
                    if (iA1 != i8) { block = 87; continue; }
                case 86:
                    arg1 = ((api.l7.ProtoBuf$i) self).y;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$i) self).y = arg1;
                case 87:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 88; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 89; continue;
                    }
                case 88:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$i) self).j = arg1;
                    block = 90; continue;
                case 89:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$i) self).j = arg2;
                    throw (Throwable) arg1;
                case 90:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$i) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$i) self).v = i0;
        ((api.l7.ProtoBuf$i) self).A = i0;
        ((api.l7.ProtoBuf$i) self).B = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$i) self).j = arg1;
        return;
    }

    /** <init>(Ls7/i$c;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$i) self).v = arg1;
        ((api.l7.ProtoBuf$i) self).A = arg1;
        ((api.l7.ProtoBuf$i) self).B = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$i) self).j = oA1;
        return;
    }

    /** A(Ll7/i;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).l = arg2;
        return arg2;
    }

    /** B(Ll7/i;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).m = arg2;
        return arg2;
    }

    /** B0()V */
    public static void B0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 6;
        ((api.l7.ProtoBuf$i) self).l = i0;
        ((api.l7.ProtoBuf$i) self).m = i0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$i) self).n = i0;
        o1 = api.l7.ProtoBuf$q.Y();
        ((api.l7.ProtoBuf$i) self).o = o1;
        ((api.l7.ProtoBuf$i) self).p = i0;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$i) self).q = o1;
        o1 = api.l7.ProtoBuf$q.Y();
        ((api.l7.ProtoBuf$i) self).r = o1;
        ((api.l7.ProtoBuf$i) self).s = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$i) self).t = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$i) self).u = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$i) self).w = o0;
        o0 = api.l7.ProtoBuf$t.w();
        ((api.l7.ProtoBuf$i) self).x = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$i) self).y = o0;
        o0 = api.l7.ProtoBuf$e.u();
        ((api.l7.ProtoBuf$i) self).z = o0;
        return;
    }

    /** C(Ll7/i;I)I */
    public static int C(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).n = arg2;
        return arg2;
    }

    /** C0()Ll7/i$b; */
    public static Object C0() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$i$b.s();
        return o0;
    }

    /** D(Ll7/i;Ll7/q;)Ll7/q; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).o = arg2;
        return arg2;
    }

    /** D0(Ll7/i;)Ll7/i$b; */
    public static Object D0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.C0();
        arg1 = ((api.l7.ProtoBuf$b$i$b) o0).E(arg1);
        return arg1;
    }

    /** E(Ll7/i;I)I */
    public static int E(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).p = arg2;
        return arg2;
    }

    /** F(Ll7/i;)Ljava/util/List; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).q;
        return arg1;
    }

    /** F0(Ljava/io/InputStream;Ls7/g;)Ll7/i; */
    public static Object F0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.D;
        arg1 = ((api.s7.Parser) o0).a(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$i.class);
        return arg1;
    }

    /** G(Ll7/i;Ljava/util/List;)Ljava/util/List; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).q = arg2;
        return arg2;
    }

    /** H(Ll7/i;Ll7/q;)Ll7/q; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).r = arg2;
        return arg2;
    }

    /** I(Ll7/i;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).s = arg2;
        return arg2;
    }

    /** J(Ll7/i;)Ljava/util/List; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).t;
        return arg1;
    }

    /** K(Ll7/i;Ljava/util/List;)Ljava/util/List; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).t = arg2;
        return arg2;
    }

    /** L(Ll7/i;)Ljava/util/List; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).u;
        return arg1;
    }

    /** M(Ll7/i;Ljava/util/List;)Ljava/util/List; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).u = arg2;
        return arg2;
    }

    /** N(Ll7/i;)Ljava/util/List; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).w;
        return arg1;
    }

    /** O(Ll7/i;Ljava/util/List;)Ljava/util/List; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).w = arg2;
        return arg2;
    }

    /** P(Ll7/i;Ll7/t;)Ll7/t; */
    public static Object P(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).x = arg2;
        return arg2;
    }

    /** Q(Ll7/i;)Ljava/util/List; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).y;
        return arg1;
    }

    /** R(Ll7/i;Ljava/util/List;)Ljava/util/List; */
    public static Object R(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).y = arg2;
        return arg2;
    }

    /** S(Ll7/i;Ll7/e;)Ll7/e; */
    public static Object S(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).z = arg2;
        return arg2;
    }

    /** T(Ll7/i;I)I */
    public static int T(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$i) arg1).k = arg2;
        return arg2;
    }

    /** U(Ll7/i;)Ls7/d; */
    public static Object U(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$i) arg1).j;
        return arg1;
    }

    /** b0()Ll7/i; */
    public static Object b0() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.C;
        return o0;
    }

    /** A0()Z */
    public static int A0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** E0()Ll7/i$b; */
    public static Object E0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.C0();
        return o0;
    }

    /** G0()Ll7/i$b; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.D0(self);
        return o0;
    }

    /** V(I)Ll7/q; */
    public static Object V(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$i) self).t;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$q.class);
        return oA1;
    }

    /** X()I */
    public static int X(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$i) self).t;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** Y()Ljava/util/List; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).u;
        return o0;
    }

    /** Z()Ljava/util/List; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).t;
        return o0;
    }

    /** a()Ls7/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).c0();
        return o0;
    }

    /** a0()Ll7/e; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).z;
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).G0();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).B;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
                    i1 = 2;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$i) self).m;
                    i0 = api.s7.CodedOutputStream.o(i3, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i5 = 4;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 7; continue; }
                case 6:
                    i4 = ((api.l7.ProtoBuf$i) self).n;
                    i4 = api.s7.CodedOutputStream.o(i1, i4);
                    i0 = i0 + i4;
                case 7:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i6 = 8;
                    i4 = i4 & i6;
                    if (i4 != i6) { block = 9; continue; }
                case 8:
                    i4 = 3;
                    o7 = ((api.l7.ProtoBuf$i) self).o;
                    i4 = api.s7.CodedOutputStream.s(i4, o7);
                    i0 = i0 + i4;
                case 9:
                    i4 = i2;
                case 10:
                    o7 = ((api.l7.ProtoBuf$i) self).q;
                    i7 = ((api.java.util.List) o7).size();
                    if (i4 >= i7) { block = 12; continue; }
                case 11:
                    o7 = ((api.l7.ProtoBuf$i) self).q;
                    o7 = ((api.java.util.List) o7).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.s7.MessageLite.class);
                    i7 = api.s7.CodedOutputStream.s(i5, o7);
                    i0 = i0 + i7;
                    i4 = i4 + 1;
                    block = 10; continue;
                case 12:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i5 = 32;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 14; continue; }
                case 13:
                    i4 = 5;
                    o7 = ((api.l7.ProtoBuf$i) self).r;
                    i4 = api.s7.CodedOutputStream.s(i4, o7);
                    i0 = i0 + i4;
                case 14:
                    i4 = i2;
                case 15:
                    o7 = ((api.l7.ProtoBuf$i) self).w;
                    i7 = ((api.java.util.List) o7).size();
                    if (i4 >= i7) { block = 17; continue; }
                case 16:
                    o7 = ((api.l7.ProtoBuf$i) self).w;
                    o7 = ((api.java.util.List) o7).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.s7.MessageLite.class);
                    i8 = 6;
                    i7 = api.s7.CodedOutputStream.s(i8, o7);
                    i0 = i0 + i7;
                    i4 = i4 + 1;
                    block = 15; continue;
                case 17:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i7 = 16;
                    i4 = i4 & i7;
                    if (i4 != i7) { block = 19; continue; }
                case 18:
                    i4 = 7;
                    i7 = ((api.l7.ProtoBuf$i) self).p;
                    i4 = api.s7.CodedOutputStream.o(i4, i7);
                    i0 = i0 + i4;
                case 19:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i7 = 64;
                    i4 = i4 & i7;
                    if (i4 != i7) { block = 21; continue; }
                case 20:
                    i4 = ((api.l7.ProtoBuf$i) self).s;
                    i4 = api.s7.CodedOutputStream.o(i6, i4);
                    i0 = i0 + i4;
                case 21:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i4 = i4 & i3;
                    if (i4 != i3) { block = 23; continue; }
                case 22:
                    i3 = 9;
                    i4 = ((api.l7.ProtoBuf$i) self).l;
                    i3 = api.s7.CodedOutputStream.o(i3, i4);
                    i0 = i0 + i3;
                case 23:
                    i3 = i2;
                case 24:
                    o4 = ((api.l7.ProtoBuf$i) self).t;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 26; continue; }
                case 25:
                    o4 = ((api.l7.ProtoBuf$i) self).t;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 10;
                    i4 = api.s7.CodedOutputStream.s(i6, o4);
                    i0 = i0 + i4;
                    i3 = i3 + 1;
                    block = 24; continue;
                case 26:
                    i3 = i2;
                    i4 = i3;
                case 27:
                    o6 = ((api.l7.ProtoBuf$i) self).u;
                    i6 = ((api.java.util.List) o6).size();
                    if (i3 >= i6) { block = 29; continue; }
                case 28:
                    o6 = ((api.l7.ProtoBuf$i) self).u;
                    o6 = ((api.java.util.List) o6).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i6 = api.s7.CodedOutputStream.p(i6);
                    i4 = i4 + i6;
                    i3 = i3 + 1;
                    block = 27; continue;
                case 29:
                    i0 = i0 + i4;
                    o3 = ((api.l7.ProtoBuf$i) self).Y();
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 31; continue; }
                case 30:
                    i0 = i0 + 1;
                    i3 = api.s7.CodedOutputStream.p(i4);
                    i0 = i0 + i3;
                case 31:
                    ((api.l7.ProtoBuf$i) self).v = i4;
                    i3 = ((api.l7.ProtoBuf$i) self).k;
                    i4 = 128;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 33; continue; }
                case 32:
                    i3 = 30;
                    o4 = ((api.l7.ProtoBuf$i) self).x;
                    i3 = api.s7.CodedOutputStream.s(i3, o4);
                    i0 = i0 + i3;
                case 33:
                    i3 = i2;
                case 34:
                    o4 = ((api.l7.ProtoBuf$i) self).y;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 36; continue; }
                case 35:
                    o4 = ((api.l7.ProtoBuf$i) self).y;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.s7.CodedOutputStream.p(i4);
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 34; continue;
                case 36:
                    i0 = i0 + i3;
                    o2 = ((api.l7.ProtoBuf$i) self).r0();
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 * i1;
                    i0 = i0 + i2;
                    i1 = ((api.l7.ProtoBuf$i) self).k;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 38; continue; }
                case 37:
                    o1 = ((api.l7.ProtoBuf$i) self).z;
                    i1 = api.s7.CodedOutputStream.s(i5, o1);
                    i0 = i0 + i1;
                case 38:
                    i1 = ((api.s7.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.l7.ProtoBuf$i) self).j;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$i) self).B = i0;
                    return i0;
            }
        }
    }

    /** c0()Ll7/i; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.C;
        return o0;
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).E0();
        return o0;
    }

    /** d0()I */
    public static int d0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$i) self).l;
        return i0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$i.D;
        return o0;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$i) self).n;
        return i0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$i) self).c();
                    o0 = ((api.s7.GeneratedMessageLite$d) self).y();
                    i1 = ((api.l7.ProtoBuf$i) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    i3 = 1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.l7.ProtoBuf$i) self).m;
                    ((api.s7.CodedOutputStream) arg1).a0(i3, i1);
                case 2:
                    i1 = ((api.l7.ProtoBuf$i) self).k;
                    i4 = 4;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 4; continue; }
                case 3:
                    i1 = ((api.l7.ProtoBuf$i) self).n;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i1);
                case 4:
                    i1 = ((api.l7.ProtoBuf$i) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    o5 = ((api.l7.ProtoBuf$i) self).o;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o5);
                case 6:
                    i1 = 0;
                    o1 = null;
                    i5 = i1;
                case 7:
                    o6 = ((api.l7.ProtoBuf$i) self).q;
                    i6 = ((api.java.util.List) o6).size();
                    if (i5 >= i6) { block = 9; continue; }
                case 8:
                    o6 = ((api.l7.ProtoBuf$i) self).q;
                    o6 = ((api.java.util.List) o6).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).d0(i4, o6);
                    i5 = i5 + 1;
                    block = 7; continue;
                case 9:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i5 = 32;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 11; continue; }
                case 10:
                    i4 = 5;
                    o6 = ((api.l7.ProtoBuf$i) self).r;
                    ((api.s7.CodedOutputStream) arg1).d0(i4, o6);
                case 11:
                    i4 = i1;
                case 12:
                    o6 = ((api.l7.ProtoBuf$i) self).w;
                    i6 = ((api.java.util.List) o6).size();
                    if (i4 >= i6) { block = 14; continue; }
                case 13:
                    o6 = ((api.l7.ProtoBuf$i) self).w;
                    o6 = ((api.java.util.List) o6).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.s7.MessageLite.class);
                    i7 = 6;
                    ((api.s7.CodedOutputStream) arg1).d0(i7, o6);
                    i4 = i4 + 1;
                    block = 12; continue;
                case 14:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i6 = 16;
                    i4 = i4 & i6;
                    if (i4 != i6) { block = 16; continue; }
                case 15:
                    i4 = 7;
                    i6 = ((api.l7.ProtoBuf$i) self).p;
                    ((api.s7.CodedOutputStream) arg1).a0(i4, i6);
                case 16:
                    i4 = ((api.l7.ProtoBuf$i) self).k;
                    i6 = 64;
                    i4 = i4 & i6;
                    if (i4 != i6) { block = 18; continue; }
                case 17:
                    i4 = ((api.l7.ProtoBuf$i) self).s;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i4);
                case 18:
                    i2 = ((api.l7.ProtoBuf$i) self).k;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 20; continue; }
                case 19:
                    i2 = 9;
                    i3 = ((api.l7.ProtoBuf$i) self).l;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i3);
                case 20:
                    i2 = i1;
                case 21:
                    o3 = ((api.l7.ProtoBuf$i) self).t;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 23; continue; }
                case 22:
                    o3 = ((api.l7.ProtoBuf$i) self).t;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 10;
                    ((api.s7.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 21; continue;
                case 23:
                    o2 = ((api.l7.ProtoBuf$i) self).Y();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 25; continue; }
                case 24:
                    i2 = 90;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.l7.ProtoBuf$i) self).v;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                case 25:
                    i2 = i1;
                case 26:
                    o3 = ((api.l7.ProtoBuf$i) self).u;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 28; continue; }
                case 27:
                    o3 = ((api.l7.ProtoBuf$i) self).u;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i3);
                    i2 = i2 + 1;
                    block = 26; continue;
                case 28:
                    i2 = ((api.l7.ProtoBuf$i) self).k;
                    i3 = 128;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 30; continue; }
                case 29:
                    i2 = 30;
                    o3 = ((api.l7.ProtoBuf$i) self).x;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o3);
                case 30:
                    o2 = ((api.l7.ProtoBuf$i) self).y;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 32; continue; }
                case 31:
                    o2 = ((api.l7.ProtoBuf$i) self).y;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i3 = 31;
                    ((api.s7.CodedOutputStream) arg1).a0(i3, i2);
                    i1 = i1 + 1;
                    block = 30; continue;
                case 32:
                    i1 = ((api.l7.ProtoBuf$i) self).k;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 34; continue; }
                case 33:
                    o1 = ((api.l7.ProtoBuf$i) self).z;
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o1);
                case 34:
                    i1 = 19000;
                    ((api.s7.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.l7.ProtoBuf$i) self).j;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f0()I */
    public static int f0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$i) self).m;
        return i0;
    }

    /** g0()Ll7/q; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).r;
        return o0;
    }

    /** h0()I */
    public static int h0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$i) self).s;
        return i0;
    }

    /** i0()Ll7/q; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).o;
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
                    i0 = ((api.l7.ProtoBuf$i) self).A;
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
                    i0 = ((api.l7.ProtoBuf$i) self).u0();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 6:
                    i0 = ((api.l7.ProtoBuf$i) self).y0();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.l7.ProtoBuf$i) self).i0();
                    i0 = ((api.l7.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 9:
                    i0 = i2;
                case 10:
                    i3 = ((api.l7.ProtoBuf$i) self).l0();
                    if (i0 >= i3) { block = 14; continue; }
                case 11:
                    o3 = ((api.l7.ProtoBuf$i) self).k0(i0);
                    i3 = ((api.l7.ProtoBuf$s) o3).isInitialized();
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 13:
                    i0 = i0 + 1;
                    block = 10; continue;
                case 14:
                    i0 = ((api.l7.ProtoBuf$i) self).w0();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.l7.ProtoBuf$i) self).g0();
                    i0 = ((api.l7.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 17:
                    i0 = i2;
                case 18:
                    i3 = ((api.l7.ProtoBuf$i) self).X();
                    if (i0 >= i3) { block = 22; continue; }
                case 19:
                    o3 = ((api.l7.ProtoBuf$i) self).V(i0);
                    i3 = ((api.l7.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 21:
                    i0 = i0 + 1;
                    block = 18; continue;
                case 22:
                    i0 = i2;
                case 23:
                    i3 = ((api.l7.ProtoBuf$i) self).p0();
                    if (i0 >= i3) { block = 27; continue; }
                case 24:
                    o3 = ((api.l7.ProtoBuf$i) self).o0(i0);
                    i3 = ((api.l7.ProtoBuf$u) o3).isInitialized();
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 26:
                    i0 = i0 + 1;
                    block = 23; continue;
                case 27:
                    i0 = ((api.l7.ProtoBuf$i) self).A0();
                    if (i0 == 0) { block = 30; continue; }
                case 28:
                    o0 = ((api.l7.ProtoBuf$i) self).n0();
                    i0 = ((api.l7.ProtoBuf$t) o0).isInitialized();
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 30:
                    i0 = ((api.l7.ProtoBuf$i) self).s0();
                    if (i0 == 0) { block = 33; continue; }
                case 31:
                    o0 = ((api.l7.ProtoBuf$i) self).a0();
                    i0 = ((api.l7.ProtoBuf$e) o0).isInitialized();
                    if (i0 != 0) { block = 33; continue; }
                case 32:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 33:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).s();
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    ((api.l7.ProtoBuf$i) self).A = i2;
                    return i2;
                case 35:
                    ((api.l7.ProtoBuf$i) self).A = i1;
                    return i1;
            }
        }
    }

    /** j0()I */
    public static int j0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$i) self).p;
        return i0;
    }

    /** k0(I)Ll7/s; */
    public static Object k0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$i) self).q;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$s.class);
        return oA1;
    }

    /** l0()I */
    public static int l0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$i) self).q;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** m0()Ljava/util/List; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).q;
        return o0;
    }

    /** n0()Ll7/t; */
    public static Object n0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).x;
        return o0;
    }

    /** o0(I)Ll7/u; */
    public static Object o0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$i) self).w;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$u.class);
        return oA1;
    }

    /** p0()I */
    public static int p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$i) self).w;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** q0()Ljava/util/List; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).w;
        return o0;
    }

    /** r0()Ljava/util/List; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$i) self).y;
        return o0;
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** t0()Z */
    public static int t0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** v0()Z */
    public static int v0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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

    /** z0()Z */
    public static int z0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$i) self).k;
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
}
