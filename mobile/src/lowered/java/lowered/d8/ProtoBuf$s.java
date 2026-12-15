package lowered.d8;

/** ProtoBuf.java (d8.s) */
public final class ProtoBuf$s {
    /** Ld8/s; */
    public static Object u;
    /** Lk8/s; */
    public static Object v;
    /** Lk8/d; */
    public Object j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    /** Ld8/s$c; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;
    public int r;
    public byte s;
    public int t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$s$a.$allocate();
        ((api.d8.ProtoBuf$a$s$a) o0).$init();
        api.d8.ProtoBuf$s.v = o0;
        o0 = api.d8.ProtoBuf$s.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$s) o0).$init(i1);
        api.d8.ProtoBuf$s.u = o0;
        ((api.d8.ProtoBuf$s) o0).Z();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$s) self).r = i0;
                    ((api.d8.ProtoBuf$s) self).s = i0;
                    ((api.d8.ProtoBuf$s) self).t = i0;
                    ((api.d8.ProtoBuf$s) self).Z();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 16;
                    i6 = 32;
                    if (i3 != 0) { block = 44; continue; }
                case 2:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).K();
                        if (i7 == 0) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        i8 = 8;
                        if (i7 == i8) { block = 32; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        if (i7 == i5) { block = 31; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        i9 = 24;
                        if (i7 == i9) { block = 30; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        if (i7 == i6) { block = 27; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        i8 = 42;
                        if (i7 == i8) { block = 24; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i8 = 48;
                        if (i7 == i8) { block = 21; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i8 = 50;
                        if (i7 == i8) { block = 15; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i7);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 36; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 34; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        arg1 = caughtError;
                        block = 35; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).A();
                        i7 = ((api.k8.CodedInputStream) arg1).j(i7);
                        i8 = i4 & 32;
                        if (i8 == i6) { block = 18; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 18; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.d8.ProtoBuf$s) self).q = o8;
                        i4 = i4 | 32;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o8 = ((api.d8.ProtoBuf$s) self).q;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        o9 = api.java.lang.Integer.valueOf(i9);
                        ((api.java.util.List) o8).add(o9);
                        block = 18; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        ((api.k8.CodedInputStream) arg1).i(i7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        i7 = i4 & 32;
                        if (i7 == i6) { block = 23; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.d8.ProtoBuf$s) self).q = o7;
                        i4 = i4 | 32;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        o7 = ((api.d8.ProtoBuf$s) self).q;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        o8 = api.java.lang.Integer.valueOf(i8);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        i7 = i4 & 16;
                        if (i7 == i5) { block = 26; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.d8.ProtoBuf$s) self).p = o7;
                        i4 = i4 | 16;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        o7 = ((api.d8.ProtoBuf$s) self).p;
                        o8 = api.d8.ProtoBuf$q.C;
                        o8 = ((api.k8.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        i9 = ((api.k8.CodedInputStream) arg1).n();
                        o10 = api.d8.ProtoBuf$c$s$c.valueOf(i9);
                        if (o10 != null) { block = 29; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        ((api.k8.CodedOutputStream) o2).o0(i7);
                        ((api.k8.CodedOutputStream) o2).o0(i9);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i7 = ((api.d8.ProtoBuf$s) self).k;
                        i7 = i7 | i8;
                        ((api.d8.ProtoBuf$s) self).k = i7;
                        ((api.d8.ProtoBuf$s) self).o = o10;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        i7 = ((api.d8.ProtoBuf$s) self).k;
                        i7 = i7 | 4;
                        ((api.d8.ProtoBuf$s) self).k = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).k();
                        ((api.d8.ProtoBuf$s) self).n = i7;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        i7 = ((api.d8.ProtoBuf$s) self).k;
                        i7 = i7 | 2;
                        ((api.d8.ProtoBuf$s) self).k = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$s) self).m = i7;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        i7 = ((api.d8.ProtoBuf$s) self).k;
                        i7 = i7 | i1;
                        ((api.d8.ProtoBuf$s) self).k = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$s) self).l = i7;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    block = 1; continue;
                case 34:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    iA2 = i4 & 16;
                    if (iA2 != i5) { block = 38; continue; }
                case 37:
                    arg2 = ((api.d8.ProtoBuf$s) self).p;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$s) self).p = arg2;
                case 38:
                    iA2 = i4 & 32;
                    if (iA2 != i6) { block = 40; continue; }
                case 39:
                    arg2 = ((api.d8.ProtoBuf$s) self).q;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$s) self).q = arg2;
                case 40:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 41:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$s) self).j = arg2;
                    block = 43; continue;
                case 42:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$s) self).j = arg2;
                    throw (Throwable) arg1;
                case 43:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 44:
                    iA1 = i4 & 16;
                    if (iA1 != i5) { block = 46; continue; }
                case 45:
                    arg1 = ((api.d8.ProtoBuf$s) self).p;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$s) self).p = arg1;
                case 46:
                    iA1 = i4 & 32;
                    if (iA1 != i6) { block = 48; continue; }
                case 47:
                    arg1 = ((api.d8.ProtoBuf$s) self).q;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$s) self).q = arg1;
                case 48:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 49:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$s) self).j = arg1;
                    block = 51; continue;
                case 50:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$s) self).j = arg2;
                    throw (Throwable) arg1;
                case 51:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$s) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$s) self).r = i0;
        ((api.d8.ProtoBuf$s) self).s = i0;
        ((api.d8.ProtoBuf$s) self).t = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$s) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$s) self).r = arg1;
        ((api.d8.ProtoBuf$s) self).s = arg1;
        ((api.d8.ProtoBuf$s) self).t = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$s) self).j = oA1;
        return;
    }

    /** A(Ld8/s;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).l = arg2;
        return arg2;
    }

    /** B(Ld8/s;I)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).m = arg2;
        return arg2;
    }

    /** C(Ld8/s;Z)Z */
    public static int C(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).n = arg2;
        return arg2;
    }

    /** D(Ld8/s;Ld8/s$c;)Ld8/s$c; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).o = arg2;
        return arg2;
    }

    /** E(Ld8/s;)Ljava/util/List; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$s) arg1).p;
        return arg1;
    }

    /** F(Ld8/s;Ljava/util/List;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).p = arg2;
        return arg2;
    }

    /** G(Ld8/s;)Ljava/util/List; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$s) arg1).q;
        return arg1;
    }

    /** H(Ld8/s;Ljava/util/List;)Ljava/util/List; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).q = arg2;
        return arg2;
    }

    /** I(Ld8/s;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$s) arg1).k = arg2;
        return arg2;
    }

    /** J(Ld8/s;)Lk8/d; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$s) arg1).j;
        return arg1;
    }

    /** K()Ld8/s; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.u;
        return o0;
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$s) self).l = i0;
        ((api.d8.ProtoBuf$s) self).m = i0;
        ((api.d8.ProtoBuf$s) self).n = i0;
        o0 = api.d8.ProtoBuf$c$s$c.INV;
        ((api.d8.ProtoBuf$s) self).o = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$s) self).p = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$s) self).q = o0;
        return;
    }

    /** a0()Ld8/s$b; */
    public static Object a0() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$s$b.s();
        return o0;
    }

    /** b0(Ld8/s;)Ld8/s$b; */
    public static Object b0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.a0();
        arg1 = ((api.d8.ProtoBuf$b$s$b) o0).A(arg1);
        return arg1;
    }

    /** L()Ld8/s; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.u;
        return o0;
    }

    /** M()I */
    public static int M(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$s) self).l;
        return i0;
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$s) self).m;
        return i0;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$s) self).n;
        return i0;
    }

    /** P(I)Ld8/q; */
    public static Object P(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$s) self).p;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$q.class);
        return oA1;
    }

    /** Q()I */
    public static int Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$s) self).p;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** R()Ljava/util/List; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).q;
        return o0;
    }

    /** S()Ljava/util/List; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).p;
        return o0;
    }

    /** T()Ld8/s$c; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).o;
        return o0;
    }

    /** U()Z */
    public static int U(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).k;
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

    /** V()Z */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).k;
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

    /** W()Z */
    public static int W(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).k;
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

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).k;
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

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).L();
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).d0();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).t;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$s) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$s) self).l;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    i1 = ((api.d8.ProtoBuf$s) self).m;
                    i1 = api.k8.CodedOutputStream.o(i3, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i3 = 4;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    i4 = ((api.d8.ProtoBuf$s) self).n;
                    i1 = api.k8.CodedOutputStream.a(i1, i4);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i4 = 8;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 11; continue; }
                case 10:
                    o1 = ((api.d8.ProtoBuf$s) self).o;
                    i1 = ((api.d8.ProtoBuf$c$s$c) o1).getNumber();
                    i1 = api.k8.CodedOutputStream.h(i3, i1);
                    i0 = i0 + i1;
                case 11:
                    i1 = i2;
                case 12:
                    o3 = ((api.d8.ProtoBuf$s) self).p;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 14; continue; }
                case 13:
                    o3 = ((api.d8.ProtoBuf$s) self).p;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 5;
                    i3 = api.k8.CodedOutputStream.s(i4, o3);
                    i0 = i0 + i3;
                    i1 = i1 + 1;
                    block = 12; continue;
                case 14:
                    i1 = i2;
                case 15:
                    o3 = ((api.d8.ProtoBuf$s) self).q;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 17; continue; }
                case 16:
                    o3 = ((api.d8.ProtoBuf$s) self).q;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.k8.CodedOutputStream.p(i3);
                    i1 = i1 + i3;
                    i2 = i2 + 1;
                    block = 15; continue;
                case 17:
                    i0 = i0 + i1;
                    o2 = ((api.d8.ProtoBuf$s) self).R();
                    i2 = ((api.java.util.List) o2).isEmpty();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    i0 = i0 + 1;
                    i2 = api.k8.CodedOutputStream.p(i1);
                    i0 = i0 + i2;
                case 19:
                    ((api.d8.ProtoBuf$s) self).r = i1;
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$s) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$s) self).t = i0;
                    return i0;
            }
        }
    }

    /** c0()Ld8/s$b; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.a0();
        return o0;
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$s) self).c0();
        return o0;
    }

    /** d0()Ld8/s$b; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.b0(self);
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$s.v;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$s) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$s) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.d8.ProtoBuf$s) self).m;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 4:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    i3 = ((api.d8.ProtoBuf$s) self).n;
                    ((api.k8.CodedOutputStream) arg1).L(i1, i3);
                case 6:
                    i1 = ((api.d8.ProtoBuf$s) self).k;
                    i3 = 8;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 8; continue; }
                case 7:
                    o1 = ((api.d8.ProtoBuf$s) self).o;
                    i1 = ((api.d8.ProtoBuf$c$s$c) o1).getNumber();
                    ((api.k8.CodedOutputStream) arg1).S(i2, i1);
                case 8:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 9:
                    o3 = ((api.d8.ProtoBuf$s) self).p;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 11; continue; }
                case 10:
                    o3 = ((api.d8.ProtoBuf$s) self).p;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 5;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    o2 = ((api.d8.ProtoBuf$s) self).R();
                    i2 = ((api.java.util.List) o2).size();
                    if (i2 <= 0) { block = 13; continue; }
                case 12:
                    i2 = 50;
                    ((api.k8.CodedOutputStream) arg1).o0(i2);
                    i2 = ((api.d8.ProtoBuf$s) self).r;
                    ((api.k8.CodedOutputStream) arg1).o0(i2);
                case 13:
                    o2 = ((api.d8.ProtoBuf$s) self).q;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 15; continue; }
                case 14:
                    o2 = ((api.d8.ProtoBuf$s) self).q;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.k8.CodedOutputStream) arg1).b0(i2);
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    i1 = 1000;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$s) self).j;
                    ((api.k8.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$s) self).s;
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
                    i0 = ((api.d8.ProtoBuf$s) self).U();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$s) self).s = i2;
                    return i2;
                case 6:
                    i0 = ((api.d8.ProtoBuf$s) self).V();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.d8.ProtoBuf$s) self).s = i2;
                    return i2;
                case 8:
                    i0 = i2;
                case 9:
                    i3 = ((api.d8.ProtoBuf$s) self).Q();
                    if (i0 >= i3) { block = 13; continue; }
                case 10:
                    o3 = ((api.d8.ProtoBuf$s) self).P(i0);
                    i3 = ((api.d8.ProtoBuf$q) o3).isInitialized();
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    ((api.d8.ProtoBuf$s) self).s = i2;
                    return i2;
                case 12:
                    i0 = i0 + 1;
                    block = 9; continue;
                case 13:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    ((api.d8.ProtoBuf$s) self).s = i2;
                    return i2;
                case 15:
                    ((api.d8.ProtoBuf$s) self).s = i1;
                    return i1;
            }
        }
    }
}
