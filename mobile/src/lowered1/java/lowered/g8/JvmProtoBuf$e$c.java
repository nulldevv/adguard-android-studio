package lowered.g8;

/** JvmProtoBuf.java (g8.a$e$c) */
public final class JvmProtoBuf$e$c {
    /** Lg8/a$e$c; */
    public static Object u;
    /** Lk8/s; */
    public static Object v;
    /** Lk8/d; */
    public Object i;
    public int j;
    public int k;
    public int l;
    /** Ljava/lang/Object; */
    public Object m;
    /** Lg8/a$e$c$c; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    public int p;
    /** Ljava/util/List; */
    public Object q;
    public int r;
    public byte s;
    public int t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.g8.JvmProtoBuf$e$c$a.$allocate();
        ((api.g8.JvmProtoBuf$e$c$a) o0).$init();
        api.g8.JvmProtoBuf$e$c.v = o0;
        o0 = api.g8.JvmProtoBuf$e$c.$allocate();
        i1 = 1;
        ((api.g8.JvmProtoBuf$e$c) o0).$init(i1);
        api.g8.JvmProtoBuf$e$c.u = o0;
        ((api.g8.JvmProtoBuf$e$c) o0).Q();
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
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.g8.JvmProtoBuf$e$c) self).p = i0;
                    ((api.g8.JvmProtoBuf$e$c) self).r = i0;
                    ((api.g8.JvmProtoBuf$e$c) self).s = i0;
                    ((api.g8.JvmProtoBuf$e$c) self).t = i0;
                    ((api.g8.JvmProtoBuf$e$c) self).Q();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 32;
                    i6 = 16;
                    if (i3 != 0) { block = 51; continue; }
                case 2:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).K();
                        if (i7 == 0) { block = 12; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 3:
                    try {
                        i8 = 8;
                        if (i7 == i8) { block = 39; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 4:
                    try {
                        if (i7 == i6) { block = 38; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    try {
                        i9 = 24;
                        if (i7 == i9) { block = 35; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        if (i7 == i5) { block = 32; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    try {
                        i8 = 34;
                        if (i7 == i8) { block = 26; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        i8 = 40;
                        if (i7 == i8) { block = 23; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        i8 = 42;
                        if (i7 == i8) { block = 17; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        i8 = 50;
                        if (i7 == i8) { block = 16; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i5 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i7);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 43; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        arg1 = caughtError;
                        block = 41; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        arg1 = caughtError;
                        block = 42; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o7 = ((api.k8.CodedInputStream) arg1).l();
                        i8 = ((api.g8.JvmProtoBuf$e$c) self).j;
                        i8 = i8 | 4;
                        ((api.g8.JvmProtoBuf$e$c) self).j = i8;
                        ((api.g8.JvmProtoBuf$e$c) self).m = o7;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).A();
                        i7 = ((api.k8.CodedInputStream) arg1).j(i7);
                        i8 = i4 & 32;
                        if (i8 == i5) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    try {
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.g8.JvmProtoBuf$e$c) self).q = o8;
                        i4 = i4 | 32;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 22; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 21:
                    try {
                        o8 = ((api.g8.JvmProtoBuf$e$c) self).q;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        o9 = api.java.lang.Integer.valueOf(i9);
                        ((api.java.util.List) o8).add(o9);
                        block = 20; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 22:
                    try {
                        ((api.k8.CodedInputStream) arg1).i(i7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 23:
                    try {
                        i7 = i4 & 32;
                        if (i7 == i5) { block = 25; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 24:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.g8.JvmProtoBuf$e$c) self).q = o7;
                        i4 = i4 | 32;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 25:
                    try {
                        o7 = ((api.g8.JvmProtoBuf$e$c) self).q;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        o8 = api.java.lang.Integer.valueOf(i8);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 26:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).A();
                        i7 = ((api.k8.CodedInputStream) arg1).j(i7);
                        i8 = i4 & 16;
                        if (i8 == i6) { block = 29; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 27:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 29; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 28:
                    try {
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.g8.JvmProtoBuf$e$c) self).o = o8;
                        i4 = i4 | 16;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 29:
                    try {
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 31; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 30:
                    try {
                        o8 = ((api.g8.JvmProtoBuf$e$c) self).o;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        o9 = api.java.lang.Integer.valueOf(i9);
                        ((api.java.util.List) o8).add(o9);
                        block = 29; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 31:
                    try {
                        ((api.k8.CodedInputStream) arg1).i(i7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 32:
                    try {
                        i7 = i4 & 16;
                        if (i7 == i6) { block = 34; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 33:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.g8.JvmProtoBuf$e$c) self).o = o7;
                        i4 = i4 | 16;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 34:
                    try {
                        o7 = ((api.g8.JvmProtoBuf$e$c) self).o;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        o8 = api.java.lang.Integer.valueOf(i8);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 35:
                    try {
                        i9 = ((api.k8.CodedInputStream) arg1).n();
                        o10 = api.g8.JvmProtoBuf$e$c$c.valueOf(i9);
                        if (o10 != null) { block = 37; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 36:
                    try {
                        ((api.k8.CodedOutputStream) o2).o0(i7);
                        ((api.k8.CodedOutputStream) o2).o0(i9);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 37:
                    try {
                        i7 = ((api.g8.JvmProtoBuf$e$c) self).j;
                        i7 = i7 | i8;
                        ((api.g8.JvmProtoBuf$e$c) self).j = i7;
                        ((api.g8.JvmProtoBuf$e$c) self).n = o10;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 38:
                    try {
                        i7 = ((api.g8.JvmProtoBuf$e$c) self).j;
                        i7 = i7 | 2;
                        ((api.g8.JvmProtoBuf$e$c) self).j = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.g8.JvmProtoBuf$e$c) self).l = i7;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 39:
                    try {
                        i7 = ((api.g8.JvmProtoBuf$e$c) self).j;
                        i7 = i7 | i1;
                        ((api.g8.JvmProtoBuf$e$c) self).j = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.g8.JvmProtoBuf$e$c) self).k = i7;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 40:
                    block = 1; continue;
                case 41:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 42:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 43:
                    iA2 = i4 & 16;
                    if (iA2 != i6) { block = 45; continue; }
                case 44:
                    arg2 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.g8.JvmProtoBuf$e$c) self).o = arg2;
                case 45:
                    iA2 = i4 & 32;
                    if (iA2 != i5) { block = 47; continue; }
                case 46:
                    arg2 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.g8.JvmProtoBuf$e$c) self).q = arg2;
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
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e$c) self).i = arg2;
                    block = 50; continue;
                case 49:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 50:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 51:
                    iA1 = i4 & 16;
                    if (iA1 != i6) { block = 53; continue; }
                case 52:
                    arg1 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.g8.JvmProtoBuf$e$c) self).o = arg1;
                case 53:
                    iA1 = i4 & 32;
                    if (iA1 != i5) { block = 55; continue; }
                case 54:
                    arg1 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.g8.JvmProtoBuf$e$c) self).q = arg1;
                case 55:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 56; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 57; continue;
                    }
                case 56:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e$c) self).i = arg1;
                    block = 58; continue;
                case 57:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e$c) self).i = arg2;
                    throw (Throwable) arg1;
                case 58:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Lg8/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.g8.JvmProtoBuf$e$c) self).p = i0;
        ((api.g8.JvmProtoBuf$e$c) self).r = i0;
        ((api.g8.JvmProtoBuf$e$c) self).s = i0;
        ((api.g8.JvmProtoBuf$e$c) self).t = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.g8.JvmProtoBuf$e$c) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Lg8/a$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.g8.JvmProtoBuf$e$c) self).p = arg1;
        ((api.g8.JvmProtoBuf$e$c) self).r = arg1;
        ((api.g8.JvmProtoBuf$e$c) self).s = arg1;
        ((api.g8.JvmProtoBuf$e$c) self).t = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.g8.JvmProtoBuf$e$c) self).i = oA1;
        return;
    }

    /** A(Lg8/a$e$c;)Ljava/util/List; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e$c) arg1).q;
        return arg1;
    }

    /** B(Lg8/a$e$c;Ljava/util/List;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).q = arg2;
        return arg2;
    }

    /** C()Lg8/a$e$c; */
    public static Object C() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c.u;
        return o0;
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.g8.JvmProtoBuf$e$c) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.g8.JvmProtoBuf$e$c) self).l = i0;
        o0 = "";
        ((api.g8.JvmProtoBuf$e$c) self).m = o0;
        o0 = api.g8.JvmProtoBuf$e$c$c.NONE;
        ((api.g8.JvmProtoBuf$e$c) self).n = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.JvmProtoBuf$e$c) self).o = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.JvmProtoBuf$e$c) self).q = o0;
        return;
    }

    /** R()Lg8/a$e$c$b; */
    public static Object R() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c$b.n();
        return o0;
    }

    /** S(Lg8/a$e$c;)Lg8/a$e$c$b; */
    public static Object S(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c.R();
        arg1 = ((api.g8.JvmProtoBuf$e$c$b) o0).v(arg1);
        return arg1;
    }

    /** q(Lg8/a$e$c;I)I */
    public static int q(Object arg1, int arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).j = arg2;
        return arg2;
    }

    /** r(Lg8/a$e$c;)Lk8/d; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e$c) arg1).i;
        return arg1;
    }

    /** t(Lg8/a$e$c;I)I */
    public static int t(Object arg1, int arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).k = arg2;
        return arg2;
    }

    /** u(Lg8/a$e$c;I)I */
    public static int u(Object arg1, int arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).l = arg2;
        return arg2;
    }

    /** v(Lg8/a$e$c;)Ljava/lang/Object; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e$c) arg1).m;
        return arg1;
    }

    /** w(Lg8/a$e$c;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).m = arg2;
        return arg2;
    }

    /** x(Lg8/a$e$c;Lg8/a$e$c$c;)Lg8/a$e$c$c; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).n = arg2;
        return arg2;
    }

    /** y(Lg8/a$e$c;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e$c) arg1).o;
        return arg1;
    }

    /** z(Lg8/a$e$c;Ljava/util/List;)Ljava/util/List; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e$c) arg1).o = arg2;
        return arg2;
    }

    /** D()Lg8/a$e$c$c; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).n;
        return o0;
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g8.JvmProtoBuf$e$c) self).l;
        return i0;
    }

    /** F()I */
    public static int F(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g8.JvmProtoBuf$e$c) self).k;
        return i0;
    }

    /** G()I */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).q;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** H()Ljava/util/List; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).q;
        return o0;
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g8.JvmProtoBuf$e$c) self).m;
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.k8.ByteString.class);
                    o1 = ((api.k8.ByteString) o0).y();
                    i0 = ((api.k8.ByteString) o0).m();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.g8.JvmProtoBuf$e$c) self).m = o1;
                case 4:
                    return o1;
            }
        }
    }

    /** J()Lk8/d; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g8.JvmProtoBuf$e$c) self).m;
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.k8.ByteString.g(o0);
                    ((api.g8.JvmProtoBuf$e$c) self).m = o0;
                    return o0;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.k8.ByteString.class);
                    return o0;
            }
        }
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).o;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** L()Ljava/util/List; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).o;
        return o0;
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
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

    /** N()Z */
    public static int N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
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

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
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

    /** P()Z */
    public static int P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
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

    /** T()Lg8/a$e$c$b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c.R();
        return o0;
    }

    /** U()Lg8/a$e$c$b; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c.S(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).U();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).t;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).k;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    i1 = ((api.g8.JvmProtoBuf$e$c) self).l;
                    i1 = api.k8.CodedOutputStream.o(i3, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i3 = 8;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).n;
                    i1 = ((api.g8.JvmProtoBuf$e$c$c) o1).getNumber();
                    i3 = 3;
                    i1 = api.k8.CodedOutputStream.h(i3, i1);
                    i0 = i0 + i1;
                case 9:
                    i1 = i2;
                    i3 = i1;
                case 10:
                    o4 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    i4 = ((api.java.util.List) o4).size();
                    if (i1 >= i4) { block = 12; continue; }
                case 11:
                    o4 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.k8.CodedOutputStream.p(i4);
                    i3 = i3 + i4;
                    i1 = i1 + 1;
                    block = 10; continue;
                case 12:
                    i0 = i0 + i3;
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).L();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    i0 = i0 + 1;
                    i1 = api.k8.CodedOutputStream.p(i3);
                    i0 = i0 + i1;
                case 14:
                    ((api.g8.JvmProtoBuf$e$c) self).p = i3;
                    i1 = i2;
                case 15:
                    o3 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 17; continue; }
                case 16:
                    o3 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.k8.CodedOutputStream.p(i3);
                    i1 = i1 + i3;
                    i2 = i2 + 1;
                    block = 15; continue;
                case 17:
                    i0 = i0 + i1;
                    o2 = ((api.g8.JvmProtoBuf$e$c) self).H();
                    i2 = ((api.java.util.List) o2).isEmpty();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    i0 = i0 + 1;
                    i2 = api.k8.CodedOutputStream.p(i1);
                    i0 = i0 + i2;
                case 19:
                    ((api.g8.JvmProtoBuf$e$c) self).r = i1;
                    i1 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i1 = 6;
                    o2 = ((api.g8.JvmProtoBuf$e$c) self).J();
                    i1 = api.k8.CodedOutputStream.d(i1, o2);
                    i0 = i0 + i1;
                case 21:
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).i;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.g8.JvmProtoBuf$e$c) self).t = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e$c) self).T();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$c.v;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g8.JvmProtoBuf$e$c) self).c();
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).k;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 4:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.g8.JvmProtoBuf$e$c) self).n;
                    i0 = ((api.g8.JvmProtoBuf$e$c$c) o0).getNumber();
                    i1 = 3;
                    ((api.k8.CodedOutputStream) arg1).S(i1, i0);
                case 6:
                    o0 = ((api.g8.JvmProtoBuf$e$c) self).L();
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    i0 = 34;
                    ((api.k8.CodedOutputStream) arg1).o0(i0);
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).p;
                    ((api.k8.CodedOutputStream) arg1).o0(i0);
                case 8:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 9:
                    o2 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 11; continue; }
                case 10:
                    o2 = ((api.g8.JvmProtoBuf$e$c) self).o;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.k8.CodedOutputStream) arg1).b0(i2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).H();
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 <= 0) { block = 13; continue; }
                case 12:
                    i1 = 42;
                    ((api.k8.CodedOutputStream) arg1).o0(i1);
                    i1 = ((api.g8.JvmProtoBuf$e$c) self).r;
                    ((api.k8.CodedOutputStream) arg1).o0(i1);
                case 13:
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 15; continue; }
                case 14:
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).q;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.k8.CodedOutputStream) arg1).b0(i1);
                    i0 = i0 + 1;
                    block = 13; continue;
                case 15:
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 17; continue; }
                case 16:
                    i0 = 6;
                    o1 = ((api.g8.JvmProtoBuf$e$c) self).J();
                    ((api.k8.CodedOutputStream) arg1).O(i0, o1);
                case 17:
                    o0 = ((api.g8.JvmProtoBuf$e$c) self).i;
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
                    i0 = ((api.g8.JvmProtoBuf$e$c) self).s;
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
                    ((api.g8.JvmProtoBuf$e$c) self).s = i1;
                    return i1;
            }
        }
    }
}
