package lowered.o6;

/** Keyset.java (o6.I) */
public final class Keyset {
    /** Lo6/I; */
    public static Object DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public Object key_;
    public int primaryKeyId_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.o6.Keyset.$allocate();
        ((api.o6.Keyset) o0).$init();
        api.o6.Keyset.DEFAULT_INSTANCE = o0;
        o1 = api.o6.Keyset.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.x();
        ((api.o6.Keyset) self).key_ = o0;
        return;
    }

    /** V()Lo6/I; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.o6.Keyset.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lo6/I;I)V */
    public static void W(Object arg1, int arg2) throws Throwable {
        ((api.o6.Keyset) arg1).i0(arg2);
        return;
    }

    /** X(Lo6/I;Lo6/I$c;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.o6.Keyset) arg1).Y(arg2);
        return;
    }

    /** e0()Lo6/I$b; */
    public static Object e0() throws Throwable {
        Object o0 = null;
        o0 = api.o6.Keyset.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.o6.Keyset$b.class);
        return o0;
    }

    /** g0(Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/I; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.o6.Keyset.DEFAULT_INSTANCE;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.M(o0, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.o6.Keyset.class);
        return arg1;
    }

    /** h0([BLcom/google/crypto/tink/shaded/protobuf/p;)Lo6/I; */
    public static Object h0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.o6.Keyset.DEFAULT_INSTANCE;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.O(o0, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.o6.Keyset.class);
        return arg1;
    }

    /** Y(Lo6/I$c;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) arg1).$getClass();
        ((api.o6.Keyset) self).Z();
        o0 = ((api.o6.Keyset) self).key_;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.Keyset) self).key_;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).P0();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.H(o0);
                    ((api.o6.Keyset) self).key_ = o0;
                case 2:
                    return;
            }
        }
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$z();
        return o0;
    }

    /** a0(I)Lo6/I$c; */
    public static Object a0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.o6.Keyset) self).key_;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.o6.Keyset$c.class);
        return oA1;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$U();
        return o0;
    }

    /** b0()I */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o6.Keyset) self).key_;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** c0()Ljava/util/List; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.Keyset) self).key_;
        return o0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** d0()I */
    public static int d0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.Keyset) self).primaryKeyId_;
        return i0;
    }

    /** i0(I)V */
    public static void i0(Object self, int arg1) throws Throwable {
        ((api.o6.Keyset) self).primaryKeyId_ = arg1;
        return;
    }

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.o6.Keyset$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 0;
                    arg2 = null;
                    switch (iA1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    return arg2;
                case 3:
                    iA1 = 1;
                    arg1 = api.java.lang.Byte.valueOf(iA1);
                    return arg1;
                case 4:
                    arg1 = api.o6.Keyset.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.o6.Keyset.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.o6.Keyset.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.o6.Keyset.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.o6.Keyset.PARSER = arg1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(arg2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.o6.Keyset.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "primaryKeyId_";
                    arg2 = "key_";
                    arg3 = api.o6.Keyset$c.class;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    arg2 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b";
                    arg3 = api.o6.Keyset.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.o6.Keyset$b.$allocate();
                    ((api.o6.Keyset$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.o6.Keyset.$allocate();
                    ((api.o6.Keyset) arg1).$init();
                    return arg1;
            }
        }
    }
}
