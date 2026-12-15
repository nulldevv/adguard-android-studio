package lowered.l7;

/** ProtoBuf.java (l7.h) */
public final class ProtoBuf$h {
    /** Ll7/h; */
    public static Object t;
    /** Ls7/s; */
    public static Object u;
    /** Ls7/d; */
    public Object i;
    public int j;
    public int k;
    public int l;
    /** Ll7/h$c; */
    public Object m;
    /** Ll7/q; */
    public Object n;
    public int o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;
    public byte r;
    public int s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$h$a.$allocate();
        ((api.l7.ProtoBuf$a$h$a) o0).$init();
        api.l7.ProtoBuf$h.u = o0;
        o0 = api.l7.ProtoBuf$h.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$h) o0).$init(i1);
        api.l7.ProtoBuf$h.t = o0;
        ((api.l7.ProtoBuf$h) o0).R();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$h) self).r = i0;
                    ((api.l7.ProtoBuf$h) self).s = i0;
                    ((api.l7.ProtoBuf$h) self).R();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 32;
                    i6 = 64;
                    if (i3 != 0) { block = 44; continue; }
                case 2:
                    try {
                        i7 = ((api.s7.CodedInputStream) arg1).K();
                        if (i7 == 0) { block = 11; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i9 = 16;
                        if (i7 == i9) { block = 31; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i10 = 24;
                        if (i7 == i10) { block = 28; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i10 = 34;
                        if (i7 == i10) { block = 22; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i8 = 40;
                        if (i7 == i8) { block = 21; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i8 = 50;
                        if (i7 == i8) { block = 18; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i8 = 58;
                        if (i7 == i8) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i5 = ((api.s7.GeneratedMessageLite) self).p(arg1, o2, arg2, i7);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = i4 & 64;
                        if (i7 == i6) { block = 17; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.l7.ProtoBuf$h) self).q = o7;
                        i4 = i4 | 64;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o7 = ((api.l7.ProtoBuf$h) self).q;
                        o8 = api.l7.ProtoBuf$h.u;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = i4 & 32;
                        if (i7 == i5) { block = 20; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.l7.ProtoBuf$h) self).p = o7;
                        i4 = i4 | 32;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o7 = ((api.l7.ProtoBuf$h) self).p;
                        o8 = api.l7.ProtoBuf$h.u;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 | i9;
                        ((api.l7.ProtoBuf$h) self).j = i7;
                        i7 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$h) self).o = i7;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 & i8;
                        if (i7 != i8) { block = 24; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o7 = ((api.l7.ProtoBuf$h) self).n;
                        o7 = ((api.l7.ProtoBuf$q) o7).B0();
                        block = 25; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = 0;
                        o7 = null;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        o9 = api.l7.ProtoBuf$q.C;
                        o9 = ((api.s7.CodedInputStream) arg1).u(o9, arg2);
                        o9 = bridge.Runtime.cast(o9, api.l7.ProtoBuf$q.class);
                        ((api.l7.ProtoBuf$h) self).n = o9;
                        if (o7 == null) { block = 27; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        ((api.l7.ProtoBuf$c$q$c) o7).B(o9);
                        o7 = ((api.l7.ProtoBuf$c$q$c) o7).u();
                        ((api.l7.ProtoBuf$h) self).n = o7;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 | i8;
                        ((api.l7.ProtoBuf$h) self).j = i7;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i8 = ((api.s7.CodedInputStream) arg1).n();
                        o9 = api.l7.ProtoBuf$c$h$c.valueOf(i8);
                        if (o9 != null) { block = 30; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        ((api.s7.CodedOutputStream) o2).o0(i7);
                        ((api.s7.CodedOutputStream) o2).o0(i8);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 | 4;
                        ((api.l7.ProtoBuf$h) self).j = i7;
                        ((api.l7.ProtoBuf$h) self).m = o9;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 | 2;
                        ((api.l7.ProtoBuf$h) self).j = i7;
                        i7 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$h) self).l = i7;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        i7 = ((api.l7.ProtoBuf$h) self).j;
                        i7 = i7 | i1;
                        ((api.l7.ProtoBuf$h) self).j = i7;
                        i7 = ((api.s7.CodedInputStream) arg1).s();
                        ((api.l7.ProtoBuf$h) self).k = i7;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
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
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    iA2 = i4 & 32;
                    if (iA2 != i5) { block = 38; continue; }
                case 37:
                    arg2 = ((api.l7.ProtoBuf$h) self).p;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$h) self).p = arg2;
                case 38:
                    iA2 = i4 & 64;
                    if (iA2 != i6) { block = 40; continue; }
                case 39:
                    arg2 = ((api.l7.ProtoBuf$h) self).q;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$h) self).q = arg2;
                case 40:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 41:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$h) self).i = arg2;
                    block = 43; continue;
                case 42:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$h) self).i = arg2;
                    throw (Throwable) arg1;
                case 43:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 44:
                    iA1 = i4 & 32;
                    if (iA1 != i5) { block = 46; continue; }
                case 45:
                    arg1 = ((api.l7.ProtoBuf$h) self).p;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$h) self).p = arg1;
                case 46:
                    iA1 = i4 & 64;
                    if (iA1 != i6) { block = 48; continue; }
                case 47:
                    arg1 = ((api.l7.ProtoBuf$h) self).q;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$h) self).q = arg1;
                case 48:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 49:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$h) self).i = arg1;
                    block = 51; continue;
                case 50:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$h) self).i = arg2;
                    throw (Throwable) arg1;
                case 51:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$h) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$h) self).r = i0;
        ((api.l7.ProtoBuf$h) self).s = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$h) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$h) self).r = arg1;
        ((api.l7.ProtoBuf$h) self).s = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$h) self).i = oA1;
        return;
    }

    /** A(Ll7/h;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).j = arg2;
        return arg2;
    }

    /** B(Ll7/h;)Ls7/d; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$h) arg1).i;
        return arg1;
    }

    /** F()Ll7/h; */
    public static Object F() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$h.t;
        return o0;
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.l7.ProtoBuf$h) self).k = i0;
        ((api.l7.ProtoBuf$h) self).l = i0;
        o1 = api.l7.ProtoBuf$c$h$c.TRUE;
        ((api.l7.ProtoBuf$h) self).m = o1;
        o1 = api.l7.ProtoBuf$q.Y();
        ((api.l7.ProtoBuf$h) self).n = o1;
        ((api.l7.ProtoBuf$h) self).o = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$h) self).p = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$h) self).q = o0;
        return;
    }

    /** S()Ll7/h$b; */
    public static Object S() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$h$b.n();
        return o0;
    }

    /** T(Ll7/h;)Ll7/h$b; */
    public static Object T(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$h.S();
        arg1 = ((api.l7.ProtoBuf$b$h$b) o0).v(arg1);
        return arg1;
    }

    /** r(Ll7/h;I)I */
    public static int r(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).k = arg2;
        return arg2;
    }

    /** s(Ll7/h;I)I */
    public static int s(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).l = arg2;
        return arg2;
    }

    /** t(Ll7/h;Ll7/h$c;)Ll7/h$c; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).m = arg2;
        return arg2;
    }

    /** u(Ll7/h;Ll7/q;)Ll7/q; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).n = arg2;
        return arg2;
    }

    /** v(Ll7/h;I)I */
    public static int v(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).o = arg2;
        return arg2;
    }

    /** w(Ll7/h;)Ljava/util/List; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$h) arg1).p;
        return arg1;
    }

    /** x(Ll7/h;Ljava/util/List;)Ljava/util/List; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).p = arg2;
        return arg2;
    }

    /** y(Ll7/h;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$h) arg1).q;
        return arg1;
    }

    /** z(Ll7/h;Ljava/util/List;)Ljava/util/List; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$h) arg1).q = arg2;
        return arg2;
    }

    /** C(I)Ll7/h; */
    public static Object C(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$h) self).p;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$h.class);
        return oA1;
    }

    /** D()I */
    public static int D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$h) self).p;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** E()Ll7/h$c; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$h) self).m;
        return o0;
    }

    /** G()I */
    public static int G(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$h) self).k;
        return i0;
    }

    /** H()Ll7/q; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$h) self).n;
        return o0;
    }

    /** I()I */
    public static int I(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$h) self).o;
        return i0;
    }

    /** J(I)Ll7/h; */
    public static Object J(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$h) self).q;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$h.class);
        return oA1;
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$h) self).q;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** L()I */
    public static int L(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$h) self).l;
        return i0;
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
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

    /** N()Z */
    public static int N(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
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

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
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

    /** P()Z */
    public static int P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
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

    /** Q()Z */
    public static int Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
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

    /** U()Ll7/h$b; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$h.S();
        return o0;
    }

    /** V()Ll7/h$b; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$h.T(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$h) self).V();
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
                    i0 = ((api.l7.ProtoBuf$h) self).s;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$h) self).k;
                    i0 = api.s7.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.l7.ProtoBuf$h) self).j;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    i1 = ((api.l7.ProtoBuf$h) self).l;
                    i1 = api.s7.CodedOutputStream.o(i3, i1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.l7.ProtoBuf$h) self).j;
                    i3 = 4;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    o1 = ((api.l7.ProtoBuf$h) self).m;
                    i1 = ((api.l7.ProtoBuf$c$h$c) o1).getNumber();
                    i4 = 3;
                    i1 = api.s7.CodedOutputStream.h(i4, i1);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.l7.ProtoBuf$h) self).j;
                    i4 = 8;
                    i1 = i1 & i4;
                    if (i1 != i4) { block = 11; continue; }
                case 10:
                    o1 = ((api.l7.ProtoBuf$h) self).n;
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.l7.ProtoBuf$h) self).j;
                    i3 = 16;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    i3 = ((api.l7.ProtoBuf$h) self).o;
                    i1 = api.s7.CodedOutputStream.o(i1, i3);
                    i0 = i0 + i1;
                case 13:
                    i1 = i2;
                case 14:
                    o3 = ((api.l7.ProtoBuf$h) self).p;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 16; continue; }
                case 15:
                    o3 = ((api.l7.ProtoBuf$h) self).p;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 6;
                    i3 = api.s7.CodedOutputStream.s(i4, o3);
                    i0 = i0 + i3;
                    i1 = i1 + 1;
                    block = 14; continue;
                case 16:
                    o1 = ((api.l7.ProtoBuf$h) self).q;
                    i1 = ((api.java.util.List) o1).size();
                    if (i2 >= i1) { block = 18; continue; }
                case 17:
                    o1 = ((api.l7.ProtoBuf$h) self).q;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i3 = 7;
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 16; continue;
                case 18:
                    o1 = ((api.l7.ProtoBuf$h) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$h) self).s = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$h) self).U();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$h.u;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$h) self).c();
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.l7.ProtoBuf$h) self).k;
                    ((api.s7.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.l7.ProtoBuf$h) self).l;
                    ((api.s7.CodedOutputStream) arg1).a0(i1, i0);
                case 4:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.l7.ProtoBuf$h) self).m;
                    i0 = ((api.l7.ProtoBuf$c$h$c) o0).getNumber();
                    i2 = 3;
                    ((api.s7.CodedOutputStream) arg1).S(i2, i0);
                case 6:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i2 = 8;
                    i0 = i0 & i2;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    o0 = ((api.l7.ProtoBuf$h) self).n;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o0);
                case 8:
                    i0 = ((api.l7.ProtoBuf$h) self).j;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    i1 = ((api.l7.ProtoBuf$h) self).o;
                    ((api.s7.CodedOutputStream) arg1).a0(i0, i1);
                case 10:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 11:
                    o2 = ((api.l7.ProtoBuf$h) self).p;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 13; continue; }
                case 12:
                    o2 = ((api.l7.ProtoBuf$h) self).p;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.s7.MessageLite.class);
                    i3 = 6;
                    ((api.s7.CodedOutputStream) arg1).d0(i3, o2);
                    i1 = i1 + 1;
                    block = 11; continue;
                case 13:
                    o1 = ((api.l7.ProtoBuf$h) self).q;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 15; continue; }
                case 14:
                    o1 = ((api.l7.ProtoBuf$h) self).q;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i2 = 7;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 13; continue;
                case 15:
                    o0 = ((api.l7.ProtoBuf$h) self).i;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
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
                    i0 = ((api.l7.ProtoBuf$h) self).r;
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
                    i0 = ((api.l7.ProtoBuf$h) self).O();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.l7.ProtoBuf$h) self).H();
                    i0 = ((api.l7.ProtoBuf$q) o0).isInitialized();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.l7.ProtoBuf$h) self).r = i2;
                    return i2;
                case 7:
                    i0 = i2;
                case 8:
                    i3 = ((api.l7.ProtoBuf$h) self).D();
                    if (i0 >= i3) { block = 12; continue; }
                case 9:
                    o3 = ((api.l7.ProtoBuf$h) self).C(i0);
                    i3 = ((api.l7.ProtoBuf$h) o3).isInitialized();
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    ((api.l7.ProtoBuf$h) self).r = i2;
                    return i2;
                case 11:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 12:
                    i0 = i2;
                case 13:
                    i3 = ((api.l7.ProtoBuf$h) self).K();
                    if (i0 >= i3) { block = 17; continue; }
                case 14:
                    o3 = ((api.l7.ProtoBuf$h) self).J(i0);
                    i3 = ((api.l7.ProtoBuf$h) o3).isInitialized();
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    ((api.l7.ProtoBuf$h) self).r = i2;
                    return i2;
                case 16:
                    i0 = i0 + 1;
                    block = 13; continue;
                case 17:
                    ((api.l7.ProtoBuf$h) self).r = i1;
                    return i1;
            }
        }
    }
}
