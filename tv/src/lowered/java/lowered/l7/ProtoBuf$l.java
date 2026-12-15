package lowered.l7;

/** ProtoBuf.java (l7.l) */
public final class ProtoBuf$l {
    /** Ll7/l; */
    public static Object s;
    /** Ls7/s; */
    public static Object t;
    /** Ls7/d; */
    public Object j;
    public int k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** Ll7/t; */
    public Object o;
    /** Ll7/w; */
    public Object p;
    public byte q;
    public int r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$l$a.$allocate();
        ((api.l7.ProtoBuf$a$l$a) o0).$init();
        api.l7.ProtoBuf$l.t = o0;
        o0 = api.l7.ProtoBuf$l.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$l) o0).$init(i1);
        api.l7.ProtoBuf$l.s = o0;
        ((api.l7.ProtoBuf$l) o0).a0();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$l) self).q = i0;
                    ((api.l7.ProtoBuf$l) self).r = i0;
                    ((api.l7.ProtoBuf$l) self).a0();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 4;
                    i6 = 2;
                    if (i3 != 0) { block = 45; continue; }
                case 2:
                    try {
                        i7 = ((api.s7.CodedInputStream) arg1).K();
                        if (i7 == 0) { block = 9; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        i8 = 26;
                        if (i7 == i8) { block = 29; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i8 = 34;
                        if (i7 == i8) { block = 26; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i8 = 42;
                        if (i7 == i8) { block = 23; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        i8 = 242;
                        i9 = 0;
                        o9 = null;
                        if (i7 == i8) { block = 18; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i8 = 258;
                        if (i7 == i8) { block = 13; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.s7.GeneratedMessageLite$d) self).p(arg1, o2, arg2, i7);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 35; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 33; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 34; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        i7 = ((api.l7.ProtoBuf$l) self).k;
                        i7 = i7 & i6;
                        if (i7 != i6) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o7 = ((api.l7.ProtoBuf$l) self).p;
                        o9 = ((api.l7.ProtoBuf$w) o7).B();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        o7 = api.l7.ProtoBuf$w.n;
                        o7 = ((api.s7.CodedInputStream) arg1).u(o7, arg2);
                        o7 = bridge.Runtime.cast(o7, api.l7.ProtoBuf$w.class);
                        ((api.l7.ProtoBuf$l) self).p = o7;
                        if (o9 == null) { block = 17; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        ((api.l7.ProtoBuf$b$w$b) o9).u(o7);
                        o7 = ((api.l7.ProtoBuf$b$w$b) o9).p();
                        ((api.l7.ProtoBuf$l) self).p = o7;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i7 = ((api.l7.ProtoBuf$l) self).k;
                        i7 = i7 | i6;
                        ((api.l7.ProtoBuf$l) self).k = i7;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        i7 = ((api.l7.ProtoBuf$l) self).k;
                        i7 = i7 & i1;
                        if (i7 != i1) { block = 20; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        o7 = ((api.l7.ProtoBuf$l) self).o;
                        o9 = ((api.l7.ProtoBuf$t) o7).G();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        o7 = api.l7.ProtoBuf$t.p;
                        o7 = ((api.s7.CodedInputStream) arg1).u(o7, arg2);
                        o7 = bridge.Runtime.cast(o7, api.l7.ProtoBuf$t.class);
                        ((api.l7.ProtoBuf$l) self).o = o7;
                        if (o9 == null) { block = 22; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        ((api.l7.ProtoBuf$b$t$b) o9).u(o7);
                        o7 = ((api.l7.ProtoBuf$b$t$b) o9).p();
                        ((api.l7.ProtoBuf$l) self).o = o7;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        i7 = ((api.l7.ProtoBuf$l) self).k;
                        i7 = i7 | i1;
                        ((api.l7.ProtoBuf$l) self).k = i7;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        i7 = i4 & 4;
                        if (i7 == i5) { block = 25; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.l7.ProtoBuf$l) self).n = o7;
                        i4 = i4 | 4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        o7 = ((api.l7.ProtoBuf$l) self).n;
                        o8 = api.l7.ProtoBuf$r.x;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    try {
                        i7 = i4 & 2;
                        if (i7 == i6) { block = 28; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.l7.ProtoBuf$l) self).m = o7;
                        i4 = i4 | 2;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        o7 = ((api.l7.ProtoBuf$l) self).m;
                        o8 = api.l7.ProtoBuf$n.D;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 29:
                    try {
                        i7 = i4 & 1;
                        if (i7 == i1) { block = 31; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 30:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.l7.ProtoBuf$l) self).l = o7;
                        i4 = i4 | 1;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 31:
                    try {
                        o7 = ((api.l7.ProtoBuf$l) self).l;
                        o8 = api.l7.ProtoBuf$i.D;
                        o8 = ((api.s7.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 32:
                    block = 1; continue;
                case 33:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 34:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 35:
                    iA2 = i4 & 1;
                    if (iA2 != i1) { block = 37; continue; }
                case 36:
                    arg2 = ((api.l7.ProtoBuf$l) self).l;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$l) self).l = arg2;
                case 37:
                    iA2 = i4 & 2;
                    if (iA2 != i6) { block = 39; continue; }
                case 38:
                    arg2 = ((api.l7.ProtoBuf$l) self).m;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$l) self).m = arg2;
                case 39:
                    iA2 = i4 & 4;
                    if (iA2 != i5) { block = 41; continue; }
                case 40:
                    arg2 = ((api.l7.ProtoBuf$l) self).n;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$l) self).n = arg2;
                case 41:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 42:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$l) self).j = arg2;
                    block = 44; continue;
                case 43:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$l) self).j = arg2;
                    throw (Throwable) arg1;
                case 44:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 45:
                    iA1 = i4 & 1;
                    if (iA1 != i1) { block = 47; continue; }
                case 46:
                    arg1 = ((api.l7.ProtoBuf$l) self).l;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$l) self).l = arg1;
                case 47:
                    iA1 = i4 & 2;
                    if (iA1 != i6) { block = 49; continue; }
                case 48:
                    arg1 = ((api.l7.ProtoBuf$l) self).m;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$l) self).m = arg1;
                case 49:
                    iA1 = i4 & 4;
                    if (iA1 != i5) { block = 51; continue; }
                case 50:
                    arg1 = ((api.l7.ProtoBuf$l) self).n;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$l) self).n = arg1;
                case 51:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 52; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 52:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$l) self).j = arg1;
                    block = 54; continue;
                case 53:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$l) self).j = arg2;
                    throw (Throwable) arg1;
                case 54:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$l) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$l) self).q = i0;
        ((api.l7.ProtoBuf$l) self).r = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$l) self).j = arg1;
        return;
    }

    /** <init>(Ls7/i$c;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$l) self).q = arg1;
        ((api.l7.ProtoBuf$l) self).r = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$l) self).j = oA1;
        return;
    }

    /** A(Ll7/l;)Ljava/util/List; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$l) arg1).l;
        return arg1;
    }

    /** B(Ll7/l;Ljava/util/List;)Ljava/util/List; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).l = arg2;
        return arg2;
    }

    /** C(Ll7/l;)Ljava/util/List; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$l) arg1).m;
        return arg1;
    }

    /** D(Ll7/l;Ljava/util/List;)Ljava/util/List; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).m = arg2;
        return arg2;
    }

    /** E(Ll7/l;)Ljava/util/List; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$l) arg1).n;
        return arg1;
    }

    /** F(Ll7/l;Ljava/util/List;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).n = arg2;
        return arg2;
    }

    /** G(Ll7/l;Ll7/t;)Ll7/t; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).o = arg2;
        return arg2;
    }

    /** H(Ll7/l;Ll7/w;)Ll7/w; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).p = arg2;
        return arg2;
    }

    /** I(Ll7/l;I)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$l) arg1).k = arg2;
        return arg2;
    }

    /** J(Ll7/l;)Ls7/d; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$l) arg1).j;
        return arg1;
    }

    /** K()Ll7/l; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.s;
        return o0;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$l) self).l = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$l) self).m = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$l) self).n = o0;
        o0 = api.l7.ProtoBuf$t.w();
        ((api.l7.ProtoBuf$l) self).o = o0;
        o0 = api.l7.ProtoBuf$w.u();
        ((api.l7.ProtoBuf$l) self).p = o0;
        return;
    }

    /** b0()Ll7/l$b; */
    public static Object b0() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$l$b.s();
        return o0;
    }

    /** c0(Ll7/l;)Ll7/l$b; */
    public static Object c0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.b0();
        arg1 = ((api.l7.ProtoBuf$b$l$b) o0).B(arg1);
        return arg1;
    }

    /** e0(Ljava/io/InputStream;Ls7/g;)Ll7/l; */
    public static Object e0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.t;
        arg1 = ((api.s7.Parser) o0).a(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$l.class);
        return arg1;
    }

    /** L()Ll7/l; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.s;
        return o0;
    }

    /** M(I)Ll7/i; */
    public static Object M(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$l) self).l;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$i.class);
        return oA1;
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$l) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** O()Ljava/util/List; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).l;
        return o0;
    }

    /** P(I)Ll7/n; */
    public static Object P(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$l) self).m;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$n.class);
        return oA1;
    }

    /** Q()I */
    public static int Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$l) self).m;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** R()Ljava/util/List; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).m;
        return o0;
    }

    /** S(I)Ll7/r; */
    public static Object S(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$l) self).n;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$r.class);
        return oA1;
    }

    /** T()I */
    public static int T(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$l) self).n;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** U()Ljava/util/List; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).n;
        return o0;
    }

    /** V()Ll7/t; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).o;
        return o0;
    }

    /** X()Ll7/w; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).p;
        return o0;
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$l) self).k;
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

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$l) self).k;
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

    /** a()Ls7/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).L();
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).f0();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$l) self).r;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 3:
                    o3 = ((api.l7.ProtoBuf$l) self).l;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.l7.ProtoBuf$l) self).l;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 3;
                    i3 = api.s7.CodedOutputStream.s(i4, o3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i0;
                case 6:
                    o3 = ((api.l7.ProtoBuf$l) self).m;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.l7.ProtoBuf$l) self).m;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 4;
                    i3 = api.s7.CodedOutputStream.s(i4, o3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    o1 = ((api.l7.ProtoBuf$l) self).n;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 10; continue; }
                case 9:
                    o1 = ((api.l7.ProtoBuf$l) self).n;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i3 = 5;
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i2 = i2 + i1;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    i0 = ((api.l7.ProtoBuf$l) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    i0 = 30;
                    o1 = ((api.l7.ProtoBuf$l) self).o;
                    i0 = api.s7.CodedOutputStream.s(i0, o1);
                    i2 = i2 + i0;
                case 12:
                    i0 = ((api.l7.ProtoBuf$l) self).k;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    i0 = 32;
                    o1 = ((api.l7.ProtoBuf$l) self).p;
                    i0 = api.s7.CodedOutputStream.s(i0, o1);
                    i2 = i2 + i0;
                case 14:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).t();
                    i2 = i2 + i0;
                    o0 = ((api.l7.ProtoBuf$l) self).j;
                    i0 = ((api.s7.ByteString) o0).size();
                    i2 = i2 + i0;
                    ((api.l7.ProtoBuf$l) self).r = i2;
                    return i2;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$l) self).d0();
        return o0;
    }

    /** d0()Ll7/l$b; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.b0();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.t;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$l) self).c();
                    o0 = ((api.s7.GeneratedMessageLite$d) self).y();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    o3 = ((api.l7.ProtoBuf$l) self).l;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.l7.ProtoBuf$l) self).l;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 3;
                    ((api.s7.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    i2 = i1;
                case 4:
                    o3 = ((api.l7.ProtoBuf$l) self).m;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 6; continue; }
                case 5:
                    o3 = ((api.l7.ProtoBuf$l) self).m;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    i4 = 4;
                    ((api.s7.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    o2 = ((api.l7.ProtoBuf$l) self).n;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 8; continue; }
                case 7:
                    o2 = ((api.l7.ProtoBuf$l) self).n;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.s7.MessageLite.class);
                    i3 = 5;
                    ((api.s7.CodedOutputStream) arg1).d0(i3, o2);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    i1 = ((api.l7.ProtoBuf$l) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i1 = 30;
                    o2 = ((api.l7.ProtoBuf$l) self).o;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o2);
                case 10:
                    i1 = ((api.l7.ProtoBuf$l) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 12; continue; }
                case 11:
                    i1 = 32;
                    o2 = ((api.l7.ProtoBuf$l) self).p;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o2);
                case 12:
                    i1 = 200;
                    ((api.s7.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.l7.ProtoBuf$l) self).j;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** f0()Ll7/l$b; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$l.c0(self);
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
                    i0 = ((api.l7.ProtoBuf$l) self).q;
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
                    i3 = ((api.l7.ProtoBuf$l) self).N();
                    if (i0 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.l7.ProtoBuf$l) self).M(i0);
                    i3 = ((api.l7.ProtoBuf$i) o3).isInitialized();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    ((api.l7.ProtoBuf$l) self).q = i2;
                    return i2;
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    i0 = i2;
                case 10:
                    i3 = ((api.l7.ProtoBuf$l) self).Q();
                    if (i0 >= i3) { block = 14; continue; }
                case 11:
                    o3 = ((api.l7.ProtoBuf$l) self).P(i0);
                    i3 = ((api.l7.ProtoBuf$n) o3).isInitialized();
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    ((api.l7.ProtoBuf$l) self).q = i2;
                    return i2;
                case 13:
                    i0 = i0 + 1;
                    block = 10; continue;
                case 14:
                    i0 = i2;
                case 15:
                    i3 = ((api.l7.ProtoBuf$l) self).T();
                    if (i0 >= i3) { block = 19; continue; }
                case 16:
                    o3 = ((api.l7.ProtoBuf$l) self).S(i0);
                    i3 = ((api.l7.ProtoBuf$r) o3).isInitialized();
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    ((api.l7.ProtoBuf$l) self).q = i2;
                    return i2;
                case 18:
                    i0 = i0 + 1;
                    block = 15; continue;
                case 19:
                    i0 = ((api.l7.ProtoBuf$l) self).Y();
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    o0 = ((api.l7.ProtoBuf$l) self).V();
                    i0 = ((api.l7.ProtoBuf$t) o0).isInitialized();
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    ((api.l7.ProtoBuf$l) self).q = i2;
                    return i2;
                case 22:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).s();
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    ((api.l7.ProtoBuf$l) self).q = i2;
                    return i2;
                case 24:
                    ((api.l7.ProtoBuf$l) self).q = i1;
                    return i1;
            }
        }
    }
}
