package lowered.d8;

/** ProtoBuf.java (d8.b) */
public final class ProtoBuf$b {
    /** Ld8/b; */
    public static Object o;
    /** Lk8/s; */
    public static Object p;
    /** Lk8/d; */
    public Object i;
    public int j;
    public int k;
    /** Ljava/util/List; */
    public Object l;
    public byte m;
    public int n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$b$a.$allocate();
        ((api.d8.ProtoBuf$a$b$a) o0).$init();
        api.d8.ProtoBuf$b.p = o0;
        o0 = api.d8.ProtoBuf$b.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$b) o0).$init(i1);
        api.d8.ProtoBuf$b.o = o0;
        ((api.d8.ProtoBuf$b) o0).C();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$b) self).m = i0;
                    ((api.d8.ProtoBuf$b) self).n = i0;
                    ((api.d8.ProtoBuf$b) self).C();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 2;
                    if (i3 != 0) { block = 23; continue; }
                case 2:
                    try {
                        i6 = ((api.k8.CodedInputStream) arg1).K();
                        if (i6 == 0) { block = 6; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i7 = 8;
                        if (i6 == i7) { block = 13; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i7 = 18;
                        if (i6 == i7) { block = 10; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i6);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i6 = i4 & 2;
                        if (i6 == i5) { block = 12; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.d8.ProtoBuf$b) self).l = o6;
                        i4 = i5;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o6 = ((api.d8.ProtoBuf$b) self).l;
                        o7 = api.d8.ProtoBuf$b$b$b.p;
                        o7 = ((api.k8.CodedInputStream) arg1).u(o7, arg2);
                        ((api.java.util.List) o6).add(o7);
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i6 = ((api.d8.ProtoBuf$b) self).j;
                        i6 = i6 | i1;
                        ((api.d8.ProtoBuf$b) self).j = i6;
                        i6 = ((api.k8.CodedInputStream) arg1).s();
                        ((api.d8.ProtoBuf$b) self).k = i6;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    block = 1; continue;
                case 15:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    iA2 = i4 & 2;
                    if (iA2 != i5) { block = 19; continue; }
                case 18:
                    arg2 = ((api.d8.ProtoBuf$b) self).l;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$b) self).l = arg2;
                case 19:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b) self).i = arg2;
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 22:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 23:
                    iA1 = i4 & 2;
                    if (iA1 != i5) { block = 25; continue; }
                case 24:
                    arg1 = ((api.d8.ProtoBuf$b) self).l;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$b) self).l = arg1;
                case 25:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b) self).i = arg1;
                    block = 28; continue;
                case 27:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$b) self).i = arg2;
                    throw (Throwable) arg1;
                case 28:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$b) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$b) self).m = i0;
        ((api.d8.ProtoBuf$b) self).n = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$b) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$b) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$b) self).m = arg1;
        ((api.d8.ProtoBuf$b) self).n = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$b) self).i = oA1;
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.d8.ProtoBuf$b) self).k = i0;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$b) self).l = o0;
        return;
    }

    /** D()Ld8/b$c; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$b$c.n();
        return o0;
    }

    /** E(Ld8/b;)Ld8/b$c; */
    public static Object E(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b.D();
        arg1 = ((api.d8.ProtoBuf$c$b$c) o0).u(arg1);
        return arg1;
    }

    /** q(Ld8/b;I)I */
    public static int q(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$b) arg1).k = arg2;
        return arg2;
    }

    /** r(Ld8/b;)Ljava/util/List; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b) arg1).l;
        return arg1;
    }

    /** t(Ld8/b;Ljava/util/List;)Ljava/util/List; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$b) arg1).l = arg2;
        return arg2;
    }

    /** u(Ld8/b;I)I */
    public static int u(Object arg1, int arg2) throws Throwable {
        ((api.d8.ProtoBuf$b) arg1).j = arg2;
        return arg2;
    }

    /** v(Ld8/b;)Lk8/d; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$b) arg1).i;
        return arg1;
    }

    /** z()Ld8/b; */
    public static Object z() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b.o;
        return o0;
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b) self).k;
        return i0;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b) self).j;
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

    /** F()Ld8/b$c; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b.D();
        return o0;
    }

    /** G()Ld8/b$c; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b.E(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b) self).G();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$b) self).n;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.d8.ProtoBuf$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.d8.ProtoBuf$b) self).k;
                    i0 = api.k8.CodedOutputStream.o(i1, i0);
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o1 = ((api.d8.ProtoBuf$b) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.d8.ProtoBuf$b) self).l;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.k8.MessageLite.class);
                    i3 = 2;
                    i1 = api.k8.CodedOutputStream.s(i3, o1);
                    i0 = i0 + i1;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    o1 = ((api.d8.ProtoBuf$b) self).i;
                    i1 = ((api.k8.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.d8.ProtoBuf$b) self).n = i0;
                    return i0;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b) self).F();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b.p;
        return o0;
    }

    /** f(Lk8/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.d8.ProtoBuf$b) self).c();
                    i0 = ((api.d8.ProtoBuf$b) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.d8.ProtoBuf$b) self).k;
                    ((api.k8.CodedOutputStream) arg1).a0(i1, i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.d8.ProtoBuf$b) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o1 = ((api.d8.ProtoBuf$b) self).l;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.k8.MessageLite.class);
                    i2 = 2;
                    ((api.k8.CodedOutputStream) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.d8.ProtoBuf$b) self).i;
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
                    i0 = ((api.d8.ProtoBuf$b) self).m;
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
                    i0 = ((api.d8.ProtoBuf$b) self).B();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.d8.ProtoBuf$b) self).m = i2;
                    return i2;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.d8.ProtoBuf$b) self).x();
                    if (i0 >= i3) { block = 11; continue; }
                case 8:
                    o3 = ((api.d8.ProtoBuf$b) self).w(i0);
                    i3 = ((api.d8.ProtoBuf$b$b$b) o3).isInitialized();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    ((api.d8.ProtoBuf$b) self).m = i2;
                    return i2;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    ((api.d8.ProtoBuf$b) self).m = i1;
                    return i1;
            }
        }
    }

    /** w(I)Ld8/b$b; */
    public static Object w(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$b) self).l;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$b$b$b.class);
        return oA1;
    }

    /** x()I */
    public static int x(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$b) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** y()Ljava/util/List; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$b) self).l;
        return o0;
    }
}
