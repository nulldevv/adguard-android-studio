package lowered.d8;

/** ProtoBuf.java (d8.r) */
public final class ProtoBuf$r {
    /** Ld8/r; */
    public static Object w;
    /** Lk8/s; */
    public static Object x;
    /** Lk8/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    /** Ljava/util/List; */
    public Object n;
    /** Ld8/q; */
    public Object o;
    public int p;
    /** Ld8/q; */
    public Object q;
    public int r;
    /** Ljava/util/List; */
    public Object s;
    /** Ljava/util/List; */
    public Object t;
    public byte u;
    public int v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$r$a.$allocate();
        ((api.d8.ProtoBuf$a$r$a) o0).$init();
        api.d8.ProtoBuf$r.x = o0;
        o0 = api.d8.ProtoBuf$r.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$r) o0).$init(i1);
        api.d8.ProtoBuf$r.w = o0;
        ((api.d8.ProtoBuf$r) o0).k0();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$r) self).u = i0;
                    ((api.d8.ProtoBuf$r) self).v = i0;
                    ((api.d8.ProtoBuf$r) self).k0();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 128;
                    i6 = 4;
                    i7 = 256;
                    if (i3 != 0) { block = 50; continue; }
                case 2:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).K();
                        i9 = 0;
                        o9 = null;
                        switch (i8) {
                            case 0: block = 4; continue;
                            case 8: block = 36; continue;
                            case 16: block = 35; continue;
                            case 26: block = 32; continue;
                            case 34: block = 27; continue;
                            case 40: block = 26; continue;
                            case 50: block = 21; continue;
                            case 56: block = 20; continue;
                            case 66: block = 17; continue;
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
                        i5 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i8);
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
                        block = 40; continue;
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
                        block = 38; continue;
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
                        block = 39; continue;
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
                        i8 = ((api.k8.CodedInputStream) arg1).A();
                        i8 = ((api.k8.CodedInputStream) arg1).j(i8);
                        i9 = i4 & 256;
                        if (i9 == i7) { block = 11; continue; }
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
                        i9 = ((api.k8.CodedInputStream) arg1).e();
                        if (i9 <= 0) { block = 11; continue; }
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
                        o9 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o9).$init();
                        ((api.d8.ProtoBuf$r) self).t = o9;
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
                case 11:
                    try {
                        i9 = ((api.k8.CodedInputStream) arg1).e();
                        if (i9 <= 0) { block = 13; continue; }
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
                        o9 = ((api.d8.ProtoBuf$r) self).t;
                        i10 = ((api.k8.CodedInputStream) arg1).s();
                        o10 = api.java.lang.Integer.valueOf(i10);
                        ((api.java.util.List) o9).add(o10);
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
                        ((api.k8.CodedInputStream) arg1).i(i8);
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
                        i8 = i4 & 256;
                        if (i8 == i7) { block = 16; continue; }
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
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.d8.ProtoBuf$r) self).t = o8;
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
                case 16:
                    try {
                        o8 = ((api.d8.ProtoBuf$r) self).t;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        o9 = api.java.lang.Integer.valueOf(i9);
                        ((api.java.util.List) o8).add(o9);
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
                        i8 = i4 & 128;
                        if (i8 == i5) { block = 19; continue; }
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
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.d8.ProtoBuf$r) self).s = o8;
                        i4 = i4 | 128;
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
                        o8 = ((api.d8.ProtoBuf$r) self).s;
                        o9 = api.d8.ProtoBuf$b.p;
                        o9 = ((api.k8.CodedInputStream) arg1).u(o9, arg2);
                        ((api.java.util.List) o8).add(o9);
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
                case 20:
                    try {
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | 32;
                        ((api.d8.ProtoBuf$r) self).k = i8;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$r) self).r = i8;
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
                case 21:
                    try {
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i10 = 16;
                        i8 = i8 & i10;
                        if (i8 != i10) { block = 23; continue; }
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
                        o8 = ((api.d8.ProtoBuf$r) self).q;
                        o9 = ((api.d8.ProtoBuf$q) o8).B0();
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
                        o8 = api.d8.ProtoBuf$q.C;
                        o8 = ((api.k8.CodedInputStream) arg1).u(o8, arg2);
                        o8 = bridge.Runtime.cast(o8, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$r) self).q = o8;
                        if (o9 == null) { block = 25; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o9).B(o8);
                        o8 = ((api.d8.ProtoBuf$c$q$c) o9).u();
                        ((api.d8.ProtoBuf$r) self).q = o8;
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
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | i10;
                        ((api.d8.ProtoBuf$r) self).k = i8;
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
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | 8;
                        ((api.d8.ProtoBuf$r) self).k = i8;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$r) self).p = i8;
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
                case 27:
                    try {
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 & i6;
                        if (i8 != i6) { block = 29; continue; }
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
                        o8 = ((api.d8.ProtoBuf$r) self).o;
                        o9 = ((api.d8.ProtoBuf$q) o8).B0();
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
                        o8 = api.d8.ProtoBuf$q.C;
                        o8 = ((api.k8.CodedInputStream) arg1).u(o8, arg2);
                        o8 = bridge.Runtime.cast(o8, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$r) self).o = o8;
                        if (o9 == null) { block = 31; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o9).B(o8);
                        o8 = ((api.d8.ProtoBuf$c$q$c) o9).u();
                        ((api.d8.ProtoBuf$r) self).o = o8;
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
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | i6;
                        ((api.d8.ProtoBuf$r) self).k = i8;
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
                        i8 = i4 & 4;
                        if (i8 == i6) { block = 34; continue; }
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
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.d8.ProtoBuf$r) self).n = o8;
                        i4 = i4 | 4;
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
                        o8 = ((api.d8.ProtoBuf$r) self).n;
                        o9 = api.d8.ProtoBuf$s.v;
                        o9 = ((api.k8.CodedInputStream) arg1).u(o9, arg2);
                        ((api.java.util.List) o8).add(o9);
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
                case 35:
                    try {
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | 2;
                        ((api.d8.ProtoBuf$r) self).k = i8;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$r) self).m = i8;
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
                case 36:
                    try {
                        i8 = ((api.d8.ProtoBuf$r) self).k;
                        i8 = i8 | i1;
                        ((api.d8.ProtoBuf$r) self).k = i8;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$r) self).l = i8;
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
                    block = 1; continue;
                case 38:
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
                case 39:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 40:
                    iA2 = i4 & 4;
                    if (iA2 != i6) { block = 42; continue; }
                case 41:
                    arg2 = ((api.d8.ProtoBuf$r) self).n;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$r) self).n = arg2;
                case 42:
                    iA2 = i4 & 128;
                    if (iA2 != i5) { block = 44; continue; }
                case 43:
                    arg2 = ((api.d8.ProtoBuf$r) self).s;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$r) self).s = arg2;
                case 44:
                    iA2 = i4 & 256;
                    if (iA2 != i7) { block = 46; continue; }
                case 45:
                    arg2 = ((api.d8.ProtoBuf$r) self).t;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$r) self).t = arg2;
                case 46:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 47; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 47:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$r) self).j = arg2;
                    block = 49; continue;
                case 48:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$r) self).j = arg2;
                    throw (Throwable) arg1;
                case 49:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 50:
                    iA1 = i4 & 4;
                    if (iA1 != i6) { block = 52; continue; }
                case 51:
                    arg1 = ((api.d8.ProtoBuf$r) self).n;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$r) self).n = arg1;
                case 52:
                    iA1 = i4 & 128;
                    if (iA1 != i5) { block = 54; continue; }
                case 53:
                    arg1 = ((api.d8.ProtoBuf$r) self).s;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$r) self).s = arg1;
                case 54:
                    iA1 = i4 & 256;
                    if (iA1 != i7) { block = 56; continue; }
                case 55:
                    arg1 = ((api.d8.ProtoBuf$r) self).t;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$r) self).t = arg1;
                case 56:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 57; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 58; continue;
                    }
                case 57:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$r) self).j = arg1;
                    block = 59; continue;
                case 58:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$r) self).j = arg2;
                    throw (Throwable) arg1;
                case 59:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$r) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$r) self).u = i0;
        ((api.d8.ProtoBuf$r) self).v = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$r) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$r) self).u = arg1;
        ((api.d8.ProtoBuf$r) self).v = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$r) self).j = oA1;
        return;
    }

    /** A(Ld8/r;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).l = arg2;
        return arg2;
    }

    /** B(Ld8/r;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).m = arg2;
        return arg2;
    }

    /** C(Ld8/r;)Ljava/util/List; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$r) arg1).n;
        return arg1;
    }

    /** D(Ld8/r;Ljava/util/List;)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).n = arg2;
        return arg2;
    }

    /** E(Ld8/r;Ld8/q;)Ld8/q; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).o = arg2;
        return arg2;
    }

    /** F(Ld8/r;I)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).p = arg2;
        return arg2;
    }

    /** G(Ld8/r;Ld8/q;)Ld8/q; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).q = arg2;
        return arg2;
    }

    /** H(Ld8/r;I)I */
    public static int H(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).r = arg2;
        return arg2;
    }

    /** I(Ld8/r;)Ljava/util/List; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$r) arg1).s;
        return arg1;
    }

    /** J(Ld8/r;Ljava/util/List;)Ljava/util/List; */
    public static Object J(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).s = arg2;
        return arg2;
    }

    /** K(Ld8/r;)Ljava/util/List; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$r) arg1).t;
        return arg1;
    }

    /** L(Ld8/r;Ljava/util/List;)Ljava/util/List; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).t = arg2;
        return arg2;
    }

    /** M(Ld8/r;I)I */
    public static int M(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$r) arg1).k = arg2;
        return arg2;
    }

    /** N(Ld8/r;)Lk8/d; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$r) arg1).j;
        return arg1;
    }

    /** R()Ld8/r; */
    public static Object R() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.w;
        return o0;
    }

    /** k0()V */
    public static void k0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 6;
        ((api.d8.ProtoBuf$r) self).l = i0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$r) self).m = i0;
        o1 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$r) self).n = o1;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$r) self).o = o1;
        ((api.d8.ProtoBuf$r) self).p = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$r) self).q = o1;
        ((api.d8.ProtoBuf$r) self).r = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$r) self).s = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$r) self).t = o0;
        return;
    }

    /** l0()Ld8/r$b; */
    public static Object l0() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$r$b.s();
        return o0;
    }

    /** m0(Ld8/r;)Ld8/r$b; */
    public static Object m0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.l0();
        arg1 = ((api.d8.ProtoBuf$b$r$b) o0).C(arg1);
        return arg1;
    }

    /** o0(Ljava/io/InputStream;Lk8/g;)Ld8/r; */
    public static Object o0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.x;
        arg1 = ((api.k8.Parser) o0).b(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$r.class);
        return arg1;
    }

    /** O(I)Ld8/b; */
    public static Object O(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$r) self).s;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$b.class);
        return oA1;
    }

    /** P()I */
    public static int P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$r) self).s;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** Q()Ljava/util/List; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).s;
        return o0;
    }

    /** S()Ld8/r; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.w;
        return o0;
    }

    /** T()Ld8/q; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).q;
        return o0;
    }

    /** U()I */
    public static int U(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$r) self).r;
        return i0;
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$r) self).l;
        return i0;
    }

    /** W()I */
    public static int W(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$r) self).m;
        return i0;
    }

    /** Y(I)Ld8/s; */
    public static Object Y(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$r) self).n;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$s.class);
        return oA1;
    }

    /** Z()I */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$r) self).n;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).S();
        return o0;
    }

    /** a0()Ljava/util/List; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).n;
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).p0();
        return o0;
    }

    /** b0()Ld8/q; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).o;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).v;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$r) self).l;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    i1 = ((api.d8.ProtoBuf$r) self).m;
                    i1 = api.k8.CodedOutputStream.o(i3, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = i2;
                case 8:
                    o4 = ((api.d8.ProtoBuf$r) self).n;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 10; continue; }
                case 9:
                    o4 = ((api.d8.ProtoBuf$r) self).n;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.k8.MessageLite.class);
                    i5 = 3;
                    i4 = api.k8.CodedOutputStream.s(i5, o4);
                    i0 = i0 + i4;
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i4 = 4;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 12; continue; }
                case 11:
                    o1 = ((api.d8.ProtoBuf$r) self).o;
                    i1 = api.k8.CodedOutputStream.s(i4, o1);
                    i0 = i0 + i1;
                case 12:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i4 = 8;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 14; continue; }
                case 13:
                    i1 = 5;
                    i5 = ((api.d8.ProtoBuf$r) self).p;
                    i1 = api.k8.CodedOutputStream.o(i1, i5);
                    i0 = i0 + i1;
                case 14:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i5 = 16;
                    i1 = i1 & i5;
                    if (i1 != i5) { block = 16; continue; }
                case 15:
                    i1 = 6;
                    o5 = ((api.d8.ProtoBuf$r) self).q;
                    i1 = api.k8.CodedOutputStream.s(i1, o5);
                    i0 = i0 + i1;
                case 16:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i5 = 32;
                    i1 = i1 & i5;
                    if (i1 != i5) { block = 18; continue; }
                case 17:
                    i1 = 7;
                    i5 = ((api.d8.ProtoBuf$r) self).r;
                    i1 = api.k8.CodedOutputStream.o(i1, i5);
                    i0 = i0 + i1;
                case 18:
                    i1 = i2;
                case 19:
                    o5 = ((api.d8.ProtoBuf$r) self).s;
                    i5 = ((api.java.util.List) o5).size();
                    if (i1 >= i5) { block = 21; continue; }
                case 20:
                    o5 = ((api.d8.ProtoBuf$r) self).s;
                    o5 = ((api.java.util.List) o5).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.k8.MessageLite.class);
                    i5 = api.k8.CodedOutputStream.s(i4, o5);
                    i0 = i0 + i5;
                    i1 = i1 + 1;
                    block = 19; continue;
                case 21:
                    i1 = i2;
                case 22:
                    o4 = ((api.d8.ProtoBuf$r) self).t;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 24; continue; }
                case 23:
                    o4 = ((api.d8.ProtoBuf$r) self).t;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.k8.CodedOutputStream.p(i4);
                    i1 = i1 + i4;
                    i2 = i2 + 1;
                    block = 22; continue;
                case 24:
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$r) self).d0();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 * i3;
                    i0 = i0 + i1;
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$r) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$r) self).v = i0;
                    return i0;
            }
        }
    }

    /** c0()I */
    public static int c0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$r) self).p;
        return i0;
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).n0();
        return o0;
    }

    /** d0()Ljava/util/List; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$r) self).t;
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.x;
        return o0;
    }

    /** e0()Z */
    public static int e0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$r) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$r) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    i1 = ((api.d8.ProtoBuf$r) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.d8.ProtoBuf$r) self).m;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 4:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 5:
                    o3 = ((api.d8.ProtoBuf$r) self).n;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 7; continue; }
                case 6:
                    o3 = ((api.d8.ProtoBuf$r) self).n;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 3;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    i2 = ((api.d8.ProtoBuf$r) self).k;
                    i3 = 4;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    o2 = ((api.d8.ProtoBuf$r) self).o;
                    ((api.k8.CodedOutputStream) arg1).d0(i3, o2);
                case 9:
                    i2 = ((api.d8.ProtoBuf$r) self).k;
                    i3 = 8;
                    i2 = i2 & i3;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i2 = 5;
                    i4 = ((api.d8.ProtoBuf$r) self).p;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i4);
                case 11:
                    i2 = ((api.d8.ProtoBuf$r) self).k;
                    i4 = 16;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 13; continue; }
                case 12:
                    i2 = 6;
                    o4 = ((api.d8.ProtoBuf$r) self).q;
                    ((api.k8.CodedOutputStream) arg1).d0(i2, o4);
                case 13:
                    i2 = ((api.d8.ProtoBuf$r) self).k;
                    i4 = 32;
                    i2 = i2 & i4;
                    if (i2 != i4) { block = 15; continue; }
                case 14:
                    i2 = 7;
                    i4 = ((api.d8.ProtoBuf$r) self).r;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i4);
                case 15:
                    i2 = i1;
                case 16:
                    o4 = ((api.d8.ProtoBuf$r) self).s;
                    i4 = ((api.java.util.List) o4).size();
                    if (i2 >= i4) { block = 18; continue; }
                case 17:
                    o4 = ((api.d8.ProtoBuf$r) self).s;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.k8.MessageLite.class);
                    ((api.k8.CodedOutputStream) arg1).d0(i3, o4);
                    i2 = i2 + 1;
                    block = 16; continue;
                case 18:
                    o2 = ((api.d8.ProtoBuf$r) self).t;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 20; continue; }
                case 19:
                    o2 = ((api.d8.ProtoBuf$r) self).t;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i3 = 31;
                    ((api.k8.CodedOutputStream) arg1).a0(i3, i2);
                    i1 = i1 + 1;
                    block = 18; continue;
                case 20:
                    i1 = 200;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$r) self).j;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** g0()Z */
    public static int g0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** h0()Z */
    public static int h0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** i0()Z */
    public static int i0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).u;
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
                    i0 = ((api.d8.ProtoBuf$r) self).h0();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.d8.ProtoBuf$r) self).Z();
                    if (i0 >= i3) { block = 11; continue; }
                case 8:
                    o3 = ((api.d8.ProtoBuf$r) self).Y(i0);
                    i3 = ((api.d8.ProtoBuf$s) o3).isInitialized();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    i0 = ((api.d8.ProtoBuf$r) self).i0();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.d8.ProtoBuf$r) self).b0();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 14:
                    i0 = ((api.d8.ProtoBuf$r) self).e0();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.d8.ProtoBuf$r) self).T();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 17:
                    i0 = i2;
                case 18:
                    i3 = ((api.d8.ProtoBuf$r) self).P();
                    if (i0 >= i3) { block = 22; continue; }
                case 19:
                    o3 = ((api.d8.ProtoBuf$r) self).O(i0);
                    i3 = ((api.d8.ProtoBuf$b) o3).isInitialized();
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 21:
                    i0 = i0 + 1;
                    block = 18; continue;
                case 22:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    ((api.d8.ProtoBuf$r) self).u = i2;
                    return i2;
                case 24:
                    ((api.d8.ProtoBuf$r) self).u = i1;
                    return i1;
            }
        }
    }

    /** j0()Z */
    public static int j0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$r) self).k;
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

    /** n0()Ld8/r$b; */
    public static Object n0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.l0();
        return o0;
    }

    /** p0()Ld8/r$b; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$r.m0(self);
        return o0;
    }
}
