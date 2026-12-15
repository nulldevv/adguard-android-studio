package lowered.k5;

/** KeysetInfo.java (k5.J) */
public final class KeysetInfo {
    /** Lk5/J; */
    public static Object DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    /** Lcom/google/crypto/tink/shaded/protobuf/a0; */
    public static volatile Object PARSER;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public Object keyInfo_;
    public int primaryKeyId_;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k5.KeysetInfo.$allocate();
        ((api.k5.KeysetInfo) o0).$init();
        api.k5.KeysetInfo.DEFAULT_INSTANCE = o0;
        o1 = api.k5.KeysetInfo.class;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.S(o1, o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$init();
        o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.x();
        ((api.k5.KeysetInfo) self).keyInfo_ = o0;
        return;
    }

    /** V()Lk5/J; */
    public static Object V() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeysetInfo.DEFAULT_INSTANCE;
        return o0;
    }

    /** W(Lk5/J;I)V */
    public static void W(Object arg1, int arg2) throws Throwable {
        ((api.k5.KeysetInfo) arg1).c0(arg2);
        return;
    }

    /** X(Lk5/J;Lk5/J$c;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.k5.KeysetInfo) arg1).Y(arg2);
        return;
    }

    /** b0()Lk5/J$b; */
    public static Object b0() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeysetInfo.DEFAULT_INSTANCE;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).t();
        o0 = bridge.Runtime.cast(o0, api.k5.KeysetInfo$b.class);
        return o0;
    }

    /** c0(I)V */
    public static void c0(Object self, int arg1) throws Throwable {
        ((api.k5.KeysetInfo) self).primaryKeyId_ = arg1;
        return;
    }

    /** Y(Lk5/J$c;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) arg1).$getClass();
        ((api.k5.KeysetInfo) self).Z();
        o0 = ((api.k5.KeysetInfo) self).keyInfo_;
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
                    o0 = ((api.k5.KeysetInfo) self).keyInfo_;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).H0();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.H(o0);
                    ((api.k5.KeysetInfo) self).keyInfo_ = o0;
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

    /** a0(I)Lk5/J$c; */
    public static Object a0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.k5.KeysetInfo) self).keyInfo_;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.k5.KeysetInfo$c.class);
        return oA1;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$U();
        return o0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) self).$parent$I();
        return o0;
    }

    /** w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.k5.KeysetInfo$a.a;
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
                    arg1 = api.k5.KeysetInfo.PARSER;
                    if (arg1 != null) { block = 12; continue; }
                case 5:
                    arg2 = api.k5.KeysetInfo.class;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        arg1 = api.k5.KeysetInfo.PARSER;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b.$allocate();
                        arg3 = api.k5.KeysetInfo.DEFAULT_INSTANCE;
                        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b) arg1).$init(arg3);
                        api.k5.KeysetInfo.PARSER = arg1;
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
                    arg1 = api.k5.KeysetInfo.DEFAULT_INSTANCE;
                    return arg1;
                case 14:
                    arg1 = "primaryKeyId_";
                    arg2 = "keyInfo_";
                    arg3 = api.k5.KeysetInfo$c.class;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                    arg2 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b";
                    arg3 = api.k5.KeysetInfo.DEFAULT_INSTANCE;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.J(arg3, arg2, arg1);
                    return arg1;
                case 15:
                    arg1 = api.k5.KeysetInfo$b.$allocate();
                    ((api.k5.KeysetInfo$b) arg1).$init(arg2);
                    return arg1;
                case 16:
                    arg1 = api.k5.KeysetInfo.$allocate();
                    ((api.k5.KeysetInfo) arg1).$init();
                    return arg1;
            }
        }
    }
}
