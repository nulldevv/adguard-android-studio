package lowered.d8;

/** ProtoBuf.java (d8.o) */
public final class ProtoBuf$o {
    /** Ld8/o; */
    public static Object m;
    /** Lk8/s; */
    public static Object n;
    /** Lk8/d; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    public byte k;
    public int l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.d8.ProtoBuf$a$o$a.$allocate();
        ((api.d8.ProtoBuf$a$o$a) o0).$init();
        api.d8.ProtoBuf$o.n = o0;
        o0 = api.d8.ProtoBuf$o.$allocate();
        i1 = 1;
        ((api.d8.ProtoBuf$o) o0).$init(i1);
        api.d8.ProtoBuf$o.m = o0;
        ((api.d8.ProtoBuf$o) o0).x();
        return;
    }

    /** <init>(Lk8/e;Lk8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.d8.ProtoBuf$o) self).k = i0;
                    ((api.d8.ProtoBuf$o) self).l = i0;
                    ((api.d8.ProtoBuf$o) self).x();
                    o0 = api.k8.ByteString.r();
                    i1 = 1;
                    o2 = api.k8.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 != 0) { block = 21; continue; }
                case 2:
                    try {
                        i5 = ((api.k8.CodedInputStream) arg1).K();
                        if (i5 == 0) { block = 5; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i6 = 10;
                        if (i5 == i6) { block = 9; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i5 = ((api.k8.GeneratedMessageLite) self).o(arg1, o2, arg2, i5);
                        if (i5 != 0) { block = 1; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i5 = i4 & 1;
                        if (i5 == i1) { block = 11; continue; }
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        ((api.d8.ProtoBuf$o) self).j = o5;
                        i4 = i1;
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.d8.ProtoBuf$o) self).j;
                        o6 = api.d8.ProtoBuf$c$o$c.q;
                        o6 = ((api.k8.CodedInputStream) arg1).u(o6, arg2);
                        ((api.java.util.List) o5).add(o6);
                    } catch (caught.k8.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    block = 1; continue;
                case 13:
                    try {
                        arg2 = api.k8.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.k8.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        arg1 = ((api.k8.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    iA2 = i4 & 1;
                    if (iA2 != i1) { block = 17; continue; }
                case 16:
                    arg2 = ((api.d8.ProtoBuf$o) self).j;
                    arg2 = api.java.util.Collections.unmodifiableList(arg2);
                    ((api.d8.ProtoBuf$o) self).j = arg2;
                case 17:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$o) self).i = arg2;
                    block = 20; continue;
                case 19:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$o) self).i = arg2;
                    throw (Throwable) arg1;
                case 20:
                    ((api.k8.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 21:
                    iA1 = i4 & 1;
                    if (iA1 != i1) { block = 23; continue; }
                case 22:
                    arg1 = ((api.d8.ProtoBuf$o) self).j;
                    arg1 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.d8.ProtoBuf$o) self).j = arg1;
                case 23:
                    try {
                        ((api.k8.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    arg1 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$o) self).i = arg1;
                    block = 26; continue;
                case 25:
                    arg1 = caughtError;
                    arg2 = ((api.k8.ByteString$b) o0).v();
                    ((api.d8.ProtoBuf$o) self).i = arg2;
                    throw (Throwable) arg1;
                case 26:
                    ((api.k8.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Lk8/e;Lk8/g;Ld8/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.d8.ProtoBuf$o) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.k8.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.d8.ProtoBuf$o) self).k = i0;
        ((api.d8.ProtoBuf$o) self).l = i0;
        arg1 = ((api.k8.GeneratedMessageLite$b) arg1).k();
        ((api.d8.ProtoBuf$o) self).i = arg1;
        return;
    }

    /** <init>(Lk8/i$b;Ld8/a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$o) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.k8.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.d8.ProtoBuf$o) self).k = arg1;
        ((api.d8.ProtoBuf$o) self).l = arg1;
        oA1 = api.k8.ByteString.e;
        ((api.d8.ProtoBuf$o) self).i = oA1;
        return;
    }

    /** q(Ld8/o;)Ljava/util/List; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$o) arg1).j;
        return arg1;
    }

    /** r(Ld8/o;Ljava/util/List;)Ljava/util/List; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.d8.ProtoBuf$o) arg1).j = arg2;
        return arg2;
    }

    /** t(Ld8/o;)Lk8/d; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.d8.ProtoBuf$o) arg1).i;
        return arg1;
    }

    /** u()Ld8/o; */
    public static Object u() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$o.m;
        return o0;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        ((api.d8.ProtoBuf$o) self).j = o0;
        return;
    }

    /** y()Ld8/o$b; */
    public static Object y() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$o$b.n();
        return o0;
    }

    /** z(Ld8/o;)Ld8/o$b; */
    public static Object z(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$o.y();
        arg1 = ((api.d8.ProtoBuf$b$o$b) o0).u(arg1);
        return arg1;
    }

    /** A()Ld8/o$b; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$o.y();
        return o0;
    }

    /** B()Ld8/o$b; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$o.z(self);
        return o0;
    }

    /** b()Lk8/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$o) self).B();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$o) self).l;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    o2 = ((api.d8.ProtoBuf$o) self).j;
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.d8.ProtoBuf$o) self).j;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.k8.MessageLite.class);
                    i3 = 1;
                    i2 = api.k8.CodedOutputStream.s(i3, o2);
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.d8.ProtoBuf$o) self).i;
                    i0 = ((api.k8.ByteString) o0).size();
                    i1 = i1 + i0;
                    ((api.d8.ProtoBuf$o) self).l = i1;
                    return i1;
            }
        }
    }

    /** d()Lk8/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d8.ProtoBuf$o) self).A();
        return o0;
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$o.n;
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
                    ((api.d8.ProtoBuf$o) self).c();
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.d8.ProtoBuf$o) self).j;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.d8.ProtoBuf$o) self).j;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.k8.MessageLite.class);
                    i2 = 1;
                    ((api.k8.CodedOutputStream) arg1).d0(i2, o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.d8.ProtoBuf$o) self).i;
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
                    i0 = ((api.d8.ProtoBuf$o) self).k;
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
                    i3 = ((api.d8.ProtoBuf$o) self).w();
                    if (i0 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.d8.ProtoBuf$o) self).v(i0);
                    i3 = ((api.d8.ProtoBuf$c$o$c) o3).isInitialized();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    ((api.d8.ProtoBuf$o) self).k = i2;
                    return i2;
                case 8:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 9:
                    ((api.d8.ProtoBuf$o) self).k = i1;
                    return i1;
            }
        }
    }

    /** v(I)Ld8/o$c; */
    public static Object v(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.d8.ProtoBuf$o) self).j;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$c$o$c.class);
        return oA1;
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.d8.ProtoBuf$o) self).j;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }
}
