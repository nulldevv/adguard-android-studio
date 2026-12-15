package lowered.d8;

/** ProtoBuf.java (d8.d) */
public final class ProtoBuf$d {
    /** Ld8/d; */
    public static Object q;
    /** Lk8/s; */
    public static Object r;
    /** Lk8/d; */
    public Object j;
    public int k;
    public int l;
    /** Ljava/util/List; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    public byte o;
    public int p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$d$a.$allocate();
        ((api.d8.ProtoBuf$a$d$a) o0).$init();
        api.d8.ProtoBuf$d.r = o0;
        o0 = api.d8.ProtoBuf$d.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$d) o0).$init(i1);
        api.d8.ProtoBuf$d.q = o0;
        ((api.d8.ProtoBuf$d) o0).P();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite$d) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$d) self).o = i0;
                    ((api.d8.ProtoBuf$d) self).p = i0;
                    ((api.d8.ProtoBuf$d) self).P();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 2;
                    i6 = 4;
                    if (i3 != 0) { block = 36; continue; }
                case 2:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).K();
                        if (i7 == 0) { block = 8; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = 8;
                        if (i7 == i8) { block = 24; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = 18;
                        if (i7 == i8) { block = 21; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = 248;
                        if (i7 == i8) { block = 18; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = 250;
                        if (i7 == i8) { block = 12; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i5 = ((api.k8.GeneratedMessageLite$d) self).o(arg1, o2, arg2, i7);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 28; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 26; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        block = 27; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i7 = ((api.k8.CodedInputStream) arg1).A();
                        i7 = ((api.k8.CodedInputStream) arg1).j(i7);
                        i8 = i4 & 4;
                        if (i8 == i6) { block = 15; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 15; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        ((api.d8.ProtoBuf$d) self).n = o8;
                        i4 = i4 | 4;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i8 = ((api.k8.CodedInputStream) arg1).e();
                        if (i8 <= 0) { block = 17; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o8 = ((api.d8.ProtoBuf$d) self).n;
                        i9 = ((api.k8.CodedInputStream) arg1).s();
                        o9 = api.java.lang.Integer.valueOf(i9);
                        ((api.java.util.List) o8).add(o9);
                        block = 15; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        ((api.k8.CodedInputStream) arg1).i(i7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i7 = i4 & 4;
                        if (i7 == i6) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.d8.ProtoBuf$d) self).n = o7;
                        i4 = i4 | 4;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o7 = ((api.d8.ProtoBuf$d) self).n;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        o8 = api.java.lang.Integer.valueOf(i8);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i7 = i4 & 2;
                        if (i7 == i5) { block = 23; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.d8.ProtoBuf$d) self).m = o7;
                        i4 = i4 | 2;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        o7 = ((api.d8.ProtoBuf$d) self).m;
                        o8 = api.d8.ProtoBuf$u.u;
                        o8 = ((api.k8.CodedInputStream) arg1).u(o8, arg2);
                        ((api.java.util.List) o7).add(o8);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                        i7 = ((api.d8.ProtoBuf$d) self).k;
                        i7 = i7 | i1;
                        ((api.d8.ProtoBuf$d) self).k = i7;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$d) self).l = i7;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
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
                    block = 1; continue;
                case 26:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    iA2 = i4 & 2;
                    if (iA2 != i5) { block = 30; continue; }
                case 29:
                    arg2 = ((api.d8.ProtoBuf$d) self).m;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$d) self).m = arg2;
                case 30:
                    iA2 = i4 & 4;
                    if (iA2 != i6) { block = 32; continue; }
                case 31:
                    arg2 = ((api.d8.ProtoBuf$d) self).n;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$d) self).n = arg2;
                case 32:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$d) self).j = arg2;
                    block = 35; continue;
                case 34:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$d) self).j = arg2;
                    throw (Throwable) arg1;
                case 35:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    throw (Throwable) arg1;
                case 36:
                    iA1 = i4 & 2;
                    if (iA1 != i5) { block = 38; continue; }
                case 37:
                    arg1 = ((api.d8.ProtoBuf$d) self).m;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$d) self).m = arg1;
                case 38:
                    iA1 = i4 & 4;
                    if (iA1 != i6) { block = 40; continue; }
                case 39:
                    arg1 = ((api.d8.ProtoBuf$d) self).n;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$d) self).n = arg1;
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
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$d) self).j = arg1;
                    block = 43; continue;
                case 42:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$d) self).j = arg2;
                    throw (Throwable) arg1;
                case 43:
                    ((api.k8.GeneratedMessageLite$d) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$d) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$c;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite$d) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$d) self).o = i0;
        ((api.d8.ProtoBuf$d) self).p = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$d) self).j = arg1;
        return;
    }

    /** <init>(Lk8/i$c;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$d) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite$d) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$d) self).o = arg1;
        ((api.d8.ProtoBuf$d) self).p = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$d) self).j = oA1;
        return;
    }

    /** A(Ld8/d;I)I */
    public static int A(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$d) arg1).l = arg2;
        return arg2;
    }

    /** B(Ld8/d;)Ljava/util/List; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$d) arg1).m;
        return arg1;
    }

    /** C(Ld8/d;Ljava/util/List;)Ljava/util/List; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$d) arg1).m = arg2;
        return arg2;
    }

    /** D(Ld8/d;)Ljava/util/List; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$d) arg1).n;
        return arg1;
    }

    /** E(Ld8/d;Ljava/util/List;)Ljava/util/List; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$d) arg1).n = arg2;
        return arg2;
    }

    /** F(Ld8/d;I)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$d) arg1).k = arg2;
        return arg2;
    }

    /** G(Ld8/d;)Lk8/d; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$d) arg1).j;
        return arg1;
    }

    /** H()Ld8/d; */
    public static Object H() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.q;
        return o0;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 6;
        ((api.d8.ProtoBuf$d) self).l = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$d) self).m = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$d) self).n = o0;
        return;
    }

    /** Q()Ld8/d$b; */
    public static Object Q() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$d$b.s();
        return o0;
    }

    /** R(Ld8/d;)Ld8/d$b; */
    public static Object R(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.Q();
        arg1 = ((api.d8.ProtoBuf$b$d$b) o0).A(arg1);
        return arg1;
    }

    /** I()Ld8/d; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.q;
        return o0;
    }

    /** J()I */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$d) self).l;
        return i0;
    }

    /** K(I)Ld8/u; */
    public static Object K(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$d) self).m;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$u.class);
        return oA1;
    }

    /** L()I */
    public static int L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$d) self).m;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** M()Ljava/util/List; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$d) self).m;
        return o0;
    }

    /** N()Ljava/util/List; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$d) self).n;
        return o0;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$d) self).k;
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

    /** S()Ld8/d$b; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.Q();
        return o0;
    }

    /** T()Ld8/d$b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.R(self);
        return o0;
    }

    /** a()Lk8/q; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$d) self).I();
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$d) self).T();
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
                    i0 = ((api.d8.ProtoBuf$d) self).p;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$d) self).k;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$d) self).l;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    i1 = i2;
                case 6:
                    o3 = ((api.d8.ProtoBuf$d) self).m;
                    i3 = ((api.java.util.List) o3).size();
                    i4 = 2;
                    if (i1 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.d8.ProtoBuf$d) self).m;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i3 = api.k8.CodedOutputStream.s(i4, o3);
                    i0 = i0 + i3;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    i1 = i2;
                case 9:
                    o3 = ((api.d8.ProtoBuf$d) self).n;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 11; continue; }
                case 10:
                    o3 = ((api.d8.ProtoBuf$d) self).n;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.k8.CodedOutputStream.p(i3);
                    i1 = i1 + i3;
                    i2 = i2 + 1;
                    block = 9; continue;
                case 11:
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$d) self).N();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 * i4;
                    i0 = i0 + i1;
                    i1 = ((api.k8.GeneratedMessageLite$d) self).t();
                    i0 = i0 + i1;
                    o1 = ((api.d8.ProtoBuf$d) self).j;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$d) self).p = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$d) self).S();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d.r;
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
                    ((api.d8.ProtoBuf$d) self).c();
                    o0 = ((api.k8.GeneratedMessageLite$d) self).y();
                    i1 = ((api.d8.ProtoBuf$d) self).k;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.d8.ProtoBuf$d) self).l;
                    ((api.k8.CodedOutputStream) arg1).a0(i2, i1);
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    o3 = ((api.d8.ProtoBuf$d) self).m;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.d8.ProtoBuf$d) self).m;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 2;
                    ((api.k8.CodedOutputStream) arg1).d0(i4, o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    o2 = ((api.d8.ProtoBuf$d) self).n;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 6:
                    o2 = ((api.d8.ProtoBuf$d) self).n;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i3 = 31;
                    ((api.k8.CodedOutputStream) arg1).a0(i3, i2);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    i1 = 19000;
                    ((api.k8.GeneratedMessageLite$d$a) o0).a(i1, arg1);
                    o0 = ((api.d8.ProtoBuf$d) self).j;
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
                    i0 = ((api.d8.ProtoBuf$d) self).o;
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
                    i3 = ((api.d8.ProtoBuf$d) self).L();
                    if (i0 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.d8.ProtoBuf$d) self).K(i0);
                    i3 = ((api.d8.ProtoBuf$u) o3).isInitialized();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    ((api.d8.ProtoBuf$d) self).o = i2;
                    return i2;
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    i0 = ((api.k8.GeneratedMessageLite$d) self).r();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    ((api.d8.ProtoBuf$d) self).o = i2;
                    return i2;
                case 11:
                    ((api.d8.ProtoBuf$d) self).o = i1;
                    return i1;
            }
        }
    }
}
