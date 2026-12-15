package lowered.g8;

/** JvmProtoBuf.java (g8.a$e) */
public final class JvmProtoBuf$e {
    /** Lg8/a$e; */
    public static Object o;
    /** Lk8/s; */
    public static Object p;
    /** Lk8/d; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    public int l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.g8.JvmProtoBuf$e$a.$allocate();
        ((api.g8.JvmProtoBuf$e$a) o0).$init();
        api.g8.JvmProtoBuf$e.p = o0;
        o0 = api.g8.JvmProtoBuf$e.$allocate();
        i1 = 1;
        ((api.g8.JvmProtoBuf$e) o0).$init(i1);
        api.g8.JvmProtoBuf$e.o = o0;
        ((api.g8.JvmProtoBuf$e) o0).z();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.g8.JvmProtoBuf$e) self).l = i0;
                    ((api.g8.JvmProtoBuf$e) self).m = i0;
                    ((api.g8.JvmProtoBuf$e) self).n = i0;
                    ((api.g8.JvmProtoBuf$e) self).z();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 2;
                    if (i3 != 0) { block = 34; continue; }
                case 2:
                    try {
                        i6 = ((api.k8.CodedInputStream) arg1).K();
                        if (i6 == 0) { block = 7; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i7 = 10;
                        if (i6 == i7) { block = 20; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i7 = 40;
                        if (i6 == i7) { block = 17; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i7 = 42;
                        if (i6 == i7) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i5 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i6);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 26; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 24; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 25; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i6 = ((api.k8.CodedInputStream) arg1).A();
                        i6 = ((api.k8.CodedInputStream) arg1).j(i6);
                        i7 = i4 & 2;
                        if (i7 == i5) { block = 14; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).e();
                        if (i7 <= 0) { block = 14; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        ((api.g8.JvmProtoBuf$e) self).k = o7;
                        i4 = i4 | 2;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i7 = ((api.k8.CodedInputStream) arg1).e();
                        if (i7 <= 0) { block = 16; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o7 = ((api.g8.JvmProtoBuf$e) self).k;
                        i8 = ((api.k8.CodedInputStream) arg1).s();
                        o8 = api.java.lang.Integer.valueOf(i8);
                        ((api.java.util.List) o7).add(o8);
                        block = 14; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        ((api.k8.CodedInputStream) arg1).i(i6);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i6 = i4 & 2;
                        if (i6 == i5) { block = 19; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.g8.JvmProtoBuf$e) self).k = o6;
                        i4 = i4 | 2;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        o6 = ((api.g8.JvmProtoBuf$e) self).k;
                        i7 = ((api.k8.CodedInputStream) arg1).s();
                        o7 = api.java.lang.Integer.valueOf(i7);
                        ((api.java.util.List) o6).add(o7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        i6 = i4 & 1;
                        if (i6 == i1) { block = 22; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.g8.JvmProtoBuf$e) self).j = o6;
                        i4 = i4 | 1;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.g8.JvmProtoBuf$e) self).j;
                        o7 = api.g8.JvmProtoBuf$e$c.v;
                        o7 = ((api.k8.CodedInputStream) arg1).u(o7, arg2);
                        ((api.java.util.List) o6).add(o7);
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    block = 1; continue;
                case 24:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    iA2 = i4 & 1;
                    if (iA2 != i1) { block = 28; continue; }
                case 27:
                    arg2 = ((api.g8.JvmProtoBuf$e) self).j;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.g8.JvmProtoBuf$e) self).j = arg2;
                case 28:
                    iA2 = i4 & 2;
                    if (iA2 != i5) { block = 30; continue; }
                case 29:
                    arg2 = ((api.g8.JvmProtoBuf$e) self).k;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.g8.JvmProtoBuf$e) self).k = arg2;
                case 30:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 31:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e) self).i = arg2;
                    block = 33; continue;
                case 32:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e) self).i = arg2;
                    throw (Throwable) arg1;
                case 33:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 34:
                    iA1 = i4 & 1;
                    if (iA1 != i1) { block = 36; continue; }
                case 35:
                    arg1 = ((api.g8.JvmProtoBuf$e) self).j;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.g8.JvmProtoBuf$e) self).j = arg1;
                case 36:
                    iA1 = i4 & 2;
                    if (iA1 != i5) { block = 38; continue; }
                case 37:
                    arg1 = ((api.g8.JvmProtoBuf$e) self).k;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.g8.JvmProtoBuf$e) self).k = arg1;
                case 38:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 39:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e) self).i = arg1;
                    block = 41; continue;
                case 40:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.g8.JvmProtoBuf$e) self).i = arg2;
                    throw (Throwable) arg1;
                case 41:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Lg8/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.g8.JvmProtoBuf$e) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.g8.JvmProtoBuf$e) self).l = i0;
        ((api.g8.JvmProtoBuf$e) self).m = i0;
        ((api.g8.JvmProtoBuf$e) self).n = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.g8.JvmProtoBuf$e) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Lg8/a$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.g8.JvmProtoBuf$e) self).l = arg1;
        ((api.g8.JvmProtoBuf$e) self).m = arg1;
        ((api.g8.JvmProtoBuf$e) self).n = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.g8.JvmProtoBuf$e) self).i = oA1;
        return;
    }

    /** A()Lg8/a$e$b; */
    public static Object A() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e$b.n();
        return o0;
    }

    /** B(Lg8/a$e;)Lg8/a$e$b; */
    public static Object B(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.A();
        arg1 = ((api.g8.JvmProtoBuf$e$b) o0).v(arg1);
        return arg1;
    }

    /** D(Ljava/io/InputStream;Lk8/g;)Lg8/a$e; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.p;
        arg1 = ((api.k8.Parser) o0).b(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.g8.JvmProtoBuf$e.class);
        return arg1;
    }

    /** q(Lg8/a$e;)Ljava/util/List; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e) arg1).j;
        return arg1;
    }

    /** r(Lg8/a$e;Ljava/util/List;)Ljava/util/List; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e) arg1).j = arg2;
        return arg2;
    }

    /** t(Lg8/a$e;)Ljava/util/List; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e) arg1).k;
        return arg1;
    }

    /** u(Lg8/a$e;Ljava/util/List;)Ljava/util/List; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.g8.JvmProtoBuf$e) arg1).k = arg2;
        return arg2;
    }

    /** v(Lg8/a$e;)Lk8/d; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.g8.JvmProtoBuf$e) arg1).i;
        return arg1;
    }

    /** w()Lg8/a$e; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.o;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.JvmProtoBuf$e) self).j = o0;
        o0 = api.java.util.Collections.emptyList();
        ((api.g8.JvmProtoBuf$e) self).k = o0;
        return;
    }

    /** C()Lg8/a$e$b; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.A();
        return o0;
    }

    /** E()Lg8/a$e$b; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.B(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e) self).E();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.JvmProtoBuf$e) self).n;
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
                    o3 = ((api.g8.JvmProtoBuf$e) self).j;
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.g8.JvmProtoBuf$e) self).j;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    i4 = 1;
                    i3 = api.k8.CodedOutputStream.s(i4, o3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i0;
                case 6:
                    o3 = ((api.g8.JvmProtoBuf$e) self).k;
                    i3 = ((api.java.util.List) o3).size();
                    if (i0 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.g8.JvmProtoBuf$e) self).k;
                    o3 = ((api.java.util.List) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.k8.CodedOutputStream.p(i3);
                    i1 = i1 + i3;
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    i2 = i2 + i1;
                    o0 = ((api.g8.JvmProtoBuf$e) self).x();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i2 = i2 + 1;
                    i0 = api.k8.CodedOutputStream.p(i1);
                    i2 = i2 + i0;
                case 10:
                    ((api.g8.JvmProtoBuf$e) self).l = i1;
                    o0 = ((api.g8.JvmProtoBuf$e) self).i;
                    i0 = ((api.k8.ByteString) o0).size();
                    i2 = i2 + i0;
                    ((api.g8.JvmProtoBuf$e) self).n = i2;
                    return i2;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e) self).C();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g8.JvmProtoBuf$e.p;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g8.JvmProtoBuf$e) self).c();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.g8.JvmProtoBuf$e) self).j;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.g8.JvmProtoBuf$e) self).j;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.k8.MessageLite.class);
                    i3 = 1;
                    ((api.k8.CodedOutputStream) arg1).d0(i3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.g8.JvmProtoBuf$e) self).x();
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    i1 = 42;
                    ((api.k8.CodedOutputStream) arg1).o0(i1);
                    i1 = ((api.g8.JvmProtoBuf$e) self).l;
                    ((api.k8.CodedOutputStream) arg1).o0(i1);
                case 5:
                    o1 = ((api.g8.JvmProtoBuf$e) self).k;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.g8.JvmProtoBuf$e) self).k;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.k8.CodedOutputStream) arg1).b0(i1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.g8.JvmProtoBuf$e) self).i;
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
                    i0 = ((api.g8.JvmProtoBuf$e) self).m;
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
                    ((api.g8.JvmProtoBuf$e) self).m = i1;
                    return i1;
            }
        }
    }

    /** x()Ljava/util/List; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e) self).k;
        return o0;
    }

    /** y()Ljava/util/List; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g8.JvmProtoBuf$e) self).j;
        return o0;
    }
}
