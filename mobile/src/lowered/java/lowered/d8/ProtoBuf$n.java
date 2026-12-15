package lowered.d8;

/** ProtoBuf.java (d8.n) */
public final class ProtoBuf$n {
    /** Ld8/n; */
    public static Object C;
    /** Lk8/s; */
    public static Object D;
    public byte A;
    public int B;
    /** Lk8/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public int n;
    /** Ld8/q; */
    public Object o;
    public int p;
    /** Ljava/util/List; */
    public Object q;
    /** Ld8/q; */
    public Object r;
    public int s;
    /** Ljava/util/List; */
    public Object t;
    /** Ljava/util/List; */
    public Object u;
    public int v;
    /** Ld8/u; */
    public Object w;
    public int x;
    public int y;
    /** Ljava/util/List; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$n$a.$allocate();
        ((api.d8.ProtoBuf$a$n$a) o0).$init();
        api.d8.ProtoBuf$n.D = o0;
        o0 = api.d8.ProtoBuf$n.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$n) o0).$init(i1);
        api.d8.ProtoBuf$n.C = o0;
        ((api.d8.ProtoBuf$n) o0).z0();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$n) self).v = i0;
                    ((api.d8.ProtoBuf$n) self).A = i0;
                    ((api.d8.ProtoBuf$n) self).B = i0;
                    ((api.d8.ProtoBuf$n) self).z0();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 256;
                    i6 = 32;
                    i7 = 8192;
                    i8 = 512;
                    if (i3 != 0) { block = 69; continue; }
                case 2:
                    try {
                        i9 = ((api.k8.CodedInputStream) arg1).K();
                        i10 = 0;
                        o10 = null;
                        switch (i9) {
                            case 0: block = 4; continue;
                            case 8: block = 53; continue;
                            case 16: block = 52; continue;
                            case 26: block = 47; continue;
                            case 34: block = 44; continue;
                            case 42: block = 39; continue;
                            case 50: block = 34; continue;
                            case 56: block = 33; continue;
                            case 64: block = 32; continue;
                            case 72: block = 31; continue;
                            case 80: block = 30; continue;
                            case 88: block = 29; continue;
                            case 98: block = 26; continue;
                            case 104: block = 23; continue;
                            case 106: block = 17; continue;
                            case 248: block = 14; continue;
                            case 250: block = 8; continue;
                        }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i5 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i9);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 57; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 55; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 56; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.k8.CodedInputStream) arg1).A();
                        i9 = ((api.k8.CodedInputStream) arg1).j(i9);
                        i10 = i4 & 8192;
                        if (i10 == i7) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i10 = ((api.k8.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.d8.ProtoBuf$n) self).z = o10;
                        i4 = i4 | 8192;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i10 = ((api.k8.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 13; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o10 = ((api.d8.ProtoBuf$n) self).z;
                        i11 = ((api.k8.CodedInputStream) arg1).s();
                        o11 = api.java.lang.Integer.valueOf(i11);
                        ((api.java.util.List) o10).add(o11);
                        block = 11; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.k8.CodedInputStream) arg1).i(i9);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = i4 & 8192;
                        if (i9 == i7) { block = 16; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.d8.ProtoBuf$n) self).z = o9;
                        i4 = i4 | 8192;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).z;
                        i10 = ((api.k8.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o9).add(o10);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.k8.CodedInputStream) arg1).A();
                        i9 = ((api.k8.CodedInputStream) arg1).j(i9);
                        i10 = i4 & 512;
                        if (i10 == i8) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i10 = ((api.k8.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.d8.ProtoBuf$n) self).u = o10;
                        i4 = i4 | 512;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i10 = ((api.k8.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 22; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o10 = ((api.d8.ProtoBuf$n) self).u;
                        i11 = ((api.k8.CodedInputStream) arg1).s();
                        o11 = api.java.lang.Integer.valueOf(i11);
                        ((api.java.util.List) o10).add(o11);
                        block = 20; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.k8.CodedInputStream) arg1).i(i9);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = i4 & 512;
                        if (i9 == i8) { block = 25; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.d8.ProtoBuf$n) self).u = o9;
                        i4 = i4 | 512;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).u;
                        i10 = ((api.k8.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o9).add(o10);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = i4 & 256;
                        if (i9 == i5) { block = 28; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.d8.ProtoBuf$n) self).t = o9;
                        i4 = i4 | 256;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).t;
                        o10 = api.d8.ProtoBuf$q.C;
                        o10 = ((api.k8.CodedInputStream) arg1).u(o10, arg2);
                        ((api.java.util.List) o9).add(o10);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i1;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).l = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | 64;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).s = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | 16;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).p = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i8;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).y = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i5;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).x = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i11 = 128;
                        i9 = i9 & i11;
                        if (i9 != i11) { block = 36; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).w;
                        o10 = ((api.d8.ProtoBuf$u) o9).b0();
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.d8.ProtoBuf$u.u;
                        o9 = ((api.k8.CodedInputStream) arg1).u(o9, arg2);
                        o9 = bridge.Runtime.cast(o9, api.d8.ProtoBuf$u.class);
                        ((api.d8.ProtoBuf$n) self).w = o9;
                        if (o10 == null) { block = 38; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.d8.ProtoBuf$b$u$b) o10).y(o9);
                        o9 = ((api.d8.ProtoBuf$b$u$b) o10).u();
                        ((api.d8.ProtoBuf$n) self).w = o9;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i11;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 & i6;
                        if (i9 != i6) { block = 41; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).r;
                        o10 = ((api.d8.ProtoBuf$q) o9).B0();
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.d8.ProtoBuf$q.C;
                        o9 = ((api.k8.CodedInputStream) arg1).u(o9, arg2);
                        o9 = bridge.Runtime.cast(o9, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$n) self).r = o9;
                        if (o10 == null) { block = 43; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.d8.ProtoBuf$c$q$c) o10).B(o9);
                        o9 = ((api.d8.ProtoBuf$c$q$c) o10).u();
                        ((api.d8.ProtoBuf$n) self).r = o9;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i6;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = i4 & 32;
                        if (i9 == i6) { block = 46; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.d8.ProtoBuf$n) self).q = o9;
                        i4 = i4 | 32;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).q;
                        o10 = api.d8.ProtoBuf$s.v;
                        o10 = ((api.k8.CodedInputStream) arg1).u(o10, arg2);
                        ((api.java.util.List) o9).add(o10);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i11 = 8;
                        i9 = i9 & i11;
                        if (i9 != i11) { block = 49; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = ((api.d8.ProtoBuf$n) self).o;
                        o10 = ((api.d8.ProtoBuf$q) o9).B0();
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o9 = api.d8.ProtoBuf$q.C;
                        o9 = ((api.k8.CodedInputStream) arg1).u(o9, arg2);
                        o9 = bridge.Runtime.cast(o9, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$n) self).o = o9;
                        if (o10 == null) { block = 51; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.d8.ProtoBuf$c$q$c) o10).B(o9);
                        o9 = ((api.d8.ProtoBuf$c$q$c) o10).u();
                        ((api.d8.ProtoBuf$n) self).o = o9;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | i11;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | 4;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).n = i9;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i9 = ((api.d8.ProtoBuf$n) self).k;
                        i9 = i9 | 2;
                        ((api.d8.ProtoBuf$n) self).k = i9;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$n) self).m = i9;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                    block = 1; continue;
                case 55:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 56:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 57:
                    iA2 = i4 & 32;
                    if (iA2 != i6) { block = 59; continue; }
                case 58:
                    arg2 = ((api.d8.ProtoBuf$n) self).q;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$n) self).q = arg2;
                case 59:
                    iA2 = i4 & 256;
                    if (iA2 != i5) { block = 61; continue; }
                case 60:
                    arg2 = ((api.d8.ProtoBuf$n) self).t;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$n) self).t = arg2;
                case 61:
                    iA2 = i4 & 512;
                    if (iA2 != i8) { block = 63; continue; }
                case 62:
                    arg2 = ((api.d8.ProtoBuf$n) self).u;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$n) self).u = arg2;
                case 63:
                    iA2 = i4 & 8192;
                    if (iA2 != i7) { block = 65; continue; }
                case 64:
                    arg2 = ((api.d8.ProtoBuf$n) self).z;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$n) self).z = arg2;
                case 65:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 66; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 67; continue;
                    }
                case 66:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$n) self).j = arg2;
                    block = 68; continue;
                case 67:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$n) self).j = arg2;
                    throw (Throwable) arg1;
                case 68:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 69:
                    iA1 = i4 & 32;
                    if (iA1 != i6) { block = 71; continue; }
                case 70:
                    arg1 = ((api.d8.ProtoBuf$n) self).q;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$n) self).q = arg1;
                case 71:
                    iA1 = i4 & 256;
                    if (iA1 != i5) { block = 73; continue; }
                case 72:
                    arg1 = ((api.d8.ProtoBuf$n) self).t;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$n) self).t = arg1;
                case 73:
                    iA1 = i4 & 512;
                    if (iA1 != i8) { block = 75; continue; }
                case 74:
                    arg1 = ((api.d8.ProtoBuf$n) self).u;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$n) self).u = arg1;
                case 75:
                    iA1 = i4 & 8192;
                    if (iA1 != i7) { block = 77; continue; }
                case 76:
                    arg1 = ((api.d8.ProtoBuf$n) self).z;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$n) self).z = arg1;
                case 77:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 78; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 79; continue;
                    }
                case 78:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$n) self).j = arg1;
                    block = 80; continue;
                case 79:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$n) self).j = arg2;
                    throw (Throwable) arg1;
                case 80:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$n) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$n) self).v = i0;
        ((api.d8.ProtoBuf$n) self).A = i0;
        ((api.d8.ProtoBuf$n) self).B = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$n) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$n) self).v = arg1;
        ((api.d8.ProtoBuf$n) self).A = arg1;
        ((api.d8.ProtoBuf$n) self).B = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$n) self).j = oA1;
        return;
    }

    /** A(Ld8/n;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).l = arg2;
        return arg2;
    }

    /** A0()Ld8/n$b; */
    public static Object A0() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$n$b.s();
        return o0;
    }

    /** B(Ld8/n;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).m = arg2;
        return arg2;
    }

    /** B0(Ld8/n;)Ld8/n$b; */
    public static Object B0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.A0();
        arg1 = ((api.d8.ProtoBuf$b$n$b) o0).C(arg1);
        return arg1;
    }

    /** C(Ld8/n;I)I */
    public static int C(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).n = arg2;
        return arg2;
    }

    /** D(Ld8/n;Ld8/q;)Ld8/q; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).o = arg2;
        return arg2;
    }

    /** E(Ld8/n;I)I */
    public static int E(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).p = arg2;
        return arg2;
    }

    /** F(Ld8/n;)Ljava/util/List; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$n) arg1).q;
        return arg1;
    }

    /** G(Ld8/n;Ljava/util/List;)Ljava/util/List; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).q = arg2;
        return arg2;
    }

    /** H(Ld8/n;Ld8/q;)Ld8/q; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).r = arg2;
        return arg2;
    }

    /** I(Ld8/n;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).s = arg2;
        return arg2;
    }

    /** J(Ld8/n;)Ljava/util/List; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$n) arg1).t;
        return arg1;
    }

    /** K(Ld8/n;Ljava/util/List;)Ljava/util/List; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).t = arg2;
        return arg2;
    }

    /** L(Ld8/n;)Ljava/util/List; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$n) arg1).u;
        return arg1;
    }

    /** M(Ld8/n;Ljava/util/List;)Ljava/util/List; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).u = arg2;
        return arg2;
    }

    /** N(Ld8/n;Ld8/u;)Ld8/u; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).w = arg2;
        return arg2;
    }

    /** O(Ld8/n;I)I */
    public static int O(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).x = arg2;
        return arg2;
    }

    /** P(Ld8/n;I)I */
    public static int P(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).y = arg2;
        return arg2;
    }

    /** Q(Ld8/n;)Ljava/util/List; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$n) arg1).z;
        return arg1;
    }

    /** R(Ld8/n;Ljava/util/List;)Ljava/util/List; */
    public static Object R(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).z = arg2;
        return arg2;
    }

    /** S(Ld8/n;I)I */
    public static int S(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$n) arg1).k = arg2;
        return arg2;
    }

    /** T(Ld8/n;)Lk8/d; */
    public static Object T(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$n) arg1).j;
        return arg1;
    }

    /** Z()Ld8/n; */
    public static Object Z() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.C;
        return o0;
    }

    /** z0()V */
    public static void z0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 518;
        ((api.d8.ProtoBuf$n) self).l = i0;
        i0 = 2054;
        ((api.d8.ProtoBuf$n) self).m = i0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$n) self).n = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$n) self).o = o1;
        ((api.d8.ProtoBuf$n) self).p = i0;
        o1 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$n) self).q = o1;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$n) self).r = o1;
        ((api.d8.ProtoBuf$n) self).s = i0;
        o1 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$n) self).t = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$n) self).u = o1;
        o1 = api.d8.ProtoBuf$u.I();
        ((api.d8.ProtoBuf$n) self).w = o1;
        ((api.d8.ProtoBuf$n) self).x = i0;
        ((api.d8.ProtoBuf$n) self).y = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$n) self).z = o0;
        return;
    }

    /** C0()Ld8/n$b; */
    public static Object C0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.A0();
        return o0;
    }

    /** D0()Ld8/n$b; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.B0(self);
        return o0;
    }

    /** U(I)Ld8/q; */
    public static Object U(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$n) self).t;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$q.class);
        return oA1;
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$n) self).t;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** W()Ljava/util/List; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).u;
        return o0;
    }

    /** Y()Ljava/util/List; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).t;
        return o0;
    }

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).a0();
        return o0;
    }

    /** a0()Ld8/n; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.C;
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).D0();
        return o0;
    }

    /** b0()I */
    public static int b0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).l;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).B;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
                    i1 = 2;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$n) self).m;
                    i0 = api.k8.CodedOutputStream.o(i3, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 4;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 7; continue; }
                case 6:
                    i4 = ((api.d8.ProtoBuf$n) self).n;
                    i4 = api.k8.CodedOutputStream.o(i1, i4);
                    i0 = i0 + i4;
                case 7:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i6 = 8;
                    i4 = i4 & i6;
                    if (i4 != i6) { block = 9; continue; }
                case 8:
                    i4 = 3;
                    o7 = ((api.d8.ProtoBuf$n) self).o;
                    i4 = api.k8.CodedOutputStream.s(i4, o7);
                    i0 = i0 + i4;
                case 9:
                    i4 = i2;
                case 10:
                    o7 = ((api.d8.ProtoBuf$n) self).q;
                    i7 = ((api.java.util.List) o7).size();
                    if (i4 >= i7) { block = 12; continue; }
                case 11:
                    o7 = ((api.d8.ProtoBuf$n) self).q;
                    o7 = ((api.java.util.List) o7).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.k8.MessageLite.class);
                    i7 = api.k8.CodedOutputStream.s(i5, o7);
                    i0 = i0 + i7;
                    i4 = i4 + 1;
                    block = 10; continue;
                case 12:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 32;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 14; continue; }
                case 13:
                    i4 = 5;
                    o5 = ((api.d8.ProtoBuf$n) self).r;
                    i4 = api.k8.CodedOutputStream.s(i4, o5);
                    i0 = i0 + i4;
                case 14:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 128;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 16; continue; }
                case 15:
                    i4 = 6;
                    o5 = ((api.d8.ProtoBuf$n) self).w;
                    i4 = api.k8.CodedOutputStream.s(i4, o5);
                    i0 = i0 + i4;
                case 16:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 256;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 18; continue; }
                case 17:
                    i4 = 7;
                    i5 = ((api.d8.ProtoBuf$n) self).x;
                    i4 = api.k8.CodedOutputStream.o(i4, i5);
                    i0 = i0 + i4;
                case 18:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 512;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 20; continue; }
                case 19:
                    i4 = ((api.d8.ProtoBuf$n) self).y;
                    i4 = api.k8.CodedOutputStream.o(i6, i4);
                    i0 = i0 + i4;
                case 20:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 16;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 22; continue; }
                case 21:
                    i4 = 9;
                    i5 = ((api.d8.ProtoBuf$n) self).p;
                    i4 = api.k8.CodedOutputStream.o(i4, i5);
                    i0 = i0 + i4;
                case 22:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 64;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 24; continue; }
                case 23:
                    i4 = 10;
                    i5 = ((api.d8.ProtoBuf$n) self).s;
                    i4 = api.k8.CodedOutputStream.o(i4, i5);
                    i0 = i0 + i4;
                case 24:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i4 = i4 & i3;
                    if (i4 != i3) { block = 26; continue; }
                case 25:
                    i3 = 11;
                    i4 = ((api.d8.ProtoBuf$n) self).l;
                    i3 = api.k8.CodedOutputStream.o(i3, i4);
                    i0 = i0 + i3;
                case 26:
                    i3 = i2;
                case 27:
                    o4 = ((api.d8.ProtoBuf$n) self).t;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 29; continue; }
                case 28:
                    o4 = ((api.d8.ProtoBuf$n) self).t;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.k8.MessageLite.class);
                    i5 = 12;
                    i4 = api.k8.CodedOutputStream.s(i5, o4);
                    i0 = i0 + i4;
                    i3 = i3 + 1;
                    block = 27; continue;
                case 29:
                    i3 = i2;
                    i4 = i3;
                case 30:
                    o5 = ((api.d8.ProtoBuf$n) self).u;
                    i5 = ((api.java.util.List) o5).size();
                    if (i3 >= i5) { block = 32; continue; }
                case 31:
                    o5 = ((api.d8.ProtoBuf$n) self).u;
                    o5 = ((api.java.util.List) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    i5 = api.k8.CodedOutputStream.p(i5);
                    i4 = i4 + i5;
                    i3 = i3 + 1;
                    block = 30; continue;
                case 32:
                    i0 = i0 + i4;
                    o3 = ((api.d8.ProtoBuf$n) self).W();
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 34; continue; }
                case 33:
                    i0 = i0 + 1;
                    i3 = api.k8.CodedOutputStream.p(i4);
                    i0 = i0 + i3;
                case 34:
                    ((api.d8.ProtoBuf$n) self).v = i4;
                    i3 = i2;
                case 35:
                    o4 = ((api.d8.ProtoBuf$n) self).z;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 37; continue; }
                case 36:
                    o4 = ((api.d8.ProtoBuf$n) self).z;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.k8.CodedOutputStream.p(i4);
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 35; continue;
                case 37:
                    i0 = i0 + i3;
                    o2 = ((api.d8.ProtoBuf$n) self).o0();
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 * i1;
                    i0 = i0 + i2;
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$n) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$n) self).B = i0;
                    return i0;
            }
        }
    }

    /** c0()I */
    public static int c0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).x;
        return i0;
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).C0();
        return o0;
    }

    /** d0()I */
    public static int d0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).n;
        return i0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$n.D;
        return o0;
    }

    /** e0()I */
    public static int e0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).m;
        return i0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$n) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$n) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    i3 = 1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$n) self).m;
                    ((api.k8.CodedOutputStream) arg1).a0(i3, i1);
                case 2:
                    i1 = ((api.d8.ProtoBuf$n) self).k;
                    i4 = 4;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 4; continue; }
                case 3:
                    i1 = ((api.d8.ProtoBuf$n) self).n;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 4:
                    i1 = ((api.d8.ProtoBuf$n) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    o5 = ((api.d8.ProtoBuf$n) self).o;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o5);
                case 6:
                    i1 = 0;
                    o1 = null;
                    i5 = i1;
                case 7:
                    o6 = ((api.d8.ProtoBuf$n) self).q;
                    i6 = ((api.java.util.List) o6).size();
                    if (i5 >= i6) { block = 9; continue; }
                case 8:
                    o6 = ((api.d8.ProtoBuf$n) self).q;
                    o6 = ((api.java.util.List) o6).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.k8.MessageLite.class);
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o6);
                    i5 = i5 + 1;
                    block = 7; continue;
                case 9:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 32;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 11; continue; }
                case 10:
                    i4 = 5;
                    o5 = ((api.d8.ProtoBuf$n) self).r;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o5);
                case 11:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 128;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 13; continue; }
                case 12:
                    i4 = 6;
                    o5 = ((api.d8.ProtoBuf$n) self).w;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o5);
                case 13:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 256;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 15; continue; }
                case 14:
                    i4 = 7;
                    i5 = ((api.d8.ProtoBuf$n) self).x;
                    ((api.k8.CodedOutputStream) arg1).a0(i4, i5);
                case 15:
                    i4 = ((api.d8.ProtoBuf$n) self).k;
                    i5 = 512;
                    i4 = i4 & i5;
                    if (i4 != i5) { block = 17; continue; }
                case 16:
                    i4 = ((api.d8.ProtoBuf$n) self).y;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i4);
                case 17:
                    i2 = ((api.d8.ProtoBuf$n) self).k;
                    i4 = 16;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 19; continue; }
                case 18:
                    i2 = 9;
                    i4 = ((api.d8.ProtoBuf$n) self).p;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i4);
                case 19:
                    i2 = ((api.d8.ProtoBuf$n) self).k;
                    i4 = 64;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 21; continue; }
                case 20:
                    i2 = 10;
                    i4 = ((api.d8.ProtoBuf$n) self).s;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i4);
                case 21:
                    i2 = ((api.d8.ProtoBuf$n) self).k;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 23; continue; }
                case 22:
                    i2 = 11;
                    i3 = ((api.d8.ProtoBuf$n) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i3);
                case 23:
                    i2 = i1;
                case 24:
                    o3 = ((api.d8.ProtoBuf$n) self).t;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 26; continue; }
                case 25:
                    o3 = ((api.d8.ProtoBuf$n) self).t;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 12;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 24; continue;
                case 26:
                    o2 = ((api.d8.ProtoBuf$n) self).W();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 28; continue; }
                case 27:
                    i2 = 106;
                    ((api.k8.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.d8.ProtoBuf$n) self).v;
                    ((api.k8.CodedOutputStream) arg1).o0(i2);
                case 28:
                    i2 = i1;
                case 29:
                    o3 = ((api.d8.ProtoBuf$n) self).u;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 31; continue; }
                case 30:
                    o3 = ((api.d8.ProtoBuf$n) self).u;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((api.k8.CodedOutputStream) arg1).b0(i3);
                    i2 = i2 + 1;
                    block = 29; continue;
                case 31:
                    o2 = ((api.d8.ProtoBuf$n) self).z;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 33; continue; }
                case 32:
                    o2 = ((api.d8.ProtoBuf$n) self).z;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i3 = 31;
                    ((api.k8.CodedOutputStream) arg1).a0(i3, i2);
                    i1 = i1 + 1;
                    block = 31; continue;
                case 33:
                    i1 = 19000;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$n) self).j;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f0()Ld8/q; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).r;
        return o0;
    }

    /** g0()I */
    public static int g0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).s;
        return i0;
    }

    /** h0()Ld8/q; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).o;
        return o0;
    }

    /** i0()I */
    public static int i0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).p;
        return i0;
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).A;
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
                    i0 = ((api.d8.ProtoBuf$n) self).r0();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 6:
                    i0 = ((api.d8.ProtoBuf$n) self).v0();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.d8.ProtoBuf$n) self).h0();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 9:
                    i0 = i2;
                case 10:
                    i3 = ((api.d8.ProtoBuf$n) self).m0();
                    if (i0 >= i3) { block = 14; continue; }
                case 11:
                    o3 = ((api.d8.ProtoBuf$n) self).l0(i0);
                    i3 = ((api.d8.ProtoBuf$s) o3).isInitialized();
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 13:
                    i0 = i0 + 1;
                    block = 10; continue;
                case 14:
                    i0 = ((api.d8.ProtoBuf$n) self).t0();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.d8.ProtoBuf$n) self).f0();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 17:
                    i0 = i2;
                case 18:
                    i3 = ((api.d8.ProtoBuf$n) self).V();
                    if (i0 >= i3) { block = 22; continue; }
                case 19:
                    o3 = ((api.d8.ProtoBuf$n) self).U(i0);
                    i3 = ((api.d8.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 21:
                    i0 = i0 + 1;
                    block = 18; continue;
                case 22:
                    i0 = ((api.d8.ProtoBuf$n) self).y0();
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    o0 = ((api.d8.ProtoBuf$n) self).k0();
                    i0 = ((api.d8.ProtoBuf$u) o0).isInitialized();
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 25:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    ((api.d8.ProtoBuf$n) self).A = i2;
                    return i2;
                case 27:
                    ((api.d8.ProtoBuf$n) self).A = i1;
                    return i1;
            }
        }
    }

    /** j0()I */
    public static int j0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$n) self).y;
        return i0;
    }

    /** k0()Ld8/u; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).w;
        return o0;
    }

    /** l0(I)Ld8/s; */
    public static Object l0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$n) self).q;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$s.class);
        return oA1;
    }

    /** m0()I */
    public static int m0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$n) self).q;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** n0()Ljava/util/List; */
    public static Object n0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).q;
        return o0;
    }

    /** o0()Ljava/util/List; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$n) self).z;
        return o0;
    }

    /** p0()Z */
    public static int p0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** q0()Z */
    public static int q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** r0()Z */
    public static int r0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** t0()Z */
    public static int t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** v0()Z */
    public static int v0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$n) self).k;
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
}
