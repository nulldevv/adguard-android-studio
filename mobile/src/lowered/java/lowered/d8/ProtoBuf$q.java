package lowered.d8;

/** ProtoBuf.java (d8.q) */
public final class ProtoBuf$q {
    /** Ld8/q; */
    public static Object B;
    /** Lk8/s; */
    public static Object C;
    public int A;
    /** Lk8/d; */
    public Object j;
    public int k;
    /** Ljava/util/List; */
    public Object l;
    public boolean m;
    public int n;
    /** Ld8/q; */
    public Object o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    /** Ld8/q; */
    public Object u;
    public int v;
    /** Ld8/q; */
    public Object w;
    public int x;
    public int y;
    public byte z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$q$a.$allocate();
        ((api.d8.ProtoBuf$a$q$a) o0).$init();
        api.d8.ProtoBuf$q.C = o0;
        o0 = api.d8.ProtoBuf$q.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$q) o0).$init(i1);
        api.d8.ProtoBuf$q.B = o0;
        ((api.d8.ProtoBuf$q) o0).x0();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$q) self).z = i0;
                    ((api.d8.ProtoBuf$q) self).A = i0;
                    ((api.d8.ProtoBuf$q) self).x0();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 != 0) { block = 45; continue; }
                case 2:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).K();
                        i6 = 0;
                        o6 = null;
                        switch (i5) {
                            case 0: block = 4; continue;
                            case 8: block = 35; continue;
                            case 18: block = 32; continue;
                            case 24: block = 31; continue;
                            case 32: block = 30; continue;
                            case 42: block = 25; continue;
                            case 48: block = 24; continue;
                            case 56: block = 23; continue;
                            case 64: block = 22; continue;
                            case 72: block = 21; continue;
                            case 82: block = 16; continue;
                            case 88: block = 15; continue;
                            case 96: block = 14; continue;
                            case 106: block = 9; continue;
                            case 112: block = 8; continue;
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
                        i5 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i5);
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
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 37; continue;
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
                case 8:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 2048;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).x = i5;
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
                case 9:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i7 = 1024;
                        i5 = i5 & i7;
                        if (i5 != i7) { block = 11; continue; }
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
                        o5 = ((api.d8.ProtoBuf$q) self).w;
                        o6 = ((api.d8.ProtoBuf$q) o5).B0();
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
                        o5 = api.d8.ProtoBuf$q.C;
                        o5 = ((api.k8.CodedInputStream) arg1).u(o5, arg2);
                        o5 = bridge.Runtime.cast(o5, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$q) self).w = o5;
                        if (o6 == null) { block = 13; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o6).B(o5);
                        o5 = ((api.d8.ProtoBuf$c$q$c) o6).u();
                        ((api.d8.ProtoBuf$q) self).w = o5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | i7;
                        ((api.d8.ProtoBuf$q) self).k = i5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 128;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).t = i5;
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
                case 15:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 512;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).v = i5;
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
                case 16:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i7 = 256;
                        i5 = i5 & i7;
                        if (i5 != i7) { block = 18; continue; }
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
                        o5 = ((api.d8.ProtoBuf$q) self).u;
                        o6 = ((api.d8.ProtoBuf$q) o5).B0();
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
                        o5 = api.d8.ProtoBuf$q.C;
                        o5 = ((api.k8.CodedInputStream) arg1).u(o5, arg2);
                        o5 = bridge.Runtime.cast(o5, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$q) self).u = o5;
                        if (o6 == null) { block = 20; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o6).B(o5);
                        o5 = ((api.d8.ProtoBuf$c$q$c) o6).u();
                        ((api.d8.ProtoBuf$q) self).u = o5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | i7;
                        ((api.d8.ProtoBuf$q) self).k = i5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 64;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).s = i5;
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
                case 22:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 8;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).p = i5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 32;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).r = i5;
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
                case 24:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 16;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).q = i5;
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
                case 25:
                    try {
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i7 = 4;
                        i5 = i5 & i7;
                        if (i5 != i7) { block = 27; continue; }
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
                        o5 = ((api.d8.ProtoBuf$q) self).o;
                        o6 = ((api.d8.ProtoBuf$q) o5).B0();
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
                        o5 = api.d8.ProtoBuf$q.C;
                        o5 = ((api.k8.CodedInputStream) arg1).u(o5, arg2);
                        o5 = bridge.Runtime.cast(o5, api.d8.ProtoBuf$q.class);
                        ((api.d8.ProtoBuf$q) self).o = o5;
                        if (o6 == null) { block = 29; continue; }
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
                        ((api.d8.ProtoBuf$c$q$c) o6).B(o5);
                        o5 = ((api.d8.ProtoBuf$c$q$c) o6).u();
                        ((api.d8.ProtoBuf$q) self).o = o5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | i7;
                        ((api.d8.ProtoBuf$q) self).k = i5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 2;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).n = i5;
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | i1;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).k();
                        ((api.d8.ProtoBuf$q) self).m = i5;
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
                        i5 = i4 & 1;
                        if (i5 == i1) { block = 34; continue; }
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
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.d8.ProtoBuf$q) self).l = o5;
                        i4 = i1;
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
                        o5 = ((api.d8.ProtoBuf$q) self).l;
                        o6 = api.d8.ProtoBuf$b$q$b.q;
                        o6 = ((api.k8.CodedInputStream) arg1).u(o6, arg2);
                        ((api.java.util.List) o5).add(o6);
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
                        i5 = ((api.d8.ProtoBuf$q) self).k;
                        i5 = i5 | 4096;
                        ((api.d8.ProtoBuf$q) self).k = i5;
                        i5 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$q) self).y = i5;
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
                    block = 1; continue;
                case 37:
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
                case 38:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 39:
                    iA2 = i4 & 1;
                    if (iA2 != i1) { block = 41; continue; }
                case 40:
                    arg2 = ((api.d8.ProtoBuf$q) self).l;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$q) self).l = arg2;
                case 41:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 42:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$q) self).j = arg2;
                    block = 44; continue;
                case 43:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$q) self).j = arg2;
                    throw (Throwable) arg1;
                case 44:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 45:
                    iA1 = i4 & 1;
                    if (iA1 != i1) { block = 47; continue; }
                case 46:
                    arg1 = ((api.d8.ProtoBuf$q) self).l;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$q) self).l = arg1;
                case 47:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 48:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$q) self).j = arg1;
                    block = 50; continue;
                case 49:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$q) self).j = arg2;
                    throw (Throwable) arg1;
                case 50:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$q) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$q) self).z = i0;
        ((api.d8.ProtoBuf$q) self).A = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$q) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$q) self).z = arg1;
        ((api.d8.ProtoBuf$q) self).A = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$q) self).j = oA1;
        return;
    }

    /** A(Ld8/q;)Ljava/util/List; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$q) arg1).l;
        return arg1;
    }

    /** B(Ld8/q;Ljava/util/List;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).l = arg2;
        return arg2;
    }

    /** C(Ld8/q;Z)Z */
    public static int C(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).m = arg2;
        return arg2;
    }

    /** D(Ld8/q;I)I */
    public static int D(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).n = arg2;
        return arg2;
    }

    /** E(Ld8/q;Ld8/q;)Ld8/q; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).o = arg2;
        return arg2;
    }

    /** F(Ld8/q;I)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).p = arg2;
        return arg2;
    }

    /** G(Ld8/q;I)I */
    public static int G(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).q = arg2;
        return arg2;
    }

    /** H(Ld8/q;I)I */
    public static int H(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).r = arg2;
        return arg2;
    }

    /** I(Ld8/q;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).s = arg2;
        return arg2;
    }

    /** J(Ld8/q;I)I */
    public static int J(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).t = arg2;
        return arg2;
    }

    /** K(Ld8/q;Ld8/q;)Ld8/q; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).u = arg2;
        return arg2;
    }

    /** L(Ld8/q;I)I */
    public static int L(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).v = arg2;
        return arg2;
    }

    /** M(Ld8/q;Ld8/q;)Ld8/q; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).w = arg2;
        return arg2;
    }

    /** N(Ld8/q;I)I */
    public static int N(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).x = arg2;
        return arg2;
    }

    /** O(Ld8/q;I)I */
    public static int O(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).y = arg2;
        return arg2;
    }

    /** P(Ld8/q;I)I */
    public static int P(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$q) arg1).k = arg2;
        return arg2;
    }

    /** Q(Ld8/q;)Lk8/d; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$q) arg1).j;
        return arg1;
    }

    /** Y()Ld8/q; */
    public static Object Y() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.B;
        return o0;
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$q) self).l = o0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$q) self).m = i0;
        ((api.d8.ProtoBuf$q) self).n = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$q) self).o = o1;
        ((api.d8.ProtoBuf$q) self).p = i0;
        ((api.d8.ProtoBuf$q) self).q = i0;
        ((api.d8.ProtoBuf$q) self).r = i0;
        ((api.d8.ProtoBuf$q) self).s = i0;
        ((api.d8.ProtoBuf$q) self).t = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$q) self).u = o1;
        ((api.d8.ProtoBuf$q) self).v = i0;
        o1 = api.d8.ProtoBuf$q.Y();
        ((api.d8.ProtoBuf$q) self).w = o1;
        ((api.d8.ProtoBuf$q) self).x = i0;
        ((api.d8.ProtoBuf$q) self).y = i0;
        return;
    }

    /** y0()Ld8/q$c; */
    public static Object y0() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$q$c.s();
        return o0;
    }

    /** z0(Ld8/q;)Ld8/q$c; */
    public static Object z0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.y0();
        arg1 = ((api.d8.ProtoBuf$c$q$c) o0).B(arg1);
        return arg1;
    }

    /** A0()Ld8/q$c; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.y0();
        return o0;
    }

    /** B0()Ld8/q$c; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.z0(self);
        return o0;
    }

    /** R()Ld8/q; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).w;
        return o0;
    }

    /** S()I */
    public static int S(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).x;
        return i0;
    }

    /** T(I)Ld8/q$b; */
    public static Object T(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$q) self).l;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$b$q$b.class);
        return oA1;
    }

    /** U()I */
    public static int U(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$q) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** V()Ljava/util/List; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).l;
        return o0;
    }

    /** W()I */
    public static int W(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).q;
        return i0;
    }

    /** Z()Ld8/q; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.B;
        return o0;
    }

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).Z();
        return o0;
    }

    /** a0()I */
    public static int a0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).y;
        return i0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).B0();
        return o0;
    }

    /** b0()I */
    public static int b0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).n;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).A;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = 4096;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$q) self).y;
                    i0 = api.k8.CodedOutputStream.o(i3, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o1 = ((api.d8.ProtoBuf$q) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    i4 = 2;
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.d8.ProtoBuf$q) self).l;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.k8.MessageLite.class);
                    i1 = api.k8.CodedOutputStream.s(i4, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    i2 = ((api.d8.ProtoBuf$q) self).m;
                    i1 = api.k8.CodedOutputStream.a(i1, i2);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i4;
                    i2 = 4;
                    if (i1 != i4) { block = 11; continue; }
                case 10:
                    i1 = ((api.d8.ProtoBuf$q) self).n;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    o2 = ((api.d8.ProtoBuf$q) self).o;
                    i1 = api.k8.CodedOutputStream.s(i1, o2);
                    i0 = i0 + i1;
                case 13:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i1 = 6;
                    i2 = ((api.d8.ProtoBuf$q) self).q;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 15:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    i1 = 7;
                    i2 = ((api.d8.ProtoBuf$q) self).r;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 17:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    i1 = ((api.d8.ProtoBuf$q) self).p;
                    i1 = api.k8.CodedOutputStream.o(i2, i1);
                    i0 = i0 + i1;
                case 19:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 64;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i1 = 9;
                    i2 = ((api.d8.ProtoBuf$q) self).s;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 21:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i1 = 10;
                    o2 = ((api.d8.ProtoBuf$q) self).u;
                    i1 = api.k8.CodedOutputStream.s(i1, o2);
                    i0 = i0 + i1;
                case 23:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 512;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 25; continue; }
                case 24:
                    i1 = 11;
                    i2 = ((api.d8.ProtoBuf$q) self).v;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 25:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 128;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 27; continue; }
                case 26:
                    i1 = 12;
                    i2 = ((api.d8.ProtoBuf$q) self).t;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 27:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 1024;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 29; continue; }
                case 28:
                    i1 = 13;
                    o2 = ((api.d8.ProtoBuf$q) self).w;
                    i1 = api.k8.CodedOutputStream.s(i1, o2);
                    i0 = i0 + i1;
                case 29:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 2048;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 31; continue; }
                case 30:
                    i1 = 14;
                    i2 = ((api.d8.ProtoBuf$q) self).x;
                    i1 = api.k8.CodedOutputStream.o(i1, i2);
                    i0 = i0 + i1;
                case 31:
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$q) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$q) self).A = i0;
                    return i0;
            }
        }
    }

    /** c0()Ld8/q; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).o;
        return o0;
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).A0();
        return o0;
    }

    /** d0()I */
    public static int d0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).p;
        return i0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$q.C;
        return o0;
    }

    /** e0()Z */
    public static int e0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).m;
        return i0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$q) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 4096;
                    i1 = i1 & i2;
                    i3 = 1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$q) self).y;
                    ((api.k8.CodedOutputStream) arg1).a0(i3, i1);
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.d8.ProtoBuf$q) self).l;
                    i2 = ((api.java.util.List) o2).size();
                    i4 = 2;
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.d8.ProtoBuf$q) self).l;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.k8.MessageLite.class);
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    i1 = 3;
                    i2 = ((api.d8.ProtoBuf$q) self).m;
                    ((api.k8.CodedOutputStream) arg1).L(i1, i2);
                case 7:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i4;
                    i2 = 4;
                    if (i1 != i4) { block = 9; continue; }
                case 8:
                    i1 = ((api.d8.ProtoBuf$q) self).n;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 9:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    i1 = 5;
                    o2 = ((api.d8.ProtoBuf$q) self).o;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o2);
                case 11:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i1 = 6;
                    i2 = ((api.d8.ProtoBuf$q) self).q;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 13:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 32;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i1 = 7;
                    i2 = ((api.d8.ProtoBuf$q) self).r;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 15:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 8;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    i1 = ((api.d8.ProtoBuf$q) self).p;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 17:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 64;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    i1 = 9;
                    i2 = ((api.d8.ProtoBuf$q) self).s;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 19:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 256;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i1 = 10;
                    o2 = ((api.d8.ProtoBuf$q) self).u;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o2);
                case 21:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 512;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i1 = 11;
                    i2 = ((api.d8.ProtoBuf$q) self).v;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 23:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 128;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 25; continue; }
                case 24:
                    i1 = 12;
                    i2 = ((api.d8.ProtoBuf$q) self).t;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 25:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 1024;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 27; continue; }
                case 26:
                    i1 = 13;
                    o2 = ((api.d8.ProtoBuf$q) self).w;
                    ((api.k8.CodedOutputStream) arg1).d0(i1, o2);
                case 27:
                    i1 = ((api.d8.ProtoBuf$q) self).k;
                    i2 = 2048;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 29; continue; }
                case 28:
                    i1 = 14;
                    i2 = ((api.d8.ProtoBuf$q) self).x;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i2);
                case 29:
                    i1 = 200;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$q) self).j;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f0()Ld8/q; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$q) self).u;
        return o0;
    }

    /** g0()I */
    public static int g0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).v;
        return i0;
    }

    /** h0()I */
    public static int h0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).t;
        return i0;
    }

    /** i0()I */
    public static int i0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).r;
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
                    i0 = ((api.d8.ProtoBuf$q) self).z;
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
                    i0 = i2;
                case 5:
                    i3 = ((api.d8.ProtoBuf$q) self).U();
                    if (i0 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.d8.ProtoBuf$q) self).T(i0);
                    i3 = ((api.d8.ProtoBuf$b$q$b) o3).isInitialized();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    ((api.d8.ProtoBuf$q) self).z = i2;
                    return i2;
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    i0 = ((api.d8.ProtoBuf$q) self).p0();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.d8.ProtoBuf$q) self).c0();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.d8.ProtoBuf$q) self).z = i2;
                    return i2;
                case 12:
                    i0 = ((api.d8.ProtoBuf$q) self).s0();
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.d8.ProtoBuf$q) self).f0();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    ((api.d8.ProtoBuf$q) self).z = i2;
                    return i2;
                case 15:
                    i0 = ((api.d8.ProtoBuf$q) self).k0();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.d8.ProtoBuf$q) self).R();
                    i0 = ((api.d8.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    ((api.d8.ProtoBuf$q) self).z = i2;
                    return i2;
                case 18:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    ((api.d8.ProtoBuf$q) self).z = i2;
                    return i2;
                case 20:
                    ((api.d8.ProtoBuf$q) self).z = i1;
                    return i1;
            }
        }
    }

    /** j0()I */
    public static int j0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$q) self).s;
        return i0;
    }

    /** k0()Z */
    public static int k0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = 1024;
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

    /** l0()Z */
    public static int l0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = 2048;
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

    /** m0()Z */
    public static int m0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** n0()Z */
    public static int n0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
                    i1 = 4096;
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

    /** o0()Z */
    public static int o0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** p0()Z */
    public static int p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** q0()Z */
    public static int q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** r0()Z */
    public static int r0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** v0()Z */
    public static int v0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) self).k;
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
}
