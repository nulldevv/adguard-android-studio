package lowered.l7;

/** ProtoBuf.java (l7.m) */
public final class ProtoBuf$m {
    /** Ll7/m; */
    public static Object r;
    /** Ls7/s; */
    public static Object s;
    /** Ls7/d; */
    public Object j;
    public int k;
    /** Ll7/p; */
    public Object l;
    /** Ll7/o; */
    public Object m;
    /** Ll7/l; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    public byte p;
    public int q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$m$a.$allocate();
        ((api.l7.ProtoBuf$a$m$a) o0).$init();
        api.l7.ProtoBuf$m.s = o0;
        o0 = api.l7.ProtoBuf$m.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$m) o0).$init(i1);
        api.l7.ProtoBuf$m.r = o0;
        ((api.l7.ProtoBuf$m) o0).S();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$m) self).p = i0;
                    ((api.l7.ProtoBuf$m) self).q = i0;
                    ((api.l7.ProtoBuf$m) self).S();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 8;
                    if (i3 != 0) { block = 39; continue; }
                case 2:
                    try {
                        i6 = ((api.s7.CodedInputStream) arg1).K();
                        if (i6 == 0) { block = 8; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        i7 = 10;
                        i8 = 0;
                        o8 = null;
                        if (i6 == i7) { block = 25; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        i7 = 18;
                        if (i6 == i7) { block = 20; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i7 = 26;
                        if (i6 == i7) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i7 = 34;
                        if (i6 == i7) { block = 12; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i5 = ((api.s7.GeneratedMessageLite$d) self).p(arg1, o2, arg2, i6);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 33; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 31; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 32; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        i6 = i4 & 8;
                        if (i6 == i5) { block = 14; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.l7.ProtoBuf$m) self).o = o6;
                        i4 = i5;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o6 = ((api.l7.ProtoBuf$m) self).o;
                        o7 = api.l7.ProtoBuf$c.S;
                        o7 = ((api.s7.CodedInputStream) arg1).u(o7, arg2);
                        ((api.java.util.List) o6).add(o7);
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i7 = 4;
                        i6 = i6 & i7;
                        if (i6 != i7) { block = 17; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o6 = ((api.l7.ProtoBuf$m) self).n;
                        o8 = ((api.l7.ProtoBuf$l) o6).f0();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o6 = api.l7.ProtoBuf$l.t;
                        o6 = ((api.s7.CodedInputStream) arg1).u(o6, arg2);
                        o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$l.class);
                        ((api.l7.ProtoBuf$m) self).n = o6;
                        if (o8 == null) { block = 19; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        ((api.l7.ProtoBuf$b$l$b) o8).B(o6);
                        o6 = ((api.l7.ProtoBuf$b$l$b) o8).u();
                        ((api.l7.ProtoBuf$m) self).n = o6;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i6 = i6 | i7;
                        ((api.l7.ProtoBuf$m) self).k = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i7 = 2;
                        i6 = i6 & i7;
                        if (i6 != i7) { block = 22; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        o6 = ((api.l7.ProtoBuf$m) self).m;
                        o8 = ((api.l7.ProtoBuf$o) o6).B();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        o6 = api.l7.ProtoBuf$o.n;
                        o6 = ((api.s7.CodedInputStream) arg1).u(o6, arg2);
                        o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$o.class);
                        ((api.l7.ProtoBuf$m) self).m = o6;
                        if (o8 == null) { block = 24; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        ((api.l7.ProtoBuf$b$o$b) o8).u(o6);
                        o6 = ((api.l7.ProtoBuf$b$o$b) o8).p();
                        ((api.l7.ProtoBuf$m) self).m = o6;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i6 = i6 | i7;
                        ((api.l7.ProtoBuf$m) self).k = i6;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i6 = i6 & i1;
                        if (i6 != i1) { block = 27; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    try {
                        o6 = ((api.l7.ProtoBuf$m) self).l;
                        o8 = ((api.l7.ProtoBuf$p) o6).B();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        o6 = api.l7.ProtoBuf$p.n;
                        o6 = ((api.s7.CodedInputStream) arg1).u(o6, arg2);
                        o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$p.class);
                        ((api.l7.ProtoBuf$m) self).l = o6;
                        if (o8 == null) { block = 29; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        ((api.l7.ProtoBuf$b$p$b) o8).u(o6);
                        o6 = ((api.l7.ProtoBuf$b$p$b) o8).p();
                        ((api.l7.ProtoBuf$m) self).l = o6;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    try {
                        i6 = ((api.l7.ProtoBuf$m) self).k;
                        i6 = i6 | i1;
                        ((api.l7.ProtoBuf$m) self).k = i6;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    block = 1; continue;
                case 31:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 32:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 33:
                    iA2 = i4 & 8;
                    if (iA2 != i5) { block = 35; continue; }
                case 34:
                    arg2 = ((api.l7.ProtoBuf$m) self).o;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$m) self).o = arg2;
                case 35:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 36:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$m) self).j = arg2;
                    block = 38; continue;
                case 37:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$m) self).j = arg2;
                    throw (Throwable) arg1;
                case 38:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 39:
                    iA1 = i4 & 8;
                    if (iA1 != i5) { block = 41; continue; }
                case 40:
                    arg1 = ((api.l7.ProtoBuf$m) self).o;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$m) self).o = arg1;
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
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$m) self).j = arg1;
                    block = 44; continue;
                case 43:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$m) self).j = arg2;
                    throw (Throwable) arg1;
                case 44:
                    ((api.s7.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$m) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$m) self).p = i0;
        ((api.l7.ProtoBuf$m) self).q = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$m) self).j = arg1;
        return;
    }

    /** <init>(Ls7/i$c;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$m) self).p = arg1;
        ((api.l7.ProtoBuf$m) self).q = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$m) self).j = oA1;
        return;
    }

    /** A(Ll7/m;Ll7/p;)Ll7/p; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) arg1).l = arg2;
        return arg2;
    }

    /** B(Ll7/m;Ll7/o;)Ll7/o; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) arg1).m = arg2;
        return arg2;
    }

    /** C(Ll7/m;Ll7/l;)Ll7/l; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) arg1).n = arg2;
        return arg2;
    }

    /** D(Ll7/m;)Ljava/util/List; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$m) arg1).o;
        return arg1;
    }

    /** E(Ll7/m;Ljava/util/List;)Ljava/util/List; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) arg1).o = arg2;
        return arg2;
    }

    /** F(Ll7/m;I)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$m) arg1).k = arg2;
        return arg2;
    }

    /** G(Ll7/m;)Ls7/d; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$m) arg1).j;
        return arg1;
    }

    /** K()Ll7/m; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.r;
        return o0;
    }

    /** S()V */
    public static void S(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$p.u();
        ((api.l7.ProtoBuf$m) self).l = o0;
        o0 = api.l7.ProtoBuf$o.u();
        ((api.l7.ProtoBuf$m) self).m = o0;
        o0 = api.l7.ProtoBuf$l.K();
        ((api.l7.ProtoBuf$m) self).n = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$m) self).o = o0;
        return;
    }

    /** T()Ll7/m$b; */
    public static Object T() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$m$b.s();
        return o0;
    }

    /** U(Ll7/m;)Ll7/m$b; */
    public static Object U(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.T();
        arg1 = ((api.l7.ProtoBuf$b$m$b) o0).z(arg1);
        return arg1;
    }

    /** X(Ljava/io/InputStream;Ls7/g;)Ll7/m; */
    public static Object X(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.s;
        arg1 = ((api.s7.Parser) o0).a(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$m.class);
        return arg1;
    }

    /** H(I)Ll7/c; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$m) self).o;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$c.class);
        return oA1;
    }

    /** I()I */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$m) self).o;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** J()Ljava/util/List; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).o;
        return o0;
    }

    /** L()Ll7/m; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.r;
        return o0;
    }

    /** M()Ll7/l; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).n;
        return o0;
    }

    /** N()Ll7/o; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).m;
        return o0;
    }

    /** O()Ll7/p; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).l;
        return o0;
    }

    /** P()Z */
    public static int P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$m) self).k;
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

    /** Q()Z */
    public static int Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$m) self).k;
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

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$m) self).k;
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

    /** V()Ll7/m$b; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.T();
        return o0;
    }

    /** Y()Ll7/m$b; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.U(self);
        return o0;
    }

    /** a()Ls7/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).L();
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).Y();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$m) self).q;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$m) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.l7.ProtoBuf$m) self).l;
                    i0 = api.s7.CodedOutputStream.s(i1, o0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = ((api.l7.ProtoBuf$m) self).k;
                    i3 = 2;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    o1 = ((api.l7.ProtoBuf$m) self).m;
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.l7.ProtoBuf$m) self).k;
                    i3 = 4;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    o4 = ((api.l7.ProtoBuf$m) self).n;
                    i1 = api.s7.CodedOutputStream.s(i1, o4);
                    i0 = i0 + i1;
                case 9:
                    o1 = ((api.l7.ProtoBuf$m) self).o;
                    i1 = ((api.java.util.List) o1).size();
                    if (i2 >= i1) { block = 11; continue; }
                case 10:
                    o1 = ((api.l7.ProtoBuf$m) self).o;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    i1 = ((api.s7.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.l7.ProtoBuf$m) self).j;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$m) self).q = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$m) self).V();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$m.s;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$m) self).c();
                    o0 = ((api.s7.GeneratedMessageLite$d) self).y();
                    i1 = ((api.l7.ProtoBuf$m) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.l7.ProtoBuf$m) self).l;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o1);
                case 2:
                    i1 = ((api.l7.ProtoBuf$m) self).k;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.l7.ProtoBuf$m) self).m;
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o1);
                case 4:
                    i1 = ((api.l7.ProtoBuf$m) self).k;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    o3 = ((api.l7.ProtoBuf$m) self).n;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o3);
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o3 = ((api.l7.ProtoBuf$m) self).o;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 9; continue; }
                case 8:
                    o3 = ((api.l7.ProtoBuf$m) self).o;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o3);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    i1 = 200;
                    ((api.s7.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.l7.ProtoBuf$m) self).j;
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
                    i0 = ((api.l7.ProtoBuf$m) self).p;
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
                    i0 = ((api.l7.ProtoBuf$m) self).Q();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.l7.ProtoBuf$m) self).N();
                    i0 = ((api.l7.ProtoBuf$o) o0).isInitialized();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.l7.ProtoBuf$m) self).p = i2;
                    return i2;
                case 7:
                    i0 = ((api.l7.ProtoBuf$m) self).P();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.l7.ProtoBuf$m) self).M();
                    i0 = ((api.l7.ProtoBuf$l) o0).isInitialized();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    ((api.l7.ProtoBuf$m) self).p = i2;
                    return i2;
                case 10:
                    i0 = i2;
                case 11:
                    i3 = ((api.l7.ProtoBuf$m) self).I();
                    if (i0 >= i3) { block = 15; continue; }
                case 12:
                    o3 = ((api.l7.ProtoBuf$m) self).H(i0);
                    i3 = ((api.l7.ProtoBuf$c) o3).isInitialized();
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    ((api.l7.ProtoBuf$m) self).p = i2;
                    return i2;
                case 14:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 15:
                    i0 = ((api.s7.GeneratedMessageLite$d) self).s();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    ((api.l7.ProtoBuf$m) self).p = i2;
                    return i2;
                case 17:
                    ((api.l7.ProtoBuf$m) self).p = i1;
                    return i1;
            }
        }
    }
}
