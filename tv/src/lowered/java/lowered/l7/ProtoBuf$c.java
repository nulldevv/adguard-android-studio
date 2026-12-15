package lowered.l7;

/** ProtoBuf.java (l7.c) */
public final class ProtoBuf$c {
    /** Ll7/c; */
    public static Object R;
    /** Ls7/s; */
    public static Object S;
    /** Ljava/util/List; */
    public Object A;
    /** Ljava/util/List; */
    public Object B;
    /** Ljava/util/List; */
    public Object C;
    public int D;
    public int E;
    /** Ll7/q; */
    public Object F;
    public int G;
    /** Ljava/util/List; */
    public Object H;
    public int I;
    /** Ljava/util/List; */
    public Object J;
    /** Ljava/util/List; */
    public Object K;
    public int L;
    /** Ll7/t; */
    public Object M;
    /** Ljava/util/List; */
    public Object N;
    /** Ll7/w; */
    public Object O;
    public byte P;
    public int Q;
    /** Ls7/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public int n;
    /** Ljava/util/List; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;
    public int r;
    /** Ljava/util/List; */
    public Object s;
    public int t;
    /** Ljava/util/List; */
    public Object u;
    /** Ljava/util/List; */
    public Object v;
    public int w;
    /** Ljava/util/List; */
    public Object x;
    /** Ljava/util/List; */
    public Object y;
    /** Ljava/util/List; */
    public Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$c$a.$allocate();
        ((api.l7.ProtoBuf$a$c$a) o0).$init();
        api.l7.ProtoBuf$c.S = o0;
        o0 = api.l7.ProtoBuf$c.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$c) o0).$init(i1);
        api.l7.ProtoBuf$c.R = o0;
        ((api.l7.ProtoBuf$c) o0).t1();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.s7.GeneratedMessageLite$d) self).$init();
                    i4 = -1;
                    ((api.l7.ProtoBuf$c) o1).r = i4;
                    ((api.l7.ProtoBuf$c) o1).t = i4;
                    ((api.l7.ProtoBuf$c) o1).w = i4;
                    ((api.l7.ProtoBuf$c) o1).D = i4;
                    ((api.l7.ProtoBuf$c) o1).I = i4;
                    ((api.l7.ProtoBuf$c) o1).L = i4;
                    ((api.l7.ProtoBuf$c) o1).P = i4;
                    ((api.l7.ProtoBuf$c) o1).Q = i4;
                    ((api.l7.ProtoBuf$c) self).t1();
                    o4 = api.s7.ByteString.r();
                    i5 = 1;
                    o6 = api.s7.CodedOutputStream.J(o4, i5);
                    i7 = 0;
                    o7 = null;
                    i8 = i7;
                case 1:
                    i14 = 0x80000;
                    i11 = 0x40000;
                    i12 = 0x100000;
                    i13 = 0x400000;
                    i5 = 128;
                    i9 = 64;
                    if (i7 != 0) { block = 160; continue; }
                case 2:
                    try {
                        i15 = ((api.s7.CodedInputStream) arg1).K();
                        i16 = 0;
                        o16 = null;
                        switch (i15) {
                            case 0: block = 120; continue;
                            case 8: block = 118; continue;
                            case 16: block = 115; continue;
                            case 18: block = 109; continue;
                            case 24: block = 108; continue;
                            case 32: block = 107; continue;
                            case 42: block = 104; continue;
                            case 50: block = 101; continue;
                            case 56: block = 98; continue;
                            case 58: block = 92; continue;
                            case 66: block = 89; continue;
                            case 74: block = 86; continue;
                            case 82: block = 83; continue;
                            case 90: block = 80; continue;
                            case 106: block = 77; continue;
                            case 128: block = 74; continue;
                            case 130: block = 68; continue;
                            case 136: block = 67; continue;
                            case 146: block = 62; continue;
                            case 152: block = 61; continue;
                            case 162: block = 58; continue;
                            case 168: block = 55; continue;
                            case 170: block = 49; continue;
                            case 176: block = 46; continue;
                            case 178: block = 40; continue;
                            case 186: block = 37; continue;
                            case 192: block = 34; continue;
                            case 194: block = 28; continue;
                            case 242: block = 23; continue;
                            case 248: block = 20; continue;
                            case 250: block = 14; continue;
                            case 258: block = 9; continue;
                        }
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
                        i5 = ((api.s7.GeneratedMessageLite$d) o1).p(o2, o6, o3, i15);
                        if (i5 != 0) { block = 5; continue; }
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
                        i7 = 1;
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
                        i10 = 1;
                        block = 121; continue;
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
                        o0 = caughtError;
                        o2 = o0;
                        block = 124; continue;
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
                        o0 = caughtError;
                        o2 = o0;
                        block = 122; continue;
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
                        o0 = caughtError;
                        o2 = o0;
                        block = 123; continue;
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
                        i15 = ((api.l7.ProtoBuf$c) o1).k;
                        i15 = i15 & i5;
                        if (i15 != i5) { block = 11; continue; }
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
                    try {
                        o15 = ((api.l7.ProtoBuf$c) o1).O;
                        o16 = ((api.l7.ProtoBuf$w) o15).B();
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
                case 11:
                    try {
                        o15 = o16;
                        o10 = api.l7.ProtoBuf$w.n;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$w.class);
                        ((api.l7.ProtoBuf$c) o1).O = o10;
                        if (o15 == null) { block = 13; continue; }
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
                case 12:
                    try {
                        ((api.l7.ProtoBuf$b$w$b) o15).u(o10);
                        o10 = ((api.l7.ProtoBuf$b$w$b) o15).p();
                        ((api.l7.ProtoBuf$c) o1).O = o10;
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
                case 13:
                    try {
                        i10 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = i10 | i5;
                        ((api.l7.ProtoBuf$c) o1).k = i10;
                        block = 5; continue;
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
                case 14:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).A();
                        i10 = ((api.s7.CodedInputStream) o2).j(i10);
                        i15 = i8 & i13;
                        if (i15 == i13) { block = 17; continue; }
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
                case 15:
                    try {
                        i15 = ((api.s7.CodedInputStream) arg1).e();
                        if (i15 <= 0) { block = 17; continue; }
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
                case 16:
                    try {
                        o15 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o15).$init();
                        ((api.l7.ProtoBuf$c) o1).N = o15;
                        i8 = i8 | i13;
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
                case 17:
                    try {
                        i15 = ((api.s7.CodedInputStream) arg1).e();
                        if (i15 <= 0) { block = 19; continue; }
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
                case 18:
                    try {
                        o15 = ((api.l7.ProtoBuf$c) o1).N;
                        i16 = ((api.s7.CodedInputStream) arg1).s();
                        o5 = api.java.lang.Integer.valueOf(i16);
                        ((api.java.util.List) o15).add(o5);
                        i5 = 128;
                        block = 17; continue;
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
                case 19:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i10);
                        block = 5; continue;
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
                case 20:
                    try {
                        i5 = i8 & i13;
                        if (i5 == i13) { block = 22; continue; }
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
                case 21:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).N = o5;
                        i8 = i8 | i13;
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
                case 22:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).N;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 23:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i5 = i5 & i9;
                        if (i5 != i9) { block = 25; continue; }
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
                case 24:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).M;
                        o16 = ((api.l7.ProtoBuf$t) o5).G();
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
                case 25:
                    try {
                        o5 = o16;
                        o10 = api.l7.ProtoBuf$t.p;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$t.class);
                        ((api.l7.ProtoBuf$c) o1).M = o10;
                        if (o5 == null) { block = 27; continue; }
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
                case 26:
                    try {
                        ((api.l7.ProtoBuf$b$t$b) o5).u(o10);
                        o5 = ((api.l7.ProtoBuf$b$t$b) o5).p();
                        ((api.l7.ProtoBuf$c) o1).M = o5;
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
                case 27:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i5 = i5 | i9;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        block = 5; continue;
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
                case 28:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & i12;
                        if (i10 == i12) { block = 31; continue; }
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
                case 29:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 31; continue; }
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
                case 30:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).K = o10;
                        i8 = i8 | i12;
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
                case 31:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 33; continue; }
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
                case 32:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).K;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 31; continue;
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
                case 33:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 34:
                    try {
                        i5 = i8 & i12;
                        if (i5 == i12) { block = 36; continue; }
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
                case 35:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).K = o5;
                        i8 = i8 | i12;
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
                case 36:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).K;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 37:
                    try {
                        i5 = i8 & i14;
                        if (i5 == i14) { block = 39; continue; }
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
                case 38:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).J = o5;
                        i8 = i8 | i14;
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
                case 39:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).J;
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 40:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & i11;
                        if (i10 == i11) { block = 43; continue; }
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
                case 41:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 43; continue; }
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
                case 42:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).H = o10;
                        i8 = i8 | i11;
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
                case 43:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 45; continue; }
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
                case 44:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).H;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 43; continue;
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
                case 45:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 46:
                    try {
                        i5 = i8 & i11;
                        if (i5 == i11) { block = 48; continue; }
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
                case 47:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).H = o5;
                        i8 = i8 | i11;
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
                case 48:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).H;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 49:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & 256;
                        i15 = 256;
                        if (i10 == i15) { block = 52; continue; }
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
                case 50:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 52; continue; }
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
                case 51:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).v = o10;
                        i8 = i8 | 256;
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
                case 52:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 54; continue; }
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
                case 53:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).v;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 52; continue;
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
                case 54:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 55:
                    try {
                        i5 = i8 & 256;
                        i10 = 256;
                        if (i5 == i10) { block = 57; continue; }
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
                case 56:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).v = o5;
                        i8 = i8 | 256;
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
                case 57:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).v;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 58:
                    try {
                        i5 = i8 & 128;
                        i10 = 128;
                        if (i5 == i10) { block = 60; continue; }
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
                case 59:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).u = o5;
                        i8 = i8 | 128;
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
                case 60:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).u;
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 61:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = 32;
                        i5 = i5 | i10;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        i5 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$c) o1).G = i5;
                        block = 5; continue;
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
                case 62:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = 16;
                        i5 = i5 & i10;
                        if (i5 != i10) { block = 64; continue; }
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
                case 63:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).F;
                        o16 = ((api.l7.ProtoBuf$q) o5).B0();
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
                case 64:
                    try {
                        o5 = o16;
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$q.class);
                        ((api.l7.ProtoBuf$c) o1).F = o10;
                        if (o5 == null) { block = 66; continue; }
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
                case 65:
                    try {
                        ((api.l7.ProtoBuf$c$q$c) o5).B(o10);
                        o5 = ((api.l7.ProtoBuf$c$q$c) o5).u();
                        ((api.l7.ProtoBuf$c) o1).F = o5;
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
                case 66:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = 16;
                        i5 = i5 | i10;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        block = 5; continue;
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
                case 67:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = 8;
                        i5 = i5 | i10;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        i5 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$c) o1).E = i5;
                        block = 5; continue;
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
                case 68:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & 16384;
                        i15 = 16384;
                        if (i10 == i15) { block = 71; continue; }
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
                case 69:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 71; continue; }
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
                case 70:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).C = o10;
                        i8 = i8 | 16384;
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
                case 71:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 73; continue; }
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
                case 72:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).C;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 71; continue;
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
                case 73:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 74:
                    try {
                        i5 = i8 & 16384;
                        i10 = 16384;
                        if (i5 == i10) { block = 76; continue; }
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
                case 75:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).C = o5;
                        i8 = i8 | 16384;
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
                case 76:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).C;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 77:
                    try {
                        i5 = i8 & 8192;
                        i10 = 8192;
                        if (i5 == i10) { block = 79; continue; }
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
                case 78:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).B = o5;
                        i8 = i8 | 8192;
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
                case 79:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).B;
                        o10 = api.l7.ProtoBuf$g.p;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 80:
                    try {
                        i5 = i8 & 4096;
                        i10 = 4096;
                        if (i5 == i10) { block = 82; continue; }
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
                case 81:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).A = o5;
                        i8 = i8 | 4096;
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
                case 82:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).A;
                        o10 = api.l7.ProtoBuf$r.x;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 83:
                    try {
                        i5 = i8 & 2048;
                        i10 = 2048;
                        if (i5 == i10) { block = 85; continue; }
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
                case 84:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).z = o5;
                        i8 = i8 | 2048;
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
                case 85:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).z;
                        o10 = api.l7.ProtoBuf$n.D;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 86:
                    try {
                        i5 = i8 & 1024;
                        i10 = 1024;
                        if (i5 == i10) { block = 88; continue; }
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
                case 87:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).y = o5;
                        i8 = i8 | 1024;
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
                case 88:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).y;
                        o10 = api.l7.ProtoBuf$i.D;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 89:
                    try {
                        i5 = i8 & 512;
                        i10 = 512;
                        if (i5 == i10) { block = 91; continue; }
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
                case 90:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).x = o5;
                        i8 = i8 | 512;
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
                case 91:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).x;
                        o10 = api.l7.ProtoBuf$d.r;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 92:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & 64;
                        if (i10 == i9) { block = 95; continue; }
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
                case 93:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 95; continue; }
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
                case 94:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).s = o10;
                        i8 = i8 | 64;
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
                case 95:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 97; continue; }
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
                case 96:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).s;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 95; continue;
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
                case 97:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 98:
                    try {
                        i5 = i8 & 64;
                        if (i5 == i9) { block = 100; continue; }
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
                case 99:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).s = o5;
                        i8 = i8 | 64;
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
                case 100:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).s;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 101:
                    try {
                        i5 = i8 & 16;
                        i10 = 16;
                        if (i5 == i10) { block = 103; continue; }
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
                case 102:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).p = o5;
                        i8 = i8 | 16;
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
                case 103:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).p;
                        o10 = api.l7.ProtoBuf$q.C;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 104:
                    try {
                        i5 = i8 & 8;
                        i10 = 8;
                        if (i5 == i10) { block = 106; continue; }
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
                case 105:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).o = o5;
                        i8 = i8 | 8;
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
                case 106:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).o;
                        o10 = api.l7.ProtoBuf$s.v;
                        o10 = ((api.s7.CodedInputStream) o2).u(o10, o3);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 107:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i5 = i5 | 4;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        i5 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$c) o1).n = i5;
                        block = 5; continue;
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
                case 108:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i5 = i5 | 2;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        i5 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$c) o1).m = i5;
                        block = 5; continue;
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
                case 109:
                    try {
                        i5 = ((api.s7.CodedInputStream) arg1).A();
                        i5 = ((api.s7.CodedInputStream) o2).j(i5);
                        i10 = i8 & 32;
                        i15 = 32;
                        if (i10 == i15) { block = 112; continue; }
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
                case 110:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 112; continue; }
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
                case 111:
                    try {
                        o10 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o10).$init();
                        ((api.l7.ProtoBuf$c) o1).q = o10;
                        i8 = i8 | 32;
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
                case 112:
                    try {
                        i10 = ((api.s7.CodedInputStream) arg1).e();
                        if (i10 <= 0) { block = 114; continue; }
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
                case 113:
                    try {
                        o10 = ((api.l7.ProtoBuf$c) o1).q;
                        i15 = ((api.s7.CodedInputStream) arg1).s();
                        o15 = api.java.lang.Integer.valueOf(i15);
                        ((api.java.util.List) o10).add(o15);
                        block = 112; continue;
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
                case 114:
                    try {
                        ((api.s7.CodedInputStream) o2).i(i5);
                        block = 5; continue;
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
                case 115:
                    try {
                        i5 = i8 & 32;
                        i10 = 32;
                        if (i5 == i10) { block = 117; continue; }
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
                case 116:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.l7.ProtoBuf$c) o1).q = o5;
                        i8 = i8 | 32;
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
                case 117:
                    try {
                        o5 = ((api.l7.ProtoBuf$c) o1).q;
                        i10 = ((api.s7.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o5).add(o10);
                        block = 5; continue;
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
                case 118:
                    try {
                        i5 = ((api.l7.ProtoBuf$c) o1).k;
                        i10 = 1;
                        i5 = i5 | i10;
                        ((api.l7.ProtoBuf$c) o1).k = i5;
                        i5 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$c) o1).l = i5;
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
                case 119:
                    block = 121; continue;
                case 120:
                    i10 = 1;
                    i7 = i10;
                case 121:
                    i5 = i10;
                    block = 1; continue;
                case 122:
                    try {
                        o3 = api.s7.InvalidProtocolBufferException.$allocate();
                        o2 = ((api.java.lang.Throwable) o2).getMessage();
                        ((api.s7.InvalidProtocolBufferException) o3).$init(o2);
                        o2 = ((api.s7.InvalidProtocolBufferException) o3).i(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 123:
                    try {
                        o2 = ((api.s7.InvalidProtocolBufferException) o2).i(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 124:
                    i3 = i8 & 32;
                    i5 = 32;
                    if (i3 != i5) { block = 126; continue; }
                case 125:
                    o3 = ((api.l7.ProtoBuf$c) o1).q;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).q = o3;
                case 126:
                    i3 = i8 & 8;
                    i5 = 8;
                    if (i3 != i5) { block = 128; continue; }
                case 127:
                    o3 = ((api.l7.ProtoBuf$c) o1).o;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).o = o3;
                case 128:
                    i3 = i8 & 16;
                    i5 = 16;
                    if (i3 != i5) { block = 130; continue; }
                case 129:
                    o3 = ((api.l7.ProtoBuf$c) o1).p;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).p = o3;
                case 130:
                    i3 = i8 & 64;
                    if (i3 != i9) { block = 132; continue; }
                case 131:
                    o3 = ((api.l7.ProtoBuf$c) o1).s;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).s = o3;
                case 132:
                    i3 = i8 & 512;
                    i5 = 512;
                    if (i3 != i5) { block = 134; continue; }
                case 133:
                    o3 = ((api.l7.ProtoBuf$c) o1).x;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).x = o3;
                case 134:
                    i3 = i8 & 1024;
                    i5 = 1024;
                    if (i3 != i5) { block = 136; continue; }
                case 135:
                    o3 = ((api.l7.ProtoBuf$c) o1).y;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).y = o3;
                case 136:
                    i3 = i8 & 2048;
                    i5 = 2048;
                    if (i3 != i5) { block = 138; continue; }
                case 137:
                    o3 = ((api.l7.ProtoBuf$c) o1).z;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).z = o3;
                case 138:
                    i3 = i8 & 4096;
                    i5 = 4096;
                    if (i3 != i5) { block = 140; continue; }
                case 139:
                    o3 = ((api.l7.ProtoBuf$c) o1).A;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).A = o3;
                case 140:
                    i3 = i8 & 8192;
                    i5 = 8192;
                    if (i3 != i5) { block = 142; continue; }
                case 141:
                    o3 = ((api.l7.ProtoBuf$c) o1).B;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).B = o3;
                case 142:
                    i3 = i8 & 16384;
                    i5 = 16384;
                    if (i3 != i5) { block = 144; continue; }
                case 143:
                    o3 = ((api.l7.ProtoBuf$c) o1).C;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).C = o3;
                case 144:
                    i3 = i8 & 128;
                    i5 = 128;
                    if (i3 != i5) { block = 146; continue; }
                case 145:
                    o3 = ((api.l7.ProtoBuf$c) o1).u;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).u = o3;
                case 146:
                    i3 = i8 & 256;
                    i5 = 256;
                    if (i3 != i5) { block = 148; continue; }
                case 147:
                    o3 = ((api.l7.ProtoBuf$c) o1).v;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).v = o3;
                case 148:
                    i3 = i8 & i11;
                    if (i3 != i11) { block = 150; continue; }
                case 149:
                    o3 = ((api.l7.ProtoBuf$c) o1).H;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).H = o3;
                case 150:
                    i3 = i8 & i14;
                    if (i3 != i14) { block = 152; continue; }
                case 151:
                    o3 = ((api.l7.ProtoBuf$c) o1).J;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).J = o3;
                case 152:
                    i3 = i8 & i12;
                    if (i3 != i12) { block = 154; continue; }
                case 153:
                    o3 = ((api.l7.ProtoBuf$c) o1).K;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).K = o3;
                case 154:
                    i3 = i8 & i13;
                    if (i3 != i13) { block = 156; continue; }
                case 155:
                    o3 = ((api.l7.ProtoBuf$c) o1).N;
                    o3 = api.java.util.Collections.unmodifiableList(o3);
                    ((api.l7.ProtoBuf$c) o1).N = o3;
                case 156:
                    try {
                        ((api.s7.CodedOutputStream) o6).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 157; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 158; continue;
                    }
                case 157:
                    o3 = ((api.s7.ByteString$b) o4).u();
                    ((api.l7.ProtoBuf$c) o1).j = o3;
                    block = 159; continue;
                case 158:
                    o0 = caughtError;
                    o2 = o0;
                    o3 = ((api.s7.ByteString$b) o4).u();
                    ((api.l7.ProtoBuf$c) o1).j = o3;
                    throw (Throwable) o2;
                case 159:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    throw (Throwable) o2;
                case 160:
                    i2 = i8 & 32;
                    i3 = 32;
                    if (i2 != i3) { block = 162; continue; }
                case 161:
                    o2 = ((api.l7.ProtoBuf$c) o1).q;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).q = o2;
                case 162:
                    i2 = i8 & 8;
                    i3 = 8;
                    if (i2 != i3) { block = 164; continue; }
                case 163:
                    o2 = ((api.l7.ProtoBuf$c) o1).o;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).o = o2;
                case 164:
                    i2 = i8 & 16;
                    i3 = 16;
                    if (i2 != i3) { block = 166; continue; }
                case 165:
                    o2 = ((api.l7.ProtoBuf$c) o1).p;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).p = o2;
                case 166:
                    i2 = i8 & 64;
                    if (i2 != i9) { block = 168; continue; }
                case 167:
                    o2 = ((api.l7.ProtoBuf$c) o1).s;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).s = o2;
                case 168:
                    i2 = i8 & 512;
                    i3 = 512;
                    if (i2 != i3) { block = 170; continue; }
                case 169:
                    o2 = ((api.l7.ProtoBuf$c) o1).x;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).x = o2;
                case 170:
                    i2 = i8 & 1024;
                    i3 = 1024;
                    if (i2 != i3) { block = 172; continue; }
                case 171:
                    o2 = ((api.l7.ProtoBuf$c) o1).y;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).y = o2;
                case 172:
                    i2 = i8 & 2048;
                    i3 = 2048;
                    if (i2 != i3) { block = 174; continue; }
                case 173:
                    o2 = ((api.l7.ProtoBuf$c) o1).z;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).z = o2;
                case 174:
                    i2 = i8 & 4096;
                    i3 = 4096;
                    if (i2 != i3) { block = 176; continue; }
                case 175:
                    o2 = ((api.l7.ProtoBuf$c) o1).A;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).A = o2;
                case 176:
                    i2 = i8 & 8192;
                    i3 = 8192;
                    if (i2 != i3) { block = 178; continue; }
                case 177:
                    o2 = ((api.l7.ProtoBuf$c) o1).B;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).B = o2;
                case 178:
                    i2 = i8 & 16384;
                    i3 = 16384;
                    if (i2 != i3) { block = 180; continue; }
                case 179:
                    o2 = ((api.l7.ProtoBuf$c) o1).C;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).C = o2;
                case 180:
                    i2 = i8 & 128;
                    i3 = 128;
                    if (i2 != i3) { block = 182; continue; }
                case 181:
                    o2 = ((api.l7.ProtoBuf$c) o1).u;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).u = o2;
                case 182:
                    i2 = i8 & 256;
                    i3 = 256;
                    if (i2 != i3) { block = 184; continue; }
                case 183:
                    o2 = ((api.l7.ProtoBuf$c) o1).v;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).v = o2;
                case 184:
                    i2 = i8 & i11;
                    if (i2 != i11) { block = 186; continue; }
                case 185:
                    o2 = ((api.l7.ProtoBuf$c) o1).H;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).H = o2;
                case 186:
                    i2 = i8 & i14;
                    if (i2 != i14) { block = 188; continue; }
                case 187:
                    o2 = ((api.l7.ProtoBuf$c) o1).J;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).J = o2;
                case 188:
                    i2 = i8 & i12;
                    if (i2 != i12) { block = 190; continue; }
                case 189:
                    o2 = ((api.l7.ProtoBuf$c) o1).K;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).K = o2;
                case 190:
                    i2 = i8 & i13;
                    if (i2 != i13) { block = 192; continue; }
                case 191:
                    o2 = ((api.l7.ProtoBuf$c) o1).N;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.l7.ProtoBuf$c) o1).N = o2;
                case 192:
                    try {
                        ((api.s7.CodedOutputStream) o6).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 193; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 194; continue;
                    }
                case 193:
                    o2 = ((api.s7.ByteString$b) o4).u();
                    ((api.l7.ProtoBuf$c) o1).j = o2;
                    block = 195; continue;
                case 194:
                    o0 = caughtError;
                    o2 = o0;
                    o3 = ((api.s7.ByteString$b) o4).u();
                    ((api.l7.ProtoBuf$c) o1).j = o3;
                    throw (Throwable) o2;
                case 195:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$c) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$c) self).r = i0;
        ((api.l7.ProtoBuf$c) self).t = i0;
        ((api.l7.ProtoBuf$c) self).w = i0;
        ((api.l7.ProtoBuf$c) self).D = i0;
        ((api.l7.ProtoBuf$c) self).I = i0;
        ((api.l7.ProtoBuf$c) self).L = i0;
        ((api.l7.ProtoBuf$c) self).P = i0;
        ((api.l7.ProtoBuf$c) self).Q = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$c) self).j = arg1;
        return;
    }

    /** <init>(Ls7/i$c;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$c) self).r = arg1;
        ((api.l7.ProtoBuf$c) self).t = arg1;
        ((api.l7.ProtoBuf$c) self).w = arg1;
        ((api.l7.ProtoBuf$c) self).D = arg1;
        ((api.l7.ProtoBuf$c) self).I = arg1;
        ((api.l7.ProtoBuf$c) self).L = arg1;
        ((api.l7.ProtoBuf$c) self).P = arg1;
        ((api.l7.ProtoBuf$c) self).Q = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$c) self).j = oA1;
        return;
    }

    /** A(Ll7/c;)Ljava/util/List; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).z;
        return arg1;
    }

    /** B(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).z = arg2;
        return arg2;
    }

    /** C(Ll7/c;)Ljava/util/List; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).A;
        return arg1;
    }

    /** D(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).A = arg2;
        return arg2;
    }

    /** E(Ll7/c;)Ljava/util/List; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).B;
        return arg1;
    }

    /** F(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).B = arg2;
        return arg2;
    }

    /** G(Ll7/c;)Ljava/util/List; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).C;
        return arg1;
    }

    /** H(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).C = arg2;
        return arg2;
    }

    /** I(Ll7/c;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).E = arg2;
        return arg2;
    }

    /** J(Ll7/c;Ll7/q;)Ll7/q; */
    public static Object J(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).F = arg2;
        return arg2;
    }

    /** K(Ll7/c;I)I */
    public static int K(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).G = arg2;
        return arg2;
    }

    /** L(Ll7/c;)Ljava/util/List; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).H;
        return arg1;
    }

    /** M(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).H = arg2;
        return arg2;
    }

    /** N(Ll7/c;)Ljava/util/List; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).J;
        return arg1;
    }

    /** O(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).J = arg2;
        return arg2;
    }

    /** P(Ll7/c;)Ljava/util/List; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).K;
        return arg1;
    }

    /** Q(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object Q(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).K = arg2;
        return arg2;
    }

    /** R(Ll7/c;Ll7/t;)Ll7/t; */
    public static Object R(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).M = arg2;
        return arg2;
    }

    /** S(Ll7/c;)Ljava/util/List; */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).N;
        return arg1;
    }

    /** T(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object T(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).N = arg2;
        return arg2;
    }

    /** U(Ll7/c;Ll7/w;)Ll7/w; */
    public static Object U(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).O = arg2;
        return arg2;
    }

    /** V(Ll7/c;I)I */
    public static int V(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).k = arg2;
        return arg2;
    }

    /** X(Ll7/c;)Ls7/d; */
    public static Object X(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).j;
        return arg1;
    }

    /** Y(Ll7/c;I)I */
    public static int Y(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).l = arg2;
        return arg2;
    }

    /** Z(Ll7/c;I)I */
    public static int Z(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).m = arg2;
        return arg2;
    }

    /** a0(Ll7/c;I)I */
    public static int a0(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).n = arg2;
        return arg2;
    }

    /** b0(Ll7/c;)Ljava/util/List; */
    public static Object b0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).o;
        return arg1;
    }

    /** c0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object c0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).o = arg2;
        return arg2;
    }

    /** d0(Ll7/c;)Ljava/util/List; */
    public static Object d0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).p;
        return arg1;
    }

    /** e0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object e0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).p = arg2;
        return arg2;
    }

    /** f0(Ll7/c;)Ljava/util/List; */
    public static Object f0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).q;
        return arg1;
    }

    /** g0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).q = arg2;
        return arg2;
    }

    /** h0(Ll7/c;)Ljava/util/List; */
    public static Object h0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).s;
        return arg1;
    }

    /** i0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object i0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).s = arg2;
        return arg2;
    }

    /** j0(Ll7/c;)Ljava/util/List; */
    public static Object j0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).u;
        return arg1;
    }

    /** k0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object k0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).u = arg2;
        return arg2;
    }

    /** l0(Ll7/c;)Ljava/util/List; */
    public static Object l0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).v;
        return arg1;
    }

    /** m0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object m0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).v = arg2;
        return arg2;
    }

    /** n0(Ll7/c;)Ljava/util/List; */
    public static Object n0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).x;
        return arg1;
    }

    /** o0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object o0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).x = arg2;
        return arg2;
    }

    /** p0(Ll7/c;)Ljava/util/List; */
    public static Object p0(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$c) arg1).y;
        return arg1;
    }

    /** q0(Ll7/c;Ljava/util/List;)Ljava/util/List; */
    public static Object q0(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$c) arg1).y = arg2;
        return arg2;
    }

    /** t1()V */
    public static void t1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 6;
        ((api.l7.ProtoBuf$c) self).l = i0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$c) self).m = i0;
        ((api.l7.ProtoBuf$c) self).n = i0;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).o = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).p = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).q = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).s = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).u = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).v = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).x = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).y = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).z = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).A = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).B = o1;
        o1 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).C = o1;
        ((api.l7.ProtoBuf$c) self).E = i0;
        o1 = api.l7.ProtoBuf$q.Y();
        ((api.l7.ProtoBuf$c) self).F = o1;
        ((api.l7.ProtoBuf$c) self).G = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).H = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).J = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).K = o0;
        o0 = api.l7.ProtoBuf$t.w();
        ((api.l7.ProtoBuf$c) self).M = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$c) self).N = o0;
        o0 = api.l7.ProtoBuf$w.u();
        ((api.l7.ProtoBuf$c) self).O = o0;
        return;
    }

    /** u1()Ll7/c$b; */
    public static Object u1() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$c$b.s();
        return o0;
    }

    /** v1(Ll7/c;)Ll7/c$b; */
    public static Object v1(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.u1();
        arg1 = ((api.l7.ProtoBuf$b$c$b) o0).P(arg1);
        return arg1;
    }

    /** x1(Ljava/io/InputStream;Ls7/g;)Ll7/c; */
    public static Object x1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.S;
        arg1 = ((api.s7.Parser) o0).a(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$c.class);
        return arg1;
    }

    /** z0()Ll7/c; */
    public static Object z0() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.R;
        return o0;
    }

    /** A0()Ll7/c; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.R;
        return o0;
    }

    /** B0(I)Ll7/g; */
    public static Object B0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).B;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$g.class);
        return oA1;
    }

    /** C0()I */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).B;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** D0()Ljava/util/List; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).B;
        return o0;
    }

    /** E0()I */
    public static int E0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c) self).l;
        return i0;
    }

    /** F0()I */
    public static int F0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c) self).m;
        return i0;
    }

    /** G0(I)Ll7/i; */
    public static Object G0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).y;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$i.class);
        return oA1;
    }

    /** H0()I */
    public static int H0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).y;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).y;
        return o0;
    }

    /** J0()I */
    public static int J0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c) self).E;
        return i0;
    }

    /** K0()Ll7/q; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).F;
        return o0;
    }

    /** L0()I */
    public static int L0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c) self).G;
        return i0;
    }

    /** M0()I */
    public static int M0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).H;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** N0()Ljava/util/List; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).H;
        return o0;
    }

    /** O0(I)Ll7/q; */
    public static Object O0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).J;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$q.class);
        return oA1;
    }

    /** P0()I */
    public static int P0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).J;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** Q0()I */
    public static int Q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).K;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** R0()Ljava/util/List; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).K;
        return o0;
    }

    /** S0()Ljava/util/List; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).J;
        return o0;
    }

    /** T0()Ljava/util/List; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).s;
        return o0;
    }

    /** U0(I)Ll7/n; */
    public static Object U0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).z;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$n.class);
        return oA1;
    }

    /** V0()I */
    public static int V0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).z;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** W0()Ljava/util/List; */
    public static Object W0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).z;
        return o0;
    }

    /** X0()Ljava/util/List; */
    public static Object X0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).C;
        return o0;
    }

    /** Y0(I)Ll7/q; */
    public static Object Y0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).p;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$q.class);
        return oA1;
    }

    /** Z0()I */
    public static int Z0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).p;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** a()Ls7/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).A0();
        return o0;
    }

    /** a1()Ljava/util/List; */
    public static Object a1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).q;
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).y1();
        return o0;
    }

    /** b1()Ljava/util/List; */
    public static Object b1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).p;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).Q;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$c) self).l;
                    i0 = api.s7.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = i2;
                    i3 = i1;
                case 6:
                    o4 = ((api.l7.ProtoBuf$c) self).q;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 8; continue; }
                case 7:
                    o4 = ((api.l7.ProtoBuf$c) self).q;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.s7.CodedOutputStream.p(i4);
                    i3 = i3 + i4;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    i0 = i0 + i3;
                    o1 = ((api.l7.ProtoBuf$c) self).a1();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    i0 = i0 + 1;
                    i1 = api.s7.CodedOutputStream.p(i3);
                    i0 = i0 + i1;
                case 10:
                    ((api.l7.ProtoBuf$c) self).r = i3;
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 12; continue; }
                case 11:
                    i1 = 3;
                    i4 = ((api.l7.ProtoBuf$c) self).m;
                    i1 = api.s7.CodedOutputStream.o(i1, i4);
                    i0 = i0 + i1;
                case 12:
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 4;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 14; continue; }
                case 13:
                    i1 = ((api.l7.ProtoBuf$c) self).n;
                    i1 = api.s7.CodedOutputStream.o(i4, i1);
                    i0 = i0 + i1;
                case 14:
                    i1 = i2;
                case 15:
                    o4 = ((api.l7.ProtoBuf$c) self).o;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 17; continue; }
                case 16:
                    o4 = ((api.l7.ProtoBuf$c) self).o;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 5;
                    i4 = api.s7.CodedOutputStream.s(i5, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 15; continue;
                case 17:
                    i1 = i2;
                case 18:
                    o4 = ((api.l7.ProtoBuf$c) self).p;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 20; continue; }
                case 19:
                    o4 = ((api.l7.ProtoBuf$c) self).p;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 6;
                    i4 = api.s7.CodedOutputStream.s(i5, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 18; continue;
                case 20:
                    i1 = i2;
                    i4 = i1;
                case 21:
                    o5 = ((api.l7.ProtoBuf$c) self).s;
                    i5 = ((api.java.util.List) o5).size();
                    if (i1 >= i5) { block = 23; continue; }
                case 22:
                    o5 = ((api.l7.ProtoBuf$c) self).s;
                    o5 = ((api.java.util.List) o5).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    i5 = api.s7.CodedOutputStream.p(i5);
                    i4 = i4 + i5;
                    i1 = i1 + 1;
                    block = 21; continue;
                case 23:
                    i0 = i0 + i4;
                    o1 = ((api.l7.ProtoBuf$c) self).T0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    i0 = i0 + 1;
                    i1 = api.s7.CodedOutputStream.p(i4);
                    i0 = i0 + i1;
                case 25:
                    ((api.l7.ProtoBuf$c) self).t = i4;
                    i1 = i2;
                case 26:
                    o4 = ((api.l7.ProtoBuf$c) self).x;
                    i4 = ((api.java.util.List) o4).size();
                    i5 = 8;
                    if (i1 >= i4) { block = 28; continue; }
                case 27:
                    o4 = ((api.l7.ProtoBuf$c) self).x;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i4 = api.s7.CodedOutputStream.s(i5, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 26; continue;
                case 28:
                    i1 = i2;
                case 29:
                    o4 = ((api.l7.ProtoBuf$c) self).y;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 31; continue; }
                case 30:
                    o4 = ((api.l7.ProtoBuf$c) self).y;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 9;
                    i4 = api.s7.CodedOutputStream.s(i6, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 29; continue;
                case 31:
                    i1 = i2;
                case 32:
                    o4 = ((api.l7.ProtoBuf$c) self).z;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 34; continue; }
                case 33:
                    o4 = ((api.l7.ProtoBuf$c) self).z;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 10;
                    i4 = api.s7.CodedOutputStream.s(i6, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 32; continue;
                case 34:
                    i1 = i2;
                case 35:
                    o4 = ((api.l7.ProtoBuf$c) self).A;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 37; continue; }
                case 36:
                    o4 = ((api.l7.ProtoBuf$c) self).A;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 11;
                    i4 = api.s7.CodedOutputStream.s(i6, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 35; continue;
                case 37:
                    i1 = i2;
                case 38:
                    o4 = ((api.l7.ProtoBuf$c) self).B;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 40; continue; }
                case 39:
                    o4 = ((api.l7.ProtoBuf$c) self).B;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 13;
                    i4 = api.s7.CodedOutputStream.s(i6, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 38; continue;
                case 40:
                    i1 = i2;
                    i4 = i1;
                case 41:
                    o6 = ((api.l7.ProtoBuf$c) self).C;
                    i6 = ((api.java.util.List) o6).size();
                    if (i1 >= i6) { block = 43; continue; }
                case 42:
                    o6 = ((api.l7.ProtoBuf$c) self).C;
                    o6 = ((api.java.util.List) o6).get(i1);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i6 = api.s7.CodedOutputStream.p(i6);
                    i4 = i4 + i6;
                    i1 = i1 + 1;
                    block = 41; continue;
                case 43:
                    i0 = i0 + i4;
                    o1 = ((api.l7.ProtoBuf$c) self).X0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 45; continue; }
                case 44:
                    i0 = i0 + 2;
                    i1 = api.s7.CodedOutputStream.p(i4);
                    i0 = i0 + i1;
                case 45:
                    ((api.l7.ProtoBuf$c) self).D = i4;
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i1 = i1 & i5;
                    if (i1 != i5) { block = 47; continue; }
                case 46:
                    i1 = 17;
                    i4 = ((api.l7.ProtoBuf$c) self).E;
                    i1 = api.s7.CodedOutputStream.o(i1, i4);
                    i0 = i0 + i1;
                case 47:
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 16;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 49; continue; }
                case 48:
                    i1 = 18;
                    o4 = ((api.l7.ProtoBuf$c) self).F;
                    i1 = api.s7.CodedOutputStream.s(i1, o4);
                    i0 = i0 + i1;
                case 49:
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 32;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 51; continue; }
                case 50:
                    i1 = 19;
                    i5 = ((api.l7.ProtoBuf$c) self).G;
                    i1 = api.s7.CodedOutputStream.o(i1, i5);
                    i0 = i0 + i1;
                case 51:
                    i1 = i2;
                case 52:
                    o5 = ((api.l7.ProtoBuf$c) self).u;
                    i5 = ((api.java.util.List) o5).size();
                    if (i1 >= i5) { block = 54; continue; }
                case 53:
                    o5 = ((api.l7.ProtoBuf$c) self).u;
                    o5 = ((api.java.util.List) o5).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.s7.MessageLite.class);
                    i6 = 20;
                    i5 = api.s7.CodedOutputStream.s(i6, o5);
                    i0 = i0 + i5;
                    i1 = i1 + 1;
                    block = 52; continue;
                case 54:
                    i1 = i2;
                    i5 = i1;
                case 55:
                    o6 = ((api.l7.ProtoBuf$c) self).v;
                    i6 = ((api.java.util.List) o6).size();
                    if (i1 >= i6) { block = 57; continue; }
                case 56:
                    o6 = ((api.l7.ProtoBuf$c) self).v;
                    o6 = ((api.java.util.List) o6).get(i1);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i6 = api.s7.CodedOutputStream.p(i6);
                    i5 = i5 + i6;
                    i1 = i1 + 1;
                    block = 55; continue;
                case 57:
                    i0 = i0 + i5;
                    o1 = ((api.l7.ProtoBuf$c) self).x0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 59; continue; }
                case 58:
                    i0 = i0 + 2;
                    i1 = api.s7.CodedOutputStream.p(i5);
                    i0 = i0 + i1;
                case 59:
                    ((api.l7.ProtoBuf$c) self).w = i5;
                    i1 = i2;
                    i5 = i1;
                case 60:
                    o6 = ((api.l7.ProtoBuf$c) self).H;
                    i6 = ((api.java.util.List) o6).size();
                    if (i1 >= i6) { block = 62; continue; }
                case 61:
                    o6 = ((api.l7.ProtoBuf$c) self).H;
                    o6 = ((api.java.util.List) o6).get(i1);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i6 = api.s7.CodedOutputStream.p(i6);
                    i5 = i5 + i6;
                    i1 = i1 + 1;
                    block = 60; continue;
                case 62:
                    i0 = i0 + i5;
                    o1 = ((api.l7.ProtoBuf$c) self).N0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 64; continue; }
                case 63:
                    i0 = i0 + 2;
                    i1 = api.s7.CodedOutputStream.p(i5);
                    i0 = i0 + i1;
                case 64:
                    ((api.l7.ProtoBuf$c) self).I = i5;
                    i1 = i2;
                case 65:
                    o5 = ((api.l7.ProtoBuf$c) self).J;
                    i5 = ((api.java.util.List) o5).size();
                    if (i1 >= i5) { block = 67; continue; }
                case 66:
                    o5 = ((api.l7.ProtoBuf$c) self).J;
                    o5 = ((api.java.util.List) o5).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.s7.MessageLite.class);
                    i6 = 23;
                    i5 = api.s7.CodedOutputStream.s(i6, o5);
                    i0 = i0 + i5;
                    i1 = i1 + 1;
                    block = 65; continue;
                case 67:
                    i1 = i2;
                    i5 = i1;
                case 68:
                    o6 = ((api.l7.ProtoBuf$c) self).K;
                    i6 = ((api.java.util.List) o6).size();
                    if (i1 >= i6) { block = 70; continue; }
                case 69:
                    o6 = ((api.l7.ProtoBuf$c) self).K;
                    o6 = ((api.java.util.List) o6).get(i1);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i6 = api.s7.CodedOutputStream.p(i6);
                    i5 = i5 + i6;
                    i1 = i1 + 1;
                    block = 68; continue;
                case 70:
                    i0 = i0 + i5;
                    o1 = ((api.l7.ProtoBuf$c) self).R0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 72; continue; }
                case 71:
                    i0 = i0 + 2;
                    i1 = api.s7.CodedOutputStream.p(i5);
                    i0 = i0 + i1;
                case 72:
                    ((api.l7.ProtoBuf$c) self).L = i5;
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i5 = 64;
                    i1 = i1 & i5;
                    if (i1 != i5) { block = 74; continue; }
                case 73:
                    i1 = 30;
                    o5 = ((api.l7.ProtoBuf$c) self).M;
                    i1 = api.s7.CodedOutputStream.s(i1, o5);
                    i0 = i0 + i1;
                case 74:
                    i1 = i2;
                case 75:
                    o5 = ((api.l7.ProtoBuf$c) self).N;
                    i5 = ((api.java.util.List) o5).size();
                    if (i2 >= i5) { block = 77; continue; }
                case 76:
                    o5 = ((api.l7.ProtoBuf$c) self).N;
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    i5 = api.s7.CodedOutputStream.p(i5);
                    i1 = i1 + i5;
                    i2 = i2 + 1;
                    block = 75; continue;
                case 77:
                    i0 = i0 + i1;
                    o1 = ((api.l7.ProtoBuf$c) self).j1();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 * i3;
                    i0 = i0 + i1;
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i2 = 128;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 79; continue; }
                case 78:
                    o1 = ((api.l7.ProtoBuf$c) self).O;
                    i1 = api.s7.CodedOutputStream.s(i4, o1);
                    i0 = i0 + i1;
                case 79:
                    i1 = ((api.s7.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.l7.ProtoBuf$c) self).j;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$c) self).Q = i0;
                    return i0;
            }
        }
    }

    /** c1(I)Ll7/r; */
    public static Object c1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).A;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$r.class);
        return oA1;
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).w1();
        return o0;
    }

    /** d1()I */
    public static int d1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).A;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.S;
        return o0;
    }

    /** e1()Ljava/util/List; */
    public static Object e1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).A;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$c) self).c();
                    o0 = ((api.s7.GeneratedMessageLite$d) self).y();
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.l7.ProtoBuf$c) self).l;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    o1 = ((api.l7.ProtoBuf$c) self).a1();
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 18;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                    i1 = ((api.l7.ProtoBuf$c) self).r;
                    ((api.s7.CodedOutputStream) arg1).o0(i1);
                case 4:
                    i1 = 0;
                    o1 = null;
                    i3 = i1;
                case 5:
                    o4 = ((api.l7.ProtoBuf$c) self).q;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 7; continue; }
                case 6:
                    o4 = ((api.l7.ProtoBuf$c) self).q;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    i3 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 2;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 9; continue; }
                case 8:
                    i3 = 3;
                    i4 = ((api.l7.ProtoBuf$c) self).m;
                    ((api.s7.CodedOutputStream) arg1).a0(i3, i4);
                case 9:
                    i3 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 4;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 11; continue; }
                case 10:
                    i3 = ((api.l7.ProtoBuf$c) self).n;
                    ((api.s7.CodedOutputStream) arg1).a0(i4, i3);
                case 11:
                    i3 = i1;
                case 12:
                    o4 = ((api.l7.ProtoBuf$c) self).o;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 14; continue; }
                case 13:
                    o4 = ((api.l7.ProtoBuf$c) self).o;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 5;
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o4);
                    i3 = i3 + 1;
                    block = 12; continue;
                case 14:
                    i3 = i1;
                case 15:
                    o4 = ((api.l7.ProtoBuf$c) self).p;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 17; continue; }
                case 16:
                    o4 = ((api.l7.ProtoBuf$c) self).p;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 6;
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o4);
                    i3 = i3 + 1;
                    block = 15; continue;
                case 17:
                    o3 = ((api.l7.ProtoBuf$c) self).T0();
                    i3 = ((api.java.util.List) o3).size();
                    if (i3 <= 0) { block = 19; continue; }
                case 18:
                    i3 = 58;
                    ((api.s7.CodedOutputStream) arg1).o0(i3);
                    i3 = ((api.l7.ProtoBuf$c) self).t;
                    ((api.s7.CodedOutputStream) arg1).o0(i3);
                case 19:
                    i3 = i1;
                case 20:
                    o4 = ((api.l7.ProtoBuf$c) self).s;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 22; continue; }
                case 21:
                    o4 = ((api.l7.ProtoBuf$c) self).s;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i3 = i3 + 1;
                    block = 20; continue;
                case 22:
                    i3 = i1;
                case 23:
                    o4 = ((api.l7.ProtoBuf$c) self).x;
                    i4 = ((api.java.util.List) o4).size();
                    i5 = 8;
                    if (i3 >= i4) { block = 25; continue; }
                case 24:
                    o4 = ((api.l7.ProtoBuf$c) self).x;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o4);
                    i3 = i3 + 1;
                    block = 23; continue;
                case 25:
                    i3 = i1;
                case 26:
                    o4 = ((api.l7.ProtoBuf$c) self).y;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 28; continue; }
                case 27:
                    o4 = ((api.l7.ProtoBuf$c) self).y;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 9;
                    ((api.s7.CodedOutputStream) arg1).d0(i6, o4);
                    i3 = i3 + 1;
                    block = 26; continue;
                case 28:
                    i3 = i1;
                case 29:
                    o4 = ((api.l7.ProtoBuf$c) self).z;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 31; continue; }
                case 30:
                    o4 = ((api.l7.ProtoBuf$c) self).z;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 10;
                    ((api.s7.CodedOutputStream) arg1).d0(i6, o4);
                    i3 = i3 + 1;
                    block = 29; continue;
                case 31:
                    i3 = i1;
                case 32:
                    o4 = ((api.l7.ProtoBuf$c) self).A;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 34; continue; }
                case 33:
                    o4 = ((api.l7.ProtoBuf$c) self).A;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 11;
                    ((api.s7.CodedOutputStream) arg1).d0(i6, o4);
                    i3 = i3 + 1;
                    block = 32; continue;
                case 34:
                    i3 = i1;
                case 35:
                    o4 = ((api.l7.ProtoBuf$c) self).B;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 37; continue; }
                case 36:
                    o4 = ((api.l7.ProtoBuf$c) self).B;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i6 = 13;
                    ((api.s7.CodedOutputStream) arg1).d0(i6, o4);
                    i3 = i3 + 1;
                    block = 35; continue;
                case 37:
                    o3 = ((api.l7.ProtoBuf$c) self).X0();
                    i3 = ((api.java.util.List) o3).size();
                    if (i3 <= 0) { block = 39; continue; }
                case 38:
                    i3 = 130;
                    ((api.s7.CodedOutputStream) arg1).o0(i3);
                    i3 = ((api.l7.ProtoBuf$c) self).D;
                    ((api.s7.CodedOutputStream) arg1).o0(i3);
                case 39:
                    i3 = i1;
                case 40:
                    o4 = ((api.l7.ProtoBuf$c) self).C;
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 42; continue; }
                case 41:
                    o4 = ((api.l7.ProtoBuf$c) self).C;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i3 = i3 + 1;
                    block = 40; continue;
                case 42:
                    i3 = ((api.l7.ProtoBuf$c) self).k;
                    i3 = i3 & i5;
                    if (i3 != i5) { block = 44; continue; }
                case 43:
                    i3 = 17;
                    i4 = ((api.l7.ProtoBuf$c) self).E;
                    ((api.s7.CodedOutputStream) arg1).a0(i3, i4);
                case 44:
                    i3 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 16;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 46; continue; }
                case 45:
                    o3 = ((api.l7.ProtoBuf$c) self).F;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o3);
                case 46:
                    i2 = ((api.l7.ProtoBuf$c) self).k;
                    i3 = 32;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 48; continue; }
                case 47:
                    i2 = 19;
                    i4 = ((api.l7.ProtoBuf$c) self).G;
                    ((api.s7.CodedOutputStream) arg1).a0(i2, i4);
                case 48:
                    i2 = i1;
                case 49:
                    o4 = ((api.l7.ProtoBuf$c) self).u;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 51; continue; }
                case 50:
                    o4 = ((api.l7.ProtoBuf$c) self).u;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 20;
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o4);
                    i2 = i2 + 1;
                    block = 49; continue;
                case 51:
                    o2 = ((api.l7.ProtoBuf$c) self).x0();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 53; continue; }
                case 52:
                    i2 = 170;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.l7.ProtoBuf$c) self).w;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                case 53:
                    i2 = i1;
                case 54:
                    o4 = ((api.l7.ProtoBuf$c) self).v;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 56; continue; }
                case 55:
                    o4 = ((api.l7.ProtoBuf$c) self).v;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i2 = i2 + 1;
                    block = 54; continue;
                case 56:
                    o2 = ((api.l7.ProtoBuf$c) self).N0();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 58; continue; }
                case 57:
                    i2 = 178;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.l7.ProtoBuf$c) self).I;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                case 58:
                    i2 = i1;
                case 59:
                    o4 = ((api.l7.ProtoBuf$c) self).H;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 61; continue; }
                case 60:
                    o4 = ((api.l7.ProtoBuf$c) self).H;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i2 = i2 + 1;
                    block = 59; continue;
                case 61:
                    i2 = i1;
                case 62:
                    o4 = ((api.l7.ProtoBuf$c) self).J;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 64; continue; }
                case 63:
                    o4 = ((api.l7.ProtoBuf$c) self).J;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.s7.MessageLite.class);
                    i5 = 23;
                    ((api.s7.CodedOutputStream) arg1).d0(i5, o4);
                    i2 = i2 + 1;
                    block = 62; continue;
                case 64:
                    o2 = ((api.l7.ProtoBuf$c) self).R0();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 66; continue; }
                case 65:
                    i2 = 194;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.l7.ProtoBuf$c) self).L;
                    ((api.s7.CodedOutputStream) arg1).o0(i2);
                case 66:
                    i2 = i1;
                case 67:
                    o4 = ((api.l7.ProtoBuf$c) self).K;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 69; continue; }
                case 68:
                    o4 = ((api.l7.ProtoBuf$c) self).K;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.s7.CodedOutputStream) arg1).b0(i4);
                    i2 = i2 + 1;
                    block = 67; continue;
                case 69:
                    i2 = ((api.l7.ProtoBuf$c) self).k;
                    i4 = 64;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 71; continue; }
                case 70:
                    i2 = 30;
                    o4 = ((api.l7.ProtoBuf$c) self).M;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o4);
                case 71:
                    o2 = ((api.l7.ProtoBuf$c) self).N;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 73; continue; }
                case 72:
                    o2 = ((api.l7.ProtoBuf$c) self).N;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i4 = 31;
                    ((api.s7.CodedOutputStream) arg1).a0(i4, i2);
                    i1 = i1 + 1;
                    block = 71; continue;
                case 73:
                    i1 = ((api.l7.ProtoBuf$c) self).k;
                    i2 = 128;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 75; continue; }
                case 74:
                    o1 = ((api.l7.ProtoBuf$c) self).O;
                    ((api.s7.CodedOutputStream) arg1).d0(i3, o1);
                case 75:
                    i1 = 19000;
                    ((api.s7.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.l7.ProtoBuf$c) self).j;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f1(I)Ll7/s; */
    public static Object f1(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).o;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$s.class);
        return oA1;
    }

    /** g1()I */
    public static int g1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).o;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** h1()Ljava/util/List; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).o;
        return o0;
    }

    /** i1()Ll7/t; */
    public static Object i1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).M;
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
                    i0 = ((api.l7.ProtoBuf$c) self).P;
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
                    i0 = ((api.l7.ProtoBuf$c) self).n1();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.l7.ProtoBuf$c) self).g1();
                    if (i0 >= i3) { block = 11; continue; }
                case 8:
                    o3 = ((api.l7.ProtoBuf$c) self).f1(i0);
                    i3 = ((api.l7.ProtoBuf$s) o3).isInitialized();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    i0 = i2;
                case 12:
                    i3 = ((api.l7.ProtoBuf$c) self).Z0();
                    if (i0 >= i3) { block = 16; continue; }
                case 13:
                    o3 = ((api.l7.ProtoBuf$c) self).Y0(i0);
                    i3 = ((api.l7.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 15:
                    i0 = i0 + 1;
                    block = 12; continue;
                case 16:
                    i0 = i2;
                case 17:
                    i3 = ((api.l7.ProtoBuf$c) self).w0();
                    if (i0 >= i3) { block = 21; continue; }
                case 18:
                    o3 = ((api.l7.ProtoBuf$c) self).v0(i0);
                    i3 = ((api.l7.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 20; continue; }
                case 19:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 20:
                    i0 = i0 + 1;
                    block = 17; continue;
                case 21:
                    i0 = i2;
                case 22:
                    i3 = ((api.l7.ProtoBuf$c) self).t0();
                    if (i0 >= i3) { block = 26; continue; }
                case 23:
                    o3 = ((api.l7.ProtoBuf$c) self).s0(i0);
                    i3 = ((api.l7.ProtoBuf$d) o3).isInitialized();
                    if (i3 != 0) { block = 25; continue; }
                case 24:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 25:
                    i0 = i0 + 1;
                    block = 22; continue;
                case 26:
                    i0 = i2;
                case 27:
                    i3 = ((api.l7.ProtoBuf$c) self).H0();
                    if (i0 >= i3) { block = 31; continue; }
                case 28:
                    o3 = ((api.l7.ProtoBuf$c) self).G0(i0);
                    i3 = ((api.l7.ProtoBuf$i) o3).isInitialized();
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 30:
                    i0 = i0 + 1;
                    block = 27; continue;
                case 31:
                    i0 = i2;
                case 32:
                    i3 = ((api.l7.ProtoBuf$c) self).V0();
                    if (i0 >= i3) { block = 36; continue; }
                case 33:
                    o3 = ((api.l7.ProtoBuf$c) self).U0(i0);
                    i3 = ((api.l7.ProtoBuf$n) o3).isInitialized();
                    if (i3 != 0) { block = 35; continue; }
                case 34:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 35:
                    i0 = i0 + 1;
                    block = 32; continue;
                case 36:
                    i0 = i2;
                case 37:
                    i3 = ((api.l7.ProtoBuf$c) self).d1();
                    if (i0 >= i3) { block = 41; continue; }
                case 38:
                    o3 = ((api.l7.ProtoBuf$c) self).c1(i0);
                    i3 = ((api.l7.ProtoBuf$r) o3).isInitialized();
                    if (i3 != 0) { block = 40; continue; }
                case 39:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 40:
                    i0 = i0 + 1;
                    block = 37; continue;
                case 41:
                    i0 = i2;
                case 42:
                    i3 = ((api.l7.ProtoBuf$c) self).C0();
                    if (i0 >= i3) { block = 46; continue; }
                case 43:
                    o3 = ((api.l7.ProtoBuf$c) self).B0(i0);
                    i3 = ((api.l7.ProtoBuf$g) o3).isInitialized();
                    if (i3 != 0) { block = 45; continue; }
                case 44:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 45:
                    i0 = i0 + 1;
                    block = 42; continue;
                case 46:
                    i0 = ((api.l7.ProtoBuf$c) self).p1();
                    if (i0 == 0) { block = 49; continue; }
                case 47:
                    o0 = ((api.l7.ProtoBuf$c) self).K0();
                    i0 = ((api.l7.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 49:
                    i0 = i2;
                case 50:
                    i3 = ((api.l7.ProtoBuf$c) self).P0();
                    if (i0 >= i3) { block = 54; continue; }
                case 51:
                    o3 = ((api.l7.ProtoBuf$c) self).O0(i0);
                    i3 = ((api.l7.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 53; continue; }
                case 52:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 53:
                    i0 = i0 + 1;
                    block = 50; continue;
                case 54:
                    i0 = ((api.l7.ProtoBuf$c) self).r1();
                    if (i0 == 0) { block = 57; continue; }
                case 55:
                    o0 = ((api.l7.ProtoBuf$c) self).i1();
                    i0 = ((api.l7.ProtoBuf$t) o0).isInitialized();
                    if (i0 != 0) { block = 57; continue; }
                case 56:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 57:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).s();
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    ((api.l7.ProtoBuf$c) self).P = i2;
                    return i2;
                case 59:
                    ((api.l7.ProtoBuf$c) self).P = i1;
                    return i1;
            }
        }
    }

    /** j1()Ljava/util/List; */
    public static Object j1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).N;
        return o0;
    }

    /** k1()Ll7/w; */
    public static Object k1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).O;
        return o0;
    }

    /** l1()Z */
    public static int l1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** m1()Z */
    public static int m1(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** n1()Z */
    public static int n1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** o1()Z */
    public static int o1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** p1()Z */
    public static int p1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** q1()Z */
    public static int q1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** r0()I */
    public static int r0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c) self).n;
        return i0;
    }

    /** r1()Z */
    public static int r1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** s0(I)Ll7/d; */
    public static Object s0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).x;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$d.class);
        return oA1;
    }

    /** s1()Z */
    public static int s1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$c) self).k;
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

    /** t0()I */
    public static int t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).x;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** u0()Ljava/util/List; */
    public static Object u0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).x;
        return o0;
    }

    /** v0(I)Ll7/q; */
    public static Object v0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$c) self).u;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$q.class);
        return oA1;
    }

    /** w0()I */
    public static int w0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$c) self).u;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** w1()Ll7/c$b; */
    public static Object w1(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.u1();
        return o0;
    }

    /** x0()Ljava/util/List; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).v;
        return o0;
    }

    /** y0()Ljava/util/List; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$c) self).u;
        return o0;
    }

    /** y1()Ll7/c$b; */
    public static Object y1(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c.v1(self);
        return o0;
    }
}
