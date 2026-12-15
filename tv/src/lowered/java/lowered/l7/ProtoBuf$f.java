package lowered.l7;

/** ProtoBuf.java (l7.f) */
public final class ProtoBuf$f {
    /** Ll7/f; */
    public static Object q;
    /** Ls7/s; */
    public static Object r;
    /** Ls7/d; */
    public Object i;
    public int j;
    /** Ll7/f$c; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ll7/h; */
    public Object m;
    /** Ll7/f$d; */
    public Object n;
    public byte o;
    public int p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l7.ProtoBuf$a$f$a.$allocate();
        ((api.l7.ProtoBuf$a$f$a) o0).$init();
        api.l7.ProtoBuf$f.r = o0;
        o0 = api.l7.ProtoBuf$f.$allocate();
        i1 = 1;
        ((api.l7.ProtoBuf$f) o0).$init(i1);
        api.l7.ProtoBuf$f.q = o0;
        ((api.l7.ProtoBuf$f) o0).H();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.l7.ProtoBuf$f) self).o = i0;
                    ((api.l7.ProtoBuf$f) self).p = i0;
                    ((api.l7.ProtoBuf$f) self).H();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 2;
                    if (i3 != 0) { block = 36; continue; }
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
                        i7 = 8;
                        if (i6 == i7) { block = 24; continue; }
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
                        if (i6 == i7) { block = 21; continue; }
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
                        i7 = 32;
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
                        i5 = ((api.s7.GeneratedMessageLite) self).p(arg1, o2, arg2, i6);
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
                        block = 30; continue;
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
                        block = 28; continue;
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
                        block = 29; continue;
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
                        i7 = ((api.s7.CodedInputStream) arg1).n();
                        o8 = api.l7.ProtoBuf$d$f$d.valueOf(i7);
                        if (o8 != null) { block = 14; continue; }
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
                        ((api.s7.CodedOutputStream) o2).o0(i6);
                        ((api.s7.CodedOutputStream) o2).o0(i7);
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
                case 14:
                    try {
                        i6 = ((api.l7.ProtoBuf$f) self).j;
                        i6 = i6 | 4;
                        ((api.l7.ProtoBuf$f) self).j = i6;
                        ((api.l7.ProtoBuf$f) self).n = o8;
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
                        i6 = ((api.l7.ProtoBuf$f) self).j;
                        i6 = i6 & i5;
                        if (i6 != i5) { block = 17; continue; }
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
                        o6 = ((api.l7.ProtoBuf$f) self).m;
                        o6 = ((api.l7.ProtoBuf$h) o6).V();
                        block = 18; continue;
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
                        i6 = 0;
                        o6 = null;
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
                        o7 = api.l7.ProtoBuf$h.u;
                        o7 = ((api.s7.CodedInputStream) arg1).u(o7, arg2);
                        o7 = bridge.Runtime.cast(o7, api.l7.ProtoBuf$h.class);
                        ((api.l7.ProtoBuf$f) self).m = o7;
                        if (o6 == null) { block = 20; continue; }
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
                        ((api.l7.ProtoBuf$b$h$b) o6).v(o7);
                        o6 = ((api.l7.ProtoBuf$b$h$b) o6).p();
                        ((api.l7.ProtoBuf$f) self).m = o6;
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
                        i6 = ((api.l7.ProtoBuf$f) self).j;
                        i6 = i6 | i5;
                        ((api.l7.ProtoBuf$f) self).j = i6;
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
                case 21:
                    try {
                        i6 = i4 & 2;
                        if (i6 == i5) { block = 23; continue; }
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
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.l7.ProtoBuf$f) self).l = o6;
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
                case 23:
                    try {
                        o6 = ((api.l7.ProtoBuf$f) self).l;
                        o7 = api.l7.ProtoBuf$h.u;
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
                case 24:
                    try {
                        i7 = ((api.s7.CodedInputStream) arg1).n();
                        o8 = api.l7.ProtoBuf$c$f$c.valueOf(i7);
                        if (o8 != null) { block = 26; continue; }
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
                        ((api.s7.CodedOutputStream) o2).o0(i6);
                        ((api.s7.CodedOutputStream) o2).o0(i7);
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
                case 26:
                    try {
                        i6 = ((api.l7.ProtoBuf$f) self).j;
                        i6 = i6 | i1;
                        ((api.l7.ProtoBuf$f) self).j = i6;
                        ((api.l7.ProtoBuf$f) self).k = o8;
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
                    block = 1; continue;
                case 28:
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
                case 29:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    iA2 = i4 & 2;
                    if (iA2 != i5) { block = 32; continue; }
                case 31:
                    arg2 = ((api.l7.ProtoBuf$f) self).l;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.l7.ProtoBuf$f) self).l = arg2;
                case 32:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$f) self).i = arg2;
                    block = 35; continue;
                case 34:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$f) self).i = arg2;
                    throw (Throwable) arg1;
                case 35:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 36:
                    iA1 = i4 & 2;
                    if (iA1 != i5) { block = 38; continue; }
                case 37:
                    arg1 = ((api.l7.ProtoBuf$f) self).l;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.l7.ProtoBuf$f) self).l = arg1;
                case 38:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 39:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$f) self).i = arg1;
                    block = 41; continue;
                case 40:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.l7.ProtoBuf$f) self).i = arg2;
                    throw (Throwable) arg1;
                case 41:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Ll7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l7.ProtoBuf$f) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.l7.ProtoBuf$f) self).o = i0;
        ((api.l7.ProtoBuf$f) self).p = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.l7.ProtoBuf$f) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Ll7/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.l7.ProtoBuf$f) self).o = arg1;
        ((api.l7.ProtoBuf$f) self).p = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.l7.ProtoBuf$f) self).i = oA1;
        return;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$f$c.RETURNS_CONSTANT;
        ((api.l7.ProtoBuf$f) self).k = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.l7.ProtoBuf$f) self).l = o0;
        o0 = api.l7.ProtoBuf$h.F();
        ((api.l7.ProtoBuf$f) self).m = o0;
        o0 = api.l7.ProtoBuf$d$f$d.AT_MOST_ONCE;
        ((api.l7.ProtoBuf$f) self).n = o0;
        return;
    }

    /** I()Ll7/f$b; */
    public static Object I() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$b$f$b.n();
        return o0;
    }

    /** J(Ll7/f;)Ll7/f$b; */
    public static Object J(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$f.I();
        arg1 = ((api.l7.ProtoBuf$b$f$b) o0).v(arg1);
        return arg1;
    }

    /** r(Ll7/f;Ll7/f$c;)Ll7/f$c; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) arg1).k = arg2;
        return arg2;
    }

    /** s(Ll7/f;)Ljava/util/List; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$f) arg1).l;
        return arg1;
    }

    /** t(Ll7/f;Ljava/util/List;)Ljava/util/List; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) arg1).l = arg2;
        return arg2;
    }

    /** u(Ll7/f;Ll7/h;)Ll7/h; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) arg1).m = arg2;
        return arg2;
    }

    /** v(Ll7/f;Ll7/f$d;)Ll7/f$d; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) arg1).n = arg2;
        return arg2;
    }

    /** w(Ll7/f;I)I */
    public static int w(Object arg1, int arg2) throws Throwable {
        ((api.l7.ProtoBuf$f) arg1).j = arg2;
        return arg2;
    }

    /** x(Ll7/f;)Ls7/d; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.l7.ProtoBuf$f) arg1).i;
        return arg1;
    }

    /** z()Ll7/f; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$f.q;
        return o0;
    }

    /** A(I)Ll7/h; */
    public static Object A(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l7.ProtoBuf$f) self).l;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l7.ProtoBuf$h.class);
        return oA1;
    }

    /** B()I */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l7.ProtoBuf$f) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** C()Ll7/f$c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$f) self).k;
        return o0;
    }

    /** D()Ll7/f$d; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$f) self).n;
        return o0;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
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

    /** F()Z */
    public static int F(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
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

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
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

    /** K()Ll7/f$b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$f.I();
        return o0;
    }

    /** L()Ll7/f$b; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$f.J(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$f) self).L();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$f) self).p;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.l7.ProtoBuf$f) self).k;
                    i0 = ((api.l7.ProtoBuf$c$f$c) o0).getNumber();
                    i0 = api.s7.CodedOutputStream.h(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o1 = ((api.l7.ProtoBuf$f) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    i3 = 2;
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.l7.ProtoBuf$f) self).l;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    i1 = api.s7.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    i1 = ((api.l7.ProtoBuf$f) self).j;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    o2 = ((api.l7.ProtoBuf$f) self).m;
                    i1 = api.s7.CodedOutputStream.s(i1, o2);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.l7.ProtoBuf$f) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.l7.ProtoBuf$f) self).n;
                    i1 = ((api.l7.ProtoBuf$d$f$d) o1).getNumber();
                    i1 = api.s7.CodedOutputStream.h(i2, i1);
                    i0 = i0 + i1;
                case 11:
                    o1 = ((api.l7.ProtoBuf$f) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.l7.ProtoBuf$f) self).p = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$f) self).K();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$f.r;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l7.ProtoBuf$f) self).c();
                    i0 = ((api.l7.ProtoBuf$f) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.l7.ProtoBuf$f) self).k;
                    i0 = ((api.l7.ProtoBuf$c$f$c) o0).getNumber();
                    ((api.s7.CodedOutputStream) arg1).S(i1, i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.l7.ProtoBuf$f) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 2;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o1 = ((api.l7.ProtoBuf$f) self).l;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
                    i0 = i0 & i2;
                    if (i0 != i2) { block = 7; continue; }
                case 6:
                    i0 = 3;
                    o1 = ((api.l7.ProtoBuf$f) self).m;
                    ((api.s7.CodedOutputStream) arg1).d0(i0, o1);
                case 7:
                    i0 = ((api.l7.ProtoBuf$f) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    o0 = ((api.l7.ProtoBuf$f) self).n;
                    i0 = ((api.l7.ProtoBuf$d$f$d) o0).getNumber();
                    ((api.s7.CodedOutputStream) arg1).S(i1, i0);
                case 9:
                    o0 = ((api.l7.ProtoBuf$f) self).i;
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
                    i0 = ((api.l7.ProtoBuf$f) self).o;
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
                    i3 = ((api.l7.ProtoBuf$f) self).B();
                    if (i0 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.l7.ProtoBuf$f) self).A(i0);
                    i3 = ((api.l7.ProtoBuf$h) o3).isInitialized();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    ((api.l7.ProtoBuf$f) self).o = i2;
                    return i2;
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    i0 = ((api.l7.ProtoBuf$f) self).E();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.l7.ProtoBuf$f) self).y();
                    i0 = ((api.l7.ProtoBuf$h) o0).isInitialized();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.l7.ProtoBuf$f) self).o = i2;
                    return i2;
                case 12:
                    ((api.l7.ProtoBuf$f) self).o = i1;
                    return i1;
            }
        }
    }

    /** y()Ll7/h; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.ProtoBuf$f) self).m;
        return o0;
    }
}
